import java.util.ArrayList;
import java.util.Scanner;

public class Game {

    private Board board;
    private Dice dice;
    private Deck deck;

    private ArrayList<Player> players;

    private Scanner scanner;


    public Game() {

        board = new Board();
        dice = new Dice();
        deck = new Deck();

        players = new ArrayList<>();
        scanner = new Scanner(System.in);
    }


    public void start() {

        setupPlayers();
        board.displayBoard(players);

        while (players.size() > 1) {

            for (Player player : new ArrayList<>(players)) {

                if (!player.isEliminated()) {
                    takeTurn(player);
                }

                if (players.size() == 1) {
                    break;
                }
            }
        }

        System.out.println(players.get(0).getName() + " wins!");
    }


    private void setupPlayers() {

        int amount;

        while (true) {

            System.out.print("Number of players (2-4): ");
            amount = scanner.nextInt();
            scanner.nextLine();

            if (amount >= 2 && amount <= 4) {
                break;
            }
        }


        for (int i = 0; i < amount; i++) {

            System.out.print("Player " + (i + 1) + " name: ");
            String name = scanner.nextLine();

            String token = "" + (char)('A' + i);

            players.add(new Player(name, token));
        }
    }


    private void takeTurn(Player player) {

        System.out.println("\n" + player.getName() + "'s turn");
        player.displayPlayerInfo();
        askUpgrade(player);


        if (player.getMissTurn()) {

            System.out.println("Missed turn.");
            player.setMissTurn(false);
            return;
        }


        int roll = dice.Diceroll();


        if (dice.isDouble()) {

            System.out.println("Double rolled!");

            System.out.print("Draw card? (Y/N): ");

            String choice = scanner.nextLine();

            if (choice.equalsIgnoreCase("Y")) {
                deck.drawCard(player);
            }
        }


        movePlayer(player, roll);
    }


    private void movePlayer(Player player, int amount) {

        int newPosition = player.getPosition() + amount;


        if (newPosition >= board.getSpaces().size()) {

            newPosition = newPosition % board.getSpaces().size();

            player.addMoney(500);

            System.out.println("Passed START +£500");
        }


        player.setPosition(newPosition);


        System.out.println(
                player.getName() +
                        " landed on " +
                        board.getSpace(newPosition).getName()
        );


        board.getSpace(newPosition).landOn(player);
    }

    private void askUpgrade(Player player) {

        if (player.getAnimals().size() == 0) {
            return;
        }


        System.out.print("Would you like to upgrade an animal? (Y/N): ");

        String choice = scanner.nextLine();


        if (!choice.equalsIgnoreCase("Y")) {
            return;
        }


        System.out.println("\nYour animals:");

        for (int i = 0; i < player.getAnimals().size(); i++) {

            System.out.println(
                    (i + 1) + ". " +
                            player.getAnimals().get(i).getSpecies()
            );
        }


        System.out.print("Choose animal number: ");

        int number = scanner.nextInt();
        scanner.nextLine();


        if(number > 0 && number <= player.getAnimals().size()) {

            Animal animal =
                    player.getAnimals().get(number - 1);

            if (animal.upgrade()) {
                System.out.println(animal.getSpecies() + " upgraded successfully!");
            } else {
                System.out.println("Upgrade failed.");
            }
        }
    }

}