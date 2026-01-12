import javax.swing.*;

public class campoMinado {
    void main() {
        JFrame janela = new JFrame("Campo Minado");
        GamePanel gamePanel = new GamePanel();
        janela.add(gamePanel);
        janela.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        janela.setResizable(false);
        janela.pack();
        janela.setVisible(true);
    }
}