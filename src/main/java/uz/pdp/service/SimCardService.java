package uz.pdp.service;

import uz.pdp.database.Database;
import uz.pdp.dto.Card;
import uz.pdp.dto.User;
import uz.pdp.utils.Utils;

public class SimCardService {

    public static void seeSimCards() {
        for (int i = 0; i < Database.simCards.length; i++) {
            if (Database.simCards[i] == null) break;
            System.out.println(i + 1 + ". " + Database.simCards[i]);
        }
    }

    public static void buySimCard() {
        UserService.seeUsers();
        System.out.print("Qaysi userga sim card sotib olmochisiz: ");
        int userId = Utils.intScanner.nextInt();

        seeSimCards();
        System.out.print("Qaysi sim cardni sotib olmoqchisiz: ");
        int simCardId = Utils.intScanner.nextInt();

        double monthlyFee = Database.simCards[simCardId - 1].getTarif().getMonthlyFee();
        double price = Database.simCards[simCardId - 1].getPrice();
        double balance = Database.users[userId - 1].getCard().getBalance();

        if (monthlyFee > balance) {
            System.out.println("Sizda hattoki tarif uchun pul yetarli emas. Iltimos balansingizni to'ldiring!!!");
        } else if (price > balance) {
            System.out.println("Sizning pulingiz faqat tarif uchun yetadi. Sim card ololmaysiz!!!");
        } else {
            Database.users[userId - 1].buySimcard(Database.simCards[simCardId - 1]);
            Database.users[userId - 1].changeTarif(Database.simCards[simCardId - 1].getTarif());
            Card card = Database.users[userId - 1].getCard();

            Database.users[userId - 1] = new User(Database.users[userId - 1].getName(), card, Database.simCards[simCardId - 1]);
        }
    }
}
