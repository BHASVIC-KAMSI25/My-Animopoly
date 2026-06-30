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

            System.out.println("This animal has no owner.");

        } else if (animal.getOwner() == player) {

            System.out.println("You own this animal.");

        } else {

            animal.payVisitCost(player);

            System.out.println("You paid £" + animal.getVisitCost());
        }
    }
}