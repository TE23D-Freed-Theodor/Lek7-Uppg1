public class Lastbil extends Vagfordon {
    private double lastkapacitet; 

    public Lastbil(String reg_nr, String agare, String farg, double vikt, double lastkapacitet) {
        super(reg_nr, agare, farg, vikt);
        if (lastkapacitet <= 0) {
            throw new IllegalArgumentException("Lastkapacitet måste vara positiv!");
        }
        this.lastkapacitet = lastkapacitet;
    }

    public double getLastkapacitet() { return lastkapacitet; }

    @Override
    public String toString() {
        return super.toString() + ", Lastkapacitet: " + lastkapacitet + " kg";
    }
}
