public class Buss extends Vagfordon {
    private int antalSaten;

    public Buss(String reg_nr, String agare, String farg, double vikt, int antalSaten) {
        super(reg_nr, agare, farg, vikt);
        if (antalSaten <= 0) {
            throw new IllegalArgumentException("Antal säten måste vara positivt för fan!");
        }
        this.antalSaten = antalSaten;
    }

    public int getAntalSaten() { 
        return antalSaten; 
    }

    @Override
    public String toString() {
        return super.toString() + ", Antal säten: " + antalSaten;
    }
}
