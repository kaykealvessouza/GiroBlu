package Excecoes;

/**
 * Lançada quando uma estação não tem vaga para receber mais um veículo.
 */
public class EstacaoLotadaException extends GiroBluException {

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria a exceção com a mensagem que será exibida ao usuário.
     *
     * @param mensagem descrição do problema
     */
    public EstacaoLotadaException(String mensagem) {
        super(mensagem);
    }

}