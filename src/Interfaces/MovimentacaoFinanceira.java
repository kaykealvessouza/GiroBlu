package Interfaces;

import java.time.LocalDateTime;
import Financeiro.TipoMovimentacao;

/**
 * Contrato de qualquer movimentação que altera o saldo da carteira.
 * <p>
 * Implementada por {@link Financeiro.Recarga} (crédito) e por
 * {@link Modelo.Viagem} (débito), permitindo que a carteira trate ambas
 * na mesma lista de histórico e no mesmo extrato.
 */
public interface MovimentacaoFinanceira {

    // ==================== CONSULTAR DATA E HORA DA MOVIMENTAÇÃO ====================

    /** @return a data e hora em que a movimentação ocorreu */
    LocalDateTime consultarDataHoraMovimentacao();

    // ==================== CONSULTAR VALOR DA MOVIMENTAÇÃO ====================

    /** @return o valor da movimentação, sempre positivo; o tipo diz se soma ou subtrai */
    double consultarValorMovimentacao();

    // ==================== CONSULTAR TIPO DA MOVIMENTAÇÃO ====================

    /** @return {@link TipoMovimentacao#CREDITO} ou {@link TipoMovimentacao#DEBITO} */
    TipoMovimentacao consultarTipoMovimentacao();

}