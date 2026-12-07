package feeder.gorselVeGrafik; // GÖRSEL-GRAFİK

import feeder.TAVUK.SimulationClock; // GÖRSEL-GRAFİK
import java.awt.BorderLayout; // GÖRSEL-GRAFİK
import java.awt.Color; // GÖRSEL-GRAFİK
import java.awt.Dimension; // GÖRSEL-GRAFİK
import java.awt.Font; // GÖRSEL-GRAFİK
import java.awt.GridLayout; // GÖRSEL-GRAFİK
import java.util.ArrayList; // GÖRSEL-GRAFİK
import javax.swing.BorderFactory; // GÖRSEL-GRAFİK
import javax.swing.JFrame; // GÖRSEL-GRAFİK
import javax.swing.JLabel; // GÖRSEL-GRAFİK
import javax.swing.JPanel; // GÖRSEL-GRAFİK
import javax.swing.JProgressBar; // GÖRSEL-GRAFİK
import javax.swing.JScrollPane; // GÖRSEL-GRAFİK
import javax.swing.JTabbedPane; // GÖRSEL-GRAFİK
import javax.swing.SwingConstants; // GÖRSEL-GRAFİK
import javax.swing.WindowConstants; // GÖRSEL-GRAFİK

public final class SimulationView { // GÖRSEL-GRAFİK
    private static final Color BACKGROUND = new Color(244, 247, 250); // GÖRSEL-GRAFİK
    private static final Color INK = new Color(23, 39, 54); // GÖRSEL-GRAFİK
    private static final Color MUTED = new Color(58, 77, 94); // GÖRSEL-GRAFİK
    private static final Color BORDER = new Color(171, 186, 200); // GÖRSEL-GRAFİK
    private static final Color EATING_COLOR = Color.BLUE; // GÖRSEL-GRAFİK
    private static final Color FULL_COLOR = Color.GREEN; // GÖRSEL-GRAFİK
    private static final Color HUNGRY_COLOR = Color.RED; // GÖRSEL-GRAFİK
    private static final Color DEAD_COLOR = Color.BLACK; // GÖRSEL-GRAFİK
    private JLabel elapsedLabel; // GÖRSEL-GRAFİK
    private JTabbedPane tabs; // GÖRSEL-GRAFİK
    private ChickenPanel[] panels; // GÖRSEL-GRAFİK
    private int[] chickenIds; // GÖRSEL-GRAFİK
    private double[][] history; // GÖRSEL-GRAFİK

