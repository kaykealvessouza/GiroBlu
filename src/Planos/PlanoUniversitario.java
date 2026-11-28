package Planos;
import java.io.Serializable;
import Modelo.Veiculo;
import Interfaces.Plano;

/**
 * Plano universitário: 50% de desconto sobre o valor integral da viagem
 * (desbloqueio mais minutos), exceto nos veículos que não aceitam desconto,
 * como o patinete elétrico.
 */
public class PlanoUniversitario implements Plano, Serializable {

    // ==================== ATRIBUTOS ====================
    
    private static final long serialVersionUID = 1L;

    // ==================== CALCULAR VALOR DA VIAGEM ====================
    // Status: IMPLEMENTADO


    /**
     * Calcula o valor no plano universitário: 50% de desconto sobre o valor
     * integral, se o veículo aceitar desconto; caso contrário, cobra o valor integral.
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

        double valorIntegral = (veiculo.consultarTarifaDeDesbloqueio() + veiculo.consultarTarifaPorMinuto() * minutos);

        if (veiculo.aceitaDescontoUniversitario()) {
            return valorIntegral * 0.50;
        }
        return valorIntegral;
    }


    // ==================== CONSULTAR NOME DO PLANO ====================
    // Status: IMPLEMENTADO

    /** @return o nome do plano, exibido na interface gráfica */
    @Override
    public String consultarNome() {
        return "Universitário";
    }

}