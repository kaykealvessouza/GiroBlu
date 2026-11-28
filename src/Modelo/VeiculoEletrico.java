package Modelo;

import Excecoes.OperacaoInvalidaException;
import Excecoes.ValorInvalidoException;

/**
 * Veículo com bateria.
 * <p>
 * Só pode ser liberado com pelo menos 20% de carga e consome bateria
 * proporcionalmente à duração da viagem, sem nunca ficar abaixo de 0%.
 */
public abstract class VeiculoEletrico extends Veiculo{

    // ==================== ATRIBUTOS ====================

    private int nivelBateria;
    private static final long serialVersionUID = 1L;

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria um veículo elétrico com o nível de bateria informado.
     *
     * @param modelo       modelo do veículo
     * @param estacaoAtual estação onde o veículo está
     * @param nivelBateria nível inicial da bateria, de 0 a 100
     * @throws ValorInvalidoException se o nível da bateria estiver fora de 0 a 100
     */
    protected VeiculoEletrico(String modelo, Estacao estacaoAtual, int nivelBateria)
            throws ValorInvalidoException {
        super(modelo, estacaoAtual);

        if (nivelBateria < 0 || nivelBateria > 100) {
            throw new ValorInvalidoException("O nível da bateria deve estar entre 0 e 100");
        }

        this.nivelBateria = nivelBateria;
    }

    // ==================== CONSULTAR NÍVEL DA BATERIA ====================
    // Status: IMPLEMENTADO

    /** @return o nível atual da bateria, de 0 a 100 */
    @Override 
    public int consultarNivelBateria() {
        return nivelBateria;
    }   

    // ==================== VERIFICAR CARGA MÍNIMA PARA VIAGEM ====================
    // Status: IMPLEMENTADO

    /**
     * Indica se a bateria tem a carga mínima para uma viagem.
     *
     * @return {@code true} se a bateria estiver com 20% ou mais
     */
    protected boolean possuiCargaMinimaParaViagem() {
        return nivelBateria >= 20; // True se for 20% ou mais
    }

    // ==================== CONSULTAR DISPONIBILIDADE ====================
    // Status: IMPLEMENTADO

    /**
     * Indica se o veículo pode ser liberado: precisa estar disponível e
     * ter pelo menos 20% de bateria.
     *
     * @return {@code true} se puder ser liberado
     */
    @Override
    public boolean podeSerLiberado() {
        return super.podeSerLiberado() && possuiCargaMinimaParaViagem();
        // Retorna true se tiver carga e se poder ser liberado da classe Veiculo (Se
        // tiver disponível)
    }

    // ==================== CONSUMIR BATERIA ====================
    // Status: IMPLEMENTADO

    /**
     * Desconta da bateria o consumo da viagem, sem deixar o nível negativo.
     *
     * @param minutos duração da viagem em minutos
     * @throws IllegalArgumentException se a duração não for positiva
     */
    protected void consumirBateria(long minutos) {
        if (minutos <= 0) {
            throw new IllegalArgumentException("A duração deve ser maior que zero.");
        }

        int bateriaConsumida = (int) (minutos * consultarConsumoPorMinuto());

        nivelBateria = Math.max(0, nivelBateria - bateriaConsumida);
        // Retorna o maior entre 0 e a subtração, assim a carga nunca fica negativa
    }

    // ==================== CONSULTAR CONSUMO POR MINUTO ====================
    // Status: DECLARADO

    /** @return a porcentagem de bateria consumida por minuto de uso */
    public abstract int consultarConsumoPorMinuto();

    // ==================== FINALIZAR UTILIZAÇÃO ====================
    // Status: IMPLEMENTADO

    /**
     * Devolve o veículo na estação de destino e desconta o consumo de bateria.
     *
     * @param estacaoDestino estação onde o veículo foi devolvido
     * @param minutos        duração da viagem em minutos
     * @throws IllegalArgumentException se a estação for nula ou a duração não for positiva
     */
    @Override
    public void finalizarUtilizacao(Estacao estacaoDestino, long minutos) {
        super.finalizarUtilizacao(estacaoDestino, minutos);

        consumirBateria(minutos);
    }

    // ==================== RECARREGAR BATERIA ====================
    // Status: IMPLEMENTADO

    /**
     * Recarrega a bateria até 100%. É permitido também em manutenção.
     *
     * @throws OperacaoInvalidaException se o veículo estiver em uso
     */
    @Override
    public void recarregarBateria() throws OperacaoInvalidaException {
        if (consultarEstadoAtual() == EstadoVeiculo.EM_USO) {
            throw new OperacaoInvalidaException("Não é possível recarregar um veículo em uso!");
        }

        nivelBateria = 100;
    }

    // ==================== CONSULTAR DESCRIÇÃO ====================
    // Status: IMPLEMENTADO

    /** @return descrição do veículo com código, tipo, modelo e nível de bateria */
    @Override
    public String consultarDescricao() {
        return super.consultarDescricao() + " | Bateria: " +
                consultarNivelBateria() + "%";
    }
}