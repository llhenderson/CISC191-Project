
import java.awt.BorderLayout;
import javax.swing.JPanel;

public class Victory extends JPanel {

    private ImagePanel backgroundPanel;

    public void setImage(String path) {
        backgroundPanel.setImage(path);
    }

    public Victory() {

        setLayout(new BorderLayout());
        //setSize(boardWidth, boardHeight);

        backgroundPanel = new ImagePanel("../resources/VictoryPanel.png");
        backgroundPanel.setLayout(new BorderLayout());
        add(backgroundPanel, BorderLayout.CENTER);
    }
}
