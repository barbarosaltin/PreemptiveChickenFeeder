package feeder.gorselVeGrafik; // GÖRSEL-GRAFİK

import feeder.TAVUK.ChickenState; // GÖRSEL-GRAFİK

public final class ChickenSnapshot { // GÖRSEL-GRAFİK
    private final int id; // GÖRSEL-GRAFİK
    private final ChickenState state; // GÖRSEL-GRAFİK
    private final int eaten; // GÖRSEL-GRAFİK
    private final int mealSeconds; // GÖRSEL-GRAFİK
    private final int fullLeft; // GÖRSEL-GRAFİK
    private final int fullSeconds; // GÖRSEL-GRAFİK
    private final int hungerLeft; // GÖRSEL-GRAFİK
    private final int hungerSeconds; // GÖRSEL-GRAFİK

    public ChickenSnapshot(int id, ChickenState state, int eaten, int mealSeconds, // GÖRSEL-GRAFİK
                    int fullLeft, int fullSeconds, int hungerLeft, int hungerSeconds) { // GÖRSEL-GRAFİK
        this.id = id; // GÖRSEL-GRAFİK
        this.state = state; // GÖRSEL-GRAFİK
        this.eaten = eaten; // GÖRSEL-GRAFİK
        this.mealSeconds = mealSeconds; // GÖRSEL-GRAFİK
        this.fullLeft = fullLeft; // GÖRSEL-GRAFİK
        this.fullSeconds = fullSeconds; // GÖRSEL-GRAFİK
        this.hungerLeft = hungerLeft; // GÖRSEL-GRAFİK
        this.hungerSeconds = hungerSeconds; // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    int id() { // GÖRSEL-GRAFİK
        return id; // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    ChickenState state() { // GÖRSEL-GRAFİK
        return state; // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    int eaten() { // GÖRSEL-GRAFİK
        return eaten; // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    int mealSeconds() { // GÖRSEL-GRAFİK
        return mealSeconds; // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    int fullLeft() { // GÖRSEL-GRAFİK
        return fullLeft; // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    int fullSeconds() { // GÖRSEL-GRAFİK
        return fullSeconds; // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    int hungerLeft() { // GÖRSEL-GRAFİK
        return hungerLeft; // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    int hungerSeconds() { // GÖRSEL-GRAFİK
        return hungerSeconds; // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    double saturation() { // GÖRSEL-GRAFİK
        switch (state) { // GÖRSEL-GRAFİK
            case EATING: // GÖRSEL-GRAFİK
                if (eaten == 0) { // GÖRSEL-GRAFİK
                    return hungerSaturation(); // GÖRSEL-GRAFİK
                } // GÖRSEL-GRAFİK
                return 100.0 * eaten / mealSeconds; // GÖRSEL-GRAFİK
            case FULL: // GÖRSEL-GRAFİK
                return 100.0 * fullLeft / fullSeconds; // GÖRSEL-GRAFİK
            case HUNGRY: // GÖRSEL-GRAFİK
                return hungerSaturation(); // GÖRSEL-GRAFİK
            case DEAD: // GÖRSEL-GRAFİK
                return -100.0; // GÖRSEL-GRAFİK
            default: // GÖRSEL-GRAFİK
                throw new AssertionError(state); // GÖRSEL-GRAFİK
        } // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK

    private double hungerSaturation() { // GÖRSEL-GRAFİK
        return 100.0 * (hungerLeft - hungerSeconds) / hungerSeconds; // GÖRSEL-GRAFİK
    } // GÖRSEL-GRAFİK
} // GÖRSEL-GRAFİK
