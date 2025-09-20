package uz.pdp.service;

import uz.pdp.utils.Utils;

public class MainService {
    public static void mainService(){
        w: while (true) {
            System.out.println("""
                    1. See users
                    2. Add user
                    3. Edit user
                    4. Delete user
                    5. See cards
                    6. Add card
                    7. See sim cards
                    8. Buy sim card
                    9. See tarifs
                    10. Edit sim card tarifs
                    11. Exit""");
            System.out.print("Tanlang: ");
            int choice = Utils.intScanner.nextInt();
            switch (choice){
                case 1 -> UserService.seeUsers();
                case 2 -> UserService.addUsers();
                case 3 -> UserService.editUsers();
                case 4 -> UserService.deleteUser();
                case 5 -> CardService.seeCards();
                case 6 -> CardService.editCard();
                case 7 -> SimCardService.seeSimCards();
                case 8 -> SimCardService.buySimCard();
                case 9 -> TarifService.seeTarifs();
                case 10 -> TarifService.editTarif();
                case 11 -> {
                    break w;
                }
                default -> System.out.println("Noto'g'ri tanlov!!!");
            }
        }
    }
}
