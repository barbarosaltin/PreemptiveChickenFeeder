package feeder.TAVUK; 
import java.util.ArrayList;
import feeder.gorselVeGrafik.ChickenSnapshot; // GÖRSEL-GRAFİK

final class Monitor {
    private static final int CAPACITY = 3; // yemlik sayısı
    private final ArrayList<Chicken> registered = new ArrayList<>(); // kaydolan tavukların listesi
    private int second; // işlenen saniye
    private int pending; // Bu saniyeyi henüz işlememiş canlı thread sayısı.
    private boolean stopped; // Bütün bekleme döngüleri için kapanış işareti.





    synchronized void participate(Chicken chicken) throws InterruptedException { 
        registered.add(chicken);
        notifyAll(); // KAYDI BEKLEYEN SAATE HABER VERİR
        int processed = 0; // Bu thread'in işlediği son saniye
        while (!stopped && chicken.getState() != ChickenState.DEAD) {
            while (!stopped && processed == second) {
                wait(); // YENİ SANİYE GELENE KADAR KİLİDİ BIRAKIR
            }
            if (!stopped) {
                chicken.advance(second);
                processed = second;
                pending--;
                if (pending == 0) {
                    notifyAll(); // SON TAVUK BU SANİYENİN BİTTİĞİNİ SAATE BİLDİRİR
                }
            }
        }
    }






    synchronized boolean startWhenReady(int count) throws InterruptedException { 
        while (!stopped && registered.size() < count) {
            wait(); // tüm tavuklar hazır olana kadar kilidi serbest bırakır 
        }
        if (!stopped) {
            allocate();
        }
        return !stopped;
    }// tüm tavukların karşılaştırmak içindir





    synchronized boolean tick(int next) throws InterruptedException { //  yeni saniyeyi başlatır ve hayattakilerin işlemesini bekler 
        if (stopped) {
            return false;
        }
        second = next;
        pending = 0;
        for (Chicken chicken : registered) { // tavuk sayısı kadar döner
            if (chicken.getState() != ChickenState.DEAD) {
                pending++;// canlı tavuk sayısını tutar
            }
        }
        notifyAll(); // yeni saniye bekleyen tavukları uyandırır
        while (!stopped && pending > 0) {
            wait(); // tüm tavuklar bu saniyeyi işleyene kadar bekler
        }
        if (!stopped && second < SimulationClock.DURATION) {
            allocate();
        }
        return !stopped;
    }






    private void allocate() { // yemlik dağıtımını yapar
        ArrayList<Chicken> candidates = new ArrayList<>(); //  tavukların ortak EDF listesi
        for (Chicken chicken : registered) { // tavuk aç mı yoksa yemlikte mi bakar
            if (chicken.getState() == ChickenState.HUNGRY || chicken.getState() == ChickenState.EATING) {
                candidates.add(chicken);
            }
        }
        candidates.sort(Monitor::comparePriority); //  EDFye göre sıralar
        for (int rank = 0; rank < candidates.size(); rank++) {
            Chicken chicken = candidates.get(rank);
            if (rank < CAPACITY) {
                chicken.startEating();
            } else if (chicken.getState() == ChickenState.EATING) {
                chicken.leaveFeeder();
            }
        }
    }






    private static int comparePriority(Chicken chicken, Chicken otherChicken) { // EDF SIRALAMASI
        if (chicken.getDeadline() != otherChicken.getDeadline()) {
            // 1. seçim deadline ı kısa olan önde olur
            return Integer.compare(chicken.getDeadline(), otherChicken.getDeadline());
        }
        if (chicken.getC() != otherChicken.getC()) {
            // 2. seçim deadlinelar eşitse doyma süresi(c) kısa olan önde olur
            return Integer.compare(chicken.getC(), otherChicken.getC());
        }
        if (chicken.getS() != otherChicken.getS()) {
            // 3. seçim deadline ve doyma süreleri(C) de eşitse açlığa dayanma süresi(s) uzun olan önde olur
            return Integer.compare(otherChicken.getS(), chicken.getS());
        }
        // her şey eşitse değişim olmaz 
        return Boolean.compare(otherChicken.getState() == ChickenState.EATING, chicken.getState() == ChickenState.EATING);
    }






    synchronized void stop() { // güvenli kapanış 
        stopped = true;
        notifyAll(); // tüm threadleri uynadırır ki çıkış yapsınlar
    }






    
    synchronized ChickenSnapshot[] snapshot() { // GÖRSEL-GRAFİK
        return registered.stream() // GÖRSEL-GRAFİK
                .sorted(java.util.Comparator.comparingInt(Chicken::getId)) // GÖRSEL-GRAFİK
                .map(Chicken::snapshot) // GÖRSEL-GRAFİK
                .toArray(ChickenSnapshot[]::new); // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK
}
