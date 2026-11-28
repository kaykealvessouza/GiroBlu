package Modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import Excecoes.EstacaoLotadaException;
import Excecoes.VeiculoNaoEncontradoException;

/**
 * Estação onde os veículos ficam estacionados, com capacidade máxima de vagas.
 * <p>
 * Veículos em manutenção continuam ocupando vaga.
 */
public class Estacao implements Serializable{

    // ==================== ATRIBUTOS ====================

    private String nome;
    private int capacidadeMaxima;
    private ArrayList<Veiculo> veiculosEstacionados;
    private static final long serialVersionUID = 1L;

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria uma estação vazia.
     *
     * @param nome             nome da estação
     * @param capacidadeMaxima número máximo de veículos, maior que zero
     * @throws IllegalArgumentException se o nome for vazio ou a capacidade não for positiva
     */
    public Estacao(String nome, int capacidadeMaxima) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da estação não pode ser vazio.");
        }

        if (capacidadeMaxima <= 0) {
            throw new IllegalArgumentException("A capacidade máxima deve ser maior que zero.");
        }

        this.nome = nome;
        this.capacidadeMaxima = capacidadeMaxima;
        this.veiculosEstacionados = new ArrayList<>();
    }

    // ==================== ADICIONAR VEÍCULO ====================
    // Status: IMPLEMENTADO

    /**
     * Estaciona um veículo na estação.
     *
     * @param veiculo veículo a estacionar
     * @throws EstacaoLotadaException   se não houver vaga
     * @throws IllegalArgumentException se o veículo for nulo ou já estiver nesta estação
     */
    public void adicionarVeiculo(Veiculo veiculo) throws EstacaoLotadaException {

        if (veiculo == null) {
            throw new IllegalArgumentException("O veículo não pode ser nulo.");
        }

        if (consultarVagasDisponiveis() <= 0) {
            throw new EstacaoLotadaException("A estação " + nome + " está lotada");
        }
        if (veiculosEstacionados.contains(veiculo)) {
            throw new IllegalArgumentException("O veículo " + veiculo.consultarModelo() + " já está nesta estação.");
        }

        veiculosEstacionados.add(veiculo);
    }

    // ==================== REMOVER VEÍCULO ====================
    // Status: IMPLEMENTADO

    /**
     * Retira um veículo da estação.
     *
     * @param veiculo veículo a retirar
     * @throws VeiculoNaoEncontradoException se o veículo não estiver nesta estação
     * @throws IllegalArgumentException      se o veículo for nulo
     */
    public void removerVeiculo(Veiculo veiculo) throws VeiculoNaoEncontradoException {
        if (veiculo == null) {
            throw new IllegalArgumentException("O veículo não pode ser nulo.");
        }

        boolean removido = veiculosEstacionados.remove(veiculo);

        if (!removido) {
            throw new VeiculoNaoEncontradoException(
                    "O veículo " + veiculo.consultarCodigo() + " não está na estação " + nome + ".");
        }
    }

    // ==================== CONSULTAR VAGAS DISPONÍVEIS ====================
    // Status: IMPLEMENTADO

    /**
     * Calcula as vagas livres. Veículos em manutenção também ocupam vaga.
     *
     * @return a capacidade máxima menos os veículos estacionados
     */
    public int consultarVagasDisponiveis() {
        return capacidadeMaxima - consultarQuantidadeVeiculosEstacionados();
    }

    // ==================== CONSULTAR VEÍCULOS DISPONÍVEIS ====================
    // Status: IMPLEMENTADO

    /** @return lista não modificável com os veículos estacionados que estão disponíveis */
    public List<Veiculo> consultarVeiculosDisponiveis() {
        List<Veiculo> disponiveis = new ArrayList<>();

        for (Veiculo veiculo : veiculosEstacionados) {
            if (veiculo.consultarEstadoAtual() == EstadoVeiculo.DISPONIVEL) {
                disponiveis.add(veiculo);
            }
        }

        return Collections.unmodifiableList(disponiveis);
    }

    // ==================== CONSULTAR QUANTIDADE DE VEÍCULOS ESTACIONADOS
    // ====================
    // Status: IMPLEMENTADO

    /** @return quantos veículos estão na estação, em qualquer estado */
    public int consultarQuantidadeVeiculosEstacionados() {
        return veiculosEstacionados.size();
    }

    /** @return o nome da estação */
    public String consultarNome() {
        return nome;
    }

    /** @return a capacidade máxima de veículos da estação */
    public int consultarCapacidadeMaxima(){
        return capacidadeMaxima;
    }
}