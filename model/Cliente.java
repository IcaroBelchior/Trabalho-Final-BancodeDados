public class Cliente extends Pessoa {
    private String fator_risco;
    private double rendaMensal;
    private Pessoa pessoa_id;

    public String getFator_Risco() {
        return fator_risco;
    }

    public void setFator_Risco(String fator_risco) {
        this.fator_risco = fator_risco;
    }

    public double getRendaMensal() {
        return rendaMensal;
    }

    public void setRendaMensal(double rendaMensal) {
        this.rendaMensal = rendaMensal;
    }

    public Pessoa getPessoa_Id() {
        return pessoa_id;
    }

    public void setPessoa_Id(Pessoa pessoa_id) {
        this.pessoa_id = pessoa_id;
    }
}
