package Excecoes;

/**
 * Lançada ao cadastrar uma estação ou um usuário que já existe
 * (mesmo nome de estação ou mesmo e-mail de usuário).
 */
public class RegistroJaExistenteException extends GiroBluException {

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria a exceção com a mensagem que será exibida ao usuário.
     *
     * @param mensagem descrição do problema
     */
    public RegistroJaExistenteException(String mensagem) {
        super(mensagem);
    }

}