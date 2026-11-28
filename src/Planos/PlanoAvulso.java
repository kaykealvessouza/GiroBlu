package Planos;

import Modelo.Veiculo;
import java.io.Serializable;
import Interfaces.Plano;

/** Plano sem mensalidade: paga a tarifa de desbloqueio mais o valor por minuto. */
public class PlanoAvulso implements Plano, Serializable {

    // ==================== ATRIBUTOS ====================
    
    private static final long serialVersionUID = 1L;

    // ==================== CALCULAR VALOR DA VIAGEM ====================
    // Status: IMPLEMENTADO

    /**
     * Calcula o valor no plano avulso: tarifa de desbloqueio mais
     * tarifa por minuto vezes a duração.
     *
     * @param veiculo veículo utilizado na viagem
     * @param minutos duração da viagem em minutos
     * @return o valor a cobrar, sem arredondamento
     * @throws IllegalArgumentException se o veículo for nulo ou a duração for negativa
     */
    @Override
    public double calcularValor(Veiculo veiculo, long minutos) {
        if (veiculo == null) {
            throw new IllegalArgumentException("O veículo não pode ser nulo.");
        }

        if (minutos < 0) {
            throw new IllegalArgumentException("A duração deve ser maior que zero.");
        }

        return veiculo.consultarTarifaDeDesbloqueio() + veiculo.consultarTarifaPorMinuto() * minutos;
    }

    // ==================== CONSULTAR NOME DO PLANO ====================
    // Status: IMPLEMENTADO

    /** @return o nome do plano, exibido na interface gráfica */
    @Override
    public String consultarNome() {
        return "Avulso";
    }

}