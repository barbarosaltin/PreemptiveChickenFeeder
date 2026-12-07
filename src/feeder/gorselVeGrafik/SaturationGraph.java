package feeder.gorselVeGrafik; // GÖRSEL-GRAFİK

import feeder.TAVUK.SimulationClock; // GÖRSEL-GRAFİK
import java.awt.BasicStroke; // GÖRSEL-GRAFİK
import java.awt.Color; // GÖRSEL-GRAFİK
import java.awt.Dimension; // GÖRSEL-GRAFİK
import java.awt.FontMetrics; // GÖRSEL-GRAFİK
import java.awt.Graphics; // GÖRSEL-GRAFİK
import java.awt.Graphics2D; // GÖRSEL-GRAFİK
import java.awt.RenderingHints; // GÖRSEL-GRAFİK
import java.awt.geom.Path2D; // GÖRSEL-GRAFİK
import javax.swing.JPanel; // GÖRSEL-GRAFİK

final class SaturationGraph extends JPanel { // GÖRSEL-GRAFİK
    private static final long serialVersionUID = 1L; // GÖRSEL-GRAFİK
    private static final Color AXIS_COLOR = new Color(0x344154); // GÖRSEL-GRAFİK
    private static final Color GRID_COLOR = new Color(0xDFE5ED); // GÖRSEL-GRAFİK
    private static final Color ZERO_COLOR = new Color(0x9AA9BD); // GÖRSEL-GRAFİK
    private static final Color[] LINE_COLORS = { // GÖRSEL-GRAFİK
        new Color(0x1565C0), new Color(0xCF3028), new Color(0x12824C), // GÖRSEL-GRAFİK
        new Color(0x8135B0), new Color(0xA95700), new Color(0x007E87), // GÖRSEL-GRAFİK
        new Color(0xBC2975), new Color(0x566414), new Color(0x694031), // GÖRSEL-GRAFİK
        new Color(0x354881) // GÖRSEL-GRAFİK
    }; // GÖRSEL-GRAFİK
    private static final int LEGEND_ROW_HEIGHT = 24; // GÖRSEL-GRAFİK
    private final int[] chickenIds; // GÖRSEL-GRAFİK
    private final double[][] history; // GÖRSEL-GRAFİK

