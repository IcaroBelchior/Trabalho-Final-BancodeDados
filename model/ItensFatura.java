public class ItensFatura extends FaturaCartao {
    private int id;
    private String descricao;
    private FaturaCartao faturaCartaoId;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public FaturaCartao getFaturaCartaoId() {
        return faturaCartaoId;
    }

    public void setFaturaCartaoId(FaturaCartao faturaCartaoId) {
        this.faturaCartaoId = faturaCartaoId;
    }
}
