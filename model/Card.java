package model;

import java.io.Serializable; // Allows object to be saved to a file

public class Card implements Serializable {
    // === Card properties ===
    private String suit;       // e.g., Hearts, Spades
    private String rank;       // e.g., King, 7, Ace
    private int value;         // Numeric value for comparison
    private String imagePath;  // File path to card image

    // === Constructor ===
    public Card(String suit, String rank, int value, String imagePath) {
        this.suit = suit;
        this.rank = rank;
        this.value = value;
        this.imagePath = imagePath;
    }

    // === Getters ===
    public String getSuit() { return suit; }
    public String getRank() { return rank; }
    public int getValue() { return value; }
    public String getImagePath() { return imagePath; }

    // === Setters ===
    public void setSuit(String suit) { this.suit = suit; }
    public void setRank(String rank) { this.rank = rank; }
    public void setValue(int value) { this.value = value; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    // === Display the card as a string ===
    public String toString() {
        return rank + " of " + suit;
    }
}