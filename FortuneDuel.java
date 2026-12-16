import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

public class FortuneDuel {

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    static final int TARGET_SCORE = 100;
    static final int FORTUNE_CHANCE = 40;

    static class Card {
        String rank;
        String suit;
        int value;

        Card(String rank, String suit, int value) {
            this.rank = rank;
            this.suit = suit;
            this.value = value;
        }

        public String toString() {
            return rank + " of " + suit;
        }
    }

    static class Deck {
        ArrayList<Card> cards = new ArrayList<>();

        Deck() {
            String[] suits = {
                "Hearts", "Diamonds", "Clubs", "Spades"
            };

            String[] ranks = {
                "A", "2", "3", "4", "5", "6", "7",
                "8", "9", "10", "J", "Q", "K"
            };

            for (String suit : suits) {
                for (String rank : ranks) {
                    int value;

                    if (rank.equals("A")) {
                        value = 1;
                    } else if (rank.equals("J")
                            || rank.equals("Q")
                            || rank.equals("K")
                            || rank.equals("10")) {
                        value = 0;
                    } else {
                        value = Integer.parseInt(rank);
                    }

                    cards.add(new Card(rank, suit, value));
                }
            }

            Collections.shuffle(cards);
        }

        Card drawCard() {
            if (cards.isEmpty()) {
                return null;
            }

            return cards.remove(0);
        }
    }

    static class Player {
        String name;
        int totalPoints = 0;
        ArrayList<Card> hand = new ArrayList<>();

        Player(String name) {
            this.name = name;
        }
    }

    static int calculateScore(ArrayList<Card> hand) {
        int total = 0;

        for (Card card : hand) {
            total += card.value;
        }

        return total % 10;
    }

    static void displayHand(Player player) {
        System.out.println("\n" + player.name + "'s cards:");

        for (Card card : player.hand) {
            System.out.println("- " + card);
        }

        System.out.println("Current card score: "
                + calculateScore(player.hand));
    }

    static int activateFortuneCard(Player player) {
        System.out.println("\n*** FORTUNE CARD ACTIVATED! ***");

        int fortune = random.nextInt(100) + 1;

        if (fortune <= 20) {
            System.out.println("GOLDEN FORTUNE!");
            System.out.println("You received +2 bonus points!");
            return 2;

        } else if (fortune <= 35) {
            System.out.println("CURSED FORTUNE!");
            System.out.println("You lost 2 points!");
            return -2;

        } else if (fortune <= 50) {
            System.out.println("NEUTRAL FORTUNE!");
            System.out.println("Nothing happened!");
            return 0;

        } else if (fortune <= 60) {
            System.out.println("DOUBLE FORTUNE!");
            System.out.println("You received +4 bonus points!");
            return 4;

        } else if (fortune <= 70) {
            System.out.println("BAD LUCK!");
            System.out.println("You lost 4 points!");
            return -4;

        } else if (fortune <= 80) {
            System.out.println("LUCKY STAR!");
            System.out.println("You received +1 bonus point!");
            return 1;

        } else if (fortune <= 85) {
            System.out.println("DARK CURSE!");
            System.out.println("You lost 1 point!");
            return -1;

        } else if (fortune <= 90) {
            System.out.println("JACKPOT!");
            System.out.println("You received +5 bonus points!");
            return 5;

        } else if (fortune <= 95) {
            System.out.println("SECOND CHANCE!");
            System.out.println("You can draw one more card!");

            return 100;

        } else {
            System.out.println("FORTUNE SHIELD!");
            System.out.println("You are protected from negative effects!");

            return 200;
        }
    }

