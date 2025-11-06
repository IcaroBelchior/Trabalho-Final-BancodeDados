import java.sql.Date;

public class Compra extends CartaoTransacao {
    private int id;
    private double valor;
    private int quantidadeParcela;
    private double taxaParcelamento;
    private String credor;
    private CartaoTransacao cartaoTransacaoId;
    private Corretor corretorId;
    private Date dataCompra;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public int getQuantidadeParcela() {
        return quantidadeParcela;
    }

    public void setQuantidadeParcela(int quantidadeParcela) {
        this.quantidadeParcela = quantidadeParcela;
    }

    public double getTaxaParcelamento() {
        return taxaParcelamento;
    }

    public void setTaxaParcelamento(double taxaParcelamento) {
        this.taxaParcelamento = taxaParcelamento;
    }

    public String getCredor() {
        return credor;
    }

    public void setCredor(String credor) {
        this.credor = credor;
    }

    public CartaoTransacao getCartaoTransacaoId() {
        return cartaoTransacaoId;
    }

    public void setCartaoTransacaoId(CartaoTransacao cartaoTransacaoId) {
        this.cartaoTransacaoId = cartaoTransacaoId;
    }

    public Corretor getCorretorId() {
        return corretorId;
    }

    public void setCorretorId(Corretor corretorId) {
        this.corretorId = corretorId;
    }

    public Date getDataCompra() {
        return dataCompra;
    }

    public void setDataCompra(Date dataCompra) {
        this.dataCompra = dataCompra;
    }
}
