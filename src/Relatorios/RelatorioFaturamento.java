package Relatorios;

import Modelo.TipoVeiculo;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * Relatório de faturamento de um período, agrupado por tipo de veículo.
 * <p>
 * Guarda cópias dos dados recebidos, então não muda se os mapas originais mudarem.
 */
public class RelatorioFaturamento {

    // ==================== ATRIBUTOS ====================

    private LocalDate dataInicial;
    private LocalDate dataFinal;

    private Map<TipoVeiculo, Integer> quantidadeViagens;
    private Map<TipoVeiculo, Double> faturamentoPorTipo;


    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria o relatório guardando cópias dos dados.
     *
     * @param dataInicial        primeiro dia do período
     * @param dataFinal          último dia do período
     * @param quantidadeViagens  quantidade de viagens por tipo de veículo
     * @param faturamentoPorTipo valor faturado por tipo de veículo
     */
    public RelatorioFaturamento(LocalDate dataInicial, LocalDate dataFinal,
                                Map<TipoVeiculo, Integer> quantidadeViagens,
                                Map<TipoVeiculo, Double> faturamentoPorTipo) {
        this.dataInicial = dataInicial;
        this.dataFinal = dataFinal;
        this.quantidadeViagens = new HashMap<>(quantidadeViagens);
        this.faturamentoPorTipo = new HashMap<>(faturamentoPorTipo);
    }


    // ==================== CONSULTAR QUANTIDADE DE VIAGENS POR TIPO ====================
    // Status: IMPLEMENTADO

    /**
     * @param tipo tipo de veículo
     * @return a quantidade de viagens desse tipo, ou {@code 0} se não houver
     */
    public int consultarQuantidadeViagens(TipoVeiculo tipo) {
        return quantidadeViagens.getOrDefault(tipo, 0);
    }


    // ==================== CONSULTAR FATURAMENTO POR TIPO ====================
    // Status: IMPLEMENTADO

    /**
     * @param tipo tipo de veículo
     * @return o valor faturado com esse tipo, ou {@code 0} se não houver
     */
    public double consultarFaturamento(TipoVeiculo tipo) {
        return faturamentoPorTipo.getOrDefault(tipo, 0.0);
    }


    // ==================== CONSULTAR QUANTIDADE TOTAL DE VIAGENS ====================
    // Status: IMPLEMENTADO

    /** @return a soma das viagens de todos os tipos */
    public int consultarQuantidadeTotalViagens() {             
        int total = 0;
        for (Integer quantidade : quantidadeViagens.values()) {
            total += quantidade;
        }
        return total;
    }


    // ==================== CONSULTAR FATURAMENTO TOTAL ====================
    // Status: IMPLEMENTADO

    /** @return a soma do faturamento de todos os tipos */
    public double consultarFaturamentoTotal() {                
        double total = 0;
        for (Double valor : faturamentoPorTipo.values()) {
            total += valor;
        }
        return total;
    }


    // ==================== CONSULTAR DATA INICIAL ====================
    // Status: IMPLEMENTADO

    /** @return o primeiro dia do período */
    public LocalDate consultarDataInicial() {
        return dataInicial;
    }


    // ==================== CONSULTAR DATA FINAL ====================
    // Status: IMPLEMENTADO

    /** @return o último dia do período */
    public LocalDate consultarDataFinal() {
        return dataFinal;
    }

}