import java.sql.Date;

public class CartaoCredito extends Conta {
    private int id;
    private Date dataFechamento;
    private double limite_credito;
    private CategoriaCartao categoriaCartaoId;
    private Conta contaId;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDataFechamento() {
        return dataFechamento;
    }

    public void setDataFechamento(Date dataFechamento) {
        this.dataFechamento = dataFechamento;
    }

    public double getLimiteCredito() {
        return limite_credito;
    }

    public void setLimiteCredito(double limite_credito) {
        this.limite_credito = limite_credito;
    }

    public CategoriaCartao getCategoriaCartaoId() {
        return categoriaCartaoId;
    }

    public void setCategoriaCartaoId(CategoriaCartao categoriaCartaoId) {
        this.categoriaCartaoId = categoriaCartaoId;
    }

    public Conta getContaId() {
        return contaId;
    }

    public void setContaId(Conta contaId) {
        this.contaId = contaId;
    }
}