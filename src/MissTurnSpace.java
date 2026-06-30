public class MissTurnSpace extends Space {

    public MissTurnSpace() {
        super("Miss Turn");
    }

    @Override
    public void landOn(Player player) {

        player.setMissTurn(true);

        System.out.println(player.getName() + " must miss their next turn.");
    }
}