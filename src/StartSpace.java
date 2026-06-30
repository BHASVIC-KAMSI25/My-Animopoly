public class StartSpace extends Space {

    public StartSpace() {
        super("START");
    }

    @Override
    public void landOn(Player player) {

        player.addMoney(1000);

        System.out.println(player.getName() + " landed on START.");

        System.out.println("+£1000");
    }
}