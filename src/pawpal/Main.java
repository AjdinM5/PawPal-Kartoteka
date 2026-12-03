package pawpal;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class Main {

    public static void main(String[] args) {

        MongoDatabase database = MongoDBConnection.connect();
        if (database == null) {
            return;
        }

        MongoCollection<Document> dog = database.getCollection("Dog");
        dog.insertOne(new Document("ime", "Rex")
                        .append("dob",3)
                        .append("pasmina", "Mješanac"));

        System.out.println("Aplikacija koristi bazu: "
                + database.getName());

        MongoDBConnection.disconnect();
    }
}
