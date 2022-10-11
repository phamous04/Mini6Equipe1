import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;

import javax.swing.JPanel;

public class AnimationPanel extends JPanel implements Runnable {
	/**
	 * Create the panel.
	 */
	private Image image = null;
	
	public AnimationPanel() {
		
	}
	public AnimationPanel(Image img) {
		image = img;
		Thread proc = new Thread(this);
		proc.start();
	}
	
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		
		g2d.drawImage(image, 0, 0, null);
	}
	@Override
	public void run() {
		// TODO Auto-generated method stub
		
	}

}
