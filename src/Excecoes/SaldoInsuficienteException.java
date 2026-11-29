package Excecoes;

/**
 * Lançada ao iniciar uma viagem quando o saldo da carteira é menor que o
 * mínimo exigido (R$ 5,00).
 */
public class SaldoInsuficienteException extends GiroBluException {

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria a exceção com a mensagem que será exibida ao usuário.
     *
     * @param mensagem descrição do problema
     */
    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }

}