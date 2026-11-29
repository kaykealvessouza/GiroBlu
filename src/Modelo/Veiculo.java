package Modelo;

import java.io.Serializable;

import Excecoes.OperacaoInvalidaException;
import Excecoes.VeiculoIndisponivelException;

/**
 * Veículo disponível para aluguel no GiroBlu.
 * <p>
 * Concentra o que é comum a todos os veículos: código, modelo, estado e
 * estação atual. Cada subclasse informa as próprias tarifas e o próprio tipo.
 * O código é gerado automaticamente e nunca se repete.
 */

public abstract class Veiculo implements Serializable {

    // ==================== ATRIBUTOS ====================

    private static int contadorCodigo = 1;
    private final int codigoIdentificador;
    private static final long serialVersionUID = 1L;

    private String modelo;
    private EstadoVeiculo estadoAtual;
    private Estacao estacaoAtual;

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria um veículo disponível na estação informada, com código gerado
     * automaticamente.
     *
     * @param modelo       modelo do veículo
     * @param estacaoAtual estação onde o veículo está
     * @throws IllegalArgumentException se o modelo for nulo ou vazio
     */

    protected Veiculo(String modelo, Estacao estacaoAtual) {
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("O modelo não pode ser vazio.");
        }

        this.modelo = modelo;
        this.estacaoAtual = estacaoAtual;

        this.estadoAtual = EstadoVeiculo.DISPONIVEL;

