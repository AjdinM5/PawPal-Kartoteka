package pawpal;

import com.mongodb.client.MongoDatabase;

import javax.swing.*;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Spajanje na bazu
        MongoDatabase database = MongoDBConnection.connect();
        if (database == null) {
            return;
        }

        // DogDAO klasa preko koje radimo operacije (CRUD)
        DogDAO dao = new DogDAO(database);

        // Početni podaci, upisuju se samo ako je baza prazna
        if (dao.dohvatiPse().size() == 0) {
            dao.dodajPsa(new Dog("Rex", 3, "Mješanac", "U skloništu", "Srednji", 18.0));
            dao.dodajPsa(new Dog("Luna", 2, "Labrador", "U skloništu", "Veliki", 29.0));
            dao.dodajPsa(new Dog("Boris", 7, "Mješanac", "U skloništu", "Srednji", 21.0));
            dao.dodajPsa(new Dog("Zara", 1, "Husky", "U skloništu", "Veliki", 26.0));
        }

        // Read, ispis svih pasa iz baze
        System.out.println("Ispis: ");
        ispisi(dao);

        // Otvaranje GUI-a
        JFrame frame = new JFrame("PawPal Kartoteka");
        frame.setContentPane(new GUI(dao).getMainPanel());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }
        // Read, učitava sve pse iz baze i ispisuje ih red po red
        private static void ispisi(DogDAO dao) {
            ArrayList<Dog> dog = dao.dohvatiPse();
            for (int i=0;i<dog.size();i++) {
                System.out.println(dog.get(i).getId() + " | " + dog.get(i).getIme() + " | " + dog.get(i).getDob() + " | " + dog.get(i).getStatus() +
                        " | " + dog.get(i).getVelicina() + " | " + dog.get(i).getTezinaKg());
            }
        }
}
