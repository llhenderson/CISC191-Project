import java.awt.*;
import javax.swing.*;

public class BackgroundFrame extends JPanel {
    private int rowCount = 23;
	private int columnCount = 40; 
	private int tileSize = 32;
	private int boardWidth = columnCount * tileSize;
	private int boardHeight = rowCount * tileSize;
    private boolean battle = false;
    private boolean attacking = false;
    private Player player;
    private App parent;
    private Map gamePanel;
    public void setPlayer(Player player){
        this.player = player;
        gamePanel.setPlayer(player);
    }
    public BackgroundFrame(String path,boolean battle, Player player,App parent) {

        this.player = player;
        this.parent = parent;
       // setSize(boardWidth, boardHeight);
        setLayout(new BorderLayout());

        ImagePanel backgroundPanel = new ImagePanel(path);
        backgroundPanel.setLayout(new BorderLayout());
        
        JPanel southContainer = new JPanel();
        southContainer.setOpaque(false);
        southContainer.setBorder(BorderFactory.createEmptyBorder(0,0,25,0));
        //Will set condition to display attacksMovesPanel instead of optionsPanel
        JPanel activePanel = new JPanel(new GridLayout(2,2));
        activePanel.setPreferredSize(new Dimension(300,200));
        


        if(!battle){

        gamePanel = new Map(parent,player);
        gamePanel.setOpaque(false);
        backgroundPanel.setOpaque(false);

        backgroundPanel.add(gamePanel, BorderLayout.CENTER);
        // setContentPane(backgroundPanel);
        // setLocationRelativeTo(null);
        }
        else {
            //add the actions
            // setContentPane(backgroundPanel);
            // setLocationRelativeTo(null);
        }   
        add(backgroundPanel, BorderLayout.CENTER);
    }

    void pauseGameLoop() {
        if (gamePanel != null) {
            gamePanel.pauseGameLoop();
        }
    }

    void resumeGameLoop() {
        if (gamePanel != null) {
            gamePanel.resumeGameLoop();
        }
    }

    void requestGameFocus() {
        if (gamePanel != null) {
            gamePanel.requestFocusInWindow();
        }
    }
    
}
class ImagePanel extends JPanel {
    private Image image;
    public void setImage(String path) {
    image = new ImageIcon(path).getImage();
    repaint();
}
    public ImagePanel(String imagePath) {
        image = new ImageIcon(imagePath).getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Scale image to fill panel
        g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
    }
}