        this.codigoIdentificador = contadorCodigo;
        contadorCodigo++;
    }

    // ==================== RESTAURAR CONTADOR ====================
    // Status: IMPLEMENTADO

    /**
     * Ajusta o contador de códigos depois de carregar os dados do disco,
     * para que novos veículos não repitam códigos já existentes.
     *
     * @param maiorCodigo maior código entre os veículos carregados
     */
    public static void restaurarContador(int maiorCodigo) {
        contadorCodigo = maiorCodigo + 1;
    }

    // ==================== CONSULTAR DISPONIBILIDADE ====================
    // Status: IMPLEMENTADO

    /**
     * Indica se o veículo pode ser liberado para uma viagem.
     *
     * @return {@code true} se o veículo estiver disponível
     */

    public boolean podeSerLiberado() {
        return estadoAtual == EstadoVeiculo.DISPONIVEL;
        // Se for igual retorna true (Ou seja, se estiver disponivel)
    }

    // ==================== INICIAR UTILIZAÇÃO ====================
    // Status: IMPLEMENTADO

    /**
     * Libera o veículo para uso: passa para "em uso" e deixa de estar em uma
     * estação.
     *
     * @throws VeiculoIndisponivelException se o veículo não puder ser liberado
     */

    public void iniciarUtilizacao() throws VeiculoIndisponivelException {
        if (!podeSerLiberado()) {
            throw new VeiculoIndisponivelException("Veículo indisponível no momento!");
        }

        this.estadoAtual = EstadoVeiculo.EM_USO;
        this.estacaoAtual = null;
    }

    // ==================== FINALIZAR UTILIZAÇÃO ====================
    // Status: IMPLEMENTADO

    /**
     * Devolve o veículo: volta a ficar disponível, na estação de destino.
     *
     * @param estacaoDestino estação onde o veículo foi devolvido
     * @param minutos        duração da viagem em minutos
     * @throws IllegalArgumentException se a estação for nula ou a duração não for
     *                                  positiva
     */

    public void finalizarUtilizacao(Estacao estacaoDestino, long minutos) {
        if (estacaoDestino == null) {
            throw new IllegalArgumentException("A estação de destino não pode ser nula.");
        }

        if (minutos <= 0) {
            throw new IllegalArgumentException("A duração deve ser maior que zero.");
        }

        this.estacaoAtual = estacaoDestino;
        this.estadoAtual = EstadoVeiculo.DISPONIVEL;
    }

    // ==================== ENVIAR PARA MANUTENÇÃO ====================
    // Status: IMPLEMENTADO

    /**
     * Envia o veículo para manutenção. Se já estiver em manutenção, nada muda.
     *
     * @throws OperacaoInvalidaException se o veículo estiver em uso
     */

    public void enviarParaManutencao() throws OperacaoInvalidaException {
        if (estadoAtual == EstadoVeiculo.EM_USO) {
            throw new OperacaoInvalidaException("O veículo está em uso!");
        }

        estadoAtual = EstadoVeiculo.MANUTENCAO; // Se já estiver em manutenção não faz nada
    }

    // ==================== RETORNAR DA MANUTENÇÃO ====================
    // Status: IMPLEMENTADO

    /**
     * Retorna o veículo da manutenção, deixando-o disponível.
     *
     * @throws OperacaoInvalidaException se o veículo não estiver em manutenção
     */

    public void retornarDaManutencao() throws OperacaoInvalidaException {
        if (estadoAtual != EstadoVeiculo.MANUTENCAO) {
            throw new OperacaoInvalidaException("Veículo não está em manutenção!");
        }

        estadoAtual = EstadoVeiculo.DISPONIVEL;
    }

    // ==================== RECARREGAR BATERIA ====================
    // Status: IMPLEMENTADO

    /**
     * Recarrega a bateria do veículo. Veículos sem bateria não permitem a operação.
     *
     * @throws OperacaoInvalidaException sempre, pois este veículo não tem bateria
     */

    public void recarregarBateria() throws OperacaoInvalidaException {
        throw new OperacaoInvalidaException("Não possui bateria!");
    }

    // ==================== VERIFICAR DESCONTO UNIVERSITÁRIO ====================
    // Status: IMPLEMENTADO

    /**
     * Indica se o veículo aceita o desconto do plano universitário.
     *
     * @return {@code true} por padrão
     */

    public boolean aceitaDescontoUniversitario() {
        return true;
    }

    // ==================== CONSULTAR DESCRIÇÃO ====================
    // Status: IMPLEMENTADO

    /** @return descrição do veículo com código, tipo e modelo */

    public String consultarDescricao() {
        return String.format("%d - %s | Modelo: %s",
                consultarCodigo(), consultarTipo(), consultarModelo());
    }

    // ==================== CONSULTAR ESTADO ATUAL ====================
    // Status: IMPLEMENTADO

    /** @return o estado atual do veículo */

    public EstadoVeiculo consultarEstadoAtual() {
        return estadoAtual;
    }

    // ==================== CONSULTAR ESTAÇÃO ATUAL ====================
    // Status: IMPLEMENTADO

    /** @return a estação atual, ou {@code null} se o veículo estiver em uso */

    public Estacao consultarEstacaoAtual() {
        return estacaoAtual;
    }

    // ==================== CONSULTAR MODELO ====================
    // Status: IMPLEMENTADO

    /** @return o modelo do veículo */

    public String consultarModelo() {
        return modelo;
    }

    // ==================== CONSULTAR CÓDIGO ====================
    // Status: IMPLEMENTADO

    /** @return o código identificador do veículo */

    public int consultarCodigo() {
        return codigoIdentificador;
    }

    // ==================== CONSULTAR BATERIA ====================
    // Status: IMPLEMENTADO

    /** @return o nível de bateria, ou {@code -1} se o veículo não tiver bateria */

    public int consultarNivelBateria() {
        return -1;
    }
    // ==================== CONSULTAR TARIFA DE DESBLOQUEIO ====================
    // Status: DECLARADO

    /** @return a tarifa cobrada para desbloquear o veículo */

    public abstract double consultarTarifaDeDesbloqueio();

    // ==================== CONSULTAR TARIFA POR MINUTO ====================
    // Status: DECLARADO

    /** @return a tarifa cobrada por minuto de uso */

    public abstract double consultarTarifaPorMinuto();

    // ==================== CONSULTAR TIPO ====================
    // Status: DECLARADO

    /** @return o tipo do veículo */

    public abstract TipoVeiculo consultarTipo();

}