package Excecoes;

/**
 * Lançada quando uma consulta não encontra a estação, o veículo ou o
 * usuário procurado.
 */
public class RegistroNaoEncontradoException extends GiroBluException {

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria a exceção com a mensagem que será exibida ao usuário.
     *
     * @param mensagem descrição do problema
     */
    public RegistroNaoEncontradoException(String mensagem) {
        super(mensagem);
    }

}