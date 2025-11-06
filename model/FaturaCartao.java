import java.sql.Date;

public class FaturaCartao extends CartaoCredito{
    private int id;
    private String mesReferencia;
    private String anoReferencia;
    private String valor;
    private Date dataPagamento;
    private CartaoCredito cartao_credito_id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMesReferencia() {
        return mesReferencia;
    }

    public void setMesReferencia(String mesReferencia) {
        this.mesReferencia = mesReferencia;
    }

    public String getAnoReferencia() {
        return anoReferencia;
    }

    public void setAnoReferencia(String anoReferencia) {
        this.anoReferencia = anoReferencia;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public Date getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(Date dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public CartaoCredito getCartaoCreditoId() {
        return cartao_credito_id;
    }

    public void setCartaoCreditoId(CartaoCredito cartao_credito_id) {
        this.cartao_credito_id = cartao_credito_id;
    }
}
