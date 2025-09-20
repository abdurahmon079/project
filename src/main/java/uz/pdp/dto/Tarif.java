package uz.pdp.dto;

public class Tarif {
    private String name;
    private double monthlyFee;

    public Tarif() {
    }

    public Tarif(String name, double monthlyFee) {
        this.name = name;
        this.monthlyFee = monthlyFee;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public void setMonthlyFee(double monthlyFee) {
        this.monthlyFee = monthlyFee;
    }

    @Override
    public String toString() {
        return "Tarif{" +
                "name='" + name + '\'' +
                ", monthlyFee=" + monthlyFee +
                '}';
    }
}
