import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TaskManagerApp extends JFrame {
    private DefaultListModel<String> model;
    private JList<String> listazadan;
    private JTextField wejscie;
    private JLabel licznik;

    public TaskManagerApp() {
        setTitle("menedzer zadan");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        model = new DefaultListModel<>();
        listazadan = new JList<>(model);
        wejscie = new JTextField();
        licznik = new JLabel("liczba zadan: 0");

        JButton dodaj = new JButton("dodaj");
        JButton usun = new JButton("usun");

        JPanel gora = new JPanel(new BorderLayout());
        gora.add(wejscie, BorderLayout.CENTER);
        gora.add(dodaj, BorderLayout.EAST);

        JPanel dol = new JPanel(new BorderLayout());
        dol.add(licznik, BorderLayout.WEST);
        dol.add(usun, BorderLayout.SOUTH);

        dodaj.addActionListener(e -> dodajzadanie());
        wejscie.addActionListener(e -> dodajzadanie());
        usun.addActionListener(e -> usunzadanie());

        listazadan.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = listazadan.locationToIndex(e.getPoint());
                    if (index != -1) {
                        model.remove(index);
                        aktualizujlicznik();
                    }
                }
            }
        });

        add(gora, BorderLayout.NORTH);
        add(new JScrollPane(listazadan), BorderLayout.CENTER);
        add(dol, BorderLayout.SOUTH);
    }

    private void dodajzadanie() {
        String tekst = wejscie.getText().trim();
        if (tekst.isEmpty()) {
            JOptionPane.showMessageDialog(this, "pole nie moze byc puste", "blad", JOptionPane.ERROR_MESSAGE);
        } else {
            model.addElement(tekst);
            wejscie.setText("");
            aktualizujlicznik();
        }
    }

    private void usunzadanie() {
        int index = listazadan.getSelectedIndex();
        if (index != -1) {
            model.remove(index);
            aktualizujlicznik();
        }
    }

    private void aktualizujlicznik() {
        licznik.setText("liczba zadan: " + model.getSize());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TaskManagerApp().setVisible(true);
        });
    }
}