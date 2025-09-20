package uz.pdp.dto;

public class SimCard {
    private String phoneNumber;
    private double price;
    private Tarif tarif;

    public SimCard() {
    }

    public SimCard(String phoneNumber, double price, Tarif tarif) {
        this.phoneNumber = phoneNumber;
        this.price = price;
        this.tarif = tarif;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Tarif getTarif() {
        return tarif;
    }

    public void setTarif(Tarif tarif) {
        this.tarif = tarif;
    }

    @Override
    public String toString() {
        return "SimCard{" +
                "phoneNumber='" + phoneNumber + '\'' +
                ", price=" + price +
                ", tarif=" + tarif +
                '}';
    }
}
