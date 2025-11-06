public class CartaoTransacao extends CartaoCredito {
    private int id;
    private String tipoCartao;
    private String cvc;
    private String numeroCartao;
    private String nomeCartao;
    private String tipoTransacao;
    private CartaoCredito cartaoId;
    private BandeiraCartao bandeira_cartao_id;
    private boolean is_internacional;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipoCartao() {
        return tipoCartao;
    }

    public void setTipoCartao(String tipoCartao) {
        this.tipoCartao = tipoCartao;
    }

    public String getCvc() {
        return cvc;
    }

    public void setCvc(String cvc) {
        this.cvc = cvc;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public String getNomeCartao() {
        return nomeCartao;
    }

    public void setNomeCartao(String nomeCartao) {
        this.nomeCartao = nomeCartao;
    }

    public String getTipoTransacao() {
        return tipoTransacao;
    }

    public void setTipoTransacao(String tipoTransacao) {
        this.tipoTransacao = tipoTransacao;
    }

    public CartaoCredito getCartaoId() {
        return cartaoId;
    }

    public void setCartaoId(CartaoCredito cartaoId) {
        this.cartaoId = cartaoId;
    }

    public BandeiraCartao getBandeiraCartaoId() {
        return bandeira_cartao_id;
    }

    public void setBandeiraCartaoId(BandeiraCartao bandeira_cartao_id) {
        this.bandeira_cartao_id = bandeira_cartao_id;
    }

    public boolean isInternacional() {
        return is_internacional;
    }

    public void setInternacional(boolean is_internacional) {
        this.is_internacional = is_internacional;
    }
}
