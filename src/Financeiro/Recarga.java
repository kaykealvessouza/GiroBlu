package Financeiro;

import Interfaces.MovimentacaoFinanceira;
import Excecoes.ValorInvalidoException;

import java.io.Serializable;
import java.time.LocalDateTime;

/** Crédito adicionado à carteira de um usuário. */
public class Recarga implements MovimentacaoFinanceira, Serializable {

    // ==================== ATRIBUTOS ====================

    private double valor;
    private LocalDateTime dataHora;
    private static final long serialVersionUID = 1L;

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO / NÃO TESTADO

    /**
     * Cria uma recarga.
     *
     * @param valor    valor creditado, maior que zero
     * @param dataHora data e hora da recarga
     * @throws ValorInvalidoException   se o valor for menor ou igual a zero
     * @throws IllegalArgumentException se a data e hora forem nulas
     */
    public Recarga(double valor, LocalDateTime dataHora)
            throws ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException("Valor inválido, precisa ser maior que 0!");
        }
        if (dataHora == null){
            throw new IllegalArgumentException("A data e hora não podem ser vazias.");
        }

        this.valor = valor;
        this.dataHora = dataHora;
    }


    // ==================== CONSULTAR DATA E HORA DA MOVIMENTAÇÃO ====================
    // Status: IMPLEMENTADO

    /** @return a data e hora da recarga */
    @Override
    public LocalDateTime consultarDataHoraMovimentacao() {
        return this.dataHora;
    }


    // ==================== CONSULTAR VALOR DA MOVIMENTAÇÃO ====================
    // Status: IMPLEMENTADO

    /** @return o valor creditado */
    @Override
    public double consultarValorMovimentacao() {
        return this.valor;
    }


    // ==================== CONSULTAR TIPO DA MOVIMENTAÇÃO ====================
    // Status: IMPLEMENTADO

    /** @return sempre {@link TipoMovimentacao#CREDITO} */
    @Override
    public TipoMovimentacao consultarTipoMovimentacao() {
        return TipoMovimentacao.CREDITO;
    }
}