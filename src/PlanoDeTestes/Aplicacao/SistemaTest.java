package Aplicacao;

import static org.junit.Assert.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import Excecoes.*;
import Interfaces.Plano;
import Modelo.*;
import Relatorios.RelatorioFaturamento;

/** Testes da classe {@link Sistema} (CT-97 a CT-130 e CT-136 a CT-140). */
public class SistemaTest {

    private static final LocalDateTime INICIO = LocalDateTime.of(2026, 11, 1, 10, 0);

    private Sistema sistema;
    private Plano avulso;
    private Plano mensal;
    private Plano universitario;
    private Estacao centro;
    private Estacao furb;

    @Before
    public void preparar() throws Exception {
        sistema = new Sistema();
        avulso = sistema.consultarPlanos().get(0);
        mensal = sistema.consultarPlanos().get(1);
        universitario = sistema.consultarPlanos().get(2);

        centro = new Estacao("Centro", 10);
        furb = new Estacao("FURB", 10);
        sistema.cadastrarEstacao(centro);
        sistema.cadastrarEstacao(furb);
    }

    private Usuario usuarioComSaldo(String nome, Plano plano, double saldo) throws Exception {
        Usuario usuario = new Usuario(nome, nome.toLowerCase() + "@x.com", plano);
        sistema.cadastrarUsuario(usuario);
        if (saldo > 0) {
            usuario.recarregarCarteira(saldo, INICIO.minusHours(1));
        }
        return usuario;
    }

    private Veiculo bikeNoCentro() throws Exception {
        Veiculo bike = new BicicletaMecanica("Caloi", centro);
        sistema.cadastrarVeiculo(bike);
        return bike;
    }

    // ==================== 10.1 CADASTROS E CONSULTAS ====================

    @Test
    public void ct97SistemaNovo() {
        Sistema novo = new Sistema();
        assertTrue(novo.consultarEstacoes().isEmpty());
        assertTrue(novo.consultarVeiculos().isEmpty());
        assertTrue(novo.consultarUsuarios().isEmpty());
        assertTrue(novo.consultarViagens().isEmpty());
        assertEquals(3, novo.consultarPlanos().size());
    }

    @Test
    public void ct98CadastrarEstacao() {
        assertEquals(2, sistema.consultarEstacoes().size());
    }

    @Test
    public void ct99EstacaoDuplicadaIgnorandoMaiusculasEEspacos() {
        assertThrows(RegistroJaExistenteException.class,
                () -> sistema.cadastrarEstacao(new Estacao(" centro ", 5)));
        assertEquals(2, sistema.consultarEstacoes().size());
    }

    @Test
    public void ct100CadastrarUsuario() throws Exception {
        usuarioComSaldo("Ana", avulso, 0);
        assertEquals(1, sistema.consultarUsuarios().size());
    }

    @Test
    public void ct101EmailDuplicadoIgnorandoMaiusculasEEspacos() throws Exception {
        sistema.cadastrarUsuario(new Usuario("Ana", "ana@x.com", avulso));
        assertThrows(RegistroJaExistenteException.class,
                () -> sistema.cadastrarUsuario(new Usuario("Outra", " ANA@x.com ", avulso)));
    }

    @Test
    public void ct102NomeIgualComEmailDiferenteCadastra() throws Exception {
        sistema.cadastrarUsuario(new Usuario("Ana", "ana1@x.com", avulso));
        sistema.cadastrarUsuario(new Usuario("Ana", "ana2@x.com", avulso));
        assertEquals(2, sistema.consultarUsuarios().size());
    }

    @Test
    public void ct103CadastrarVeiculo() throws Exception {
        Veiculo bike = bikeNoCentro();
        assertTrue(sistema.consultarVeiculos().contains(bike));
        assertEquals(1, centro.consultarQuantidadeVeiculosEstacionados());
    }

    @Test
    public void ct104CadastrarVeiculoEmEstacaoLotada() throws Exception {
        Estacao pequena = new Estacao("Pequena", 1);
        sistema.cadastrarEstacao(pequena);
        sistema.cadastrarVeiculo(new BicicletaMecanica("A", pequena));

        Veiculo sobra = new BicicletaMecanica("B", pequena);
        assertThrows(EstacaoLotadaException.class, () -> sistema.cadastrarVeiculo(sobra));
        assertFalse(sistema.consultarVeiculos().contains(sobra));
    }

