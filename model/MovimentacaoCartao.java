import java.time.LocalDateTime;

public class MovimentacaoCartao extends CartaoTransacao{
    private int id;
    private LocalDateTime dataMovimentacao;
    private double valor;
    private CartaoTransacao cartaoTransacaoId;
    private String tipoMovimentacao;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getDataMovimentacao() {
        return dataMovimentacao;
    }

    public void setDataMovimentacao(LocalDateTime dataMovimentacao) {
        this.dataMovimentacao = dataMovimentacao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public CartaoTransacao getCartaoTransacaoId() {
        return cartaoTransacaoId;
    }

    public void setCartaoTransacaoId(CartaoTransacao cartaoTransacaoId) {
        this.cartaoTransacaoId = cartaoTransacaoId;
    }

    public String getTipoMovimentacao() {
        return tipoMovimentacao;
    }

    public void setTipoMovimentacao(String tipoMovimentacao) {
        this.tipoMovimentacao = tipoMovimentacao;
    }

}
