package model;

import java.util.Queue;

public class HumanPlayer extends Player {
    public HumanPlayer(User user, Queue<Card> deck) {
        super(user, deck);
    }

    @Override
    public String getType() {
        return "Human";
    }
}
