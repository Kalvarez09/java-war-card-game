package view;

import controller.GameManager;
import controller.SaveManager;
import controller.SaveManager.PlayerData;
import model.*;
import utils.SoundPlayer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;


//Attributes of the class
public class MainFrame extends JFrame {
    private GameManager gameManager;
    private GamePanel gamePanel;
    private StatusPanel statusPanel;
    private SoundPlayer soundPlayer = new SoundPlayer();
    private volatile boolean autoPlayRunning = false;
    private boolean stoppedManually = false;

    
    
 // Constructor: when a MainFrame window is created, it sets the title, size, layout, menu, game logic, sound, and makes the window visible.
    public MainFrame() {
        setTitle("War Card Game");
        setSize(800, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        setJMenuBar(createMenuBar());
        setupGame();
        soundPlayer.playBackground();
        setVisible(true);
    }

    
    //This method prepares everything needed to start the War Card Game.
    private void setupGame() {
        Deck deck = new Deck();
        
        //Splits the deck into two halves and each halve is stored in a list of cards
        List<Card> half1 = deck.dealHalfDeck();
        List<Card> half2 = deck.dealHalfDeck();

        //Converts the List into a Queue, to draw the cards from the front and add cards to the back
        Queue<Card> deck1 = new LinkedList<>(half1);
        Queue<Card> deck2 = new LinkedList<>(half2);

        //Creates two players, each player is given a name,ID, and their deck
        HumanPlayer player1 = new HumanPlayer(new User("Player", "1"), deck1);
        ComputerPlayer player2 = new ComputerPlayer(new User("Computer", "2"), deck2);

        //Creates the game controller, gameManager will handle the logic
        gameManager = new GameManager(player1, player2);
        
        //This creates tha part of the screen that shows the cards of both players
        gamePanel = new GamePanel(player1, player2);
        //This connects the gamePanel to the game logic
        gamePanel.setGameManager(gameManager);
        
        //This creates the part of the screen that shows the round number
        statusPanel = new StatusPanel();
        
        //This tells the statusPanel to show the current round the player is playing
        statusPanel.updateStatus(gameManager);

        

        //This adds the buttons to the screen
        setupControls();
    }

    //This method creates the menu bar at the top of the window
    private JMenuBar createMenuBar() {
    	
    	//Creates the main menu bar 
        JMenuBar menuBar = new JMenuBar();
        
        //Creates a menu button named File in the menu bar
        JMenu fileMenu = new JMenu("File");

        //creates a menu option under the file menu
        JMenuItem newGameItem = new JMenuItem("New");
        
        //we add the action listener so if the player press the new button inside file it will restart the game by calling restartgame 
        newGameItem.addActionListener(e -> restartGame());

        //creates another menu option called Save, it is to save the game
        JMenuItem saveItem = new JMenuItem("Save");
        
        //we add the action listener so if the player press it will save the game
        saveItem.addActionListener(e -> {
        	
        	//opens a file picker so the user can choose where to save the game
            JFileChooser chooser = new JFileChooser();
            
            
            //this line opens the save dialog and stores the users choice
            int result = chooser.showSaveDialog(this);
            
            //checks if the user clicked save
            if (result == JFileChooser.APPROVE_OPTION) {
            	
            	//gets the file this user picked by the getSelectedFile method
                File saveFile = chooser.getSelectedFile();
                
                //creates a new savemanager to handle saving the game data 
                SaveManager sm = new SaveManager();
                
                //tries to save the game by passing the human and computer player and the file path where the user wants to store the game
                try {
                    sm.saveGame(gameManager.getHumanPlayer(), gameManager.getComputerPlayer(), result, saveFile.getAbsolutePath());
                    
                   //if it works it will show a message saying it saved
                    JOptionPane.showMessageDialog(this, "Game saved successfully.");
                    
                    //if it fails to save
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Failed to save: " + ex.getMessage());
                }
            }
        });
        
        //creates a button in the menu bar called Open
        JMenuItem loadItem = new JMenuItem("Open");
        //we add an action listener so if the user press open it will open the saved file
        loadItem.addActionListener(e -> {
        	//opens a file picker window so the user can choose a saved game file
            JFileChooser chooser = new JFileChooser();
            //if ths user sekects a file and clicks open the resukt will be approved
            int result = chooser.showOpenDialog(this);
            
           // if the user click open then...
            if (result == JFileChooser.APPROVE_OPTION) {
            	//gets the file the user selected
                File openFile = chooser.getSelectedFile();
                //creates a ijfedijfpeijroi43weur08943u5-983759843435-943984985948594598495849589475947985749857947954
                SaveManager sm = new SaveManager();
                
                try {
                	//loads the game from the file, load game reads the file and returns the saved players and round
                    PlayerData data = sm.loadGame(openFile.getAbsolutePath());
                    //creates a new game using the saved players from the file
                    gameManager = new GameManager(data.humanPlayer, data.computerPlayer);
                    
                    //creates the card display panel using the players file 
                    gamePanel = new GamePanel(data.humanPlayer, data.computerPlayer);
                    //connects it to the game logic
                    gamePanel.setGameManager(gameManager);
                    //set up the buttons
                    setupControls();
                    
                    //show a message if loaded
                    JOptionPane.showMessageDialog(this, "Game loaded successfully.");
                    //shows a message if not loaded
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Failed to load: " + ex.getMessage());
                }
            }
        });

        
        //adds three options to the file menu
        fileMenu.add(newGameItem);
        fileMenu.add(saveItem);
        fileMenu.add(loadItem);
        menuBar.add(fileMenu);
        return menuBar;
        //sends the finished menu bar back to the main program
    }

    private void setupControls() {
        JButton playButton = new JButton("Play Round");
        playButton.setPreferredSize(new Dimension(120, 35));
        playButton.addActionListener(this::playOneRound);

        JButton autoPlayButton = new JButton("Fast Auto Play");
        autoPlayButton.setPreferredSize(new Dimension(140, 35));

        JButton restartButton = new JButton("Restart Game");
        restartButton.setPreferredSize(new Dimension(140, 35));
        restartButton.addActionListener(e -> restartGame());

        JButton stopAutoPlayButton = new JButton("Stop");
        stopAutoPlayButton.setPreferredSize(new Dimension(100, 35));
        stopAutoPlayButton.setEnabled(false);

        autoPlayButton.addActionListener((ActionEvent e) -> {
            autoPlayButton.setEnabled(false);
            stopAutoPlayButton.setEnabled(true);
            autoPlayRunning = true;
            stoppedManually = false; 

            new Thread(() -> {
                int sameStateCount = 0;
                int prevHumanCards = -1;
                int prevComputerCards = -1;

                while (autoPlayRunning &&
                        gameManager.getHumanPlayer().hasCards() &&
                        gameManager.getComputerPlayer().hasCards()) {

                    int currentHumanCards = gameManager.getHumanPlayer().getCardCount();
                    int currentComputerCards = gameManager.getComputerPlayer().getCardCount();

                    if (currentHumanCards == prevHumanCards && currentComputerCards == prevComputerCards) {
                        sameStateCount++;
                    } else {
                        sameStateCount = 0;
                    }

                    if (sameStateCount >= 100) {
                        System.out.println("Stalemate detected. Ending auto-play.");
                        break;
                    }

                    prevHumanCards = currentHumanCards;
                    prevComputerCards = currentComputerCards;

                    Card c1 = gameManager.getHumanPlayer().drawCard();
                    Card c2 = gameManager.getComputerPlayer().drawCard();
                    String result = gameManager.playRound(c1, c2);
                    gamePanel.setCards(c1, c2, result);

                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException ignored) {}
                }

                SwingUtilities.invokeLater(() ->{
                    if (!stoppedManually) {
                        JOptionPane.showMessageDialog(this, getWinnerMessage(), "Info", JOptionPane.INFORMATION_MESSAGE);
                    }

                    autoPlayButton.setEnabled(true);
                    stopAutoPlayButton.setEnabled(false);
                });
            }).start();
        });

        stopAutoPlayButton.addActionListener((ActionEvent e) -> {
            stoppedManually = true; 
            autoPlayRunning = false;
            stopAutoPlayButton.setEnabled(false);
            JOptionPane.showMessageDialog(this, "Auto Play Stopped", "Info", JOptionPane.INFORMATION_MESSAGE);
        });

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        controlPanel.add(playButton);
        controlPanel.add(autoPlayButton);
        controlPanel.add(restartButton);
        controlPanel.add(stopAutoPlayButton);

        getContentPane().removeAll();
        add(gamePanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
        add(statusPanel, BorderLayout.NORTH);
        revalidate();
        repaint();
    }

    private void playOneRound(ActionEvent e) {
        if (gameManager.getHumanPlayer().hasCards() && gameManager.getComputerPlayer().hasCards()) {
            Card c1 = gameManager.getHumanPlayer().drawCard();
            Card c2 = gameManager.getComputerPlayer().drawCard();
            String result = gameManager.playRound(c1, c2);
            gamePanel.setCards(c1, c2, result);
           
            statusPanel.updateStatus(gameManager);

        } else {
        	JOptionPane.showMessageDialog(this, getWinnerMessage(), "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void restartGame() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to restart?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            setupGame();
        }
    }
    private String getWinnerMessage() {
        int playerCards = gameManager.getHumanPlayer().getCardCount();
        int computerCards = gameManager.getComputerPlayer().getCardCount();

        if (playerCards > computerCards) {
            return "Game Over! \nWinner: Player";
        } else if (computerCards > playerCards) {
            return "Game Over! \nWinner: Computer";
        } else {
            return "Game Over! \nit's a tie";
        }
    }

}