package model;

import java.util.*;

public class Deck {
    private List<Card> cards;

    public Deck() {
        cards = new ArrayList<>();
        String[] suits = {"C", "D", "H", "S"};
        String[] suitNames = {"Clubs", "Diamonds", "Hearts", "Spades"};

        for (int i = 1; i <= 13; i++) {
            for (int s = 0; s < suits.length; s++) {
                String rank;
                int value;

                if (i == 1) {
                    rank = "Ace";
                    value = 14;
                } else if (i == 11) {
                    rank = "Jack";
                    value = 11;
                } else if (i == 12) {
                    rank = "Queen";
                    value = 12;
                } else if (i == 13) {
                    rank = "King";
                    value = 13;
                } else {
                    rank = String.valueOf(i);
                    value = i;
                }

                String imgPath = "cards/" + i + suits[s] + ".png";
                cards.add(new Card(suitNames[s], rank, value, imgPath));
            }
        }

        // Añadir los Jokers
        cards.add(new Card("Joker", "Black Joker", 15, "cards/JkrBlk.png"));
        cards.add(new Card("Joker", "Red Joker", 15, "cards/JkrRed.png"));

        Collections.shuffle(cards);
    }

    public List<Card> dealHalfDeck() {
        List<Card> half = new ArrayList<>(cards.subList(0, 27));
        cards = new ArrayList<>(cards.subList(27, cards.size()));
        return half;
    }
}
