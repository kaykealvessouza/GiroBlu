package Financeiro;
import Interfaces.MovimentacaoFinanceira;

/**
 * Linha do extrato da carteira: uma movimentação e o saldo logo após ela.
 * <p>
 * É imutável e gerada na hora pela {@link Modelo.Carteira}; não é persistida.
 */
public class LinhaExtrato {

    // ==================== ATRIBUTOS ====================

    private final MovimentacaoFinanceira movimentacao;
    private final double saldoApos;

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria uma linha do extrato.
     *
     * @param movimentacao movimentação da linha
     * @param saldoApos    saldo da carteira logo após a movimentação
     * @throws IllegalArgumentException se a movimentação for nula
     */
    public LinhaExtrato(MovimentacaoFinanceira movimentacao, double saldoApos) {
        if (movimentacao == null) {
            throw new IllegalArgumentException("A movimentação não pode ser nula.");
        }

        this.movimentacao = movimentacao;
        this.saldoApos = saldoApos;
    }

    // ==================== CONSULTAR MOVIMENTAÇÃO ====================
    // Status: IMPLEMENTADO

    /** @return a movimentação desta linha */
    public MovimentacaoFinanceira consultarMovimentacao() {
        return this.movimentacao;
    }

    // ==================== CONSULTAR SALDO APÓS MOVIMENTAÇÃO ====================
    // Status: IMPLEMENTADO

    /** @return o saldo da carteira logo após esta movimentação */
    public double consultarSaldoApos() {
        return this.saldoApos;
    }
}