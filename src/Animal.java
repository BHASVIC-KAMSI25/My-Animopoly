public class Animal {



    private String name;
    private String species;

    private int level;
    private int price;

    private int buyCost;
    private int baseVisitCost;

    private Player owner;




    public Animal(String name, String species, int buyCost, int baseVisitCost) {

        this.name = name;
        this.species = species;

        this.buyCost = buyCost;
        this.baseVisitCost = baseVisitCost;
        this.price = price;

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
    public int getPrice(){
        return price;
    }

    public void removeOwner() {
        owner = null;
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
        System.out.println(player.getName() + " bought " + name + " the " + species + " for " + buyCost);
        System.out.println(player.getName() + " now has £ " + player.getMoney());

        return true;
    }




    public boolean upgrade() {

        if (owner == null) {
            return false;
        }

        if (owner.getMoney() < buyCost) {
            System.out.println("Not enough money to upgrade.");
            return false;
        }

        owner.removeMoney(buyCost);

        level++;

        baseVisitCost += 50;
        buyCost += 100;

        System.out.println(name + " upgraded to level " + level);
        System.out.println(owner.getName() + " now has £" + owner.getMoney());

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