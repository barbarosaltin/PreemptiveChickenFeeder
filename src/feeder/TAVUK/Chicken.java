package feeder.TAVUK; 

import feeder.gorselVeGrafik.ChickenSnapshot; // GÖRSEL-GRAFİK

final class Chicken implements Runnable { 
    private final int id; // tavuk id
    private final int c; // tam doyma süresi
    private final int t; // tam tokluk süresi
    private final int s; // açlığa dayanma süresi
    private final Monitor monitor; // ortak monitör
    private ChickenState state = ChickenState.HUNGRY; // tüm tavuklar ac basliyor
    private int eaten; // kaç saniye yedi
    private int fullLeft; // açlığa kaç saniye kaldı
    private int hungerLeft; // açken ölmeye kaç saniyesi kaldı
    private int deadline; // kaçıncı saniyeye kadar vakti var edf

    Chicken(int id, int c, int t, int s, Monitor monitor) { 
        if (c <= 0 || t <= 0 || s <= 0) {
            throw new IllegalArgumentException("C, T ve S pozitif olmalı. Tavuk " + id);
        }
        this.id = id;
        this.c = c;
        this.t = t;
        this.s = s;
        this.monitor = monitor;
        hungerLeft = s;
        deadline = t+s;
        
    }



    int getId() { 
        return id;}
    int getC() { 
        return c;}
    int getS() { 
        return s;}
    int getDeadline() { 
        return deadline;}
    ChickenState getState() {
        return state;
    }



    void startEating() { // tavuk yemliği alır monitör kilidi altında çağrılır
        state = ChickenState.EATING;
    }



    @Override
    public void run() { // tavuk threadi başlar ve monitör kilidi altında bekler
        try {
            monitor.participate(this); // her tavuk aynı monitörü paylaşır
        } catch (InterruptedException interrupted) { // beklerken bir hata oluşursa güvenli kapanış
            monitor.stop();// tüm tavukları uyandırır ve sonlandırır
           
        }
    }



    private int earnedFullTime() {
        return (eaten * t / c); // yediği süreye göre kazandığı tokluk süresi
    }



    void leaveFeeder() { // yemliği bırakma metodu monitör cagırır ve tavuğu günceller
        hungerLeft = s; 
        fullLeft = earnedFullTime(); //T yemlikten çıkarken yediği kadar tokluk süresi kazanır
        eaten = 0; 
        if (fullLeft > 0) {  
            state = ChickenState.FULL;
        } else {// açlığa kalan süre 0 ise tekrar aç durumuna gelir
            state = ChickenState.HUNGRY;
        }
    }



    void advance(int second) { // monitör kilidi altında geçen bir saniyeyi işler
        switch (state) {
            case EATING:// yemlikte yemek yiyor
                eaten++;        
                hungerLeft = s; // açlığa kalan süre sıfırlanır
                deadline = second + earnedFullTime() + s; 
                
                if (eaten == c) {
                    leaveFeeder();
                }
                break;
            case FULL:
                fullLeft--;
                deadline = second + fullLeft + s;
                if (fullLeft == 0) {
                    state = ChickenState.HUNGRY;
                }
                break;
            case HUNGRY:
                hungerLeft--;
                deadline = second + hungerLeft;
                if (hungerLeft == 0) {
                    state = ChickenState.DEAD;
                    deadline = Integer.MAX_VALUE;
                }
                break;
            case DEAD:
                break;
        }
    }
    ChickenSnapshot snapshot() { // GÖRSEL-GRAFİK
        return new ChickenSnapshot(id, state, eaten, c, fullLeft, t, hungerLeft, s); // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK
}
