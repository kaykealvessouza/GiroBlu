package Financeiro;

/** Natureza de uma movimentação financeira: crédito ou débito. */
public enum TipoMovimentacao {

    CREDITO("Crédito"),
    DEBITO("Débito");

    private final String descricao;

    TipoMovimentacao(String descricao) {
        this.descricao = descricao;
    }

    /** @return a descrição legível, usada na interface gráfica */
    @Override
    public String toString() {
        return descricao;
    }
}