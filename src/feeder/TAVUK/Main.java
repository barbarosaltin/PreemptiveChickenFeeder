package feeder.TAVUK;

public class Main { 
    public static void main(String[] args) { 

        Monitor monitor = new Monitor(); 
        Chicken[] chickenArray = ChickenConfig.createChickens(monitor); 
        
        
        for (Chicken chicken : chickenArray) { // tüm tavukları thread olarak başlatır
            new Thread(chicken, "Tavuk " + chicken.getId()).start();
        }


        SimulationClock clock = new SimulationClock(monitor, chickenArray.length); // saat
        
        
        if (clock.runSimulation()) {
            System.out.println("90 saniye tamamlandı.");
            for (Chicken chicken : chickenArray) { // son anı ve durumu yazdırır
                System.out.println("Tavuk " + chicken.getId() + " : " + chicken.getState());
            }
        }
    }
}
