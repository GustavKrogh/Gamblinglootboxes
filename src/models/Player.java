package models;

import exceptions.NegativeAmountException;
import exceptions.NotEnoughCreditsException;

public class Player {
    private String username;
    private int credits;

    public Player(String username, int credits) {
        this.username = username;
        this.credits = credits;
    }

    public String getUsername() {
        return username;
    }

    public int getCredits() {
        return credits;
    }

    public void addCredits(int amount) {
        if (amount < 0) {
            throw new NegativeAmountException("Du kan ikke tilføje negative credits!");
        }
        credits += amount;
        System.out.println(username + " har fået " + amount + " credits. Nye credits: " + credits);
    }

    public void openCrate(LootCrate crate) throws NotEnoughCreditsException {
        if (credits < crate.getPrice()) {
            throw new NotEnoughCreditsException("Ikke nok credits til at åbne crate: " + crate.getId());
        }
        credits -= crate.getPrice();
        System.out.println(username + " åbnede crate '" + crate.getId() + "'. Tilbageværende credits: " + credits);
    }

    @Override
    public String toString() {
        return "Player{" +
                "username='" + username + '\'' +
                ", credits=" + credits +
                '}';
    }
}
