import java.util.Random;
public class Deck {
    private Random random = new Random();
    private String[] cards = {
            "Found cash on the ground +£200",
            "Vet bill -£150",
            "Animal sponsorship bonus +£300",
            "Food shortage -£250",
            "Zoo grant received +£500",
            "Animal escaped fine -£400",
            "Donations received +£100",
            "Medical treatment cost -£300",
            "Tourist attraction bonus +£350",
            "Enclosure upgrade fee -£450",
            "Lucky breeding success +£600",
            "Storm damage -£500",
            "Government support +£700",
            "Illegal feeding fine -£200",
            "Rare animal discovery +£800",
            "Maintenance cost -£100",
            "Visitor surge bonus +£250",
            "Disease outbreak -£600",
            "Merchandise sales +£400",
            "Wildlife award +£1000"
    };
    public void drawCard(Player player) {
        int index = random.nextInt(cards.length);
        String card = cards[index];
        System.out.println("\nCARD DRAWN:");
        System.out.println(card);
        int amount = extractAmount(card);
        player.addMoney(amount);
        System.out.println(player.getName() + " new balance: £" + player.getMoney());
    }
    private int extractAmount(String card) {
        String[] parts = card.split(" ");
        for (String p : parts) {
            if (p.startsWith("+£")) {
                return Integer.parseInt(p.replace("+£", ""));
            }
            if (p.startsWith("-£")) {
                return -Integer.parseInt(p.replace("-£", ""));
            }
        }
        return 0;
    }
}


