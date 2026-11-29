package Planos;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import Modelo.*;

/**
 * Testes de {@link PlanoAvulso}, {@link PlanoMensal} e
 * {@link PlanoUniversitario} (CT-50 a CT-59).
 */
public class PlanosTest {

    private Estacao centro;

    @Before
    public void preparar() {
        centro = new Estacao("Centro", 10);
    }

    @Test
    public void ct50CarlaAvulsoBicicletaMecanica12Minutos() {
        assertEquals(2.80, new PlanoAvulso().calcularValor(new BicicletaMecanica("X", centro), 12), 0.001);
    }

    @Test
    public void ct51AvulsoPatinete10Minutos() throws Exception {
        assertEquals(7.00, new PlanoAvulso().calcularValor(new PatineteEletrico("X", centro, 90), 10), 0.001);
    }

    @Test
    public void ct52BrunoMensalPatinete20Minutos() throws Exception {
        assertEquals(2.00, new PlanoMensal().calcularValor(new PatineteEletrico("X", centro, 60), 20), 0.001);
    }

    @Test
    public void ct53EvaMensalBicicletaMecanica10Minutos() {
        assertEquals(0.00, new PlanoMensal().calcularValor(new BicicletaMecanica("X", centro), 10), 0.001);
    }

    @Test
    public void ct54MensalExatamente15MinutosEhGratis() {
        assertEquals(0.00, new PlanoMensal().calcularValor(new BicicletaMecanica("X", centro), 15), 0.001);
    }

    @Test
    public void ct55Mensal16MinutosCobraUmMinuto() {
        assertEquals(0.15, new PlanoMensal().calcularValor(new BicicletaMecanica("X", centro), 16), 0.001);
    }

    @Test
    public void ct56AnaUniversitarioBicicletaEletrica25Minutos() throws Exception {
        assertEquals(4.75, new PlanoUniversitario().calcularValor(new BicicletaEletrica("X", centro, 80), 25), 0.001);
    }

    @Test
    public void ct57DiegoUniversitarioPatineteSemDesconto() throws Exception {
        assertEquals(7.00, new PlanoUniversitario().calcularValor(new PatineteEletrico("X", centro, 100), 10), 0.001);
    }

    @Test
    public void ct58UniversitarioBicicletaMecanica12Minutos() {
        assertEquals(1.40, new PlanoUniversitario().calcularValor(new BicicletaMecanica("X", centro), 12), 0.001);
    }

    @Test
    public void ct59NomesDiferentesENaoVazios() {
        String avulso = new PlanoAvulso().consultarNome();
        String mensal = new PlanoMensal().consultarNome();
        String universitario = new PlanoUniversitario().consultarNome();
        assertFalse(avulso.isBlank());
        assertFalse(mensal.isBlank());
        assertFalse(universitario.isBlank());
        assertNotEquals(avulso, mensal);
        assertNotEquals(mensal, universitario);
        assertNotEquals(avulso, universitario);
    }
}
