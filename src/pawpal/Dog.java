package pawpal;

import org.bson.Document;
import org.bson.types.ObjectId;
// Klasa Dog
public class Dog {
    private ObjectId id; // ID koji MongoDB sam dodijeli pri upisu (u bazi je to _id)
    private String ime;
    private int dob;
    private String pasmina;
    private String status;      // U skloništu, udomljen, na liječenju
    private String velicina;    // Mali, srednji, veliki
    private double tezinaKg;

    // Konstruktor
    public Dog(String ime, int dob, String pasmina, String status, String velicina, double tezinaKg) {
        this.ime = ime;
        this.dob = dob;
        this.pasmina = pasmina;
        this.status = status;
        this.velicina = velicina;
        this.tezinaKg = tezinaKg;
    }

    // Konstruktor s ID-om (za čitanje iz baze)
    public Dog(ObjectId id, String ime, int dob, String pasmina, String status, String velicina, double tezinaKg) {
        this.id = id;
        this.ime = ime;
        this.dob = dob;
        this.pasmina = pasmina;
        this.status = status;
        this.velicina = velicina;
        this.tezinaKg = tezinaKg;
    }

    // Get metode
    public ObjectId getId() {
        return id;
    }
    public String getIme() {
        return ime;
    }
    public int getDob() {
        return dob;
    }
    public String getPasmina() {
        return pasmina;
    }
    public String getStatus() {
        return status;
    }
    public String getVelicina() {
        return velicina;
    }
    public double getTezinaKg() {
        return tezinaKg;
    }

    // Set metode
    public void setId(ObjectId id) {
        this.id = id;
    }
    public void setIme(String ime) {
        this.ime = ime;
    }
    public void setDob(int dob) {
        this.dob = dob;
    }
    public void setPasmina(String pasmina) {
        this.pasmina = pasmina;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public void setVelicina(String velicina) {
        this.velicina = velicina;
    }
    public void setTezinaKg(double tezinaKg) {
        this.tezinaKg = tezinaKg;
    }

    // Metoda za konverziju u Mongo dokument
    public Document toDocument() {
        return new Document("ime", ime)
                .append("dob", dob)
                .append("pasmina", pasmina)
                .append("status", status)
                .append("velicina", velicina)
                .append("tezina", tezinaKg);
    }

}
