public class CardSpace extends Space {

    public CardSpace() {
        super("Card");
    }

    @Override
    public void landOn(Player player) {

        System.out.println("Draw a card!");

        // This will later connect to the Deck class.
    }
}