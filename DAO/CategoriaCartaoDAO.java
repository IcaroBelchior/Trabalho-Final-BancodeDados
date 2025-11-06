import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CategoriaCartaoDAO {
    private Connection connection;

    public CategoriaCartaoDAO(Connection connection) {
        this.connection = connection;
    }

    public void create(CategoriaCartao categoriaCartao) throws SQLException {
        String sql = "INSERT INTO categoria_cartao (descricao) VALUES (?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, categoriaCartao.getDescricao());
            stmt.executeUpdate();
        }
    }

    public CategoriaCartao read(int id) throws SQLException {
        String sql = "SELECT * FROM categoria_cartao WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                CategoriaCartao categoriaCartao = new CategoriaCartao();
                categoriaCartao.setId(rs.getInt("id"));
                categoriaCartao.setDescricao(rs.getString("descricao"));
                return categoriaCartao;
            }
        }
        return null; // Se não encontrado
    }

    public void update(CategoriaCartao categoriaCartao) throws SQLException {
        String sql = "UPDATE categoria_cartao SET descricao = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, categoriaCartao.getDescricao());
            stmt.setInt(2, categoriaCartao.getId());
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM categoria_cartao WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