    SaturationGraph(int[] chickenIds, double[][] history) { // GÖRSEL-GRAFİK
        this.chickenIds = chickenIds; // GÖRSEL-GRAFİK
        this.history = history; // GÖRSEL-GRAFİK
        setBackground(Color.WHITE); // GÖRSEL-GRAFİK
        setPreferredSize(new Dimension(900, 460)); // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    @Override // GÖRSEL-GRAFİK
    protected void paintComponent(Graphics graphics) { // GÖRSEL-GRAFİK
        super.paintComponent(graphics); // GÖRSEL-GRAFİK
        Graphics2D canvas = (Graphics2D) graphics.create(); // GÖRSEL-GRAFİK
        try { // GÖRSEL-GRAFİK
            canvas.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); // GÖRSEL-GRAFİK
            canvas.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON); // GÖRSEL-GRAFİK
            int left = 64; // GÖRSEL-GRAFİK
            int top = 20; // GÖRSEL-GRAFİK
            int width = getWidth() - left - 24; // GÖRSEL-GRAFİK
            int legendColumns = Math.min(5, Math.max(1, width / 100)); // GÖRSEL-GRAFİK
            int legendRows = (chickenIds.length + legendColumns - 1) / legendColumns; // GÖRSEL-GRAFİK
            int height = getHeight() - top - 62 - legendRows * LEGEND_ROW_HEIGHT; // GÖRSEL-GRAFİK
            if (width <= 0 || height <= 0) { // GÖRSEL-GRAFİK
                return; // GÖRSEL-GRAFİK
            } // GÖRSEL-GRAFİK

            drawAxes(canvas, left, top, width, height); // GÖRSEL-GRAFİK
            drawHistory(canvas, left, top, width, height); // GÖRSEL-GRAFİK
            drawLegend(canvas, left, top + height + 60, width, legendColumns); // GÖRSEL-GRAFİK
        } finally { // GÖRSEL-GRAFİK
            canvas.dispose(); // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    private void drawAxes(Graphics2D canvas, int left, int top, int width, int height) { // GÖRSEL-GRAFİK
        FontMetrics metrics = canvas.getFontMetrics(); // GÖRSEL-GRAFİK
        int bottom = top + height; // GÖRSEL-GRAFİK
        for (int percent = -100; percent <= 100; percent += 25) { // GÖRSEL-GRAFİK
            int y = (int) Math.round(plotY(percent, top, height)); // GÖRSEL-GRAFİK
            canvas.setColor(percent == 0 ? ZERO_COLOR : GRID_COLOR); // GÖRSEL-GRAFİK
            canvas.drawLine(left, y, left + width, y); // GÖRSEL-GRAFİK

            String label = percent > 0 ? "+" + percent : Integer.toString(percent); // GÖRSEL-GRAFİK
            canvas.setColor(AXIS_COLOR); // GÖRSEL-GRAFİK
            canvas.drawString(label, left - metrics.stringWidth(label) - 8, y + metrics.getAscent() / 2 - 1); // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK
        for (int second = 0; second <= SimulationClock.DURATION; second += 10) { // GÖRSEL-GRAFİK
            int x = (int) Math.round(plotX(second, left, width)); // GÖRSEL-GRAFİK
            canvas.setColor(GRID_COLOR); // GÖRSEL-GRAFİK
            canvas.drawLine(x, top, x, bottom); // GÖRSEL-GRAFİK

            String label = Integer.toString(second); // GÖRSEL-GRAFİK
            canvas.setColor(AXIS_COLOR); // GÖRSEL-GRAFİK
            canvas.drawString(label, x - metrics.stringWidth(label) / 2, bottom + 19); // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK

        canvas.setColor(AXIS_COLOR); // GÖRSEL-GRAFİK
        canvas.drawLine(left, top, left, bottom); // GÖRSEL-GRAFİK
        canvas.drawLine(left, bottom, left + width, bottom); // GÖRSEL-GRAFİK

        String timeLabel = "Zaman (sn)"; // GÖRSEL-GRAFİK
        canvas.drawString(timeLabel, left + (width - metrics.stringWidth(timeLabel)) / 2, bottom + 39); // GÖRSEL-GRAFİK

        Graphics2D verticalLabel = (Graphics2D) canvas.create(); // GÖRSEL-GRAFİK
        try { // GÖRSEL-GRAFİK
            String saturationLabel = "Doygunluk (%)"; // GÖRSEL-GRAFİK
            verticalLabel.translate(17, top + (height + metrics.stringWidth(saturationLabel)) / 2); // GÖRSEL-GRAFİK
            verticalLabel.rotate(-Math.PI / 2); // GÖRSEL-GRAFİK
            verticalLabel.drawString(saturationLabel, 0, 0); // GÖRSEL-GRAFİK
        } finally { // GÖRSEL-GRAFİK
            verticalLabel.dispose(); // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    private void drawHistory(Graphics2D canvas, int left, int top, int width, int height) { // GÖRSEL-GRAFİK
        canvas.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND)); // GÖRSEL-GRAFİK
        for (int index = 0; index < chickenIds.length; index++) { // GÖRSEL-GRAFİK
            double[] values = history[index]; // GÖRSEL-GRAFİK
            Path2D path = new Path2D.Double(); // GÖRSEL-GRAFİK
            path.moveTo(left, plotY(values[0], top, height)); // GÖRSEL-GRAFİK
            for (int second = 1; second <= SimulationClock.DURATION; second++) { // GÖRSEL-GRAFİK
                path.lineTo(plotX(second, left, width), plotY(values[second], top, height)); // GÖRSEL-GRAFİK
            } // GÖRSEL-GRAFİK
            canvas.setColor(LINE_COLORS[index]); // GÖRSEL-GRAFİK
            canvas.draw(path); // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    private void drawLegend(Graphics2D canvas, int left, int firstRow, int width, int columns) { // GÖRSEL-GRAFİK
        for (int index = 0; index < chickenIds.length; index++) { // GÖRSEL-GRAFİK
            int x = left + (index % columns) * width / columns; // GÖRSEL-GRAFİK
            int y = firstRow + (index / columns) * LEGEND_ROW_HEIGHT; // GÖRSEL-GRAFİK
            canvas.setColor(LINE_COLORS[index]); // GÖRSEL-GRAFİK
            canvas.drawLine(x, y - 4, x + 20, y - 4); // GÖRSEL-GRAFİK
            canvas.setColor(AXIS_COLOR); // GÖRSEL-GRAFİK
            canvas.drawString("Tavuk " + chickenIds[index], x + 27, y); // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    private static double plotX(int second, int left, int width) { // GÖRSEL-GRAFİK
        return left + width * (second / (double) SimulationClock.DURATION); // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    private static double plotY(double percent, int top, int height) { // GÖRSEL-GRAFİK
        return top + height * ((100 - percent) / 200); // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK
} // GÖRSEL-GRAFİK
