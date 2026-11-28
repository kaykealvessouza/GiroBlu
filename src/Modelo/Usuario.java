package Modelo;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import Excecoes.SemViagemEmAndamentoException;
import Excecoes.ValorInvalidoException;
import Excecoes.ViagemEmAndamentoException;

import Financeiro.LinhaExtrato;
import Financeiro.Recarga;
import Interfaces.Plano;
import Excecoes.OperacaoInvalidaException;

/**
 * Usuário cadastrado no GiroBlu, com um plano contratado e uma carteira.
 * <p>
 * Pode ter no máximo uma viagem em andamento por vez.
 */
public class Usuario implements Serializable{

    // ==================== ATRIBUTOS ====================

    private String nome;
    private String email;
    private Viagem viagemAtiva;
    private Plano planoContratado;
    private Carteira carteira;
    private static final long serialVersionUID = 1L;

    // ==================== CONSTRUTOR ====================
    // Status: IMPLEMENTADO

    /**
     * Cria um usuário com carteira vazia e sem viagem em andamento.
     *
     * @param nome            nome do usuário
     * @param email           e-mail do usuário, usado como identificador
     * @param planoContratado plano de cobrança do usuário
     * @throws IllegalArgumentException se nome ou e-mail forem vazios ou o plano for nulo
     */
    public Usuario(String nome, String email, Plano planoContratado) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser nulo ou vazio.");
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("O e-mail não pode ser nulo ou vazio.");
        }

        if (planoContratado == null) {
            throw new IllegalArgumentException("O plano contratado não pode ser nulo.");
        }

        this.nome = nome;
        this.email = email;
        this.planoContratado = planoContratado;
        this.carteira = new Carteira();
    }

    // ==================== CONSULTAR NOME ====================
    // Status: IMPLEMENTADO

    /** @return o nome do usuário */
    public String consultarNome() {
        return nome;
    }

    // ==================== CONSULTAR E-MAIL ====================
    // Status: IMPLEMENTADO

    /** @return o e-mail do usuário */
    public String consultarEmail() {
        return email;
    }

    // ==================== CONSULTAR PLANO CONTRATADO ====================
    // Status: IMPLEMENTADO

    /** @return o plano contratado */
    public Plano consultarPlanoContratado() {
        return planoContratado;
    }

    // ==================== CONSULTAR VIAGEM ATIVA ====================
    // Status: IMPLEMENTADO

    /** @return a viagem em andamento, ou {@code null} se não houver */
    public Viagem consultarViagemAtiva() {
        return viagemAtiva;
    }

    // ==================== VERIFICAR VIAGEM EM ANDAMENTO ====================
    // Status: IMPLEMENTADO
    /** @return {@code true} se o usuário tiver uma viagem em andamento */
    public boolean possuiViagemEmAndamento() {
        return viagemAtiva != null;
    }

    // ==================== VERIFICAR SALDO MÍNIMO ====================
    // Status: IMPLEMENTADO
    /** @return {@code true} se o saldo da carteira permitir iniciar uma viagem */
    public boolean temSaldoMinimo() {
        return carteira.temSaldoMinimo();
    }

    // ==================== REGISTRAR VIAGEM ATIVA ====================
    // Status: IMPLEMENTADO
    /**
     * Marca a viagem como a viagem em andamento do usuário.
     *
     * @param viagem viagem iniciada
     * @throws ViagemEmAndamentoException se o usuário já tiver uma viagem em andamento
     */
    public void registrarViagemAtiva(Viagem viagem) throws ViagemEmAndamentoException {
        if (possuiViagemEmAndamento()) {
            throw new ViagemEmAndamentoException("O usuário " + nome + " já possui uma viagem em andamento");
        }
        this.viagemAtiva = viagem;
    }

    // ==================== FINALIZAR VIAGEM ATIVA ====================
    // Status: IMPLEMENTADO
    /**
     * Libera o usuário da viagem em andamento.
     *
     * @param viagem viagem que está sendo encerrada
     * @throws SemViagemEmAndamentoException se não houver viagem em andamento
     *         ou se ela for diferente da informada
     */
    public void finalizarViagemAtiva(Viagem viagem) throws SemViagemEmAndamentoException {
        if (!possuiViagemEmAndamento() || viagemAtiva != viagem) {
            throw new SemViagemEmAndamentoException("O usuário " + nome + " não possui esta viagem em andamento.");
        }
        this.viagemAtiva = null;
    }

    // ==================== RECARREGAR CARTEIRA ====================
    // Status: IMPLEMENTADO
    /**
     * Adiciona saldo à carteira do usuário.
     *
     * @param valor    valor da recarga, maior que zero
     * @param dataHora data e hora da recarga
     * @throws ValorInvalidoException se o valor for menor ou igual a zero
     */
    public void recarregarCarteira(double valor, LocalDateTime dataHora)
            throws ValorInvalidoException {
        Recarga recarga = new Recarga(valor, dataHora);
        carteira.adicionarSaldo(recarga);
    }

    // ==================== PAGAR VIAGEM ====================
    // Status: IMPLEMENTADO
    /**
     * Debita da carteira o valor de uma viagem encerrada.
     *
     * @param viagem viagem a pagar
     * @throws IllegalArgumentException se a viagem for nula
     */
    public void pagarViagem(Viagem viagem) {
        if (viagem == null) {
            throw new IllegalArgumentException("A viagem não pode ser nula.");
        }

        carteira.debitarValor(viagem);
    }

    // ==================== CONSULTAR SALDO ====================
    // Status: IMPLEMENTADO
    /** @return o saldo atual da carteira */
    public double consultarSaldo() {
        return carteira.consultarSaldoAtual();
    }

    // ==================== CONSULTAR EXTRATO ====================
    // Status: IMPLEMENTADO

    /**
     * @return o extrato da carteira, em ordem cronológica e com o saldo após cada movimentação
     */
    public List<LinhaExtrato> consultarExtrato() {
        return carteira.consultarExtrato();
    }

    // ==================== ALTERAR PLANO CONTRATADO ====================

    /**
     * Troca o plano contratado do usuário.
     *
     * @param novoPlano novo plano
     * @throws OperacaoInvalidaException se o usuário tiver uma viagem em andamento
     * @throws IllegalArgumentException  se o plano for nulo ou igual ao atual
     */
    public void alterarPlanoContratado(Plano novoPlano)
            throws OperacaoInvalidaException {

        if (novoPlano == null) {
            throw new IllegalArgumentException("O novo plano não pode ser nulo.");
        }

        if (planoContratado == novoPlano) {
            throw new IllegalArgumentException("O usuário já possui este plano.");
        }

        if (possuiViagemEmAndamento()) {
            throw new OperacaoInvalidaException(
                    "Não é possível alterar o plano durante uma viagem.");
        }

        this.planoContratado = novoPlano;
    }
}