package view;

import controller.GameManager;
import model.Card;
import model.Player;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class GamePanel extends JPanel {
	
    private Player player1;
    private Player player2;
    private Card card1;
    private Card card2;
    private String roundResult;
    private BufferedImage backgroundImage;
    private GameManager gameManager;

    public GamePanel(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        setPreferredSize(new Dimension(800, 600));
        setLayout(null);
        
        try {
            URL url = getClass().getResource("/pictures/board.jpg");
            if (url != null) {
                backgroundImage = ImageIO.read(url);
            } else {
                System.out.println(" Background image not found: /pictures/board.jpg");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    
    
    }
    
        
    public void setGameManager(GameManager manager) {
        this.gameManager = manager;
    }

    public void setCards(Card c1, Card c2, String result) {
        this.card1 = c1;
        this.card2 = c2;
        this.roundResult = result;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        } else {
            g.setColor(Color.GREEN.darker());
            g.fillRect(0, 0, getWidth(), getHeight());
        }

        g.setFont(new Font("Arial", Font.BOLD, 26));
        g.setColor(Color.WHITE);
        g.drawString("Player", 150, 180);
        g.drawString("Computer", 520, 180);

        if (card1 != null) drawCard(g, card1, 150, 200);
        if (card2 != null) drawCard(g, card2, 520, 200);

        if (gameManager != null && gameManager.isInWar()) {
            int extras = gameManager.getAccumulatedVisibleWarCount();
            if (extras > 0) {
                g.setFont(new Font("Arial", Font.BOLD, 20));
                g.setColor(Color.YELLOW);
                g.drawString("+ " + extras, 150 + 140, 220);
                g.drawString("+ " + extras, 520 + 140, 220);
            }
        }

        if (roundResult != null) {
            g.setFont(new Font("Arial", Font.BOLD, 28));
            g.setColor(Color.BLACK);
            FontMetrics fm = g.getFontMetrics();
            int textWidth = fm.stringWidth(roundResult);
            g.drawString(roundResult, (getWidth() - textWidth) / 2, 80);
        }

        g.setFont(new Font("Arial", Font.BOLD, 22));
        g.setColor(Color.YELLOW);
        g.drawString("Cards left: " + player1.getCardCount(), 150, 450);
        g.drawString("Cards left: " + player2.getCardCount(), 520, 450);
    }

    private void drawCard(Graphics g, Card card, int x, int y) {
        try {
            URL url = getClass().getResource("/" + card.getImagePath());
            if (url != null) {
                BufferedImage img = ImageIO.read(url);
                if (img != null) {
                    Image scaled = img.getScaledInstance(130, 200, Image.SCALE_SMOOTH);
                    g.drawImage(scaled, x, y, this);
                    g.setColor(Color.RED);
                    g.drawRect(x, y, 130, 200);
                } else {
                    drawMissingCard(g, x, y);
                }
            } else {
                drawMissingCard(g, x, y);
            }
        } catch (IOException e) {
            e.printStackTrace();
            drawMissingCard(g, x, y);
        }
    }

    private void drawMissingCard(Graphics g, int x, int y) {
        g.setColor(Color.RED);
        g.drawRect(x, y, 130, 200);
        g.drawString("Image Missing", x + 10, y + 100);
    }
}