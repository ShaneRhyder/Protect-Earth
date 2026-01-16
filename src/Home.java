import javax.swing.*;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;

public class Home {
	static final int frmWidth = 1920;
	static final int frmHeight = 1080;
	
	public static void main(String[] a) {
		JFrame frm = new JFrame();
		frm.setLayout(null);
		
		GraphicsEnvironment graphics = GraphicsEnvironment.getLocalGraphicsEnvironment();
	    GraphicsDevice device = graphics.getDefaultScreenDevice();
	    
	    frm.setUndecorated(true);
		frm.setSize(frmWidth, frmHeight);
		frm.setVisible(true);
		frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frm.setLocationRelativeTo(null);
		frm.setResizable(true);
	
		Panel c = new Panel();
		frm.add(c);
		
		frm.repaint();
		frm.revalidate();
	}
}
