package Interfaces;
import Modelo.Veiculo;

/**
 * Contrato das regras de cobrança das viagens.
 * <p>
 * Cada plano calcula o valor de uma viagem a partir do veículo utilizado e
 * da duração em minutos. Implementada por {@link Planos.PlanoAvulso},
 * {@link Planos.PlanoMensal} e {@link Planos.PlanoUniversitario}.
 */
public interface Plano {

    // ==================== CALCULAR VALOR DA VIAGEM ====================

    /**
     * Calcula o valor de uma viagem conforme as regras do plano.
     *
     * @param veiculo veículo utilizado na viagem
     * @param minutos duração da viagem em minutos
     * @return o valor a cobrar, sem arredondamento
     * @throws IllegalArgumentException se o veículo for nulo ou a duração for negativa
     */
    public double calcularValor(Veiculo veiculo, long minutos);


    // ==================== CONSULTAR NOME DO PLANO ====================

    /** @return o nome do plano, exibido na interface gráfica */
    public String consultarNome();

}