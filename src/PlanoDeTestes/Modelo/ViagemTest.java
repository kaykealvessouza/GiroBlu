package Modelo;

import static org.junit.Assert.*;

import java.time.LocalDateTime;

import org.junit.Before;
import org.junit.Test;

import Excecoes.DataInvalidaException;
import Excecoes.SemViagemEmAndamentoException;
import Financeiro.TipoMovimentacao;
import Interfaces.Plano;
import Planos.*;

/** Testes da classe {@link Viagem} (CT-82 a CT-92). */
public class ViagemTest {

    private static final LocalDateTime INICIO = LocalDateTime.of(2026, 11, 1, 10, 0);

    private Estacao centro;
    private Estacao furb;
    private Viagem viagem;

    @Before
    public void preparar() {
        centro = new Estacao("Centro", 10);
        furb = new Estacao("FURB", 10);
        Usuario carla = new Usuario("Carla", "carla@x.com", new PlanoAvulso());
        viagem = new Viagem(carla, new BicicletaMecanica("X", centro), centro, INICIO);
    }

    @Test
    public void ct82ViagemNovaEmAndamento() {
        assertTrue(viagem.estaEmAndamento());
        assertNull(viagem.consultarEstacaoDestino());
        assertNull(viagem.consultarDataHoraFim());
    }

    @Test
    public void ct83FinalizarViagem() throws Exception {
        viagem.finalizarViagem(furb, INICIO.plusMinutes(12));
        assertFalse(viagem.estaEmAndamento());
        assertSame(furb, viagem.consultarEstacaoDestino());
        assertEquals(INICIO.plusMinutes(12), viagem.consultarDataHoraFim());
    }

    @Test
    public void ct84FimIgualAoInicioLancaExcecao() {
        assertThrows(DataInvalidaException.class, () -> viagem.finalizarViagem(furb, INICIO));
        assertTrue(viagem.estaEmAndamento());
    }

    @Test
    public void ct85FimAntesDoInicioLancaExcecao() {
        assertThrows(DataInvalidaException.class, () -> viagem.finalizarViagem(furb, INICIO.minusMinutes(5)));
        assertTrue(viagem.estaEmAndamento());
    }

    @Test
    public void ct86FinalizarDuasVezesLancaExcecao() throws Exception {
        viagem.finalizarViagem(furb, INICIO.plusMinutes(12));
        assertThrows(SemViagemEmAndamentoException.class,
                () -> viagem.finalizarViagem(furb, INICIO.plusMinutes(20)));
    }

    @Test
    public void ct87DuracaoMinutosExatos() throws Exception {
        viagem.finalizarViagem(furb, INICIO.plusMinutes(12));
        assertEquals(12, viagem.calcularDuracao());
    }

    @Test
    public void ct88DuracaoArredondaParaCima() throws Exception {
        viagem.finalizarViagem(furb, INICIO.plusMinutes(12).plusSeconds(30));
        assertEquals(13, viagem.calcularDuracao());
    }

    @Test
    public void ct89DuracaoNuncaEhZero() throws Exception {
        viagem.finalizarViagem(furb, INICIO.plusSeconds(20));
        assertEquals(1, viagem.calcularDuracao());
    }

    private double valorDaViagem(Plano plano, Veiculo veiculo, int minutos) throws Exception {
        Usuario usuario = new Usuario("U", "u@x.com", plano);
        Viagem v = new Viagem(usuario, veiculo, centro, INICIO);
        v.finalizarViagem(furb, INICIO.plusMinutes(minutos));
        return v.consultarValorCobrado();
    }

    @Test
    public void ct90OsCincoExemplosDoEnunciado() throws Exception {
        assertEquals(2.80, valorDaViagem(new PlanoAvulso(), new BicicletaMecanica("X", centro), 12), 0.001);
        assertEquals(4.75, valorDaViagem(new PlanoUniversitario(), new BicicletaEletrica("X", centro, 80), 25), 0.001);
        assertEquals(2.00, valorDaViagem(new PlanoMensal(), new PatineteEletrico("X", centro, 60), 20), 0.001);
        assertEquals(7.00, valorDaViagem(new PlanoUniversitario(), new PatineteEletrico("X", centro, 100), 10), 0.001);
        assertEquals(0.00, valorDaViagem(new PlanoMensal(), new BicicletaMecanica("X", centro), 10), 0.001);
    }

    @Test
    public void ct91TipoEhDebito() {
        assertEquals(TipoMovimentacao.DEBITO, viagem.consultarTipoMovimentacao());
    }

    @Test
    public void ct92DataDaMovimentacaoEhOFim() throws Exception {
        viagem.finalizarViagem(furb, INICIO.plusMinutes(12));
        assertEquals(viagem.consultarDataHoraFim(), viagem.consultarDataHoraMovimentacao());
    }
}
