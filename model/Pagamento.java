import java.sql.Date;

public class Pagamento extends BoletoCustomizado{
    private int id;
    private String valorTotal;
    private Date dataPagamento;
    private String valorParcial;
    private FaturaCartao faturaCartaoId;
    private BoletoCustomizado boletoCustumizadoId;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(String valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Date getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(Date dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public String getValorParcial() {
        return valorParcial;
    }

    public void setValorParcial(String valorParcial) {
        this.valorParcial = valorParcial;
    }

    public FaturaCartao getFaturaCartaoId() {
        return faturaCartaoId;
    }

    public void setFaturaCartaoId(FaturaCartao faturaCartaoId) {
        this.faturaCartaoId = faturaCartaoId;
    }

    public BoletoCustomizado getBoletoCustomizadoId() {
        return boletoCustumizadoId;
    }

    public void setBoletoCustomizadoId(BoletoCustomizado boletoCustumizadoId) {
        this.boletoCustumizadoId = boletoCustumizadoId;
    }
}
