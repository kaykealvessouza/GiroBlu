package Modelo;

/** Estados possíveis de um veículo. */
public enum EstadoVeiculo {

    DISPONIVEL("Disponível"),
    EM_USO("Em uso"),
    MANUTENCAO("Manutenção");
    
    private final String descricao;

    EstadoVeiculo(String descricao) {
        this.descricao = descricao;
    }

    /** @return a descrição legível, usada na interface gráfica */
    @Override
    public String toString() {
        return descricao;
    }
}