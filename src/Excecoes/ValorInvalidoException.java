package Excecoes;

/**
 * Lançada quando um valor numérico está fora do permitido, como uma recarga
 * menor ou igual a zero ou um nível de bateria fora de 0 a 100.
 */
public class ValorInvalidoException extends GiroBluException {

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria a exceção com a mensagem que será exibida ao usuário.
     *
     * @param mensagem descrição do problema
     */
    public ValorInvalidoException(String mensagem) {
        super(mensagem);
    }

}