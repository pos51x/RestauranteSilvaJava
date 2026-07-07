import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaEmenta {
    public static void main(String[] args) {
        // 1. Criar a janela (JFrame)
        JFrame janela = new JFrame("Gerenciador de Ementa - Silva");
        janela.setSize(400, 300);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(null); // Posição livre dos componentes

        // 2. Criar um botão (JButton)
        JButton botao = new JButton("Adicionar Prato");
        botao.setBounds(120, 100, 150, 40); // (x, y, largura, altura)
        janela.add(botao);

        // 3. Dar uma ação ao botão (Ação do "Tuner")
        botao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(janela, "Prato adicionado à ementa com sucesso! (Simulação)");
            }
        });

        // 4. Tornar a janela visível
        janela.setVisible(true);
    }
}