    static int playTurn(Player player, Deck deck) {
        player.hand.clear();

        player.hand.add(deck.drawCard());
        player.hand.add(deck.drawCard());

        System.out.println("\n================================");
        System.out.println(player.name + "'s TURN");
        System.out.println("================================");

        displayHand(player);

        System.out.println("\nChoose your action:");
        System.out.println("[1] DRAW");
        System.out.println("[2] STAND");

        int choice;

        while (true) {
    System.out.print("Enter choice: ");

    if (scanner.hasNextInt()) {
        choice = scanner.nextInt();

        if (choice == 1 || choice == 2) {
            break;
        }
    } else {
        scanner.next();
    }

    System.out.println("Invalid choice. Please enter 1 or 2.");
}

// IMPORTANT: Clear the remaining newline
scanner.nextLine();
        int fortuneEffect = 0;
        boolean shield = false;

        if (choice == 1) {
            Card newCard = deck.drawCard();

            if (newCard != null) {
                player.hand.add(newCard);
                System.out.println("\nYou drew: " + newCard);
            }

            if (random.nextInt(100) < FORTUNE_CHANCE) {

                int effect = activateFortuneCard(player);

                if (effect == 100) {
                    System.out.println("You may draw one extra card!");

                    Card extraCard = deck.drawCard();

                    if (extraCard != null) {
                        player.hand.add(extraCard);
                        System.out.println("Extra card: " + extraCard);
                    }

                } else if (effect == 200) {
                    shield = true;

                } else {
                    fortuneEffect = effect;
                }
            } else {
                System.out.println("\nNo Fortune Card appeared.");
            }

        } else {
            System.out.println("\nYou chose STAND.");
            System.out.println("Your cards will remain unchanged.");
        }

        int finalScore = calculateScore(player.hand);

        if (shield && fortuneEffect < 0) {
            fortuneEffect = 0;
        }

        // Fortune effects are applied after Lucky 9 scoring.
        finalScore = Math.floorMod(finalScore + fortuneEffect, 10);

        System.out.println("\n========== ROUND RESULT ==========");
        displayHand(player);
        System.out.println("Fortune effect: " + fortuneEffect);
        System.out.println("FINAL ROUND SCORE: " + finalScore);

        return finalScore;
    }

    static void showScoreboard(Player p1, Player p2) {
        System.out.println("\n========== SCOREBOARD ==========");
        System.out.println(p1.name + ": " + p1.totalPoints);
        System.out.println(p2.name + ": " + p2.totalPoints);
        System.out.println("Target Score: " + TARGET_SCORE);
        System.out.println("================================");
    }

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("          FORTUNE DUEL");
        System.out.println("==================================");
        System.out.println("First player to reach 100 points wins!");

        System.out.print("\nEnter Player 1 name: ");
        String name1 = scanner.nextLine().trim();

        while (name1.isEmpty()) {
            System.out.print("Name cannot be empty. Enter Player 1 name: ");
            name1 = scanner.nextLine().trim();
        }

        System.out.print("Enter Player 2 name: ");
        String name2 = scanner.nextLine().trim();

        while (name2.isEmpty()) {
            System.out.print("Name cannot be empty. Enter Player 2 name: ");
            name2 = scanner.nextLine().trim();
        }

        Player player1 = new Player(name1);
        Player player2 = new Player(name2);

        int round = 1;

        while (player1.totalPoints < TARGET_SCORE
                && player2.totalPoints < TARGET_SCORE) {

            System.out.println("\n\n==================================");
            System.out.println("             ROUND " + round);
            System.out.println("==================================");

            Deck deck = new Deck();

            System.out.println("\nPASS THE COMPUTER TO " + player1.name);
            System.out.println("Press ENTER when ready...");
            scanner.nextLine();

            int score1 = playTurn(player1, deck);
            player1.totalPoints += score1;

            showScoreboard(player1, player2);

            if (player1.totalPoints >= TARGET_SCORE) {
                break;
            }

            System.out.println("\nPASS THE COMPUTER TO " + player2.name);
            System.out.println("Press ENTER when ready...");
            scanner.nextLine();

            int score2 = playTurn(player2, deck);
            player2.totalPoints += score2;

            showScoreboard(player1, player2);

            round++;
        }

        System.out.println("\n==================================");
        System.out.println("             GAME OVER");
        System.out.println("==================================");

        if (player1.totalPoints >= TARGET_SCORE) {
            System.out.println("WINNER: " + player1.name + "!");
        } else {
            System.out.println("WINNER: " + player2.name + "!");
        }

        showScoreboard(player1, player2);

        System.out.println("\nThank you for playing FORTUNE DUEL!");
        scanner.close();
    }
}