    @Test
    public void ct105ConsultarEstacaoIgnorandoMaiusculasEEspacos() throws Exception {
        assertSame(furb, sistema.consultarEstacao(" furb "));
    }

    @Test
    public void ct106ConsultarEstacaoInexistente() {
        assertThrows(RegistroNaoEncontradoException.class, () -> sistema.consultarEstacao("Lua"));
    }

    @Test
    public void ct107ConsultarUsuarioPorEmailEmMaiusculas() throws Exception {
        Usuario ana = usuarioComSaldo("Ana", avulso, 0);
        assertSame(ana, sistema.consultarUsuario("ANA@X.COM"));
    }

    @Test
    public void ct108ConsultarUsuarioInexistente() {
        assertThrows(RegistroNaoEncontradoException.class, () -> sistema.consultarUsuario("ninguem@x.com"));
    }

    @Test
    public void ct109ConsultarVeiculoPorCodigo() throws Exception {
        Veiculo bike = bikeNoCentro();
        assertSame(bike, sistema.consultarVeiculo(bike.consultarCodigo()));
    }

    @Test
    public void ct110ConsultarVeiculoInexistente() {
        assertThrows(RegistroNaoEncontradoException.class, () -> sistema.consultarVeiculo(-1));
    }

    @Test
    public void ct111ViagensDoUsuario() throws Exception {
        Usuario ana = usuarioComSaldo("Ana", avulso, 50);
        Usuario bruno = usuarioComSaldo("Bruno", avulso, 50);
        Veiculo bike = bikeNoCentro();

        Viagem v1 = sistema.iniciarViagem(ana, bike, INICIO);
        sistema.finalizarViagem(v1, centro, INICIO.plusMinutes(5));
        Viagem v2 = sistema.iniciarViagem(bruno, bike, INICIO.plusHours(1));
        sistema.finalizarViagem(v2, centro, INICIO.plusHours(1).plusMinutes(5));
        sistema.iniciarViagem(ana, bike, INICIO.plusHours(2));

        assertEquals(2, sistema.consultarViagensDoUsuario(ana).size());
        assertEquals(1, sistema.consultarViagensDoUsuario(bruno).size());
    }

    @Test
    public void ct112ListasNaoModificaveis() {
        List<Estacao> estacoes = sistema.consultarEstacoes();
        assertThrows(UnsupportedOperationException.class, () -> estacoes.add(new Estacao("X", 1)));
        List<Usuario> usuarios = sistema.consultarUsuarios();
        assertThrows(UnsupportedOperationException.class,
                () -> usuarios.add(new Usuario("X", "x@x.com", avulso)));
    }

    // ==================== 10.2 INICIAR VIAGEM ====================

    private void assertNadaMudou(Usuario usuario, Veiculo veiculo) {
        assertEquals(EstadoVeiculo.DISPONIVEL, veiculo.consultarEstadoAtual());
        assertSame(centro, veiculo.consultarEstacaoAtual());
        assertEquals(1, centro.consultarQuantidadeVeiculosEstacionados());
        assertFalse(usuario.possuiViagemEmAndamento());
        assertTrue(sistema.consultarViagens().isEmpty());
    }

    @Test
    public void ct113IniciarViagem() throws Exception {
        Usuario ana = usuarioComSaldo("Ana", avulso, 20);
        Veiculo bike = bikeNoCentro();

        Viagem viagem = sistema.iniciarViagem(ana, bike, INICIO);

        assertNotNull(viagem);
        assertEquals(EstadoVeiculo.EM_USO, bike.consultarEstadoAtual());
        assertEquals(0, centro.consultarQuantidadeVeiculosEstacionados());
        assertSame(viagem, ana.consultarViagemAtiva());
        assertTrue(sistema.consultarViagens().contains(viagem));
    }

    @Test
    public void ct114UsuarioComViagemAtiva() throws Exception {
        Usuario ana = usuarioComSaldo("Ana", avulso, 20);
        sistema.iniciarViagem(ana, bikeNoCentro(), INICIO);
        Veiculo outra = bikeNoCentro();

        assertThrows(ViagemEmAndamentoException.class, () -> sistema.iniciarViagem(ana, outra, INICIO));
        assertEquals(EstadoVeiculo.DISPONIVEL, outra.consultarEstadoAtual());
        assertEquals(1, sistema.consultarViagens().size());
    }

