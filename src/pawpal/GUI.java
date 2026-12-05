package pawpal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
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

    private DogDAO dao;
    private DefaultTableModel model;
    private ArrayList<Dog> lista = new ArrayList<>();

    public GUI(DogDAO dao) {
        this.dao = dao;

        // Popisi za combobox
        statusCombo.addItem("U skloništu");
        statusCombo.addItem("Udomljen");
        statusCombo.addItem("Na liječenju");

        velicinaCombo.addItem("Mali");
        velicinaCombo.addItem("Srednji");
        velicinaCombo.addItem("Veliki");

        String[] kolone = {"Ime", "Dob", "Pasmina", "Status", "Veličina", "Težina (kg)"};
        model = new DefaultTableModel(kolone, 0) {
            @Override
            public boolean isCellEditable(int red, int kolona) {
                return false;
            }
        };
        Tabela.setModel(model);

        osvjeziTabelu();




    }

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


    // Vraća glavni panel forme, da ga Main može staviti u prozor (mainPrivate has private access)
    public JPanel getMainPanel() {
        return mainPanel;
    }
}
