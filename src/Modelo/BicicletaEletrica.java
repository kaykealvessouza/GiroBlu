package Modelo;

import Excecoes.ValorInvalidoException;

/**
 * Bicicleta elétrica: desbloqueio de R$ 2,00, R$ 0,30 por minuto e
 * consumo de 1% de bateria por minuto.
 */
public class BicicletaEletrica extends VeiculoEletrico {

    // ==================== ATRIBUTOS ====================
    
    private static final long serialVersionUID = 1L;

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria uma bicicleta elétrica com o nível de bateria informado.
     *
     * @param modelo       modelo do veículo
     * @param estacaoAtual estação onde o veículo está
     * @param nivelBateria nível inicial da bateria, de 0 a 100
     * @throws ValorInvalidoException se o nível da bateria estiver fora de 0 a 100
     */
    public BicicletaEletrica(String modelo, Estacao estacaoAtual, int nivelBateria)
            throws ValorInvalidoException {
        super(modelo, estacaoAtual, nivelBateria);
    }

    // ==================== CONSULTAR TARIFA DE DESBLOQUEIO ====================
    // Status: IMPLEMENTADO

    /** @return a tarifa de desbloqueio: R$ 2,00 */
    @Override
    public double consultarTarifaDeDesbloqueio() {
        return 2.0;
    }

    // ==================== CONSULTAR TARIFA POR MINUTO ====================
    // Status: IMPLEMENTADO

    /** @return a tarifa por minuto: R$ 0,30 */
    @Override
    public double consultarTarifaPorMinuto() {
        return 0.30;
    }

    // ==================== CONSULTAR TIPO ====================
    // Status: IMPLEMENTADO

    /** @return {@link TipoVeiculo#BICICLETA_ELETRICA} */
    @Override
    public TipoVeiculo consultarTipo() {
        return TipoVeiculo.BICICLETA_ELETRICA;
    }

    // ==================== CONSULTAR CONSUMO POR MINUTO ====================
    // Status: IMPLEMENTADO

    /** @return o consumo de bateria: 1% por minuto */
    @Override
    public int consultarConsumoPorMinuto() {
        return 1;
    }

}