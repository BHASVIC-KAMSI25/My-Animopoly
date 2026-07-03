public class Animal {



    private String name;
    private String species;

    private int level;

    private int buyCost;
    private int baseVisitCost;

    private Player owner;




    public Animal(String name, String species, int buyCost, int baseVisitCost) {

        this.name = name;
        this.species = species;

        this.buyCost = buyCost;
        this.baseVisitCost = baseVisitCost;

        this.level = 1;
        this.owner = null;
    }



    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getLevel() {
        return level;
    }

    public int getBuyCost() {
        return buyCost;
    }

    public Player getOwner() {
        return owner;
    }




    public int getVisitCost() {
        return baseVisitCost * level;
    }



    public boolean buy(Player player) {

        if (owner != null) {
            return false;
        }

        if (player.getMoney() < buyCost) {
            return false;
        }

        player.removeMoney(buyCost);

        owner = player;

        player.addAnimal(this);

        return true;
    }




    public boolean upgrade() {

        if (owner == null) {
            return false;
        }

        if (owner.getMoney() < buyCost) {
            return false;
        }

        owner.removeMoney(buyCost);


        level++;
        System.out.println("Upgrading " + name + " to " + "level " + level);

        return true;
    }




    public void payVisitCost(Player visitor) {

        if (owner == null) {
            return;
        }

        if (owner == visitor) {
            return;
        }

        int cost = getVisitCost();

        visitor.removeMoney(cost);

        owner.addMoney(cost);
        System.out.println(visitor.getName() + " is paying A Visit Cost of £ " + cost + " to " +  owner.getName());
    }



    public void displayInfo() {

        System.out.println("----------------");

        System.out.println("Animal: " + name);
        System.out.println("Species: " + species);

        System.out.println("Level: " + level);

        System.out.println("Buy Cost: £" + buyCost);
        System.out.println("Visit Cost: £" + getVisitCost());

        if (owner == null) {
            System.out.println("Owner: None");
        } else {
            System.out.println("Owner: " + owner.getName());
        }

        System.out.println("----------------");
    }
}