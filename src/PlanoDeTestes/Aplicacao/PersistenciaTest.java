package Aplicacao;

import static org.junit.Assert.*;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import Excecoes.PersistenciaException;
import Modelo.*;

/**
 * Testes de {@link Sistema#salvarDados()} e {@link Sistema#carregarDados()}
 * (CT-131 a CT-135).
 * <p>
 * O arquivo real de dados é guardado antes dos testes e restaurado no fim,
 * para que os dados de exemplo da entrega não sejam perdidos.
 */
public class PersistenciaTest {

    private static final File ARQUIVO = new File("dados-gb26/giroblu.dat");
    private static final File BACKUP = new File("dados-gb26/giroblu.dat.bak-testes");
    private static final LocalDateTime INICIO = LocalDateTime.of(2026, 11, 1, 10, 0);

        @BeforeClass
    public static void guardarDadosReais() throws Exception {
        if (ARQUIVO.exists()) {
            moverComTentativas(ARQUIVO, BACKUP);
        }
    }

    @AfterClass
    public static void restaurarDadosReais() throws Exception {
        if (BACKUP.exists()) {
            moverComTentativas(BACKUP, ARQUIVO);
        } else {
            ARQUIVO.delete();
        }
    }

    /**
     * Move um arquivo tentando algumas vezes, porque no Windows o antivírus
     * pode segurar por alguns milissegundos um arquivo recém-gravado.
     */
    private static void moverComTentativas(File origem, File destino) throws Exception {
        for (int tentativa = 1; ; tentativa++) {
            try {
                Files.move(origem.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
                return;
            } catch (java.nio.file.FileSystemException e) {
                if (tentativa == 10) {
                    throw e;
                }
                Thread.sleep(200);
            }
        }
    }

    @Before
    @After
    public void apagarArquivoDeTeste() {
        ARQUIVO.delete();
    }

    @Test
    public void ct131PrimeiraExecucaoSemArquivo() throws Exception {
        Sistema sistema = new Sistema();
        sistema.carregarDados();
        assertTrue(sistema.consultarEstacoes().isEmpty());
        assertEquals(3, sistema.consultarPlanos().size());
    }

    @Test
    public void ct132SalvarECarregar() throws Exception {
        Sistema original = new Sistema();
        Estacao centro = new Estacao("Centro", 10);
        original.cadastrarEstacao(centro);
        original.cadastrarVeiculo(new BicicletaMecanica("Caloi", centro));
        original.cadastrarUsuario(new Usuario("Ana", "ana@x.com", original.consultarPlanos().get(0)));
        original.salvarDados();

        Sistema carregado = new Sistema();
        carregado.carregarDados();
        assertEquals(1, carregado.consultarEstacoes().size());
        assertEquals(1, carregado.consultarVeiculos().size());
        assertEquals("ana@x.com", carregado.consultarUsuarios().get(0).consultarEmail());
    }

    @Test
    public void ct133ViagemEmAndamentoSobrevive() throws Exception {
        Sistema original = new Sistema();
        Estacao centro = new Estacao("Centro", 10);
        original.cadastrarEstacao(centro);
        Veiculo bike = new BicicletaMecanica("Caloi", centro);
        original.cadastrarVeiculo(bike);
        Usuario ana = new Usuario("Ana", "ana@x.com", original.consultarPlanos().get(0));
        original.cadastrarUsuario(ana);
        ana.recarregarCarteira(20, INICIO.minusHours(1));
        original.iniciarViagem(ana, bike, INICIO);
        original.salvarDados();

        Sistema carregado = new Sistema();
        carregado.carregarDados();
        Usuario anaCarregada = carregado.consultarUsuario("ana@x.com");
        Viagem ativa = anaCarregada.consultarViagemAtiva();

        assertNotNull(ativa);
        assertTrue(ativa.estaEmAndamento());
        assertSame(ativa, carregado.consultarViagens().get(0));

        carregado.finalizarViagem(ativa, carregado.consultarEstacao("Centro"), INICIO.plusMinutes(12));
        assertFalse(anaCarregada.possuiViagemEmAndamento());
        assertEquals(17.20, anaCarregada.consultarSaldo(), 0.001);
    }

    @Test
    public void ct134ContadorRestaurado() throws Exception {
        Sistema original = new Sistema();
        Estacao centro = new Estacao("Centro", 10);
        original.cadastrarEstacao(centro);
        Veiculo ultimo = new BicicletaMecanica("Caloi", centro);
        original.cadastrarVeiculo(ultimo);
        original.salvarDados();

        Veiculo.restaurarContador(0); // simula o programa abrindo de novo, com o contador zerado

        Sistema carregado = new Sistema();
        carregado.carregarDados();
        Veiculo novo = new BicicletaMecanica("Nova", carregado.consultarEstacao("Centro"));
        assertTrue(novo.consultarCodigo() > ultimo.consultarCodigo());
    }

    @Test
    public void ct135ArquivoCorrompido() throws Exception {
        ARQUIVO.getParentFile().mkdirs();
        try (FileWriter escritor = new FileWriter(ARQUIVO)) {
            escritor.write("isto não é um arquivo do GiroBlu");
        }
        Sistema sistema = new Sistema();
        assertThrows(PersistenciaException.class, () -> sistema.carregarDados());
    }
}
