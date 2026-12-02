import java.awt.Image;

public class Block {
        int x_position;
		int y_position;
		int width;
		int height;
		Image image;
		
		int startX;
		int startY;
		int velocityX =0;
		int velocityY = 0;
		
		Block(Image image, int x, int y, int width, int height){
			this.image = image;
			this.x_position = x;
			this.y_position = y;
			this.height = height;
			this.width = width;
			this.startX = x;
			this.startY = y;

		}

        
}