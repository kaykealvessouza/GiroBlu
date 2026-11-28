package Financeiro;

import static org.junit.Assert.*;

import java.time.LocalDateTime;

import org.junit.Test;

import Excecoes.ValorInvalidoException;

/** Testes da classe {@link Recarga} (CT-01 a CT-05). */
public class RecargaTest {

    private static final LocalDateTime DATA = LocalDateTime.of(2026, 11, 1, 9, 0);

    @Test
    public void ct01CriaRecargaValida() throws Exception {
        Recarga recarga = new Recarga(20.0, DATA);
        assertEquals(20.0, recarga.consultarValorMovimentacao(), 0.001);
        assertEquals(DATA, recarga.consultarDataHoraMovimentacao());
    }

    @Test
    public void ct02ValorZeroLancaExcecao() {
        assertThrows(ValorInvalidoException.class, () -> new Recarga(0, DATA));
    }

    @Test
    public void ct03ValorNegativoLancaExcecao() {
        assertThrows(ValorInvalidoException.class, () -> new Recarga(-10, DATA));
    }

    @Test
    public void ct04DataNulaLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new Recarga(20, null));
    }

    @Test
    public void ct05TipoEhCredito() throws Exception {
        assertEquals(TipoMovimentacao.CREDITO, new Recarga(20, DATA).consultarTipoMovimentacao());
    }
}