    public void showSample(int second, ChickenSnapshot[] chickens) { // GÖRSEL-GRAFİK
        if (tabs == null) { // GÖRSEL-GRAFİK
            createWindow(chickens); // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK
        elapsedLabel.setText(second + " / " + SimulationClock.DURATION + " sn"); // GÖRSEL-GRAFİK
        for (int i = 0; i < chickens.length; i++) { // GÖRSEL-GRAFİK
            ChickenSnapshot chicken = chickens[i]; // GÖRSEL-GRAFİK
            panels[i].showState(chicken); // GÖRSEL-GRAFİK
            history[i][second] = chicken.saturation(); // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK
        if (second == SimulationClock.DURATION) { // GÖRSEL-GRAFİK
            SaturationGraph graph = new SaturationGraph(chickenIds, history); // GÖRSEL-GRAFİK
            tabs.addTab("Doygunluk Grafiği", graph); // GÖRSEL-GRAFİK
            tabs.setSelectedComponent(graph); // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    private void createWindow(ChickenSnapshot[] chickens) { // GÖRSEL-GRAFİK
        JPanel heading = new JPanel(new BorderLayout(16, 0)); // GÖRSEL-GRAFİK
        heading.setBackground(BACKGROUND); // GÖRSEL-GRAFİK
        heading.setBorder(BorderFactory.createEmptyBorder(14, 18, 12, 18)); // GÖRSEL-GRAFİK
        JLabel title = new JLabel("Tavuk Çiftliği"); // GÖRSEL-GRAFİK
        title.setForeground(INK); // GÖRSEL-GRAFİK
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f)); // GÖRSEL-GRAFİK
        elapsedLabel = new JLabel("", SwingConstants.RIGHT); // GÖRSEL-GRAFİK
        elapsedLabel.setForeground(MUTED); // GÖRSEL-GRAFİK
        elapsedLabel.setFont(elapsedLabel.getFont().deriveFont(Font.BOLD, 15f)); // GÖRSEL-GRAFİK
        heading.add(title, BorderLayout.WEST); // GÖRSEL-GRAFİK
        heading.add(elapsedLabel, BorderLayout.EAST); // GÖRSEL-GRAFİK

        JPanel board = new JPanel(new GridLayout(0, 5, 12, 12)); // GÖRSEL-GRAFİK
        board.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16)); // GÖRSEL-GRAFİK
        board.setBackground(BACKGROUND); // GÖRSEL-GRAFİK
        panels = new ChickenPanel[chickens.length]; // GÖRSEL-GRAFİK
        chickenIds = new int[chickens.length]; // GÖRSEL-GRAFİK
        history = new double[chickens.length][SimulationClock.DURATION + 1]; // GÖRSEL-GRAFİK
        for (int i = 0; i < chickens.length; i++) { // GÖRSEL-GRAFİK
            chickenIds[i] = chickens[i].id(); // GÖRSEL-GRAFİK
            panels[i] = new ChickenPanel(chickens[i]); // GÖRSEL-GRAFİK
            board.add(panels[i]); // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK

        JScrollPane scroll = new JScrollPane(board); // GÖRSEL-GRAFİK
        scroll.setBorder(BorderFactory.createEmptyBorder()); // GÖRSEL-GRAFİK
        tabs = new JTabbedPane(); // GÖRSEL-GRAFİK
        tabs.addTab("Canlı İzleme", scroll); // GÖRSEL-GRAFİK

        JFrame window = new JFrame("Tavuk Çiftliği Simülasyonu"); // GÖRSEL-GRAFİK
        window.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE); // GÖRSEL-GRAFİK
        window.add(heading, BorderLayout.NORTH); // GÖRSEL-GRAFİK
        window.add(tabs, BorderLayout.CENTER); // GÖRSEL-GRAFİK
        window.setMinimumSize(new Dimension(640, 400)); // GÖRSEL-GRAFİK
        window.setSize(980, 560); // GÖRSEL-GRAFİK
        window.setLocationRelativeTo(null); // GÖRSEL-GRAFİK
        window.setVisible(true); // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    private static final class ChickenPanel extends JPanel { // GÖRSEL-GRAFİK
        private static final long serialVersionUID = 1L; // GÖRSEL-GRAFİK
        private final JLabel status; // GÖRSEL-GRAFİK
        private final JProgressBar eating; // GÖRSEL-GRAFİK
        private final JProgressBar fullness; // GÖRSEL-GRAFİK
        private final JProgressBar hunger; // GÖRSEL-GRAFİK
        private final ArrayList<JLabel> labels = new ArrayList<>(); // GÖRSEL-GRAFİK

