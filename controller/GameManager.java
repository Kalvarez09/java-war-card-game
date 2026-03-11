package controller;

import model.Card;
import model.ComputerPlayer;
import model.HumanPlayer;
import model.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameManager {
    private final HumanPlayer humanPlayer;
    private final ComputerPlayer computerPlayer;
    private int roundCount;
    private int warLevel = 0;
    private final List<Card> warPile = new ArrayList<>();
    private boolean isInWar = false;

    public GameManager(Player p1, Player p2) {
        this.humanPlayer = (HumanPlayer) p1;
        this.computerPlayer = (ComputerPlayer) p2;
    }
    
    
    
    
    

    public String playRound(Card c1, Card c2) {
        roundCount++;

        if (c1 == null || c2 == null) {
            assignWarPileToRemainingPlayer();
            return "A player ran out of cards!";
        }

        warPile.add(c1);
        warPile.add(c2);
        int total = warPile.size();
        int opponentCards = total / 2;

        if (c1.getValue() > c2.getValue()) {
            humanPlayer.addCards(collectWarPile());
            resetWarState();
            return "Player wins and takes " + opponentCards + " card" + (opponentCards > 1 ? "s" : "");
        } else if (c2.getValue() > c1.getValue()) {
            computerPlayer.addCards(collectWarPile());
            resetWarState();
            return "Computer wins and takes " + opponentCards + " card" + (opponentCards > 1 ? "s" : "");
        } else {
            List<Card> extraCards = drawWarCards();
            if (extraCards.isEmpty()) {
                assignWarPileToRemainingPlayer();
                resetWarState();
                return "Not enough cards to continue war";
            } else {
                warPile.addAll(extraCards);
                warLevel++;
                isInWar = true;
                return warLevelName(warLevel);
            }
        }
    }

    private List<Card> drawWarCards() {
        List<Card> extra = new ArrayList<>();

        // Cada jugador coloca 1 carta boca abajo y 1 visible
        Card hHidden = humanPlayer.hasCards() ? humanPlayer.drawCard() : null;
        Card cHidden = computerPlayer.hasCards() ? computerPlayer.drawCard() : null;
        Card hFaceup = humanPlayer.hasCards() ? humanPlayer.drawCard() : null;
        Card cFaceup = computerPlayer.hasCards() ? computerPlayer.drawCard() : null;

        if (hHidden != null) extra.add(hHidden);
        if (cHidden != null) extra.add(cHidden);
        if (hFaceup != null) extra.add(hFaceup);
        if (cFaceup != null) extra.add(cFaceup);

        return extra;
    }

    private void resetWarState() {
        warLevel = 0;
        isInWar = false;
    }

    private String warLevelName(int level) {
        return switch (level) {
            case 1 -> "War!";
            case 2 -> "Double War!";
            case 3 -> "Triple War!";
            case 4 -> "Quadruple War!";
            default -> level + "x War!";
        };
    }

    private void assignWarPileToRemainingPlayer() {
        if (humanPlayer.hasCards() && !computerPlayer.hasCards()) {
            humanPlayer.addCards(collectWarPile());
        } else if (computerPlayer.hasCards() && !humanPlayer.hasCards()) {
            computerPlayer.addCards(collectWarPile());
        } else {
            Collections.shuffle(warPile);
            int half = warPile.size() / 2;
            humanPlayer.addCards(warPile.subList(0, half).toArray(new Card[0]));
            computerPlayer.addCards(warPile.subList(half, warPile.size()).toArray(new Card[0]));
            warPile.clear();
        }
    }

    private Card[] collectWarPile() {
        Card[] collected = warPile.toArray(new Card[0]);
        warPile.clear();
        return collected;
    }

    public int getAccumulatedVisibleWarCount() {
        return Math.max((warPile.size() / 2) - 1, 0);
    }

    public HumanPlayer getHumanPlayer() {
        return humanPlayer;
    }

    public ComputerPlayer getComputerPlayer() {
        return computerPlayer;
    }

    public int getRoundCount() {
        return roundCount;
    }
    
    //Added setter of RoundCount
    public void setRoundCount(int count) {
        this.roundCount = count;
    }


    public boolean isInWar() {
        return isInWar;
    }
}