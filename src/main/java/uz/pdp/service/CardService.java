package uz.pdp.service;

import uz.pdp.database.Database;
import uz.pdp.dto.Card;
import uz.pdp.dto.User;
import uz.pdp.utils.Utils;

public class CardService {

    public static void seeCards() {
        for (int i = 0; i < Database.cards.length; i++) {
            if (Database.cards[i] == null) break;
            System.out.println(i+1 + ". " + Database.cards[i]);
        }
    }

    public static void editCard() {
        UserService.seeUsers();
        System.out.print("Qaysi userni cardini tahrirlamoqchisiz: ");
        int userId = Utils.intScanner.nextInt();

        double balance = Database.users[userId - 1].getCard().getBalance();
        System.out.print("Card number: ");
        String cardNumber = Utils.strScanner.nextLine();

        Card card = new Card(balance, cardNumber);
        Database.users[userId - 1].setCard(card);

        Database.users[userId - 1] = new User(Database.users[userId - 1].getName(), card, Database.users[userId - 1].getSimCard());

        System.out.println("User cardi muvaffaqiyatli tahrirlandi...");
    }
}
