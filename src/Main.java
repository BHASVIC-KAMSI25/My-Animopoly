/*
public class Main {

    public static void main(String[] args) {

        Player p1 = new Player("Kamsi", "*");
        Player p2 = new Player("Alex", "#");
        Player p3 = new Player("Austin", "!");

        Animal lion = new Animal("Leo", "Lion", 500, 100);

        lion.displayInfo();
        lion.buy(p1);
        lion.displayInfo();
        lion.payVisitCost(p2);


        System.out.println(p1.getName() + " £" + p1.getMoney());
        System.out.println(p2.getName() + " £" + p2.getMoney());

        lion.upgrade();
        lion.displayInfo();

        // board test
        Board board = new Board();

        board.displayBoard();

        // start
        board.getSpace(0).landOn(p1);

        // animal
        board.getSpace(1).landOn(p1);

        // miss turn
        board.getSpace(5).landOn(p1);

        // loop test
        for (int i = 0; i < board.getSpaces().size(); i++) {
            board.getSpace(i).landOn(p2);
        }
        // dice test
        Player player = new Player("Kamsi", "*");
        Dice dice = new Dice();

        int roll = dice.Diceroll();
        System.out.println(player.getName() + " rolled " + roll);
        player.move(roll);
        System.out.println(player.getName() + " is now on space " + player.getPosition());
        System.out.println("space " +  player.getPosition() + " details are:");
        board.getSpace(player.getPosition()).landOn(player);
        // deck test
        Deck deck = new Deck();
        System.out.println(" Current money: £" + p1.getMoney());
        for (int i = 1; i <= 5; i++) {
            System.out.println("\nCard " + i);
            deck.drawCard(p1);
        }
        System.out.println("\nFinal money: £" + p1.getMoney());
    }
}

 */
public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        game.start();
    }
}