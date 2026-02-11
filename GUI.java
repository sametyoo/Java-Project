import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GUI {
    private JFrame frame;
    private JPanel buttonPanel;
    private JButton transportschiffButton;
    private JButton kreuzfahrtschiffButton;
    private JTextArea infoArea;
    private JScrollPane scrollPane;
    private JScrollPane scrollPane2;

    public GUI(){
        this.frame = new JFrame("Schiff-Informationen");
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.frame.setSize(400, 300);
        this.frame.setLayout(new BorderLayout());
        this.buttonPanel = new JPanel();
        this.transportschiffButton = new JButton("Name alle Transportschiffe");
        this.kreuzfahrtschiffButton = new JButton("Name alle Kreuzfahrtschiffe");
        this.buttonPanel.add(transportschiffButton);
        this.buttonPanel.add(kreuzfahrtschiffButton);
        this.infoArea = new JTextArea();
        this.infoArea.setEditable(false);
        this.infoArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        this.scrollPane = new JScrollPane(infoArea);
        this.scrollPane2 = new JScrollPane(buttonPanel);
        this.frame.add(scrollPane2, BorderLayout.NORTH);
        this.frame.add(scrollPane, BorderLayout.CENTER);
    }
    public static void main(String[] args) {
        GUI gui = new GUI();

        Transportschiff[] transportschiff = new Transportschiff[2];
        transportschiff[0] = new Transportschiff("Ever Given", "Imabari Shipbuilding", 22, 220000, 200000);
        transportschiff[1] = new Transportschiff("Seascape", "Kawasaki Heavy Industries", 20, 180000, 150000);
        Kreuzfahrtschiff[] kreuzfahrtschiff = new Kreuzfahrtschiff[3];
        kreuzfahrtschiff[0] = new Kreuzfahrtschiff("Symphony of the Seas", "STX France", 18, 228081, 6680, true);
        kreuzfahrtschiff[1] = new Kreuzfahrtschiff("Harmony of the Seas", "STX France", 16, 226963, 6780, false);
        kreuzfahrtschiff[2] = new Kreuzfahrtschiff("Oasis of the Seas", "STX France", 14, 226838, 6680, false);
        // Hier könnte ein Kreuzfahrtschiff-Objekt erstellt werden, wenn die Klasse definiert ist

        gui.transportschiffButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                gui.infoArea.setText(""); // Clear the info area
                for (Transportschiff s : transportschiff) {
                    gui.infoArea.append(s.getName() + "\n");
                }
            }
        });

        gui.kreuzfahrtschiffButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                gui.infoArea.setText(""); // Clear the info area
                for (Kreuzfahrtschiff s : kreuzfahrtschiff) {
                    gui.infoArea.append(s.getName() + "\n");
                }
            }
        });
        

        gui.frame.setLocationRelativeTo(null);
        gui.frame.setVisible(true);
    }
}
