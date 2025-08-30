import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;

public class TelaInicial {
    private JFrame tela;
    private JButton iniciarJogoButton;
    private JLabel tituloLabel;
    private JLabel instrucaoLabel;
    private JTextField caixaTamanho;

    public TelaInicial(JFrame tela) {
        this.tela = tela;
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        // Configuração da tela
        tela.setLayout(new BorderLayout());
        tela.setExtendedState(JFrame.MAXIMIZED_BOTH); // Tela cheia
        tela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Carrega a imagem de fundo (usando caminho relativo)
        ImageIcon imagemFundoIcon = new ImageIcon("school-blackboard.png");
        if (imagemFundoIcon.getImageLoadStatus() != MediaTracker.COMPLETE) {
            JOptionPane.showMessageDialog(tela, "Erro ao carregar a imagem de fundo.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Painel personalizado com imagem de fundo
        JPanel painelPrincipal = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Redimensiona a imagem para cobrir toda a tela
                g.drawImage(imagemFundoIcon.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        painelPrincipal.setLayout(new GridBagLayout()); // Usando GridBagLayout para centralizar os componentes

        // Configuração do GridBagConstraints para centralizar os componentes
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 10, 10, 10); // Margens

        // Título "Jogo da Forca" (com margem superior maior)
        tituloLabel = new JLabel("Jogo da Forca", SwingConstants.CENTER);
        tituloLabel.setFont(new Font("Chalkboard", Font.BOLD, 50)); // Fonte de giz
        tituloLabel.setForeground(Color.WHITE); // Cor do texto
        tituloLabel.setOpaque(false); // Fundo transparente
        gbc.insets = new Insets(100, 10, 20, 10); // Margem superior maior (100 pixels)
        painelPrincipal.add(tituloLabel, gbc);

        // Texto "Inserir o tamanho da palavra:"
        instrucaoLabel = new JLabel("Inserir o tamanho da palavra:", SwingConstants.CENTER);
        instrucaoLabel.setFont(new Font("Chalkboard", Font.PLAIN, 25)); // Fonte de giz
        instrucaoLabel.setForeground(Color.WHITE); // Cor do texto
        instrucaoLabel.setOpaque(false); // Fundo transparente
        gbc.insets = new Insets(10, 10, 10, 10); // Margens padrão
        painelPrincipal.add(instrucaoLabel, gbc);

        // Caixa de texto para inserir o tamanho da palavra (com bordas arredondadas)
        caixaTamanho = new JTextField(10) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20); // Bordas arredondadas
                super.paintComponent(g2);
                g2.dispose();
            }
        };
        caixaTamanho.setFont(new Font("Chalkboard", Font.PLAIN, 20)); // Fonte de giz
        caixaTamanho.setForeground(Color.WHITE); // Cor do texto
        caixaTamanho.setBackground(new Color(0, 0, 0, 100)); // Fundo quase transparente
        caixaTamanho.setOpaque(false); // Fundo transparente
        caixaTamanho.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10)); // Espaçamento interno
        caixaTamanho.setHorizontalAlignment(JTextField.CENTER); // Texto centralizado
        painelPrincipal.add(caixaTamanho, gbc);

        // Botão "Iniciar Jogo" (com bordas arredondadas e maior)
        iniciarJogoButton = new JButton("Iniciar Jogo") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25); // Bordas arredondadas
                super.paintComponent(g2);
                g2.dispose();
            }
        };
        iniciarJogoButton.setFont(new Font("Chalkboard", Font.PLAIN, 20)); // Fonte de giz
        iniciarJogoButton.setForeground(Color.WHITE); // Texto branco
        iniciarJogoButton.setBackground(new Color(139, 69, 19)); // Cor marrom
        iniciarJogoButton.setFocusPainted(false); // Remove o contorno ao focar
        iniciarJogoButton.setOpaque(false); // Fundo transparente
        iniciarJogoButton.setBorderPainted(false); // Remove a borda padrão
        iniciarJogoButton.setPreferredSize(new Dimension(200, 60)); // Botão maior e mais gordinho
        iniciarJogoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String tamanho = caixaTamanho.getText();
                if (tamanho != null && !tamanho.isEmpty()) {
                    try {
                        int tamanhoInt = Integer.parseInt(tamanho);
                        JOptionPane.showMessageDialog(tela, "Iniciando o jogo com palavra de tamanho: " + tamanhoInt);
                        // Aqui você pode adicionar a lógica para iniciar o jogo
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(tela, "Por favor, insira um número válido.", "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(tela, "Por favor, insira o tamanho da palavra.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        gbc.insets = new Insets(20, 10, 50, 10); // Margem maior na parte inferior
        painelPrincipal.add(iniciarJogoButton, gbc);

        // Adiciona o painel principal à tela
        tela.add(painelPrincipal, BorderLayout.CENTER);
    }

    public void iniciar() {
        tela.setLocationRelativeTo(null); // Centraliza a tela
        tela.setVisible(true);
    }
}