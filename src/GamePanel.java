import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    int linhas = 10;
    int colunas = 10;
    int tamanhoQuadrado = 30;
    int[][] tabuleiro = new int[10][10];
    public GamePanel() {
        this.setPreferredSize(new Dimension(colunas * tamanhoQuadrado, linhas * tamanhoQuadrado));
        this.setBackground(Color.GRAY);
    }

}