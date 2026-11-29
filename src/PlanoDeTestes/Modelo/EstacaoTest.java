package Modelo;

import static org.junit.Assert.*;

import java.util.List;

import org.junit.Before;
import org.junit.Test;

import Excecoes.EstacaoLotadaException;
import Excecoes.VeiculoNaoEncontradoException;

/** Testes da classe {@link Estacao} (CT-41 a CT-49). */
public class EstacaoTest {

    private Estacao estacao;
    private Estacao outra;

    @Before
    public void preparar() {
        estacao = new Estacao("Centro", 2);
        outra = new Estacao("FURB", 10);
    }

    @Test
    public void ct41AdicionarComVaga() throws Exception {
        estacao.adicionarVeiculo(new BicicletaMecanica("A", estacao));
        assertEquals(1, estacao.consultarQuantidadeVeiculosEstacionados());
        assertEquals(1, estacao.consultarVagasDisponiveis());
    }

    @Test
    public void ct42AdicionarLotadaLancaExcecao() throws Exception {
        estacao.adicionarVeiculo(new BicicletaMecanica("A", estacao));
        estacao.adicionarVeiculo(new BicicletaMecanica("B", estacao));
        assertThrows(EstacaoLotadaException.class,
                () -> estacao.adicionarVeiculo(new BicicletaMecanica("C", estacao)));
        assertEquals(2, estacao.consultarQuantidadeVeiculosEstacionados());
    }

    @Test
    public void ct43AdicionarNuloLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> estacao.adicionarVeiculo(null));
    }

    @Test
    public void ct44RemoverVeiculo() throws Exception {
        Veiculo bike = new BicicletaMecanica("A", estacao);
        estacao.adicionarVeiculo(bike);
        estacao.removerVeiculo(bike);
        assertEquals(0, estacao.consultarQuantidadeVeiculosEstacionados());
    }

    @Test
    public void ct45RemoverVeiculoQueNaoEstaLancaExcecao() {
        Veiculo bike = new BicicletaMecanica("A", outra);
        assertThrows(VeiculoNaoEncontradoException.class, () -> estacao.removerVeiculo(bike));
    }

    private Estacao estacaoComUmDisponivelEUmEmManutencao() throws Exception {
        Estacao e = new Estacao("Mista", 3);
        Veiculo disponivel = new BicicletaMecanica("A", e);
        Veiculo emManutencao = new BicicletaMecanica("B", e);
        emManutencao.enviarParaManutencao();
        e.adicionarVeiculo(disponivel);
        e.adicionarVeiculo(emManutencao);
        return e;
    }

    @Test
    public void ct46ManutencaoOcupaVaga() throws Exception {
        assertEquals(1, estacaoComUmDisponivelEUmEmManutencao().consultarVagasDisponiveis());
    }

    @Test
    public void ct47QuantidadeContaTodosOsEstados() throws Exception {
        assertEquals(2, estacaoComUmDisponivelEUmEmManutencao().consultarQuantidadeVeiculosEstacionados());
    }

    @Test
    public void ct48DisponiveisNaoIncluiManutencao() throws Exception {
        List<Veiculo> disponiveis = estacaoComUmDisponivelEUmEmManutencao().consultarVeiculosDisponiveis();
        assertEquals(1, disponiveis.size());
        assertEquals(EstadoVeiculo.DISPONIVEL, disponiveis.get(0).consultarEstadoAtual());
    }

    @Test
    public void ct49ListaDeDisponiveisNaoModificavel() throws Exception {
        List<Veiculo> disponiveis = estacao.consultarVeiculosDisponiveis();
        assertThrows(UnsupportedOperationException.class,
                () -> disponiveis.add(new BicicletaMecanica("Z", estacao)));
    }
}
