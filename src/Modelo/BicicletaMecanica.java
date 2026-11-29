package Modelo;

/** Bicicleta sem bateria: desbloqueio de R$ 1,00 e R$ 0,15 por minuto. */
public class BicicletaMecanica extends Veiculo {

    // ==================== ATRIBUTOS ====================
    
    private static final long serialVersionUID = 1L;

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria uma bicicleta mecânica disponível na estação informada.
     *
     * @param modelo       modelo da bicicleta
     * @param estacaoAtual estação onde a bicicleta está
     */
    public BicicletaMecanica(String modelo, Estacao estacaoAtual) {
        super(modelo, estacaoAtual);
    }

    // ==================== CONSULTAR TARIFA DE DESBLOQUEIO ====================
    // Status: IMPLEMENTADO

    /** @return a tarifa de desbloqueio: R$ 1,00 */
    @Override
    public double consultarTarifaDeDesbloqueio() {
        return 1.0;
    }

    // ==================== CONSULTAR TARIFA POR MINUTO ====================
    // Status: IMPLEMENTADO

    /** @return a tarifa por minuto: R$ 0,15 */
    @Override
    public double consultarTarifaPorMinuto() {
        return 0.15;
    }

    // ==================== CONSULTAR TIPO ====================
    // Status: IMPLEMENTADO

    /** @return {@link TipoVeiculo#BICICLETA_MECANICA} */
    @Override
    public TipoVeiculo consultarTipo() {
        return TipoVeiculo.BICICLETA_MECANICA;
    }

}