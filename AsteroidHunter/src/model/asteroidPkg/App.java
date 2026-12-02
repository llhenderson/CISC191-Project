import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class App {

	public static void main(String[] args) {
		
		int rowCount = 21;
		int columnCount = 19; 
		int tileSize = 32;
		int boardWidth = columnCount * tileSize;
		int boardHeight = rowCount * tileSize; 
		
		JFrame frame = new JFrame("Asteroid Hunter");
		frame.setSize(boardWidth,boardHeight);
		frame.setLocationRelativeTo(null);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		SwingUtilities.invokeLater(() -> {
			// Used to test certain panels
<<<<<<< HEAD
			//new Battle(new Player(),new EnemyCombatant()).setVisible(true);
            new BackgroundFrame("../resources/Space.png",false, new Player()).setVisible(true);
=======
			EnemyCombatant enemy = new EnemyCombatant();
			enemy.addAttack(new Attacks("Laser Blast",20.0,.3));
			new Battle(new Player(),enemy).setVisible(true);
            //new BackgroundFrame("../resources/Space.png",false, new Player()).setVisible(true);
>>>>>>> 16028323e980f81edd4ad16bdb4bd0987c028b48
        });
	}

}
