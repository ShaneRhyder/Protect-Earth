import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Panel extends JPanel {
	Random rand = new Random();
	static final int frmWidth = 1920;
	static final int frmHeight = 1080;
    static final int xEarth = 905;
    static final int yEarth = 485;
    static final int sizeEarth = 110;
    static int xCursor = 935;
    static int yCursor = 1250;
    static final int sizeCursor = 1;
    static boolean earthVisible = true;
    static final int asteroidSize = 70;
    static double speed = 5;
    int[][] coordinates = new int[4][2];
    int[] xVelocity = new int[4];
    int[] yVelocity = new int[4];
    int time = 60;
    int playerScore = 0;
    int highScore = 0;
    int earthHealth = 3;
    String minutes = "01:";
    String seconds = "00";
    boolean gamePaused = true;
    JPanel[] asteroids = new JPanel[4];
    JPanel[] lives = new JPanel[3];
    JLabel[] asteroidImage = new JLabel[4];
    JLabel[] livesImage = new JLabel[3];
    
    private void spawnAsteroids() {
		coordinates[0][0] = rand.nextInt(frmWidth - asteroidSize);
		coordinates[0][1] = -asteroidSize;

		coordinates[1][0] = rand.nextInt(frmWidth - asteroidSize);
		coordinates[1][1] = frmHeight - asteroidSize;

		coordinates[2][0] = frmWidth;
		coordinates[2][1] = rand.nextInt(frmHeight - asteroidSize);
	
		coordinates[3][0] = -asteroidSize;
		coordinates[3][1] = rand.nextInt(frmHeight - asteroidSize);
	}
    
    private void resetAsteroids(int index) {
    	if(index == 0) {
    		coordinates[0][0] = rand.nextInt(frmWidth - asteroidSize);
    		coordinates[0][1] = -asteroidSize;
    	} else if(index == 1) {
    		coordinates[1][0] = rand.nextInt(frmWidth - asteroidSize);
    		coordinates[1][1] = frmHeight - asteroidSize;
    	} else if(index == 2) {
    		coordinates[2][0] = frmWidth;
    		coordinates[2][1] = rand.nextInt(frmHeight - asteroidSize);
    	} else if(index == 3) {
    		coordinates[3][0] = -asteroidSize;
    		coordinates[3][1] = rand.nextInt(frmHeight - asteroidSize);
    	}
	}
   
	public Panel() {
		this.setLayout(null);
		this.setBounds(0, 0, frmWidth, frmHeight);
		this.setBackground(Color.BLACK);
		
		JLabel lbl = new JLabel();
		lbl.setSize(1920, 1080);
		lbl.setVisible(true);
		
		ImageIcon image = new ImageIcon("spaceBackground.png");
		lbl.setIcon(image);

		JLabel timerLbl = new JLabel("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + minutes + seconds + "</span></b></html>", SwingConstants.CENTER);
		timerLbl.setBounds(910, 0, 100, 50);
		timerLbl.setForeground(Color.WHITE);
		
		JLabel points = new JLabel("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + "Score: " + playerScore + " pts" + "</span></b></html>", SwingConstants.LEFT);
		points.setBounds(0, 0, 310, 50);
		points.setForeground(Color.WHITE);
		
		JLabel displayScore = new JLabel("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + "Score: " + playerScore + " pts" + "</span></b></html>", SwingConstants.CENTER);
		displayScore.setBounds(805, 485, 310, 50);
		displayScore.setForeground(Color.WHITE);
		displayScore.setVisible(false);
		
		JLabel newHighScore = new JLabel("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + "Highscore: " + highScore + " pts" + "</span></b></html>", SwingConstants.RIGHT);
		newHighScore.setBounds(1610, 0, 310, 50);
		newHighScore.setForeground(Color.WHITE);
		
		JLabel displayHighScore = new JLabel("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + "Highscore: " + highScore + " pts" + "</span></b></html>", SwingConstants.CENTER);
		displayHighScore.setBounds(805, 515, 310, 50);
		displayHighScore.setForeground(Color.WHITE);
		displayHighScore.setVisible(false);
		
		JPanel earth = new JPanel();
		earth.setLayout(null);
		earth.setBackground(Color.BLUE);
		earth.setBounds(xEarth, yEarth, sizeEarth, sizeEarth);
		earth.setOpaque(false);
		
		JLabel lbl1 = new JLabel();
		lbl1.setSize(110, 110);
		lbl1.setVisible(true);
		
		ImageIcon image1 = new ImageIcon("earth.png");
		lbl1.setIcon(image1);
		
		earth.add(lbl1);
		
		JPanel cursor = new JPanel();
		cursor.setBackground(Color.GREEN);
		cursor.setBounds(xCursor, yCursor, sizeCursor, sizeCursor);
		cursor.setOpaque(false);
 		
		JLabel gameOver = new JLabel("<html><b><span style='font-size: 50px; font-family: Pixeboy;'>" + "GAME OVER" + "</span></b></html>", SwingConstants.CENTER);
		gameOver.setBounds(785, 400, 350, 120);
		gameOver.setForeground(Color.WHITE);
		gameOver.setVisible(false);
		
		this.add(gameOver);
		this.add(cursor);
		this.add(earth);
		this.add(timerLbl);
		this.add(points);
		this.add(displayScore);
		this.add(newHighScore);
		this.add(displayHighScore);
		
		for(int i = 0; i < 4; i++) {
            asteroids[i] = new JPanel();
            asteroids[i].setBackground(Color.RED);
            asteroids[i].setBounds(coordinates[i][0], coordinates[i][1], asteroidSize, asteroidSize);
            this.add(asteroids[i]);
            
            asteroidImage[i] = new JLabel();
            asteroidImage[i].setSize(asteroidSize, asteroidSize);
            asteroidImage[i].setVisible(true);
            
            ImageIcon image2 = new ImageIcon("asteroid.png");
    		asteroidImage[i].setIcon(image2);
    		asteroids[i].add(asteroidImage[i]);
    		
    		asteroids[i].setOpaque(false);
    		
    		if(gamePaused) {
    			asteroids[i].setVisible(false);
    		}
        }
		
		for(int i = 0; i < 3; i++) {
            lives[i] = new JPanel();
            lives[i].setBackground(Color.RED);
            lives[i].setBounds(0 +(50*i), 1020, 60, 60);
            this.add(lives[i]);
            
            livesImage[i] = new JLabel();
            livesImage[i].setSize(50, 50);
            livesImage[i].setVisible(true);
            
            ImageIcon image3 = new ImageIcon("lives.png");
    		livesImage[i].setIcon(image3);
    		lives[i].add(livesImage[i]);
    		
    		lives[i].setOpaque(false);
    		
    		if(gamePaused) {
    			lives[i].setVisible(true);
    		}
        }
		
		spawnAsteroids();
		
		this.addMouseListener(new MouseAdapter() {
			public void mousePressed(MouseEvent e) {
				xCursor = e.getX() - sizeCursor/2;
                yCursor = e.getY() - sizeCursor/2;
                cursor.setBounds(xCursor, yCursor, sizeCursor, sizeCursor);
                repaint();
			}
		});
		
		this.addMouseListener(new MouseAdapter() {
			public void mouseReleased(MouseEvent e) {
                yCursor = 1250;
                cursor.setBounds(xCursor, yCursor, sizeCursor, sizeCursor);
                repaint();
			}
		});
		
		for(int i = 0; i < 4; i++) {
			if(coordinates[i][0] <= xEarth) {
				xVelocity[i] = 1;
			} else {
				xVelocity[i] = -1;
			}
			
			if(coordinates[i][1] <= yEarth) {
				yVelocity[i] = 1;
			} else {
				yVelocity[i] = -1;
			}
		}
		
		Timer t = new Timer(1000/60, e -> {
			for(int i = 0; i < 4; i++) {
				coordinates[i][0] += xVelocity[i]*speed;
				coordinates[i][1] += yVelocity[i]*speed;
				
				if((coordinates[i][0] >= xEarth - asteroidSize && coordinates[i][0] <= xEarth + sizeEarth) &&
				    (coordinates[i][1] >= yEarth - asteroidSize && coordinates[i][1] <= yEarth + sizeEarth)) {
					earthHealth--;
					resetAsteroids(i);
					
					if(earthHealth < 3) {
						lives[2].setVisible(false);
					} 
					
					if(earthHealth < 2) {
						lives[1].setVisible(false);
					} 
					
					if(earthHealth < 1) {
						lives[0].setVisible(false);
					}
					
					if(earthHealth <= 0) {
						earth.setVisible(false);
			            earthVisible = false;
					}
		        }

				if(coordinates[i][0] <= -asteroidSize - 10 || coordinates[i][0] >= frmWidth) {
					xVelocity[i] *= -1;
				}

				if(coordinates[i][1] <= -asteroidSize - 10 || coordinates[i][1] >= frmHeight) {
					yVelocity[i] *= -1;
				}

				if (coordinates[i][0] < xCursor + sizeCursor &&
	                    coordinates[i][0] + asteroidSize > xCursor &&
	                    coordinates[i][1] < yCursor + sizeCursor &&
	                    coordinates[i][1] + asteroidSize > yCursor) {
						speed+= 0.2;
						playerScore += 50;
						points.setText("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + "Score: " + playerScore + " pts" + "</span></b></html>");
	                    resetAsteroids(i);
				}
				
				asteroids[i].setBounds(coordinates[i][0], coordinates[i][1], asteroidSize, asteroidSize);
			}
			
			repaint();
		});
		
		Timer clock = new Timer(1000, e -> {
			time--;
			if(time < 60) {
				minutes = "00:";
				seconds = Integer.toString(time);
				
				timerLbl.setText("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + minutes + seconds + "</span></b></html>");
				
				if(time < 10) {
					timerLbl.setText("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + minutes + "0" + seconds + "</span></b></html>");
				}
				timerLbl.repaint();
				
				if(time <= 0) {
					t.stop();
					((Timer) e.getSource()).stop();
					
					for(int i = 0; i < 4; i++) {
						asteroids[i].setVisible(false);
					}
					
					timerLbl.setVisible(false);
					points.setVisible(false);
					
					if(playerScore > highScore) {
						highScore = playerScore;
						newHighScore.setText("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + "Highscore: " + highScore + " pts" + "</span></b></html>");
					}
					
					newHighScore.setVisible(false);
					displayScore.setText("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + "Score: " + playerScore + " pts" + "</span></b></html>");
					displayHighScore.setText("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + "Highscore: " + highScore + " pts" + "</span></b></html>");
					displayScore.setVisible(true);
					displayHighScore.setVisible(true);
					earth.setVisible(false);
					gameOver.setText("<html><b><span style='font-size: 50px; font-family: Pixeboy;'>" + "YOU WIN!" + "</span></b></html>");
					gameOver.setVisible(true);
				}
			}
		});
		
		Timer stopT = new Timer(1000/60, e -> {
			if(time <= 0) {
				clock.stop();
			}
			
			if(!earthVisible) {
				t.stop();
				clock.stop();
				((Timer) e.getSource()).stop();
				
				for(int i = 0; i < 4; i++) {
					asteroids[i].setVisible(false);
				}
				
				timerLbl.setVisible(false);
				points.setVisible(false);
				newHighScore.setVisible(false);
				
				if(playerScore > highScore) {
					highScore = playerScore;
					newHighScore.setText("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + "Highscore: " + highScore + " pts" + "</span></b></html>");
				}
				
				displayScore.setText("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + "Score: " + playerScore + " pts" + "</span></b></html>");
				displayHighScore.setText("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + "Highscore: " + highScore + " pts" + "</span></b></html>");
				displayScore.setVisible(true);
				displayHighScore.setVisible(true);
				gameOver.setVisible(true);
			}
		});
		
		
		
		JLabel start = new JLabel("<html><b><span style='font-size: 16px; font-family: Pixeboy;'>" + "Start" + "</span></b></html>", SwingConstants.RIGHT);
		start.setBounds(1700, 1060, 70, 20);
		start.setForeground(Color.GREEN);
		this.add(start);
		
		start.addMouseListener(new MouseAdapter() {
			public void mousePressed(MouseEvent e) {
				if(earthVisible) {
					if(gamePaused) {
						start.setText("<html><b><span style='font-size: 16px; font-family: Pixeboy;'>" + "Pause" + "</span></b></html>");
						t.start();
						stopT.start();
						clock.start();
						gamePaused = false;
						
						for(int i = 0; i < 4; i++) {
							asteroids[i].setVisible(true);
						}

					} else {
						start.setText("<html><b><span style='font-size: 16px; font-family: Pixeboy;'>" + "Start" + "</span></b></html>");
						t.stop();
						stopT.stop();
						clock.stop();
						gamePaused = true;
					}
				}
			}
		});
		
		JLabel restart = new JLabel("<html><b><span style='font-size: 16px; font-family: Pixeboy;'>" + "Restart" + "</span></b></html>", SwingConstants.RIGHT);
		restart.setBounds(1785, 1060, 75, 20);
		restart.setForeground(Color.YELLOW);
		this.add(restart);
		
		restart.addMouseListener(new MouseAdapter() {
			public void mousePressed(MouseEvent e) {
				earth.setVisible(true);
				earthVisible = true;
				spawnAsteroids();
				t.start();
				stopT.start();
				clock.restart();
				speed = 5;
				start.setText("<html><b><span style='font-size: 16px; font-family: Pixeboy;'>" + "Pause" + "</span></b></html>");
				gamePaused = false;
				displayHighScore.setVisible(false);
				displayScore.setVisible(false);
				gameOver.setVisible(false);
				gameOver.setText("<html><b><span style='font-size: 50px; font-family: Pixeboy;'>" + "GAME OVER" + "</span></b></html>");
				for(int i = 0; i < 4; i++) {
					asteroids[i].setVisible(true);
				}
				
				time = 60;
				timerLbl.setText("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + "1:00" + "</span></b></html>");
				
				playerScore = 0;
				points.setText("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + "Score: " +playerScore + " pts" + "</span></b></html>");
				
				points.setVisible(true);
				timerLbl.setVisible(true);
				newHighScore.setVisible(true);
				
				newHighScore.setText("<html><b><span style='font-size: 25px; font-family: Pixeboy;'>" + "Highscore: " + highScore + " pts" + "</span></b></html>");
				newHighScore.setBounds(1610, 0, 310, 50);
				points.setBounds(0, 0, 310, 50);
				
				earthHealth = 3;
				
				for(int i = 0; i < 3; i++) {
					lives[i].setVisible(true);
				}
			}
		});
		
		JLabel exit = new JLabel("<html><b><span style='font-size: 16px; font-family: Pixeboy;'>" + "Exit" + "</span></b></html>", SwingConstants.RIGHT);
		exit.setBounds(1850, 1060, 70, 20);
		exit.setForeground(Color.RED);
		this.add(exit);
		
		exit.addMouseListener(new MouseAdapter () {
			public void mousePressed(MouseEvent e) {
				System.exit(0);
			}
		});
		
		this.add(lbl);
	}
}
