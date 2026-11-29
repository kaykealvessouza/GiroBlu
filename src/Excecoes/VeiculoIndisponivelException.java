package Excecoes;

/**
 * Lançada ao tentar liberar um veículo que não pode ser usado: em uso, em
 * manutenção ou, no caso dos elétricos, com menos de 20% de bateria.
 */
public class VeiculoIndisponivelException extends GiroBluException {

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria a exceção com a mensagem que será exibida ao usuário.
     *
     * @param mensagem descrição do problema
     */
    public VeiculoIndisponivelException(String mensagem) {
        super(mensagem);
    }

}