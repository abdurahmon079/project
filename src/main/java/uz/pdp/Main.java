package uz.pdp;

import uz.pdp.database.Database;
import uz.pdp.service.MainService;

public class Main {
    public static void main(String[] args) {
        Database.initDb();
        MainService.mainService();
    }
}