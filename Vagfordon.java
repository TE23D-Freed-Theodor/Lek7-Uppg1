public class Vagfordon {
    protected String reg_nr;
    protected String agare;
    protected String farg;
    protected double vikt;

    public Vagfordon(String reg_nr, String agare, String farg, double vikt) {
        setReg_nr(reg_nr); 
        this.agare = agare;
        this.farg = farg;
        this.vikt = vikt;
    }

    public String getReg_nr() { return reg_nr; }
    public String getAgare() { return agare; }
    public String getFarg() { return farg; }
    public double getVikt() { return vikt; }

    public void setReg_nr(String reg_nr) {
        if (!reg_nr.matches("[A-Za-z]{3}[0-9]{3}")) {
            throw new IllegalArgumentException("Fel registreringsnummer (format ABC123).");
        }
        this.reg_nr = reg_nr;
    }

    @Override
    public String toString() {
        return "Reg.nr: " + reg_nr + ", Ägare: " + agare + ", Färg: " + farg + ", Vikt: " + vikt + " kg";
    }
}
