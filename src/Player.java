import java.util.ArrayList;

public class Player {


    private String name;
    private String piece;
    private String token;
    private int money;
    private int position;
    private boolean missTurn;
    private boolean bankrupt;
    private boolean eliminated;

    private ArrayList<Animal> ownedAnimals;



    public Player(String name, String piece) {

        this.name = name;
        this.piece = piece;

        money = 2000;      // Starting money
        position = 0;

        missTurn = false;
        bankrupt = false;

        ownedAnimals = new ArrayList<>();
    }



    public String getName() {
        return name;
    }

    public String getPiece() {
        return piece;
    }

    public int getMoney() {
        return money;
    }

    public int getPosition() {
        return position;
    }

    public boolean getMissTurn() {
        return missTurn;
    }

    public boolean isBankrupt() {
        return bankrupt;
    }
    public boolean isEliminated() {
        return eliminated;
    }
    public String getToken(){
        return token;
    }



    private ArrayList<Animal> animals = new ArrayList<>();


    public void addAnimal(Animal animal) {
        ownedAnimals.add(animal);
    }


    public ArrayList<Animal> getAnimals() {
        return ownedAnimals;
    }




    public void setPosition(int position) {
        this.position = position;
    }

    public void setMissTurn(boolean missTurn) {
        this.missTurn = missTurn;
    }
    public void setEliminated(boolean eliminated) {
        this.eliminated = eliminated;
    }


    public void addMoney(int amount) {
        money += amount;
    }

    public void removeMoney(int amount) {

        money -= amount;

        if (money <= 0) {
            bankrupt = true;
        }
    }







    public String displayPlayerInfo() {

        System.out.println("Player: " + name);
        System.out.println("Piece: " + piece);
        System.out.println("Money: £" + money);
        System.out.println("Position: " + position);
        System.out.println("Animals Owned: " + ownedAnimals.size());

        return "----------------";
    }

    public void move(int spaces) {
        position += spaces;
        if (position >= 26) {
            position -= 26;
            addMoney(500);
        }
    }



    public void displayAnimals() {

        System.out.println(name + "'s Animals:");

        for (Animal animal : ownedAnimals) {
            System.out.println("- " + animal.getName());
        }
    }


    public boolean canAfford(int amount) {
        return money >= amount;
    }

}
