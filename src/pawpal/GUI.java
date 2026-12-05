package pawpal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class GUI {
    private JPanel mainPanel;
    private JLabel pawpal;
    private JLabel imeLabel;
    private JLabel dobLabel;
    private JLabel pasminaLabel;
    private JLabel tezinaLabel;
    private JLabel statusLabel;
    private JLabel velicinaLabel;
    private JTextField imeField;
    private JTextField dobField;
    private JTextField pasminaField;
    private JTextField tezinaField;
    private JComboBox statusCombo;
    private JComboBox velicinaCombo;
    private JButton upisiButton;
    private JButton azurirajButton;
    private JButton izbrisiButton;
    private JButton udomiButton;
    private JButton exportButton;
    private JPanel panelZaDugmice;
    private JPanel panelZaPolja;
    private JTable Tabela;
    private JScrollPane scollPane;

    // dao služi za rad s bazom, model drži podatke tabele, lista čuva pse iz baze
    private DogDAO dao;
    private DefaultTableModel model;
    private ArrayList<Dog> lista = new ArrayList<>();

    // Konstruktor, izvrši se kad se otvori prozor
    public GUI(DogDAO dao) {
        this.dao = dao;

        // Popisi za combobox
        statusCombo.addItem("U skloništu");
        statusCombo.addItem("Udomljen");
        statusCombo.addItem("Na liječenju");

        velicinaCombo.addItem("Mali");
        velicinaCombo.addItem("Srednji");
        velicinaCombo.addItem("Veliki");

        // Tabeli dodjeljujemo nazive kolona
        String[] kolone = {"Ime", "Dob", "Pasmina", "Status", "Veličina", "Težina (kg)"};
        model = new DefaultTableModel(kolone, 0) {
            @Override
            public boolean isCellEditable(int red, int kolona) {
                return false;
            }
        };
        Tabela.setModel(model);

        osvjeziTabelu();

        // Klik na red u tabeli, podaci tog psa se upišu u polja za unos
        Tabela.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int red = Tabela.getSelectedRow();
                if (red >= 0) {
                    Dog dog = lista.get(red);
                    imeField.setText(dog.getIme());
                    dobField.setText(String.valueOf(dog.getDob()));
                    pasminaField.setText(dog.getPasmina());
                    tezinaField.setText(String.valueOf(dog.getTezinaKg()));
                    statusCombo.setSelectedItem(dog.getStatus());
                    velicinaCombo.setSelectedItem(dog.getVelicina());
                }
            }
        });

        // Dugme upiši, provjeri polja, doda psa, spremi ga u bazu i osvježi tabelu
        upisiButton.addActionListener(e -> {
            try {
                // Ako je neko polje prazno, ispiši poruku i prekini
                if (imeField.getText().isEmpty() || dobField.getText().isEmpty() || pasminaField.getText().isEmpty() || tezinaField.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Sva polja moraju biti popunjena, ne smije biti prazno!", "Upozorenje",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Dog dog = new Dog(imeField.getText(), Integer.parseInt(dobField.getText()), pasminaField.getText(), statusCombo.getSelectedItem().toString(),
                        velicinaCombo.getSelectedItem().toString(), Double.parseDouble(tezinaField.getText().replace(",", ".")));
                dao.dodajPsa(dog);
                upisiUdnevnik("Upisan pas: " + dog.getIme());
                osvjeziTabelu();
                ocistiPolja();
                // Ako dob ili težina nisu brojevi, ispiši poruku
            } catch (NumberFormatException ex){
                JOptionPane.showMessageDialog(null, "Dob mora biti cijeli broj, a težina broj!");
            }
        });

        // Dugme Ažuriraj, uzme odabranog psa, upiše nove podatke iz polja i spremi ih u bazu
        azurirajButton.addActionListener(e -> {
            int red = Tabela.getSelectedRow(); // Koji je red odabran u tabeli, redovi se broje od 0 (prvi je 0, drugi 1...), a ako nijedan nije kliknut getSelectedRow() vrati -1

            // Manje od 0 znači da nijedan red nije odabran
            if (red < 0) {
                JOptionPane.showMessageDialog(null, "Prvo odaberite red u tabeli!", "Upozorenje",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                // Ako je neko polje prazno, ispiši poruku i prekini
                if (imeField.getText().isEmpty() || dobField.getText().isEmpty() || pasminaField.getText().isEmpty() || tezinaField.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Sva polja moraju biti popunjena, ne smije biti prazno!");
                    return;
                }

                Dog dog = lista.get(red); // Pas iz liste na odabranom redu

                dog.setIme(imeField.getText());
                dog.setDob(Integer.parseInt(dobField.getText()));
                dog.setPasmina(pasminaField.getText());
                dog.setStatus(statusCombo.getSelectedItem().toString());
                dog.setVelicina(velicinaCombo.getSelectedItem().toString());
                dog.setTezinaKg(Double.parseDouble(tezinaField.getText().replace(",", ".")));

                dao.azurirajPsa(dog);
                upisiUdnevnik("Ažuriran pas: " + dog.getIme());
                osvjeziTabelu();
                ocistiPolja();
            } catch(NumberFormatException ex){
                JOptionPane.showMessageDialog(null, "Dob mora biti cijeli broj, a težina broj!");
            }
        });

        // Dugme izbriši, uzme odabranog psa, pita korisnika za potvrdu i ako potvrdi, briše ga iz baze
        izbrisiButton.addActionListener(e -> {
            int red = Tabela.getSelectedRow(); // Koji je red odabran u tabeli, redovi se broje od 0 (prvi je 0, drugi 1...), a ako nijedan nije kliknut getSelectedRow() vrati -1

            // Manje od 0 znači da nijedan red nije odabran
            if (red < 0) {
                JOptionPane.showMessageDialog(null, "Prvo odaberite red u tabeli!", "Upozorenje",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            Dog dog = lista.get(red); // Pas iz liste na odabranom redu

            // Dijaloški prozor s pitanjem i dugmadima Yes i No, odgovor spremamo u varijablu
            int odgovor = JOptionPane.showConfirmDialog(null, "Jeste li sigurni da želite izbrisati ovaj karton?",
                    "Potvrda brisanja", JOptionPane.YES_NO_OPTION);

            // Briše se samo ako je korisnik kliknuo "Yes"
            if (odgovor == JOptionPane.YES_OPTION) {
                dao.izbrisiPsa(dog);
                upisiUdnevnik("Izbrisan pas: " + dog.getIme());
                osvjeziTabelu();
                ocistiPolja();
            }

        });

        // Dugme Udomi psa, uzme odabranog psa i u bazi mu promijeni status u "Udomljen"
        udomiButton.addActionListener(e -> {
            int red = Tabela.getSelectedRow(); // Koji je red odabran u tabeli, redovi se broje od 0 (prvi je 0, drugi 1...), a ako nijedan nije kliknut getSelectedRow() vrati -1

            // Manje od 0 znači da nijedan red nije odabran
            if (red < 0) {
                JOptionPane.showMessageDialog(null, "Prvo odaberite red u tabeli!", "Upozorenje",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            Dog dog = lista.get(red); // Pas iz liste na odabranom redu

            dao.udomiPsa(dog);
            upisiUdnevnik("Udomljen pas: " + dog.getIme());
            osvjeziTabelu();
            ocistiPolja();

        });

        // Dugme Export, prebroji pse po statusu, veličini i upiše izvještaj u izvjestaj.txt
        exportButton.addActionListener(e -> {
            int ukupno = lista.size(); // Ukupan broj pasa
            int uSklonistu = 0;
            int udomljeni = 0;
            int naLijecenju = 0;
            int mali = 0;
            int srednji = 0;
            int veliki = 0;

            // Prolazimo kroz sve pse i povećavamo odgovarajući brojač
            for (int i=0;i<lista.size();i++){
                Dog d = lista.get(i);

                // Brojanje po statusu
                if (d.getStatus().equals("U skloništu")) {
                    uSklonistu++;
                } else if (d.getStatus().equals("Udomljen")) {
                    udomljeni++;
                } else if (d.getStatus().equals("Na liječenju")) {
                    naLijecenju++;
            }
                // Brojanje po veličini
                if (d.getVelicina().equals("Mali")) {
                    mali++;
                } else if (d.getVelicina().equals("Srednji")) {
                    srednji++;
                } else if (d.getVelicina().equals("Veliki")) {
                    veliki++;
                }
            }

            // Otvaramo izvjestaj.txt i upisujemo podatke
            try (PrintWriter pw = new PrintWriter(new FileWriter("izvjestaj.txt"))) {
                pw.println("Ukupno pasa: " + ukupno);
                pw.println("U skloništu: " + uSklonistu);
                pw.println("Udomljeni: " + udomljeni);
                pw.println("Na liječenju: " + naLijecenju);
                pw.println();
                pw.println("Po veličinama: ");
                pw.println("Mali: " + mali);
                pw.println("Srednji: " + srednji);
                pw.println("Veliki: " + veliki);
                upisiUdnevnik("Exportovan izvještaj");
                JOptionPane.showMessageDialog(null, "Izvještaj je spašen u izvjestaj.txt", "Informacija",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Greška pri upisu u datoteku!", "Upozorenje",
                        JOptionPane.WARNING_MESSAGE);
            }

        });


    }

    // Učita sve pse iz baze i ponovo napuni tabelu
    private void osvjeziTabelu() {
        lista = dao.dohvatiPse();
        model.setRowCount(0);
        for (int i=0; i<lista.size(); i++) {
            Dog d = lista.get(i);
            model.addRow(new Object[]{
                    d.getIme(),  d.getDob(), d.getPasmina(), d.getStatus(), d.getVelicina(), d.getTezinaKg()
            });
        }
    }

    // Briše sve što je upisano u polja i vraća padajuće popise (comboBox) na prvu opciju
    private void ocistiPolja() {
        imeField.setText("");
        dobField.setText("");
        pasminaField.setText("");
        tezinaField.setText("");
        statusCombo.setSelectedIndex(0);
        velicinaCombo.setSelectedIndex(0);

    }

    // Bonus, upisuje vrijeme i opis akcije u dnevnik.txt
    private void upisiUdnevnik(String opis) {
        // parametar true, omogućava da stari zapis ostane, a da se novi doda na kraj
        try (FileWriter fw = new FileWriter("dnevnik.txt", true)) {
            // Trenutno vrijeme u obliku npr. 05.12.2026 18:09:00
            String vrijeme = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss"));
            // U jedan red ide vrijeme i opis
            fw.write(vrijeme + " - " + opis + "\n");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Greška pri upisu u dnevnik.", "Upozorenje",
                    JOptionPane.WARNING_MESSAGE);
        }
    }


    // Vraća glavni panel forme, da ga Main može staviti u prozor (mainPrivate has private access)
    public JPanel getMainPanel() {
        return mainPanel;
    }
}
