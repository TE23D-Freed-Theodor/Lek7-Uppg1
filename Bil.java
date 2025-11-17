public class Bil extends Vagfordon {
    private int sittplatser;

    public Bil(String reg_nr, String agare, String farg, double vikt, int sittplatser) {
        super(reg_nr, agare, farg, vikt);
        if (sittplatser <= 0) {
            throw new IllegalArgumentException("Sittplatser måste vara positivt.");
        }
        this.sittplatser = sittplatser;
    }

    public int getSittplatser() {
        return sittplatser;
    }

    @Override
    public String toString() {
        return super.toString() + ", Sittplatser: " + sittplatser;
    }
}
