import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;

import javax.swing.JPanel;

/**
 * Cette classe permet d'afficher une image animer
 * @author Natael Lavoie
 */
public class AnimationPanel extends JPanel implements Runnable {
	// Image a afficher
	private Image image = null;
	// le facteur de zoom de l'image
	private double facteurZoom = 1.f;
	// Affichons t'on l'image
	private boolean wantAnimation = false;
	// le temps pour l'animation
	private long startMs = 0;

	/**
	 * Creation du panel.
	 * Demarre l'animation
	 * @param img l'image a afficher
	 */
	public AnimationPanel(Image img) {
		startMs = System.currentTimeMillis();
		image = img;
		Thread proc = new Thread(this);
		proc.start();
	} //fin AnimationPanel
	
	/**
	 * Dessine l'image avec L'echelle facteurZoom
	 * @param g le contexte graphique
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		
		g2d.translate(this.getWidth() / 2.0 - this.getWidth() / 2.0 * facteurZoom, this.getHeight() / 2.0- this.getHeight() / 2.0 * facteurZoom);
		g2d.scale(facteurZoom, facteurZoom);
		g2d.drawImage(image, 0, 0, null);
	} //fin paintComponent
	
	/**
	 * Methode permettant d'animer chaque 50 ms
	 */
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
				Thread.sleep(50);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} // try-catch sera necessaire
		}
	} //fin run
	
	/**
	 * permet de d'ésactiver ou activer l'animation
	 * @param state variable boolean si on veut ou pas l'animaton
	 */
	public void setWantAnimation(boolean state) {
		wantAnimation = state;
		repaint();
	} //fin setWantAnimation

} //fin class
