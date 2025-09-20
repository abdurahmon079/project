package uz.pdp.database;

import uz.pdp.dto.Card;
import uz.pdp.dto.SimCard;
import uz.pdp.dto.Tarif;
import uz.pdp.dto.User;

public interface Database {
    User[] users = new User[20];
    SimCard[] simCards = new SimCard[20];
    Tarif[] tarifs = new Tarif[20];
    Card[] cards = new Card[20];

    static void initDb(){

        cards[0] = new Card(150000.0, "9860 1701 0101 3895");
        cards[1] = new Card(1000000.0, "9860 2345 4778 0106");
        cards[2] = new Card(2500000.0, "8600 1457 6987 0147");
        cards[3] = new Card(410000.0, "5252 2630 4560 0232");

        tarifs[0] = new Tarif("Jozibali", 50000.0);
        tarifs[1] = new Tarif("Yana 1 ta", 67000.0);
        tarifs[2] = new Tarif("Super kuch", 95000.0);
        tarifs[3] = new Tarif("Multi plus", 49900.0);
        tarifs[4] = new Tarif("Status Gold", 110000.0);
        tarifs[5] = new Tarif("Oila", 59000.0);
        tarifs[6] = new Tarif("Status Silver", 85000.0);

        simCards[0] = new SimCard("908665506",100000.0, tarifs[0]);
        simCards[1] = new SimCard("887776655",200000.0, tarifs[1]);
        simCards[2] = new SimCard("550010203",150000.0, tarifs[2]);
        simCards[3] = new SimCard("710552006",120000.0, tarifs[3]);

        users[0] = new User("Abdurahmon", cards[0], simCards[0]);
        users[1] = new User("Temurbek", cards[1], simCards[1]);
        users[2] = new User("Azizbek", cards[2], simCards[2]);
        users[3] = new User("Jahongir", cards[3], simCards[3]);

    }
}
