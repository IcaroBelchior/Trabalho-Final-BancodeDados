import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TipoBoletoCustomizadoDAO {
    private Connection connection;

    public TipoBoletoCustomizadoDAO(Connection connection) {
        this.connection = connection;
    }

    public void create(TipoBoletoCustomizado tipoBoleto) throws SQLException {
        String sql = "INSERT INTO tipo_boleto_customizado (descricao) VALUES (?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, tipoBoleto.getDescricao());
            stmt.executeUpdate();
        }
    }

    public TipoBoletoCustomizado read(int id) throws SQLException {
        String sql = "SELECT * FROM tipo_boleto_customizado WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                TipoBoletoCustomizado tipoBoleto = new TipoBoletoCustomizado();
                tipoBoleto.setId(rs.getInt("id"));
                tipoBoleto.setDescricao(rs.getString("descricao"));
                return tipoBoleto;
            }
        }
        return null; // Se não encontrado
    }

    public void update(TipoBoletoCustomizado tipoBoleto) throws SQLException {
        String sql = "UPDATE tipo_boleto_customizado SET descricao = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, tipoBoleto.getDescricao());
            stmt.setInt(2, tipoBoleto.getId());
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM tipo_boleto_customizado WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
