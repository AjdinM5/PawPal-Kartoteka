package pawpal;

import com.mongodb.client.MongoDatabase;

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

        // Create, upis novog psa u bazu (ID mu dodijeli MongoDB)
        dao.dodajPsa(new Dog("Rex", 3, "Mješanac", "U skloništu","Srednji", 18.5));

        // Read, ispis svih pasa iz baze
        System.out.println("Ispis: ");
        ispisi(dao);

        // Update, uzimamo prvog psa i mijenjamo mu dob
        Dog prvi = dao.dohvatiPse().get(0);
        prvi.setDob(10);
        dao.azurirajPsa(prvi);
        System.out.println("Ažuriranje: ");
        ispisi(dao);

        // Udomljavanje, promjena statusa u "Udomljen"
        dao.udomiPsa(prvi);
        System.out.println("Udomljavanje: ");
        ispisi(dao);

        // Delete, brisanje psa iz baze
        dao.izbrisiPsa(prvi);
        System.out.println("Brisanje: ");
        ispisi(dao);

        // Zatvaranje konekcije na bazu
        MongoDBConnection.disconnect();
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