    @Test
    public void ct115SaldoInsuficienteNaoAlteraNada() throws Exception {
        Usuario carla = usuarioComSaldo("Carla", avulso, 4.99);
        Veiculo bike = bikeNoCentro();

        assertThrows(SaldoInsuficienteException.class, () -> sistema.iniciarViagem(carla, bike, INICIO));
        assertNadaMudou(carla, bike);
    }

    @Test
    public void ct116VeiculoEmManutencao() throws Exception {
        Usuario ana = usuarioComSaldo("Ana", avulso, 20);
        Veiculo bike = bikeNoCentro();
        bike.enviarParaManutencao();

        assertThrows(VeiculoIndisponivelException.class, () -> sistema.iniciarViagem(ana, bike, INICIO));
        assertEquals(EstadoVeiculo.MANUTENCAO, bike.consultarEstadoAtual());
        assertFalse(ana.possuiViagemEmAndamento());
    }

    @Test
    public void ct117PatineteCom19PorCento() throws Exception {
        Usuario ana = usuarioComSaldo("Ana", avulso, 20);
        Veiculo patinete = new PatineteEletrico("X", centro, 19);
        sistema.cadastrarVeiculo(patinete);

        assertThrows(VeiculoIndisponivelException.class, () -> sistema.iniciarViagem(ana, patinete, INICIO));
        assertNadaMudou(ana, patinete);
    }

    @Test
    public void ct118SaldoNegativoNaoIniciaViagem() throws Exception {
        Usuario diego = usuarioComSaldo("Diego", avulso, 5);
        Veiculo patinete = new PatineteEletrico("X", centro, 100);
        sistema.cadastrarVeiculo(patinete);
        Viagem viagem = sistema.iniciarViagem(diego, patinete, INICIO);
        sistema.finalizarViagem(viagem, centro, INICIO.plusMinutes(10)); // R$ 7,00 -> saldo -2,00

        Veiculo bike = bikeNoCentro();
        assertThrows(SaldoInsuficienteException.class,
                () -> sistema.iniciarViagem(diego, bike, INICIO.plusHours(1)));
    }

    // ==================== 10.3 FINALIZAR VIAGEM ====================

    private Viagem viagemCompleta(String nome, Plano plano, Veiculo veiculo, int minutos) throws Exception {
        Usuario usuario = usuarioComSaldo(nome, plano, 20);
        sistema.cadastrarVeiculo(veiculo);
        Viagem viagem = sistema.iniciarViagem(usuario, veiculo, INICIO);
        sistema.finalizarViagem(viagem, furb, INICIO.plusMinutes(minutos));
        return viagem;
    }

    @Test
    public void ct119OsCincoExemplosDePontaAPonta() throws Exception {
        Viagem carla = viagemCompleta("Carla", avulso, new BicicletaMecanica("X", centro), 12);
        Veiculo bikeAna = new BicicletaEletrica("X", centro, 80);
        Viagem ana = viagemCompleta("Ana", universitario, bikeAna, 25);
        Veiculo patineteBruno = new PatineteEletrico("X", centro, 60);
        Viagem bruno = viagemCompleta("Bruno", mensal, patineteBruno, 20);
        Veiculo patineteDiego = new PatineteEletrico("X", centro, 100);
        Viagem diego = viagemCompleta("Diego", universitario, patineteDiego, 10);
        Viagem eva = viagemCompleta("Eva", mensal, new BicicletaMecanica("X", centro), 10);

        assertEquals(2.80, carla.consultarValorCobrado(), 0.001);
        assertEquals(4.75, ana.consultarValorCobrado(), 0.001);
        assertEquals(2.00, bruno.consultarValorCobrado(), 0.001);
        assertEquals(7.00, diego.consultarValorCobrado(), 0.001);
        assertEquals(0.00, eva.consultarValorCobrado(), 0.001);

        assertEquals(55, bikeAna.consultarNivelBateria());
        assertEquals(20, patineteBruno.consultarNivelBateria());
        assertEquals(80, patineteDiego.consultarNivelBateria());
    }

    @Test
    public void ct120FinalizarCasoNormal() throws Exception {
        Usuario ana = usuarioComSaldo("Ana", avulso, 20);
        Veiculo bike = bikeNoCentro();
        Viagem viagem = sistema.iniciarViagem(ana, bike, INICIO);

        sistema.finalizarViagem(viagem, furb, INICIO.plusMinutes(12));

        assertEquals(EstadoVeiculo.DISPONIVEL, bike.consultarEstadoAtual());
        assertSame(furb, bike.consultarEstacaoAtual());
        assertEquals(1, furb.consultarQuantidadeVeiculosEstacionados());
        assertEquals(17.20, ana.consultarSaldo(), 0.001);
        assertFalse(ana.possuiViagemEmAndamento());
    }

