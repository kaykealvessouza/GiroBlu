package Modelo;

import Interfaces.MovimentacaoFinanceira;
import Financeiro.Recarga;
import Financeiro.TipoMovimentacao;
import Financeiro.LinhaExtrato;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Carteira de um usuário: guarda o saldo e o histórico de movimentações.
 * <p>
 * O saldo só é alterado por {@link #adicionarSaldo(Recarga)} e
 * {@link #debitarValor(Viagem)}, e pode ficar negativo depois de uma viagem.
 */
public class Carteira implements Serializable {

    // ==================== CONSTANTES ====================

    private static final double SALDO_MINIMO = 5.0;

    // ==================== ATRIBUTOS ====================

    private double saldoAtual;
    private List<MovimentacaoFinanceira> historicoMovimentacoes;
    private static final long serialVersionUID = 1L;

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO
    /** Cria uma carteira com saldo zero e sem movimentações. */
    public Carteira() {
        this.saldoAtual = 0;
        this.historicoMovimentacoes = new ArrayList<>();
    }

    // ==================== ADICIONAR SALDO ====================
    // Status: IMPLEMENTADO

    /**
     * Registra uma recarga e soma o valor ao saldo.
     *
     * @param recarga recarga a registrar
     * @throws IllegalArgumentException se a recarga for nula
     */
    public void adicionarSaldo(Recarga recarga) {
        if (recarga == null) {
            throw new IllegalArgumentException("A recarga não pode ser nula.");
        }

        historicoMovimentacoes.add(recarga);
        saldoAtual += recarga.consultarValorMovimentacao();
    }

    // ==================== DEBITAR VALOR ====================
    // Status: IMPLEMENTADO

    /**
     * Registra o pagamento de uma viagem e desconta o valor do saldo.
     * O saldo pode ficar negativo.
     *
     * @param viagem viagem encerrada a pagar
     * @throws IllegalArgumentException se a viagem for nula
     */
    public void debitarValor(Viagem viagem) {
        if (viagem == null) {
            throw new IllegalArgumentException("A viagem não pode ser nula.");
        }

        historicoMovimentacoes.add(viagem);
        saldoAtual -= viagem.consultarValorMovimentacao();
    }

    // ==================== CONSULTAR SALDO ATUAL ====================
    // Status: IMPLEMENTADO

    /** @return o saldo atual da carteira */
    public double consultarSaldoAtual() {
        return saldoAtual;
    }

    // ==================== CONSULTAR HISTÓRICO DE MOVIMENTAÇÕES
    // ====================
    // Status: IMPLEMENTADO

    /**
     * @return lista não modificável com as movimentações, na ordem em que foram registradas
     */
    public List<MovimentacaoFinanceira> consultarHistoricoMovimentacoes() {
        return Collections.unmodifiableList(new ArrayList<>(historicoMovimentacoes));
    }

    // ==================== VERIFICAR SALDO MÍNIMO ====================
    // Status: IMPLEMENTADO

    /**
     * Indica se o saldo permite iniciar uma viagem.
     *
     * @return {@code true} se o saldo for de pelo menos R$ 5,00
     */
    public boolean temSaldoMinimo() {
        return saldoAtual >= SALDO_MINIMO;
    }

    // ==================== CONSULTAR EXTRATO ====================
    // Status: IMPLEMENTADO

    /**
     * Consulta o extrato financeiro da carteira, contendo as movimentações
     * ordenadas cronologicamente e o saldo resultante após cada movimentação.
     *
     * O extrato é reconstruído a partir do histórico, iniciando com saldo zero
     * e aplicando os créditos e débitos na ordem de suas datas e horários.
     *
     * @return lista imutável de linhas do extrato, contendo a movimentação
     *         e o saldo após sua aplicação.
     */

    public List<LinhaExtrato> consultarExtrato() {
        List<MovimentacaoFinanceira> ordenadas = new ArrayList<>(historicoMovimentacoes);

        ordenadas.sort(Comparator.comparing(MovimentacaoFinanceira::consultarDataHoraMovimentacao));

        double saldo = 0;
        List<LinhaExtrato> extrato = new ArrayList<>();

        for (MovimentacaoFinanceira movimentacao : ordenadas) {
            if (movimentacao.consultarTipoMovimentacao() == TipoMovimentacao.CREDITO) {
                saldo += movimentacao.consultarValorMovimentacao();
            } else {
                saldo -= movimentacao.consultarValorMovimentacao();
            }

            extrato.add(new LinhaExtrato(movimentacao, saldo));
        }

        return Collections.unmodifiableList(extrato);

    }
}