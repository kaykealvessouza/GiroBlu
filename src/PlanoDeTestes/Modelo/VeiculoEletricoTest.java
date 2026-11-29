package Modelo;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import Excecoes.OperacaoInvalidaException;
import Excecoes.ValorInvalidoException;
import Excecoes.VeiculoIndisponivelException;

/**
 * Testes de {@link VeiculoEletrico}, {@link BicicletaEletrica} e
 * {@link PatineteEletrico} (CT-24 a CT-40).
 */
public class VeiculoEletricoTest {

    private Estacao centro;
    private Estacao furb;

    @Before
    public void preparar() {
        centro = new Estacao("Centro", 10);
        furb = new Estacao("FURB", 10);
    }

    @Test
    public void ct24BateriaNegativaLancaExcecao() {
        assertThrows(ValorInvalidoException.class, () -> new PatineteEletrico("X", centro, -1));
    }

    @Test
    public void ct25BateriaAcimaDeCemLancaExcecao() {
        assertThrows(ValorInvalidoException.class, () -> new PatineteEletrico("X", centro, 101));
    }

    @Test
    public void ct26BateriaNosLimitesEhAceita() throws Exception {
        assertEquals(0, new PatineteEletrico("X", centro, 0).consultarNivelBateria());
        assertEquals(100, new PatineteEletrico("X", centro, 100).consultarNivelBateria());
    }

    @Test
    public void ct27Com19PorCentoNaoPodeSerLiberado() throws Exception {
        assertFalse(new PatineteEletrico("X", centro, 19).podeSerLiberado());
    }

    @Test
    public void ct28Com20PorCentoPodeSerLiberado() throws Exception {
        assertTrue(new PatineteEletrico("X", centro, 20).podeSerLiberado());
    }

    @Test
    public void ct29IniciarComPoucaBateriaLancaExcecao() throws Exception {
        PatineteEletrico patinete = new PatineteEletrico("X", centro, 10);
        assertThrows(VeiculoIndisponivelException.class, () -> patinete.iniciarUtilizacao());
        assertEquals(EstadoVeiculo.DISPONIVEL, patinete.consultarEstadoAtual());
    }

    @Test
    public void ct30PatineteConsome2PorCentoPorMinuto() throws Exception {
        PatineteEletrico patinete = new PatineteEletrico("X", centro, 60);
        patinete.iniciarUtilizacao();
        patinete.finalizarUtilizacao(furb, 20);
        assertEquals(20, patinete.consultarNivelBateria());
        assertEquals(EstadoVeiculo.DISPONIVEL, patinete.consultarEstadoAtual());
    }

    @Test
    public void ct31BicicletaEletricaConsome1PorCentoPorMinuto() throws Exception {
        BicicletaEletrica bike = new BicicletaEletrica("X", centro, 80);
        bike.iniciarUtilizacao();
        bike.finalizarUtilizacao(furb, 25);
        assertEquals(55, bike.consultarNivelBateria());
    }

    @Test
    public void ct32BateriaNuncaFicaNegativa() throws Exception {
        PatineteEletrico patinete = new PatineteEletrico("X", centro, 30);
        patinete.iniciarUtilizacao();
        patinete.finalizarUtilizacao(furb, 100);
        assertEquals(0, patinete.consultarNivelBateria());
    }

    @Test
    public void ct33RecarregarDisponivel() throws Exception {
        PatineteEletrico patinete = new PatineteEletrico("X", centro, 40);
        patinete.recarregarBateria();
        assertEquals(100, patinete.consultarNivelBateria());
    }

    @Test
    public void ct34RecarregarEmManutencaoEhPermitido() throws Exception {
        PatineteEletrico patinete = new PatineteEletrico("X", centro, 40);
        patinete.enviarParaManutencao();
        patinete.recarregarBateria();
        assertEquals(100, patinete.consultarNivelBateria());
    }

    @Test
    public void ct35RecarregarEmUsoLancaExcecao() throws Exception {
        PatineteEletrico patinete = new PatineteEletrico("X", centro, 40);
        patinete.iniciarUtilizacao();
        assertThrows(OperacaoInvalidaException.class, () -> patinete.recarregarBateria());
        assertEquals(40, patinete.consultarNivelBateria());
    }

    @Test
    public void ct36ConsumoPorMinuto() throws Exception {
        assertEquals(1, new BicicletaEletrica("X", centro, 50).consultarConsumoPorMinuto());
        assertEquals(2, new PatineteEletrico("X", centro, 50).consultarConsumoPorMinuto());
    }

    @Test
    public void ct37DescontoUniversitario() throws Exception {
        assertTrue(new BicicletaEletrica("X", centro, 50).aceitaDescontoUniversitario());
        assertFalse(new PatineteEletrico("X", centro, 50).aceitaDescontoUniversitario());
    }

    @Test
    public void ct38Tarifas() throws Exception {
        BicicletaEletrica bike = new BicicletaEletrica("X", centro, 50);
        PatineteEletrico patinete = new PatineteEletrico("X", centro, 50);
        assertEquals(2.00, bike.consultarTarifaDeDesbloqueio(), 0.001);
        assertEquals(0.30, bike.consultarTarifaPorMinuto(), 0.001);
        assertEquals(3.00, patinete.consultarTarifaDeDesbloqueio(), 0.001);
        assertEquals(0.40, patinete.consultarTarifaPorMinuto(), 0.001);
    }

    @Test
    public void ct39Tipos() throws Exception {
        assertEquals(TipoVeiculo.BICICLETA_ELETRICA, new BicicletaEletrica("X", centro, 50).consultarTipo());
        assertEquals(TipoVeiculo.PATINETE_ELETRICO, new PatineteEletrico("X", centro, 50).consultarTipo());
    }

    @Test
    public void ct40DescricaoTemBateria() throws Exception {
        String descricao = new PatineteEletrico("Xiaomi", centro, 75).consultarDescricao();
        assertTrue(descricao.contains(TipoVeiculo.PATINETE_ELETRICO.toString()));
        assertTrue(descricao.contains("Xiaomi"));
        assertTrue(descricao.contains("75"));
    }
}
