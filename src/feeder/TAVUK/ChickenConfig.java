package feeder.TAVUK; 

public final class ChickenConfig { 
    
    private static final int[][] VALUES = {
    //  id__c__t__s  
        {0, 15, 20, 10}, 
        {1,  4, 15, 6},
        {2, 12, 25, 11}, 
        {3,  5, 12, 7}, 
        {4, 15, 30, 28}, 
        {5,  6, 18,  8}, 
        {6,  10, 22, 15}, 
        {7,  3, 10, 4}, 
        {8, 14, 28, 12},
        {9,  7, 19, 10}
    };

    private ChickenConfig() {} 



    static Chicken[] createChickens(Monitor monitor) { 
        Chicken[] chickenArray = new Chicken[VALUES.length]; 
        for (int i = 0; i < VALUES.length; i++) { 
            int[] row = VALUES[i]; 
            chickenArray[i] = new Chicken(row[0], row[1], row[2], row[3], monitor);
        }
        return chickenArray;
    }
}
