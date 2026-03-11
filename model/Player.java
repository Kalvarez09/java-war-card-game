package model;

import java.io.Serializable;
import java.util.Queue;

public abstract class Player implements Serializable {
    private User user;
    private Queue<Card> deck;

    public Player(User user, Queue<Card> deck) {
        this.user = user;
        this.deck = deck;
    }

    public Card drawCard() {
        return deck.poll();
    }

    public void addCards(Card... cards) {
        for (Card c : cards) {
            deck.add(c);
        }
    }

    public boolean hasCards() {
        return !deck.isEmpty();
    }

    public int getCardCount() {
        return deck.size();
    }

    public String getName() {
        return user.getName();
    }

    public Queue<Card> getDeck() {
        return deck;
    }

    public abstract String getType();
}
