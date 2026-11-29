package Excecoes;

/**
 * Lançada quando uma operação não é permitida no estado atual do objeto,
 * como enviar para manutenção um veículo em uso ou trocar o plano durante uma
 * viagem.
 */
public class OperacaoInvalidaException extends GiroBluException {

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria a exceção com a mensagem que será exibida ao usuário.
     *
     * @param mensagem descrição do problema
     */
    public OperacaoInvalidaException(String mensagem) {
        super(mensagem);
    }

}