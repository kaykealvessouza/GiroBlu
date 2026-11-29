package Relatorios;

import static org.junit.Assert.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.junit.Before;
import org.junit.Test;

import Modelo.TipoVeiculo;

/** Testes da classe {@link RelatorioFaturamento} (CT-93 a CT-96). */
public class RelatorioFaturamentoTest {

    private Map<TipoVeiculo, Integer> quantidades;
    private Map<TipoVeiculo, Double> faturamento;
    private RelatorioFaturamento relatorio;

    @Before
    public void preparar() {
        quantidades = new HashMap<>();
        quantidades.put(TipoVeiculo.BICICLETA_MECANICA, 2);
        quantidades.put(TipoVeiculo.PATINETE_ELETRICO, 1);

        faturamento = new HashMap<>();
        faturamento.put(TipoVeiculo.BICICLETA_MECANICA, 5.60);
        faturamento.put(TipoVeiculo.PATINETE_ELETRICO, 7.00);

        relatorio = new RelatorioFaturamento(LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 30),
                quantidades, faturamento);
    }

    @Test
    public void ct93QuantidadeTotal() {
        assertEquals(3, relatorio.consultarQuantidadeTotalViagens());
    }

    @Test
    public void ct94FaturamentoTotal() {
        assertEquals(12.60, relatorio.consultarFaturamentoTotal(), 0.001);
    }

    @Test
    public void ct95TipoAusenteRetornaZero() {
        assertEquals(0, relatorio.consultarQuantidadeViagens(TipoVeiculo.BICICLETA_ELETRICA));
        assertEquals(0.0, relatorio.consultarFaturamento(TipoVeiculo.BICICLETA_ELETRICA), 0.001);
    }

    @Test
    public void ct96CopiaDefensiva() {
        quantidades.put(TipoVeiculo.BICICLETA_MECANICA, 99);
        faturamento.put(TipoVeiculo.BICICLETA_MECANICA, 999.0);
        assertEquals(2, relatorio.consultarQuantidadeViagens(TipoVeiculo.BICICLETA_MECANICA));
        assertEquals(5.60, relatorio.consultarFaturamento(TipoVeiculo.BICICLETA_MECANICA), 0.001);
    }
}
