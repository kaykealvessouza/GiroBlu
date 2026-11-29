package Excecoes;

/**
 * Lançada ao retirar de uma estação um veículo que não está estacionado nela.
 */
public class VeiculoNaoEncontradoException extends GiroBluException {

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria a exceção com a mensagem que será exibida ao usuário.
     *
     * @param mensagem descrição do problema
     */
    public VeiculoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }

}