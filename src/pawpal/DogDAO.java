package pawpal;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.util.ArrayList;

public class DogDAO {

    private final MongoCollection<Document> collection;

    public DogDAO(MongoDatabase database) {
        collection = database.getCollection("dogs");
    }

    // Snimi psa u bazu podataka
    public void dodajPsa(Dog dog) {
        collection.insertOne(dog.toDocument());
    }

    // Vrati popis pasa pohranjenih u bazu podataka
    public ArrayList<Dog> dohvatiPse() {
        ArrayList<Dog> lista = new ArrayList<>();
        MongoCursor<Document> cursor = collection.find().iterator();

        while (cursor.hasNext()) {
            Document d = cursor.next();
            lista.add(new Dog(
                    d.getObjectId("_id"),
                    d.getString("ime"),
                    d.getInteger("dob"),
                    d.getString("pasmina"),
                    d.getString("status"),
                    d.getString("velicina"),
                    d.getDouble("tezina")
            ));
        }
        return lista;
    }

    // Ažuriraj psa u bazi (po ID-u)
    public void azurirajPsa(Dog dog) {
        Bson filter = Filters.eq("_id", dog.getId());
        Bson update = Updates.combine(
                Updates.set("ime", dog.getIme()),
                Updates.set("dob", dog.getDob()),
                Updates.set("pasmina", dog.getPasmina()),
                Updates.set("status", dog.getStatus()),
                Updates.set("velicina", dog.getVelicina()),
                Updates.set("tezina", dog.getTezinaKg())
        );
        collection.updateOne(filter, update);
    }

    // Izbriši psa iz baze
    public void izbrisiPsa(Dog dog) {
        Bson filter = Filters.eq("_id", dog.getId());
        collection.deleteOne(filter);
    }

    // Udomi psa
    public void udomiPsa(Dog dog) {
        Bson filter = Filters.eq("_id", dog.getId());
        Bson update = Updates.set("status", "Udomljen");
        collection.updateOne(filter, update);
    }
}