    @Test
    public void ct121FinalizarViagemJaEncerrada() throws Exception {
        Usuario ana = usuarioComSaldo("Ana", avulso, 20);
        Viagem viagem = sistema.iniciarViagem(ana, bikeNoCentro(), INICIO);
        sistema.finalizarViagem(viagem, furb, INICIO.plusMinutes(12));

        assertThrows(SemViagemEmAndamentoException.class,
                () -> sistema.finalizarViagem(viagem, furb, INICIO.plusMinutes(20)));
    }

    @Test
    public void ct122DestinoLotadoNaoEncerraViagem() throws Exception {
        Estacao lotada = new Estacao("Lotada", 1);
        sistema.cadastrarEstacao(lotada);
        sistema.cadastrarVeiculo(new BicicletaMecanica("Ocupa", lotada));

        Usuario ana = usuarioComSaldo("Ana", avulso, 20);
        Veiculo bike = bikeNoCentro();
        Viagem viagem = sistema.iniciarViagem(ana, bike, INICIO);

        assertThrows(EstacaoLotadaException.class,
                () -> sistema.finalizarViagem(viagem, lotada, INICIO.plusMinutes(12)));
        assertTrue(viagem.estaEmAndamento());
        assertEquals(EstadoVeiculo.EM_USO, bike.consultarEstadoAtual());
        assertEquals(20.0, ana.consultarSaldo(), 0.001);
        assertTrue(ana.possuiViagemEmAndamento());
    }

    @Test
    public void ct123FimAntesDoInicio() throws Exception {
        Usuario ana = usuarioComSaldo("Ana", avulso, 20);
        Veiculo bike = bikeNoCentro();
        Viagem viagem = sistema.iniciarViagem(ana, bike, INICIO);

        assertThrows(DataInvalidaException.class,
                () -> sistema.finalizarViagem(viagem, furb, INICIO.minusMinutes(5)));
        assertEquals(EstadoVeiculo.EM_USO, bike.consultarEstadoAtual());
        assertEquals(0, furb.consultarQuantidadeVeiculosEstacionados());
    }

    @Test
    public void ct124SaldoFicaNegativo() throws Exception {
        Usuario diego = usuarioComSaldo("Diego", avulso, 5);
        Veiculo patinete = new PatineteEletrico("X", centro, 100);
        sistema.cadastrarVeiculo(patinete);
        Viagem viagem = sistema.iniciarViagem(diego, patinete, INICIO);

        sistema.finalizarViagem(viagem, furb, INICIO.plusMinutes(10));

        assertEquals(-2.00, diego.consultarSaldo(), 0.001);
    }

    // ==================== 10.4 FATURAMENTO ====================

    @Test
    public void ct125DataFinalAntesDaInicial() {
        assertThrows(DataInvalidaException.class,
                () -> sistema.consultarFaturamento(LocalDate.of(2026, 11, 30), LocalDate.of(2026, 11, 1)));
    }

    private void viagemEncerradaEm(String nome, Veiculo veiculo, LocalDateTime inicio, int minutos) throws Exception {
        Usuario usuario = usuarioComSaldo(nome, avulso, 20);
        sistema.cadastrarVeiculo(veiculo);
        Viagem viagem = sistema.iniciarViagem(usuario, veiculo, inicio);
        sistema.finalizarViagem(viagem, furb, inicio.plusMinutes(minutos));
    }

