package Modelo;

import static org.junit.Assert.*;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import Financeiro.LinhaExtrato;
import Financeiro.Recarga;
import Interfaces.MovimentacaoFinanceira;
import Planos.PlanoAvulso;

/** Testes da classe {@link Carteira} (CT-60 a CT-71). */
public class CarteiraTest {

    private static final LocalDateTime INICIO = LocalDateTime.of(2026, 11, 1, 10, 0);

    private Carteira carteira;
    private Viagem viagemDe280;

    @Before
    public void preparar() throws Exception {
        carteira = new Carteira();

        // Viagem encerrada da Carla: avulso, bicicleta mecânica, 12 min = R$ 2,80
        Estacao centro = new Estacao("Centro", 10);
        Usuario carla = new Usuario("Carla", "carla@x.com", new PlanoAvulso());
        viagemDe280 = new Viagem(carla, new BicicletaMecanica("X", centro), centro, INICIO);
        viagemDe280.finalizarViagem(centro, INICIO.plusMinutes(12));
    }

    @Test
    public void ct60CarteiraNova() {
        assertEquals(0.0, carteira.consultarSaldoAtual(), 0.001);
        assertTrue(carteira.consultarHistoricoMovimentacoes().isEmpty());
    }

    @Test
    public void ct61AdicionarSaldo() throws Exception {
        carteira.adicionarSaldo(new Recarga(20, INICIO));
        assertEquals(20.0, carteira.consultarSaldoAtual(), 0.001);
        assertEquals(1, carteira.consultarHistoricoMovimentacoes().size());
    }

    @Test
    public void ct62Saldo499NaoTemMinimo() throws Exception {
        carteira.adicionarSaldo(new Recarga(4.99, INICIO));
        assertFalse(carteira.temSaldoMinimo());
    }

    @Test
    public void ct63Saldo500TemMinimo() throws Exception {
        carteira.adicionarSaldo(new Recarga(5.00, INICIO));
        assertTrue(carteira.temSaldoMinimo());
    }

    @Test
    public void ct64DebitarViagem() throws Exception {
        carteira.adicionarSaldo(new Recarga(10, INICIO.minusHours(1)));
        carteira.debitarValor(viagemDe280);
        assertEquals(7.20, carteira.consultarSaldoAtual(), 0.001);
    }

    @Test
    public void ct65SaldoPodeFicarNegativo() throws Exception {
        Estacao centro = new Estacao("Centro", 10);
        Usuario diego = new Usuario("Diego", "diego@x.com", new PlanoAvulso());
        Viagem viagemDe700 = new Viagem(diego, new PatineteEletrico("X", centro, 90), centro, INICIO);
        viagemDe700.finalizarViagem(centro, INICIO.plusMinutes(10));

        carteira.adicionarSaldo(new Recarga(5, INICIO.minusHours(1)));
        carteira.debitarValor(viagemDe700);
        assertEquals(-2.00, carteira.consultarSaldoAtual(), 0.001);
    }

    @Test
    public void ct66HistoricoNaoModificavel() throws Exception {
        List<MovimentacaoFinanceira> historico = carteira.consultarHistoricoMovimentacoes();
        Recarga recarga = new Recarga(10, INICIO);
        assertThrows(UnsupportedOperationException.class, () -> historico.add(recarga));
    }

    @Test
    public void ct67ExtratoOrdenaPorData() throws Exception {
        carteira.debitarValor(viagemDe280);                           // registrada primeiro, às 10:12
        Recarga recargaAntes = new Recarga(20, INICIO.minusHours(1)); // registrada depois, mas às 09:00
        carteira.adicionarSaldo(recargaAntes);

        List<LinhaExtrato> extrato = carteira.consultarExtrato();
        assertSame(recargaAntes, extrato.get(0).consultarMovimentacao());
        assertSame(viagemDe280, extrato.get(1).consultarMovimentacao());
    }

    @Test
    public void ct68ExtratoMantemOrdemComMesmaData() throws Exception {
        Recarga primeira = new Recarga(10, INICIO);
        Recarga segunda = new Recarga(20, INICIO);
        carteira.adicionarSaldo(primeira);
        carteira.adicionarSaldo(segunda);

        List<LinhaExtrato> extrato = carteira.consultarExtrato();
        assertSame(primeira, extrato.get(0).consultarMovimentacao());
        assertSame(segunda, extrato.get(1).consultarMovimentacao());
    }

    @Test
    public void ct69ExtratoCalculaSaldoAposCadaLinha() throws Exception {
        carteira.adicionarSaldo(new Recarga(20, INICIO.minusHours(1)));
        carteira.debitarValor(viagemDe280);

        List<LinhaExtrato> extrato = carteira.consultarExtrato();
        assertEquals(20.00, extrato.get(0).consultarSaldoApos(), 0.001);
        assertEquals(17.20, extrato.get(1).consultarSaldoApos(), 0.001);
    }

    @Test
    public void ct70UltimaLinhaIgualAoSaldoAtual() throws Exception {
        carteira.adicionarSaldo(new Recarga(20, INICIO.minusHours(1)));
        carteira.debitarValor(viagemDe280);
        carteira.adicionarSaldo(new Recarga(5, INICIO.plusHours(2)));

        List<LinhaExtrato> extrato = carteira.consultarExtrato();
        assertEquals(carteira.consultarSaldoAtual(),
                extrato.get(extrato.size() - 1).consultarSaldoApos(), 0.001);
    }

    @Test
    public void ct71ExtratoNaoAlteraOrdemDoHistorico() throws Exception {
        carteira.debitarValor(viagemDe280);
        Recarga recargaAntes = new Recarga(20, INICIO.minusHours(1));
        carteira.adicionarSaldo(recargaAntes);

        carteira.consultarExtrato();

        List<MovimentacaoFinanceira> historico = carteira.consultarHistoricoMovimentacoes();
        assertSame(viagemDe280, historico.get(0));
        assertSame(recargaAntes, historico.get(1));
    }
}
