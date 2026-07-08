import java.util.ArrayList;

public class Board {

    private ArrayList<Space> spaces;

    public Board() {

        spaces = new ArrayList<>();

        createBoard();
    }

    public ArrayList<Space> getSpaces() {
        return spaces;
    }

    private void createBoard() {
        spaces.add(new StartSpace());

        // 1–12 animals
        spaces.add(new AnimalSpace("Lion", new Animal("Leo", "Lion", 500, 100)));
        spaces.add(new AnimalSpace("Tiger", new Animal("Tony", "Tiger", 550, 110)));
        spaces.add(new AnimalSpace("Elephant", new Animal("Ella", "Elephant", 700, 150)));
        spaces.add(new AnimalSpace("Giraffe", new Animal("Gary", "Giraffe", 600, 120)));
        spaces.add(new AnimalSpace("Monkey", new Animal("Momo", "Monkey", 400, 90)));
        spaces.add(new AnimalSpace("Zebra", new Animal("Zane", "Zebra", 520, 105)));
        spaces.add(new AnimalSpace("Wolf", new Animal("Will", "Wolf", 580, 130)));
        spaces.add(new AnimalSpace("Fox", new Animal("Fiona", "Fox", 450, 95)));
        spaces.add(new AnimalSpace("Bear", new Animal("Boris", "Bear", 750, 160)));
        spaces.add(new AnimalSpace("Panda", new Animal("Penny", "Panda", 800, 170)));
        spaces.add(new AnimalSpace("Kangaroo", new Animal("Kara", "Kangaroo", 650, 140)));
        spaces.add(new AnimalSpace("Crocodile", new Animal("Cody", "Crocodile", 720, 155)));

        // 13 miss turn
        spaces.add(new MissTurnSpace());

        // 14–25 animals
        spaces.add(new AnimalSpace("Dolphin", new Animal("Dolly", "Dolphin", 700, 150)));
        spaces.add(new AnimalSpace("Eagle", new Animal("Eddie", "Eagle", 680, 145)));
        spaces.add(new AnimalSpace("Koala", new Animal("Koko", "Koala", 620, 135)));
        spaces.add(new AnimalSpace("Snake", new Animal("Sly", "Snake", 500, 110)));
        spaces.add(new AnimalSpace("Horse", new Animal("Harry", "Horse", 640, 140)));
        spaces.add(new AnimalSpace("Rabbit", new Animal("Rex", "Rabbit", 420, 85)));
        spaces.add(new AnimalSpace("Penguin", new Animal("Pip", "Penguin", 600, 125)));
        spaces.add(new AnimalSpace("Leopard", new Animal("Lenny", "Leopard", 770, 165)));
        spaces.add(new AnimalSpace("Hippo", new Animal("Hilda", "Hippo", 800, 180)));
        spaces.add(new AnimalSpace("Rhino", new Animal("Rory", "Rhino", 820, 190)));
        spaces.add(new AnimalSpace("Otter", new Animal("Ollie", "Otter", 560, 120)));
        spaces.add(new AnimalSpace("Buffalo", new Animal("Buck", "Buffalo", 780, 175)));
    }

    public void displayBoard(ArrayList<Player> players) {

        for(int i = 0; i < spaces.size(); i++) {

            String marker = "";

            for(Player p : players) {

                if(p.getPosition() == i) {
                    marker += p.getToken();
                }

            }

            System.out.print(
                    "[" + spaces.get(i).getName()
                            + " " + marker + "] "
            );
        }

        System.out.println();
    }

    public Space getSpace(int position) {

        return spaces.get(position);

    }

}