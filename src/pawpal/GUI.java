package pawpal;

import javax.swing.*;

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

    public GUI() {
        statusCombo.addItem("U skloništu");
        statusCombo.addItem("Udomljen");
        statusCombo.addItem("Na liječenju");

        velicinaCombo.addItem("Mali");
        velicinaCombo.addItem("Srednji");
        velicinaCombo.addItem("Veliki");

    }



    // Vraća glavni panel forme, da ga Main može staviti u prozor (mainPrivate has private access)
    public JPanel getMainPanel() {
        return mainPanel;
    }
}
