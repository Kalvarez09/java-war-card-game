package controller;

// Import the classes needed for saving/loading and working with files
import model.HumanPlayer;
import model.ComputerPlayer;

import java.io.*;

/**
 * SaveManager is responsible for saving and loading game progress
 * by serializing and deserializing player objects.
 */
public class SaveManager {

    /**
     * Saves the current game state by writing the two player objects
     * to a file using object serialization.
     *
     * @param human    the human player to save
     * @param computer the computer player to save
     * @param filename the full path of the file to save to
     * @throws IOException if an I/O error occurs during saving
     */
	
	//changed the method, added int roundCount
	public void saveGame(HumanPlayer human, ComputerPlayer computer, int roundCount, String filename) throws IOException {
        // Use try-with-resources to ensure the output stream is closed automatically
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            // Write the human player object to the file
            out.writeObject(human);
            // Write the computer player object to the file
            out.writeObject(computer);
            out.writeInt(roundCount); 
        }
    }

    /**
     * Loads a saved game from a file by reading two serialized player objects.
     *
     * @param filename the full path of the file to load from
     * @return a PlayerData object containing the human and computer players
     * @throws IOException            if an I/O error occurs during loading
     * @throws ClassNotFoundException if the class definitions are not found
     */
    public PlayerData loadGame(String filename) throws IOException, ClassNotFoundException {
        // Use try-with-resources to automatically close the input stream
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            // Read and cast the human player object from the file
            HumanPlayer human = (HumanPlayer) in.readObject();
            // Read and cast the computer player object from the file
            ComputerPlayer computer = (ComputerPlayer) in.readObject();
            //added this
            int roundCount = in.readInt();
            
            // Return both players wrapped in a helper object and ROUND
            //added roundCount
            return new PlayerData(human, computer, roundCount);
        }
    }

    /**
     * PlayerData is a simple container class that holds both players
     * after loading them from a file.
     */
    public static class PlayerData {
        public final HumanPlayer humanPlayer;
        public final ComputerPlayer computerPlayer;
        //added int round
        public final int round;
		public int roundCount;

        /**
         * Constructs a PlayerData object with two players.
         *
         * @param humanPlayer    the human player
         * @param computerPlayer the computer player
         */
        
        //added int round
        public PlayerData(HumanPlayer humanPlayer, ComputerPlayer computerPlayer, int round) {
            this.humanPlayer = humanPlayer;
            this.computerPlayer = computerPlayer;
            this.round = round;

        }
    }
}