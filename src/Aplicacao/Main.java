package Aplicacao;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import Apresentacao.TelaPrincipal;
import Excecoes.PersistenciaException;

/**
 * Ponto de entrada do GiroBlu.
 * <p>
 * Cria o sistema, carrega os dados gravados em disco e abre a tela principal.
 */
public class Main {
    /** Código de homologação exigido pelo enunciado do trabalho. */
    public static final String CODIGO_HOMOLOGACAO = "GB-POO-26-0B7";

    /**
     * Inicia o programa: cria o sistema, carrega os dados salvos e abre a tela.
     * Se o carregamento falhar, mostra a mensagem e abre o sistema vazio.
     *
     * @param args argumentos da linha de comando (não utilizados)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Sistema sistema = new Sistema();

            // Tenta carregar tudo do arquivo pro sistema
            try {
                sistema.carregarDados();
            } catch (PersistenciaException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, e.getMessage(),
                        "Erro ao carregar dados", JOptionPane.ERROR_MESSAGE);
            }

            TelaPrincipal tela = new TelaPrincipal(sistema);
            tela.setVisible(true);
        });
    }
}