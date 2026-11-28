package Modelo;

import static org.junit.Assert.*;

import java.time.LocalDateTime;

import org.junit.Before;
import org.junit.Test;

import Excecoes.SemViagemEmAndamentoException;
import Excecoes.ValorInvalidoException;
import Excecoes.ViagemEmAndamentoException;
import Planos.PlanoAvulso;

/** Testes da classe {@link Usuario} (CT-72 a CT-81). */
public class UsuarioTest {

    private static final LocalDateTime INICIO = LocalDateTime.of(2026, 11, 1, 10, 0);

    private Estacao centro;
    private Usuario ana;

    @Before
    public void preparar() {
        centro = new Estacao("Centro", 10);
        ana = new Usuario("Ana", "ana@x.com", new PlanoAvulso());
    }

    private Viagem novaViagem() {
        return new Viagem(ana, new BicicletaMecanica("X", centro), centro, INICIO);
    }

    @Test
    public void ct72RecarregarCarteira() throws Exception {
        ana.recarregarCarteira(30, INICIO);
        assertEquals(30.0, ana.consultarSaldo(), 0.001);
    }

    @Test
    public void ct73RecargaZeroLancaExcecaoENaoMudaSaldo() {
        assertThrows(ValorInvalidoException.class, () -> ana.recarregarCarteira(0, INICIO));
        assertEquals(0.0, ana.consultarSaldo(), 0.001);
    }

    @Test
    public void ct74Recarga5TemSaldoMinimo() throws Exception {
        ana.recarregarCarteira(5, INICIO);
        assertTrue(ana.temSaldoMinimo());
    }

    @Test
    public void ct75RegistrarViagemAtiva() throws Exception {
        ana.registrarViagemAtiva(novaViagem());
        assertTrue(ana.possuiViagemEmAndamento());
    }

    @Test
    public void ct76RegistrarComViagemAtivaLancaExcecao() throws Exception {
        Viagem primeira = novaViagem();
        ana.registrarViagemAtiva(primeira);
        assertThrows(ViagemEmAndamentoException.class, () -> ana.registrarViagemAtiva(novaViagem()));
        assertSame(primeira, ana.consultarViagemAtiva());
    }

    @Test
    public void ct77FinalizarViagemAtiva() throws Exception {
        Viagem viagem = novaViagem();
        ana.registrarViagemAtiva(viagem);
        ana.finalizarViagemAtiva(viagem);
        assertFalse(ana.possuiViagemEmAndamento());
    }

    @Test
    public void ct78FinalizarSemViagemAtivaLancaExcecao() {
        assertThrows(SemViagemEmAndamentoException.class, () -> ana.finalizarViagemAtiva(novaViagem()));
    }

    @Test
    public void ct79FinalizarOutraViagemLancaExcecao() throws Exception {
        Viagem ativa = novaViagem();
        ana.registrarViagemAtiva(ativa);
        assertThrows(SemViagemEmAndamentoException.class, () -> ana.finalizarViagemAtiva(novaViagem()));
        assertSame(ativa, ana.consultarViagemAtiva());
    }

    @Test
    public void ct80PagarViagem() throws Exception {
        ana.recarregarCarteira(20, INICIO.minusHours(1));
        Viagem viagem = novaViagem();
        viagem.finalizarViagem(centro, INICIO.plusMinutes(12));
        ana.pagarViagem(viagem);
        assertEquals(17.20, ana.consultarSaldo(), 0.001);
    }

    @Test
    public void ct81ExtratoDoUsuario() throws Exception {
        ana.recarregarCarteira(20, INICIO.minusHours(1));
        Viagem viagem = novaViagem();
        viagem.finalizarViagem(centro, INICIO.plusMinutes(12));
        ana.pagarViagem(viagem);
        assertEquals(2, ana.consultarExtrato().size());
    }
}