    @Test
    public void ct126PeriodoInclusivo() throws Exception {
        viagemEncerradaEm("A", new BicicletaMecanica("X", centro), LocalDateTime.of(2026, 11, 1, 8, 0), 12);
        viagemEncerradaEm("B", new BicicletaMecanica("X", centro), LocalDateTime.of(2026, 11, 30, 8, 0), 12);

        RelatorioFaturamento relatorio = sistema.consultarFaturamento(
                LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 30));
        assertEquals(2, relatorio.consultarQuantidadeTotalViagens());
    }

    @Test
    public void ct127ViagemForaDoPeriodoNaoEntra() throws Exception {
        viagemEncerradaEm("A", new BicicletaMecanica("X", centro), LocalDateTime.of(2026, 12, 1, 8, 0), 12);

        RelatorioFaturamento relatorio = sistema.consultarFaturamento(
                LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 30));
        assertEquals(0, relatorio.consultarQuantidadeTotalViagens());
    }

    @Test
    public void ct128ViagemEmAndamentoNaoEntra() throws Exception {
        Usuario ana = usuarioComSaldo("Ana", avulso, 20);
        sistema.iniciarViagem(ana, bikeNoCentro(), INICIO);

        RelatorioFaturamento relatorio = sistema.consultarFaturamento(
                LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 30));
        assertEquals(0, relatorio.consultarQuantidadeTotalViagens());
    }

    @Test
    public void ct129AgrupaPorTipo() throws Exception {
        viagemEncerradaEm("A", new BicicletaMecanica("X", centro), INICIO, 12);
        viagemEncerradaEm("B", new BicicletaMecanica("X", centro), INICIO, 12);
        viagemEncerradaEm("C", new PatineteEletrico("X", centro, 100), INICIO, 10);

        RelatorioFaturamento relatorio = sistema.consultarFaturamento(
                LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 30));
        assertEquals(2, relatorio.consultarQuantidadeViagens(TipoVeiculo.BICICLETA_MECANICA));
        assertEquals(5.60, relatorio.consultarFaturamento(TipoVeiculo.BICICLETA_MECANICA), 0.001);
        assertEquals(1, relatorio.consultarQuantidadeViagens(TipoVeiculo.PATINETE_ELETRICO));
        assertEquals(7.00, relatorio.consultarFaturamento(TipoVeiculo.PATINETE_ELETRICO), 0.001);
        assertEquals(12.60, relatorio.consultarFaturamentoTotal(), 0.001);
    }

    @Test
    public void ct130PeriodoSemViagens() throws Exception {
        RelatorioFaturamento relatorio = sistema.consultarFaturamento(
                LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 30));
        assertEquals(0, relatorio.consultarQuantidadeTotalViagens());
        assertEquals(0.0, relatorio.consultarFaturamentoTotal(), 0.001);
    }

    // ==================== MÉTODOS NOVOS (CT-136 a CT-140) ====================

    @Test
    public void ct136AlterarPlano() throws Exception {
        Usuario ana = usuarioComSaldo("Ana", avulso, 0);
        sistema.alterarPlanoUsuario(ana, mensal);
        assertSame(mensal, ana.consultarPlanoContratado());
    }

    @Test
    public void ct137AlterarPlanoDuranteViagem() throws Exception {
        Usuario ana = usuarioComSaldo("Ana", avulso, 20);
        sistema.iniciarViagem(ana, bikeNoCentro(), INICIO);

        assertThrows(OperacaoInvalidaException.class, () -> sistema.alterarPlanoUsuario(ana, mensal));
        assertSame(avulso, ana.consultarPlanoContratado());
    }

    @Test
    public void ct138AlterarParaOMesmoPlano() throws Exception {
        Usuario ana = usuarioComSaldo("Ana", avulso, 0);
        assertThrows(IllegalArgumentException.class, () -> sistema.alterarPlanoUsuario(ana, avulso));
    }

    @Test
    public void ct139PesquisarUsuariosPorNomeOuEmail() throws Exception {
        usuarioComSaldo("Ana", avulso, 0);
        usuarioComSaldo("Bruno", avulso, 0);

        assertEquals(1, sistema.consultarUsuarios("ANA").size());
        assertEquals(1, sistema.consultarUsuarios("bruno@").size());
        assertEquals(2, sistema.consultarUsuarios("").size());
        assertEquals(2, sistema.consultarUsuarios(null).size());
    }

    @Test
    public void ct140FiltrarVeiculos() throws Exception {
        Veiculo caloi = bikeNoCentro();
        Veiculo patinete = new PatineteEletrico("Xiaomi", furb, 90);
        sistema.cadastrarVeiculo(patinete);
        caloi.enviarParaManutencao();

        assertEquals(1, sistema.consultarVeiculos("calo", null, null, null).size());
        assertEquals(1, sistema.consultarVeiculos(null, furb, null, null).size());
        assertEquals(1, sistema.consultarVeiculos(null, null, EstadoVeiculo.MANUTENCAO, null).size());
        assertEquals(1, sistema.consultarVeiculos(null, null, null, TipoVeiculo.PATINETE_ELETRICO).size());
        assertEquals(2, sistema.consultarVeiculos(null, null, null, null).size());
    }
}
