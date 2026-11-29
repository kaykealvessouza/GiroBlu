package Excecoes;

/**
 * Lançada quando não é possível gravar ou ler os dados do sistema em disco.
 */
public class PersistenciaException extends GiroBluException {

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria a exceção com a mensagem que será exibida ao usuário.
     *
     * @param mensagem descrição do problema
     */
    public PersistenciaException(String mensagem) {
        super(mensagem);
    }

}