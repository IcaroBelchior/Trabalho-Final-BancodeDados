import java.sql.Date;

public class BoletoCustomizado extends TipoBoletoCustomizado{
    private int id;
    private String valor;
    private Date vencimento;
    private Date geracao;
    private String codigoBarras;
    private TipoBoletoCustomizado tipoBoletoCustomizadoId;
    private FaturaCartao faturaCartaoId;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public Date getVencimento() {
        return vencimento;
    }

    public void setVencimento(Date vencimento) {
        this.vencimento = vencimento;
    }

    public Date getGeracao() {
        return geracao;
    }

    public void setGeracao(Date geracao) {
        this.geracao = geracao;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public TipoBoletoCustomizado getTipoBoletoCustomizadoId() {
        return tipoBoletoCustomizadoId;
    }

    public void setTipoBoletoCustomizadoId(TipoBoletoCustomizado tipoBoletoCustomizadoId) {
        this.tipoBoletoCustomizadoId = tipoBoletoCustomizadoId;
    }

    public FaturaCartao getFaturaCartaoId() {
        return faturaCartaoId;
    }

    public void setFaturaCartaoId(FaturaCartao faturaCartaoId) {
        this.faturaCartaoId = faturaCartaoId;
    }
}
