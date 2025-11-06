import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class BoletoCustomizadoDAO {
    private Connection connection;

    public BoletoCustomizadoDAO(Connection connection) {
        this.connection = connection;
    }

    // READ: Buscar um boleto customizado pelo ID
    public BoletoCustomizado read(int id) throws SQLException {
        String sql = "SELECT * FROM boleto_customizado WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                BoletoCustomizado boletoCustomizado = new BoletoCustomizado();
                boletoCustomizado.setId(resultSet.getInt("id"));
                // Set other properties as needed
                return boletoCustomizado;
            }
        }
        return null;
    }

    // Método para inserir um novo boleto customizado
    public void inserir(BoletoCustomizado boletoCustomizado) throws SQLException {
        String sql = "INSERT INTO boleto_customizado (valor, vencimento, geracao, codigo_barras, tipo_boleto_customizado_id, fatura_cartao_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, boletoCustomizado.getValor());
            stmt.setDate(2, new java.sql.Date(boletoCustomizado.getVencimento().getTime()));
            stmt.setDate(3, new java.sql.Date(boletoCustomizado.getGeracao().getTime()));
            stmt.setString(4, boletoCustomizado.getCodigoBarras());
            stmt.setInt(5, boletoCustomizado.getTipoBoletoCustomizadoId().getId());
            stmt.setInt(6, boletoCustomizado.getFaturaCartaoId().getId());
            stmt.executeUpdate();
        }
    }

    // Método para atualizar um boleto customizado existente
    public void atualizar(BoletoCustomizado boletoCustomizado) throws SQLException {
        String sql = "UPDATE boleto_customizado SET valor = ?, vencimento = ?, geracao = ?, codigo_barras = ?, tipo_boleto_customizado_id = ?, fatura_cartao_id = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, boletoCustomizado.getValor());
            stmt.setDate(2, new java.sql.Date(boletoCustomizado.getVencimento().getTime()));
            stmt.setDate(3, new java.sql.Date(boletoCustomizado.getGeracao().getTime()));
            stmt.setString(4, boletoCustomizado.getCodigoBarras());
            stmt.setInt(5, boletoCustomizado.getTipoBoletoCustomizadoId().getId());
            stmt.setInt(6, boletoCustomizado.getFaturaCartaoId().getId());
            stmt.setInt(7, boletoCustomizado.getId());
            stmt.executeUpdate();
        }
    }

    // Método para deletar um boleto customizado pelo ID
    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM boleto_customizado WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    // Método para buscar um boleto customizado pelo ID
    public BoletoCustomizado buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM boleto_customizado WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    BoletoCustomizado boletoCustomizado = new BoletoCustomizado();
                    boletoCustomizado.setId(rs.getInt("id"));
                    boletoCustomizado.setValor(rs.getString("valor"));
                    boletoCustomizado.setVencimento(rs.getDate("vencimento"));
                    boletoCustomizado.setGeracao(rs.getDate("geracao"));
                    boletoCustomizado.setCodigoBarras(rs.getString("codigo_barras"));

                    // Carregar o TipoBoletoCustomizado
                    TipoBoletoCustomizado tipoBoletoCustomizado = new TipoBoletoCustomizado();
                    tipoBoletoCustomizado.setId(rs.getInt("tipo_boleto_customizado_id"));
                    boletoCustomizado.setTipoBoletoCustomizadoId(tipoBoletoCustomizado);

                    // Carregar o FaturaCartao
                    FaturaCartao faturaCartao = new FaturaCartao();
                    faturaCartao.setId(rs.getInt("fatura_cartao_id"));
                    boletoCustomizado.setFaturaCartaoId(faturaCartao);

                    return boletoCustomizado;
                }
            }
        }
        return null;
    }

    // Método para listar todos os boletos customizados
    public List<BoletoCustomizado> listarTodos() throws SQLException {
        List<BoletoCustomizado> boletos = new ArrayList<>();
        String sql = "SELECT * FROM boleto_customizado";
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                BoletoCustomizado boletoCustomizado = new BoletoCustomizado();
                boletoCustomizado.setId(rs.getInt("id"));
                boletoCustomizado.setValor(rs.getString("valor"));
                boletoCustomizado.setVencimento(rs.getDate("vencimento"));
                boletoCustomizado.setGeracao(rs.getDate("geracao"));
                boletoCustomizado.setCodigoBarras(rs.getString("codigo_barras"));

                // Carregar o TipoBoletoCustomizado
                TipoBoletoCustomizado tipoBoletoCustomizado = new TipoBoletoCustomizado();
                tipoBoletoCustomizado.setId(rs.getInt("tipo_boleto_customizado_id"));
                boletoCustomizado.setTipoBoletoCustomizadoId(tipoBoletoCustomizado);

                // Carregar o FaturaCartao
                FaturaCartao faturaCartao = new FaturaCartao();
                faturaCartao.setId(rs.getInt("fatura_cartao_id"));
                boletoCustomizado.setFaturaCartaoId(faturaCartao);

                boletos.add(boletoCustomizado);
            }
        }
        return boletos;
    }

}
