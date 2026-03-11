package model;

import java.util.Queue;

public class ComputerPlayer extends Player {
    public ComputerPlayer(User user, Queue<Card> deck) {
        super(user, deck);
    }

    @Override
    public String getType() {
        return "Computer";
    }
}
