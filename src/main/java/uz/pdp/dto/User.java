package uz.pdp.dto;

public class User {
    private String name;
    private Card card;
    private SimCard simCard = null;

    public User() {
    }

    public User(String name, Card card, SimCard simCard) {
        this.name = name;
        this.card = card;
        this.simCard = simCard;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public SimCard getSimCard() {
        return simCard;
    }

    public void setSimCard(SimCard simCard) {
        this.simCard = simCard;
    }

    public void buySimcard(SimCard simCard) {
        this.card.withdraw(simCard.getPrice());
    }

    public void changeTarif(Tarif tarif) {
        this.card.withdraw(tarif.getMonthlyFee());
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", card=" + card +
                ", simCard=" + simCard +
                '}';
    }
}
