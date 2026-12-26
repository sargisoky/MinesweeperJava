package minesweeper;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MyFrame extends JFrame implements MouseListener, Runnable {

	private static final long serialVersionUID = 1L;
	private static int height = 16;
	private static int width = 30;
	private static int bombCount = 99;
	private int k = bombCount % 10;
	private int k1 = k;
	private int numBomb;
	private JPanel bigP = new JPanel();
	private JPanel pnlb = new JPanel();
	private JPanel pn2 = new JPanel();
	private JPanel pn1 = new JPanel();
	private JPanel pn3 = new JPanel();
	private JLabel lb[][] = new JLabel[height][width];
	private JLabel lb1 = new JLabel();
	private JButton button = new JButton();
	private JLabel l11 = new JLabel();
	private JLabel l12 = new JLabel();
	private JLabel l13 = new JLabel();
	private JLabel l31 = new JLabel();
	private JLabel l32 = new JLabel();
	private JLabel l33 = new JLabel();
	private Thread tr;
	private Spot[][] spot = new Spot[height][width];

	public MyFrame() {
		setLayout(new FlowLayout());
		lb1.setIcon(new ImageIcon("images/p.bmp"));
		pn1.setBackground(Color.black);
		pn3.setBackground(Color.black);
		button.setBackground(Color.lightGray);
		button.setPreferredSize(new Dimension(25, 25));
		button.setIcon(new ImageIcon("images/01.jpg"));
		l11.setIcon(new ImageIcon("images/10.jpg"));
		l12.setIcon(new ImageIcon("images/10.jpg"));
		l13.setIcon(new ImageIcon("images/10.jpg"));
		pn1.add(l11);
		pn1.add(l12);
		pn1.add(l13);
		pn2.add(button);
		pn2.setBackground(Color.LIGHT_GRAY);
		pn1.add(l11);
		pn1.add(l12);
		pn1.add(l13);
		l31.setIcon(new ImageIcon("images/10.jpg"));
		l32.setIcon(new ImageIcon("images/9.jpg"));
		l33.setIcon(new ImageIcon("images/9.jpg"));
		pn3.add(l31);
		pn3.add(l32);
		pn3.add(l33);
		add(bigP);
		bigP.setBackground(Color.LIGHT_GRAY);
		bigP.setPreferredSize(new Dimension(480, 40));
		bigP.setLayout(new BorderLayout());
		bigP.add(pn1, BorderLayout.EAST);
		bigP.add(pn2, BorderLayout.CENTER);
		bigP.add(pn3, BorderLayout.WEST);
		button.addMouseListener(this);
		pnlb.setPreferredSize(new Dimension(500, 270));
		pnlb.setLayout(new GridLayout(height, width));
		pnlb.setBackground(Color.GRAY);

		for (int i = 0; i < height; i++) { // datark dashti karucum
			for (int j = 0; j < width; j++) {
				spot[i][j] = new Spot();
				lb[i][j] = new JLabel();
				lb[i][j].setPreferredSize(new Dimension(16, 16));
				lb[i][j].addMouseListener(this);
				lb[i][j].setIcon(new ImageIcon("images/normal.png"));
				pnlb.add(lb[i][j]);
			}
		}

		add(pnlb);
		setSize(485, 350);
		setVisible(true);
		setLocationRelativeTo(null);
		setResizable(false);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		plaseBombs();
		dashtLcnel();
		tr = new Thread(this);
		tr.start();
	}

	void plaseBombs() {
		int length = height * width;
		int t = 0;
		boolean s[] = new boolean[length];

		for (int i = 0; i < length; i++)
			s[i] = false;

		for (int i = 0; i < bombCount; i++) {
			t = (int) (Math.random() * (length - i));
			for (int j = 0; j <= t; j++)
				if (s[j])
					t++;
			s[t] = true;
			spot[t / 30][t % 30].setNumber(-1);
		}
	}

	void dashtLcnel() {
		boolean t;
		for (int i = 0; i < height; i++) {
			for (int j = 0; j < width; j++) {
				numBomb = 0;
				t = false;
				if (spot[i][j].getNumber() != -1) {
					if (j != width - 1) {
						if (spot[i][j + 1].getNumber() == -1) {
							numBomb++;
							t = true;
						}
					}
					if (j != 0) {
						if (spot[i][j - 1].getNumber() == -1) {
							numBomb++;
							t = true;
						}
					}
					if (i != 0) {
						if (spot[i - 1][j].getNumber() == -1) {
							numBomb++;
							t = true;
						}
					}
					if (i != height - 1) {
						if (spot[i + 1][j].getNumber() == -1) {
							numBomb++;
							t = true;
						}
					}
					if (i != height - 1 && j != width - 1)
						if (spot[i + 1][j + 1].getNumber() == -1) {
							numBomb++;
							t = true;
						}
					if (i != 0 && j != 0) {
						if (spot[i - 1][j - 1].getNumber() == -1) {
							numBomb++;
							t = true;
						}
					}
					if (i != 0 && j != width - 1) {
						if (spot[i - 1][j + 1].getNumber() == -1) {
							numBomb++;
							t = true;
						}
					}
					if (i != height - 1 && j != 0) {
						if (spot[i + 1][j - 1].getNumber() == -1) {
							numBomb++;
							t = true;
						}
					}
				}
				if (t)
					spot[i][j].setNumber(numBomb);
			}
		}
	}

	void bacelDasht(int i, int j) {

		lb[i][j].setIcon(new ImageIcon("images/" + spot[i][j].getNumber()
				+ ".gif"));
		spot[i][j].setTest(true);

		if (spot[i][j].getNumber() == 0) {
			if (i != 0 && j != width - 1) {
				spot[i - 1][j + 1].setStatus(true);
				lb[i - 1][j + 1].setIcon(new ImageIcon("images/"
						+ spot[i - 1][j + 1].getNumber() + ".gif"));
				if (!spot[i - 1][j + 1].isTest()
						&& spot[i - 1][j + 1].getNumber() == 0)
					bacelDasht(i - 1, j + 1);
			}
			if (i != 0) {
				spot[i - 1][j].setStatus(true);
				lb[i - 1][j].setIcon(new ImageIcon("images/"
						+ spot[i - 1][j].getNumber() + ".gif"));
				if (!spot[i - 1][j].isTest() && spot[i - 1][j].getNumber() == 0)
					bacelDasht(i - 1, j);
			}
			if (i != 0 && j != 0) {
				spot[i - 1][j - 1].setStatus(true);
				lb[i - 1][j - 1].setIcon(new ImageIcon("images/"
						+ spot[i - 1][j - 1].getNumber() + ".gif"));
				if (!spot[i - 1][j - 1].isTest()
						&& spot[i - 1][j - 1].getNumber() == 0)
					bacelDasht(i - 1, j - 1);
			}
			if (j != width - 1) {
				spot[i][j + 1].setStatus(true);
				lb[i][j + 1].setIcon(new ImageIcon("images/"
						+ spot[i][j + 1].getNumber() + ".gif"));
				if (!spot[i][j + 1].isTest() && spot[i][j + 1].getNumber() == 0) {
					bacelDasht(i, j + 1);
				}
			}
			if (j != 0) {
				spot[i][j - 1].setStatus(true);
				lb[i][j - 1].setIcon(new ImageIcon("images/"
						+ spot[i][j - 1].getNumber() + ".gif"));
				if (!spot[i][j - 1].isTest() && spot[i][j - 1].getNumber() == 0)
					bacelDasht(i, j - 1);
			}

			if (i != height - 1) {
				spot[i + 1][j].setStatus(true);
				lb[i + 1][j].setIcon(new ImageIcon("images/"
						+ spot[i + 1][j].getNumber() + ".gif"));
				if (!spot[i + 1][j].isTest() && spot[i + 1][j].getNumber() == 0)
					bacelDasht(i + 1, j);
			}
			if (i != height - 1 && j != width - 1) {
				spot[i + 1][j + 1].setStatus(true);
				lb[i + 1][j + 1].setIcon(new ImageIcon("images/"
						+ spot[i + 1][j + 1].getNumber() + ".gif"));
				if (!spot[i + 1][j + 1].isTest()
						&& spot[i + 1][j + 1].getNumber() == 0)
					bacelDasht(i + 1, j + 1);
			}
			if (i != height - 1 && j != 0) {
				spot[i + 1][j - 1].setStatus(true);
				lb[i + 1][j - 1].setIcon(new ImageIcon("images/"
						+ spot[i + 1][j - 1].getNumber() + ".gif"));
				if (!spot[i + 1][j - 1].isTest()
						&& spot[i + 1][j - 1].getNumber() == 0)
					bacelDasht(i + 1, j - 1);
			}

		}

	}

	@Override
	public void mouseEntered(MouseEvent arg0) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseExited(MouseEvent arg0) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseReleased(MouseEvent e) {

		for (int i = 0; i < height; i++) {
			for (int j = 0; j < width; j++)
				spot[i][j].setTest(false);
		}

		if (e.getButton() == 1) {
			// button.setIcon(new ImageIcon("images/11.jpg"));

			for (int i = 0; i < height; i++) {
				for (int j = 0; j < width; j++) {
					if (e.getSource() == lb[i][j] && !spot[i][j].isFlag()) {
						if (spot[i][j].getNumber() != -1) {
							bacelDasht(i, j);
						}
						// game over
						else {
							for (int m = 0; m < height; m++) {
								for (int n = 0; n < width; n++) {
									lb[m][n].removeMouseListener(this);
									if (spot[m][n].getNumber() == -1) {
										lb[m][n].setIcon(new ImageIcon(
												"images/bomb.png"));
										tr.stop();
									}
								}
							}
						}
					}
				}
			}
		}

		if (e.getButton() == 3) {
			System.out.println(k);
			boolean t = true;
			for (int i = 0; i < height && t; i++) {
				for (int j = 0; j < width && t; j++) {
					if (e.getSource() == lb[i][j]) {
						if (!spot[i][j].isStatus() && !spot[i][j].isFlag()) {
							spot[i][j].setFlag(true);
							lb[i][j].setIcon(new ImageIcon("images/flag.png"));
							k--;
							if (k != 0) {
								l33.setIcon(new ImageIcon("images/" + k	+ ".jpg"));
							}else{
								k = bombCount%10 + 1;
								k1--;
								l33.setIcon(new ImageIcon("images/" + k + ".jpg"));
								l32.setIcon(new ImageIcon("images/" + k1 + ".jpg"));

							}
							t = false;
						} else {
							if (!spot[i][j].isStatus()) {
								spot[i][j].setFlag(false);
								lb[i][j].setIcon(new ImageIcon(
										"images/normal.png"));
							}
						}
					}

				}
			}
		}
	}

	@Override
	public void mousePressed(MouseEvent arg0) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseClicked(MouseEvent e) {
		if (e.getSource() == button) {
			new MyFrame();
			dispose();
		}
	}

	@Override
	public void run() {
		for (int ii = 1; ii <= 10; ii++) {
			for (int j = 1; j <= 10; j++) {
				int i;
				for (i = 1; i <= 10; i++) {
					try {
						Thread.sleep(1000);
						l13.setIcon(new ImageIcon("images/" + i + ".jpg"));
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				l12.setIcon(new ImageIcon("images/" + j + ".jpg"));

			}
			l11.setIcon(new ImageIcon("images/" + ii + ".jpg"));

		}
	}
}
