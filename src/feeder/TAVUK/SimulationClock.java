package feeder.TAVUK; // Simülasyonun ortak paketi.

import java.awt.GraphicsEnvironment; // GÖRSEL-GRAFİK
import javax.swing.SwingUtilities; // GÖRSEL-GRAFİK

import feeder.gorselVeGrafik.ChickenSnapshot; // GÖRSEL-GRAFİK
import feeder.gorselVeGrafik.SimulationView; // GÖRSEL-GRAFİK

public final class SimulationClock { // Bütün tavuklar için saniyeleri ilerleten ortak saat. GÖRSEL-GRAFİK
    public static final int DURATION = 90; // Simülasyonun toplam saniye sayısı. GÖRSEL-GRAFİK
    private final Monitor monitor; // saniye geçişlerini işleyen yemlik monitörü
    private final int chickenCount; // İlk dağıtımdan önce hazır olması gereken tavuk sayısı.
    private SimulationView view; // GÖRSEL-GRAFİK

    SimulationClock(Monitor monitor, int chickenCount) { // saati monitöre bağlar
        this.monitor = monitor;
        this.chickenCount = chickenCount;
    }



    boolean runSimulation() { // 90 saniye tamamlanırsa true döner
        try {
            if (!monitor.startWhenReady(chickenCount)) {
                return false;
            }
            publishSample(0); // GÖRSEL-GRAFİK
            for (int second = 1; second <= DURATION; second++) { // geçen simülasyon saniyesi
                Thread.sleep(1000); // 1 sn bekler 
                if (!monitor.tick(second)) {
                    return false;
                }
                publishSample(second); // GÖRSEL-GRAFİK
            }
            return true;
        } catch (InterruptedException interrupted) { // saat bekleme sırasında kesildiyse güvenli kapanış
            Thread.currentThread().interrupt();
            return false;
        } finally {
            monitor.stop(); // bekleyen tavukları uyandırır ve simülasyonu sonlandırır
        }
    }

    private void publishSample(int second) { // GÖRSEL-GRAFİK
        if (GraphicsEnvironment.isHeadless()) { // GÖRSEL-GRAFİK
            return; // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK
        ChickenSnapshot[] chickens = monitor.snapshot(); // GÖRSEL-GRAFİK
        SwingUtilities.invokeLater(() -> { // GÖRSEL-GRAFİK
            if (view == null) { // GÖRSEL-GRAFİK
                view = new SimulationView(); // GÖRSEL-GRAFİK
            } // GÖRSEL-GRAFİK
            view.showSample(second, chickens); // GÖRSEL-GRAFİK
        }); // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK
}
