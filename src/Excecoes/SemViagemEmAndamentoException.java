package Excecoes;

/**
 * Lançada ao encerrar uma viagem que não está em andamento ou que não é a
 * viagem ativa do usuário.
 */
public class SemViagemEmAndamentoException extends GiroBluException {

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO
    
    /**
     * Cria a exceção com a mensagem que será exibida ao usuário.
     *
     * @param mensagem descrição do problema
     */
    public SemViagemEmAndamentoException(String mensagem) {
        super(mensagem);
    }

}