import javax.swing.JFrame;

public class GameFrame extends JFrame {

    public GameFrame() {
        this.add(new GamePanel());
        this.setTitle("Snake Game - Praveen");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.pack(); // size window to fit GamePanel
        this.setLocationRelativeTo(null); // center on screen
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new GameFrame();
    }
}
