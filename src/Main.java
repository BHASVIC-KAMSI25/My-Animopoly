public class Main {

    public static void main(String[] args) {

        Player p1 = new Player("Kamsi", "*");
        Player p2 = new Player("Alex", "#");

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
    }
}