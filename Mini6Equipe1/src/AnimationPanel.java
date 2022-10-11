import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;

import javax.swing.JPanel;

public class AnimationPanel extends JPanel implements Runnable {
	/**
	 * Create the panel.
	 */
	private Image image = null;
	private double facteurZoom = 1.f;
	private boolean wantAnimation = false;
	private long startMs = 0;

	public AnimationPanel() {
		
	}

	public AnimationPanel(Image img) {
		startMs = System.currentTimeMillis();
		image = img;
		Thread proc = new Thread(this);
		proc.start();
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		
		g2d.translate(this.getWidth() / 2.0 - this.getWidth() / 2.0 * facteurZoom, this.getHeight() / 2.0- this.getHeight() / 2.0 * facteurZoom);
		g2d.scale(facteurZoom, facteurZoom);
		g2d.drawImage(image, 0, 0, null);
	}

	@Override
	public void run() {
		System.currentTimeMillis();
		while (true) {
			if (wantAnimation) {
				float currentTime = (System.currentTimeMillis() - startMs) / 1000.f;
				facteurZoom = (2.0 + Math.cos(currentTime)) / 3.0;
			}
			else {
				startMs = System.currentTimeMillis();
				facteurZoom = 1.f;
			}
			repaint();
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} // try-catch sera necessaire
		}
	}
	
	public void setWantAnimation(boolean state) {
		wantAnimation = state;
		repaint();
	}

}
