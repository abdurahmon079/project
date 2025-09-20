package uz.pdp.service;

import uz.pdp.database.Database;
import uz.pdp.dto.SimCard;
import uz.pdp.dto.Tarif;
import uz.pdp.dto.User;
import uz.pdp.utils.Utils;

public class TarifService {
    public static void seeTarifs() {
        for (int i = 0; i < Database.tarifs.length; i++) {
            if (Database.tarifs[i] == null) break;
            System.out.println(i+1 + ". " + Database.tarifs[i]);
        }
    }

    public static void editTarif() {
        UserService.seeUsers();
        System.out.print("Qaysi userning tarifini tahrirlamoqchisiz: ");
        int userId = Utils.intScanner.nextInt();

        seeTarifs();
        System.out.print("Qaysi tarifga o'zgartirmoqchisiz: ");
        int tarifId = Utils.intScanner.nextInt();

        double monthlyFee = Database.tarifs[tarifId - 1].getMonthlyFee();
        double balance = Database.users[userId - 1].getCard().getBalance();

        if (monthlyFee > balance) System.out.println("Mablag' yetarli emas!!!");
        else {
            Database.users[userId - 1].changeTarif(Database.tarifs[tarifId - 1]);
            Tarif tarif = Database.tarifs[tarifId - 1];
            SimCard simCard = Database.users[userId - 1].getSimCard();
            simCard.setTarif(tarif);
            Database.users[userId - 1] = new User(Database.users[userId - 1].getName(), Database.users[userId - 1].getCard(), simCard);
            System.out.println("Tarif muvaffaqiyatli o'zgartirildi...");
        }
    }
}
