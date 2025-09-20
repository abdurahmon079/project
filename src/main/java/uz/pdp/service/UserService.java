package uz.pdp.service;

import uz.pdp.database.Database;
import uz.pdp.dto.Card;
import uz.pdp.dto.User;
import uz.pdp.utils.Utils;

public class UserService {
    public static void seeUsers() {
        for (int i = 0; i < Database.users.length; i++) {
            if (Database.users[i] == null) break;
            System.out.println(i + 1 + ". " + Database.users[i]);
        }
    }

    public static void addUsers() {

        System.out.print("Name: ");
        String name = Utils.strScanner.nextLine();

        System.out.println("Foydalanuvchi uchun Card ham qo'shishingiz kerak...");
        double balance = 0.0;
        System.out.print("Card number: ");
        String cardNumber = Utils.strScanner.nextLine();

        Card card = new Card(balance, cardNumber);
        for (int i = 0; i < Database.cards.length; i++) {
            if (Database.cards[i] == null) {
                Database.cards[i] = card;
                break;
            }
        }
        System.out.println("Card muvaffaqiyatli qo'shildi...\n");

        for (int i = 0; i < Database.users.length; i++) {
            if (Database.users[i] == null) {
                Database.users[i] = new User(name, card, null);
                break;
            }
        }

        System.out.println("User ham muvaffaqiyatli qo'shildi!!!");
    }

    public static void editUsers() {
        seeUsers();
        System.out.print("Qaysi userni tahrirlamoqchisiz: ");
        int userId = Utils.intScanner.nextInt();

        System.out.print("New name: ");
        String name = Utils.strScanner.nextLine();

        Database.users[userId - 1] = new User(name, Database.users[userId-1].getCard(), Database.users[userId-1].getSimCard());
        System.out.println("User ham muvaffaqiyatli tahrirlandi!!!");
        }

    public static void deleteUser() {
        seeUsers();
        System.out.print("Qaysi userni o'chirmoqchisiz: ");
        int userId = Utils.intScanner.nextInt();

        Database.users[userId-1] = null;
        for (int i = 0; i < Database.users.length; i++) {
            if (Database.users[i] == null){
                Database.users[i] = Database.users[i+1];
                Database.users[i+1] = null;
            }
        }

        System.out.println("User muvaffaqiyatli o'chirildi!!!");
    }
}
