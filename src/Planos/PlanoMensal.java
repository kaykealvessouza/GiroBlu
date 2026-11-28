package Planos;
import Modelo.Veiculo;

import java.io.Serializable;

import Interfaces.Plano;

/**
 * Plano mensal: sem tarifa de desbloqueio e com os primeiros 15 minutos
 * de cada viagem gratuitos; paga apenas os minutos excedentes.
 */
public class PlanoMensal implements Plano, Serializable {

    // ==================== ATRIBUTOS ====================
    
    private static final long serialVersionUID = 1L;


    // ==================== CALCULAR VALOR DA VIAGEM ====================
    // Status: IMPLEMENTADO

    /**
     * Calcula o valor no plano mensal: sem desbloqueio e com os primeiros
     * 15 minutos gratuitos; cobra só a tarifa por minuto dos minutos excedentes.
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

        
        long minutosCobrados = Math.max(0, minutos - 15);
        return (veiculo.consultarTarifaPorMinuto() * minutosCobrados);
    }


    // ==================== CONSULTAR NOME DO PLANO ====================
    // Status: IMPLEMENTADO

    /** @return o nome do plano, exibido na interface gráfica */
    @Override
    public String consultarNome() {
        return "Mensal";
    }

}