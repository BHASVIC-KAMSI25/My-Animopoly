import java.util.Scanner;
public class AnimalSpace extends Space {

    private Animal animal;

    public AnimalSpace(String name, Animal animal) {
        super(name);
        this.animal = animal;
    }

    public Animal getAnimal() {
        return animal;
    }

    @Override
    public void landOn(Player player) {

        animal.displayInfo();


        if (animal.getOwner() == null) {

            System.out.println("Would you like to buy this animal for £"
                    + animal.getBuyCost() + "?");

            Scanner scanner = new Scanner(System.in);

            String choice = scanner.nextLine();


            if (choice.equalsIgnoreCase("Y")) {

                if (animal.buy(player)) {
                    System.out.println("Purchase successful.");
                } else {
                    System.out.println("You don't have enough money to buy this animal.");
                }

            }

        }

        else if(animal.getOwner() != player) {

            animal.payVisitCost(player);

        }

        else {

            System.out.println("You own this animal.");

        }
    }
}