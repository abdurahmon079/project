package uz.pdp.dto;

public class Card {
    private double balance;
    private String cardNumber;

    public Card() {
    }

    public Card(double balance, String cardNumber) {
        this.balance = balance;
        this.cardNumber = cardNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void deposit(double amount){
        balance = balance + amount;
        System.out.println("Kartaga pul muvaffaqiyatli qo'shildi...");
    }

    public boolean withdraw(double amount){
        if (amount <= balance){
            balance = balance - amount;
            System.out.println("Kartadan pul muvaffaqiyatli yechildi...");
            return true;
        }
        System.out.println("Mablag' yetarli emas. Iltimos balansingizni to'ldiring...");
        return false;
    }

    @Override
    public String toString() {
        return "Card{" +
                "balance=" + balance +
                ", cardNumber='" + cardNumber + '\'' +
                '}';
    }
}
