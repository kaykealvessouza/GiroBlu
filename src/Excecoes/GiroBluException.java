package Excecoes;

/**
 * Exceção-base para as exceções personalizadas do sistema GiroBlu.
 * <p>
 * Todas as exceções de regra de negócio herdam dela, o que permite tratá-las
 * de uma vez só na interface gráfica.
 */
public class GiroBluException extends Exception {

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria a exceção com a mensagem que será exibida ao usuário.
     *
     * @param mensagem descrição do problema
     */
    public GiroBluException(String mensagem) {
        super(mensagem);
    }
}