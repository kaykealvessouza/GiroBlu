package Modelo;

import Excecoes.ValorInvalidoException;

/**
 * Patinete elétrico: desbloqueio de R$ 3,00, R$ 0,40 por minuto e
 * consumo de 2% de bateria por minuto. Não recebe desconto universitário.
 */
public class PatineteEletrico extends VeiculoEletrico {

    // ==================== ATRIBUTOS ====================
    
    private static final long serialVersionUID = 1L;

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria um patinete elétrico com o nível de bateria informado.
     *
     * @param modelo       modelo do veículo
     * @param estacaoAtual estação onde o veículo está
     * @param nivelBateria nível inicial da bateria, de 0 a 100
     * @throws ValorInvalidoException se o nível da bateria estiver fora de 0 a 100
     */
    public PatineteEletrico(String modelo, Estacao estacaoAtual, int nivelBateria)
            throws ValorInvalidoException {
        super(modelo, estacaoAtual, nivelBateria);
    }

    // ==================== CONSULTAR TARIFA DE DESBLOQUEIO ====================
    // Status: IMPLEMENTADO

    /** @return a tarifa de desbloqueio: R$ 3,00 */
    @Override
    public double consultarTarifaDeDesbloqueio() {
        return 3.0;
    }

    // ==================== CONSULTAR TARIFA POR MINUTO ====================
    // Status: IMPLEMENTADO

    /** @return a tarifa por minuto: R$ 0,40 */
    @Override
    public double consultarTarifaPorMinuto() {
        return 0.40;
    }

    // ==================== CONSULTAR TIPO ====================
    // Status: IMPLEMENTADO

    /** @return {@link TipoVeiculo#PATINETE_ELETRICO} */
    @Override
    public TipoVeiculo consultarTipo() {
        return TipoVeiculo.PATINETE_ELETRICO;
    }

    // ==================== CONSULTAR CONSUMO POR MINUTO ====================
    // Status: IMPLEMENTADO

    /** @return o consumo de bateria: 2% por minuto */
    @Override
    public int consultarConsumoPorMinuto() {
        return 2;
    }

    // ==================== VERIFICAR DESCONTO UNIVERSITÁRIO ====================
    // Status: IMPLEMENTADO

    /**
     * O patinete elétrico não recebe o desconto do plano universitário.
     *
     * @return sempre {@code false}
     */
    @Override
    public boolean aceitaDescontoUniversitario() {
        return false;
    }

}