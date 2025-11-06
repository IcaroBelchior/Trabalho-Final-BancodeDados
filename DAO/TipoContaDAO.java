import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TipoContaDAO {
    private Connection connection;

    public TipoContaDAO(Connection connection) {
        this.connection = connection;
    }

    public void create(TipoConta tipoConta) throws SQLException {
        String sql = "INSERT INTO tipo_conta (descricao) VALUES (?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, tipoConta.getDescricao());
            stmt.executeUpdate();
        }
    }

    public TipoConta read(int id) throws SQLException {
        String sql = "SELECT * FROM tipo_conta WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                TipoConta tipoConta = new TipoConta();
                tipoConta.setId(rs.getInt("id"));
                tipoConta.setDescricao(rs.getString("descricao"));
                return tipoConta;
            }
        }
        return null; // Se não encontrado
    }

    public void update(TipoConta tipoConta) throws SQLException {
        String sql = "UPDATE tipo_conta SET descricao = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, tipoConta.getDescricao());
            stmt.setInt(2, tipoConta.getId());
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM tipo_conta WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
