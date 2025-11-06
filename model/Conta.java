public class Conta extends Cliente {
    private int id;
    private double saldo;
    private double limiteNegativo;
    private Cliente clienteId;
    private TipoConta tipoContaId;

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

    public double getLimiteNegativo() {
        return limiteNegativo;
    }

    public void setLimiteNegativo(double limiteNegativo) {
        this.limiteNegativo = limiteNegativo;
    }

    public Cliente getClienteId() {
        return clienteId;
    }

    public void setClienteId(Cliente clienteId) {
        this.clienteId = clienteId;
    }

    public TipoConta getTipoContaId() {
        return tipoContaId;
    }

    public void setTipoContaId(TipoConta tipoContaId) {
        this.tipoContaId = tipoContaId;
    }
}
