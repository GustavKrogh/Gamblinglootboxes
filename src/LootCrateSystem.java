import exceptions.*;
import models.*;

import java.util.*;

import static jdk.javadoc.internal.doclets.formats.html.markup.HtmlStyles.exceptions;

public class Main {

    private static Map<String, Player> players = new HashMap<>();
    private static List<LootCrate> crates = new ArrayList<>();

    public static void main(String[] args) {

        // Opret spillere
        Player p1 = new Player("Anders", 100);
        Player p2 = new Player("Maria", 20);

        players.put(p1.getUsername(), p1);
        players.put(p2.getUsername(), p2);

        // Opret crates
        LootCrate c1 = new LootCrate("Basic Crate", 30);
        LootCrate c2 = new LootCrate("Epic Crate", 80);
        crates.add(c1);
        crates.add(c2);

        System.out.println("=== START TEST ===");

        // ✅ 1. En spiller åbner en crate (skal virke)
        try {
            System.out.println("\n[TEST 1] Anders åbner Basic Crate:");
            p1.openCrate(c1);
        } catch (NotEnoughCreditsException e) {
            System.out.println("FEJL: " + e.getMessage());
        }

        // ❌ 2. En spiller prøver at åbne en crate uden nok credits (skal give fejl)
        try {
            System.out.println("\n[TEST 2] Maria åbner Epic Crate:");
            p2.openCrate(c2);
        } catch (NotEnoughCreditsException e) {
            System.out.println("FEJL: " + e.getMessage());
        }

        // ❌ 3. En spiller forsøger at tilføje negative credits (skal give fejl)
        try {
            System.out.println("\n[TEST 3] Anders tilføjer negative credits:");
            p1.addCredits(-50);
        } catch (NegativeAmountException e) {
            System.out.println("FEJL: " + e.getMessage());
        }

        // ❌ 4. En crate åbnes for en spiller, der ikke findes (skal give fejl)
        try {
            System.out.println("\n[TEST 4] Spiller 'Ukendt' prøver at åbne crate:");
            openCrateForPlayer("Ukendt", c1);
        } catch (PlayerNotFoundException | NotEnoughCreditsException e) {
            System.out.println("FEJL: " + e.getMessage());
        }

        System.out.println("\n=== SLUT PÅ TEST ===");
    }

    // Hjælpemetode der finder spiller
    public static void openCrateForPlayer(String username, LootCrate crate)
            throws PlayerNotFoundException, NotEnoughCreditsException {
        Player p = players.get(username);
        if (p == null) {
            throw new PlayerNotFoundException("Spiller '" + username + "' blev ikke fundet i systemet!");
        }
        p.openCrate(crate);
    }
}