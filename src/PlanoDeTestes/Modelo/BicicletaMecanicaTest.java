package Modelo;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import Excecoes.OperacaoInvalidaException;
import Excecoes.VeiculoIndisponivelException;

/** Testes de {@link Veiculo} usando {@link BicicletaMecanica} (CT-06 a CT-23). */
public class BicicletaMecanicaTest {

    private Estacao centro;
    private Estacao furb;
    private BicicletaMecanica bike;

    @Before
    public void preparar() {
        centro = new Estacao("Centro", 10);
        furb = new Estacao("FURB", 10);
        bike = new BicicletaMecanica("Caloi", centro);
    }

    @Test
    public void ct06CodigosSaoDiferentes() {
        BicicletaMecanica outra = new BicicletaMecanica("Monark", centro);
        assertNotEquals(bike.consultarCodigo(), outra.consultarCodigo());
    }

    @Test
    public void ct07VeiculoNovoEstaDisponivel() {
        assertEquals(EstadoVeiculo.DISPONIVEL, bike.consultarEstadoAtual());
    }

    @Test
    public void ct08DisponivelPodeSerLiberado() {
        assertTrue(bike.podeSerLiberado());
    }

    @Test
    public void ct09EmManutencaoNaoPodeSerLiberado() throws Exception {
        bike.enviarParaManutencao();
        assertFalse(bike.podeSerLiberado());
    }

    @Test
    public void ct10IniciarUtilizacaoDeixaEmUsoESemEstacao() throws Exception {
        bike.iniciarUtilizacao();
        assertEquals(EstadoVeiculo.EM_USO, bike.consultarEstadoAtual());
        assertNull(bike.consultarEstacaoAtual());
    }

    @Test
    public void ct11IniciarEmManutencaoLancaExcecao() throws Exception {
        bike.enviarParaManutencao();
        assertThrows(VeiculoIndisponivelException.class, () -> bike.iniciarUtilizacao());
        assertEquals(EstadoVeiculo.MANUTENCAO, bike.consultarEstadoAtual());
    }

    @Test
    public void ct12IniciarJaEmUsoLancaExcecao() throws Exception {
        bike.iniciarUtilizacao();
        assertThrows(VeiculoIndisponivelException.class, () -> bike.iniciarUtilizacao());
    }

    @Test
    public void ct13FinalizarUtilizacaoVoltaDisponivelNoDestino() throws Exception {
        bike.iniciarUtilizacao();
        bike.finalizarUtilizacao(furb, 10);
        assertEquals(EstadoVeiculo.DISPONIVEL, bike.consultarEstadoAtual());
        assertSame(furb, bike.consultarEstacaoAtual());
    }

    @Test
    public void ct14EnviarParaManutencao() throws Exception {
        bike.enviarParaManutencao();
        assertEquals(EstadoVeiculo.MANUTENCAO, bike.consultarEstadoAtual());
    }

    @Test
    public void ct15EnviarParaManutencaoEmUsoLancaExcecao() throws Exception {
        bike.iniciarUtilizacao();
        assertThrows(OperacaoInvalidaException.class, () -> bike.enviarParaManutencao());
    }

    @Test
    public void ct16EnviarParaManutencaoJaEmManutencaoNaoLanca() throws Exception {
        bike.enviarParaManutencao();
        bike.enviarParaManutencao();
        assertEquals(EstadoVeiculo.MANUTENCAO, bike.consultarEstadoAtual());
    }

    @Test
    public void ct17RetornarDaManutencao() throws Exception {
        bike.enviarParaManutencao();
        bike.retornarDaManutencao();
        assertEquals(EstadoVeiculo.DISPONIVEL, bike.consultarEstadoAtual());
    }

    @Test
    public void ct18RetornarSemEstarEmManutencaoLancaExcecao() {
        assertThrows(OperacaoInvalidaException.class, () -> bike.retornarDaManutencao());
    }

    @Test
    public void ct19RecarregarBateriaDeMecanicaLancaExcecao() {
        assertThrows(OperacaoInvalidaException.class, () -> bike.recarregarBateria());
    }

    @Test
    public void ct20MecanicaAceitaDescontoUniversitario() {
        assertTrue(bike.aceitaDescontoUniversitario());
    }

    @Test
    public void ct21Tarifas() {
        assertEquals(1.00, bike.consultarTarifaDeDesbloqueio(), 0.001);
        assertEquals(0.15, bike.consultarTarifaPorMinuto(), 0.001);
    }

    @Test
    public void ct22Tipo() {
        assertEquals(TipoVeiculo.BICICLETA_MECANICA, bike.consultarTipo());
    }

    @Test
    public void ct23DescricaoTemTipoEModelo() {
        String descricao = bike.consultarDescricao();
        assertTrue(descricao.contains(TipoVeiculo.BICICLETA_MECANICA.toString()));
        assertTrue(descricao.contains("Caloi"));
    }
}
