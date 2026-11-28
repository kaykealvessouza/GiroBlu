package Modelo;

/**
 * Tipos de veículo do GiroBlu.
 * <p>
 * Usado apenas como rótulo, por exemplo para agrupar o relatório de
 * faturamento; as regras de cada tipo ficam nas subclasses de {@link Veiculo}.
 */
public enum TipoVeiculo {

    BICICLETA_MECANICA("Bicicleta Mecânica"),
    BICICLETA_ELETRICA("Bicicleta Elétrica"),
    PATINETE_ELETRICO("Patinete Elétrico");

    private final String descricao;

    TipoVeiculo(String descricao) {
        this.descricao = descricao;
    }

    /** @return a descrição legível, usada na interface gráfica */
    @Override
    public String toString() {
        return descricao;
    }
}