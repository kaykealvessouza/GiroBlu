package Excecoes;
/**
 * Lançada quando uma data é inválida para a operação, como o término de uma
 * viagem que não é posterior ao início ou um período com data final anterior
 * à inicial.
 */
public class DataInvalidaException extends GiroBluException {

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria a exceção com a mensagem que será exibida ao usuário.
     *
     * @param mensagem descrição do problema
     */
    public DataInvalidaException(String mensagem) {
        super(mensagem);
    }

}