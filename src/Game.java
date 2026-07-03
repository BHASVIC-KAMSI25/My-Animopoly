import java.util.Scanner;
public class Game {
    private Board board;
    private Dice dice;
    private Deck deck;
    private Player p1;
    private Player p2;
    private Scanner scanner;
    public Game() {
        board = new Board();
        dice = new Dice();
        deck = new Deck();
        p1 = new Player("Kamsi", "*");
        p2 = new Player("Alex", "#");
        scanner = new Scanner(System.in);
    }
    public void start() {
        Player currentPlayer = p1;
        while (true) {
            takeTurn(currentPlayer);
            if (currentPlayer == p1) {
                currentPlayer = p2;
            } else {
                currentPlayer = p1;
            }
        }
    }
    private void takeTurn(Player player) {
        System.out.println("\n----------------");
        System.out.println(player.getName() + "'s turn");
        if (player.getMissTurn()) {
            System.out.println("Missed turn!");
            player.setMissTurn(false);
            return;
        }
        System.out.println(player.displayPlayerInfo());
        int roll = dice.Diceroll();
        if (dice.isDouble()) {
            System.out.println("You rolled a double!");
            handleCardChoice(player);
        }
        // upgrade option here


        movePlayer(player, roll);


    }
    private void handleCardChoice(Player player) {
        System.out.print("Draw a card? (Y/N): ");
        String input = scanner.nextLine();
        if (input.equalsIgnoreCase("Y")) {
            deck.drawCard(player);
        }
    }
    private void movePlayer(Player player, int steps) {
        int newPos = player.getPosition() + steps;
        if (newPos >= board.getSpaces().size()) {
            newPos = newPos % board.getSpaces().size();
            player.addMoney(500);
            System.out.println("Passed START +£500");
        }
        player.setPosition(newPos);
        System.out.println("Moved to " + board.getSpace(newPos).getName());
        board.getSpace(newPos).landOn(player);
    }
}
