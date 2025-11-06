public class Reserva extends Conta {
    private int id;
    private double saldo;
    private double taxa;
    private String reservacol;
    private Conta conta_id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getTaxa() {
        return taxa;
    }

    public void setTaxa(double taxa) {
        this.taxa = taxa;
    }

    public String getReservacol() {
        return reservacol;
    }

    public void setReservacol(String reservacol) {
        this.reservacol = reservacol;
    }

    public Conta getConta_id() {
        return conta_id;
    }

    public void setConta_id(Conta conta_id) {
        this.conta_id = conta_id;
    }
}
