package Excecoes;

/**
 * Lançada ao iniciar uma viagem para um usuário que já tem uma viagem em
 * andamento.
 */
public class ViagemEmAndamentoException extends GiroBluException {

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria a exceção com a mensagem que será exibida ao usuário.
     *
     * @param mensagem descrição do problema
     */
    public ViagemEmAndamentoException(String mensagem) {
        super(mensagem);
    }

}