        private ChickenPanel(ChickenSnapshot chicken) { // GÖRSEL-GRAFİK
            super(new GridLayout(4, 1, 0, 7)); // GÖRSEL-GRAFİK
            setPreferredSize(new Dimension(168, 174)); // GÖRSEL-GRAFİK
            setBorder(BorderFactory.createCompoundBorder( // GÖRSEL-GRAFİK
                    BorderFactory.createLineBorder(BORDER), // GÖRSEL-GRAFİK
                    BorderFactory.createEmptyBorder(10, 11, 10, 11))); // GÖRSEL-GRAFİK

            JPanel heading = new JPanel(new BorderLayout(6, 0)); // GÖRSEL-GRAFİK
            heading.setOpaque(false); // GÖRSEL-GRAFİK
            JLabel name = new JLabel("Tavuk " + chicken.id()); // GÖRSEL-GRAFİK
            labels.add(name); // GÖRSEL-GRAFİK
            name.setFont(name.getFont().deriveFont(Font.BOLD, 15f)); // GÖRSEL-GRAFİK
            status = new JLabel("", SwingConstants.RIGHT); // GÖRSEL-GRAFİK
            labels.add(status); // GÖRSEL-GRAFİK
            status.setFont(status.getFont().deriveFont(Font.BOLD, 12f)); // GÖRSEL-GRAFİK
            heading.add(name, BorderLayout.WEST); // GÖRSEL-GRAFİK
            heading.add(status, BorderLayout.EAST); // GÖRSEL-GRAFİK
            add(heading); // GÖRSEL-GRAFİK

            eating = addBar("Yeme ilerlemesi", chicken.mealSeconds()); // GÖRSEL-GRAFİK
            fullness = addBar("Kalan tokluk", chicken.fullSeconds()); // GÖRSEL-GRAFİK
            hunger = addBar("Ölüme kalan süre", chicken.hungerSeconds()); // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK

        private JProgressBar addBar(String label, int maximum) { // GÖRSEL-GRAFİK
            JPanel row = new JPanel(new BorderLayout(0, 2)); // GÖRSEL-GRAFİK
            row.setOpaque(false); // GÖRSEL-GRAFİK
            JLabel caption = new JLabel(label); // GÖRSEL-GRAFİK
            labels.add(caption); // GÖRSEL-GRAFİK
            JProgressBar bar = new JProgressBar(0, maximum); // GÖRSEL-GRAFİK
            bar.setStringPainted(true); // GÖRSEL-GRAFİK
            caption.setLabelFor(bar); // GÖRSEL-GRAFİK
            bar.getAccessibleContext().setAccessibleName(label); // GÖRSEL-GRAFİK
            row.add(caption, BorderLayout.NORTH); // GÖRSEL-GRAFİK
            row.add(bar, BorderLayout.CENTER); // GÖRSEL-GRAFİK
            add(row); // GÖRSEL-GRAFİK
            return bar; // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK

        private void showState(ChickenSnapshot chicken) { // GÖRSEL-GRAFİK
            switch (chicken.state()) { // GÖRSEL-GRAFİK
                case EATING: // GÖRSEL-GRAFİK
                    status.setText("YİYOR"); // GÖRSEL-GRAFİK
                    setBackground(EATING_COLOR); // GÖRSEL-GRAFİK
                    break; // GÖRSEL-GRAFİK
                case FULL: // GÖRSEL-GRAFİK
                    status.setText("TOK"); // GÖRSEL-GRAFİK
                    setBackground(FULL_COLOR); // GÖRSEL-GRAFİK
                    break; // GÖRSEL-GRAFİK
                case HUNGRY: // GÖRSEL-GRAFİK
                    status.setText("ACIKTI"); // GÖRSEL-GRAFİK
                    setBackground(HUNGRY_COLOR); // GÖRSEL-GRAFİK
                    break; // GÖRSEL-GRAFİK
                case DEAD: // GÖRSEL-GRAFİK
                    status.setText("ÖLÜ"); // GÖRSEL-GRAFİK
                    setBackground(DEAD_COLOR); // GÖRSEL-GRAFİK
                    break; // GÖRSEL-GRAFİK
            } // GÖRSEL-GRAFİK
            Color textColor = getBackground() == FULL_COLOR || getBackground() == HUNGRY_COLOR // GÖRSEL-GRAFİK
                    ? Color.BLACK : Color.WHITE; // GÖRSEL-GRAFİK
            for (JLabel label : labels) { // GÖRSEL-GRAFİK
                label.setForeground(textColor); // GÖRSEL-GRAFİK
            } // GÖRSEL-GRAFİK
            updateBar(eating, chicken.eaten()); // GÖRSEL-GRAFİK
            updateBar(fullness, chicken.fullLeft()); // GÖRSEL-GRAFİK
            updateBar(hunger, chicken.hungerLeft()); // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK

        private static void updateBar(JProgressBar bar, int seconds) { // GÖRSEL-GRAFİK
            bar.setValue(seconds); // GÖRSEL-GRAFİK
            bar.setString(seconds + " / " + bar.getMaximum() + " sn"); // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK
} // GÖRSEL-GRAFİK
