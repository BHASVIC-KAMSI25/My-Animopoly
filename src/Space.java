public class Space {

    private String name;

    public Space(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void landOn(Player player) {
        System.out.println(player.getName() + " landed on " + name);
    }
}