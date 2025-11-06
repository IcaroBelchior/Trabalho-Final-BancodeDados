import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BandeiraCartaoDAO {
    
    private Connection connection;

    // Construtor para inicializar a conexão com o banco de dados
    public BandeiraCartaoDAO(Connection connection) {
        this.connection = connection;
    }

    // Método para inserir uma nova bandeira de cartão
    public void inserir(BandeiraCartao bandeiraCartao) throws SQLException {
        String sql = "INSERT INTO bandeira_cartao (descricao) VALUES (?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, bandeiraCartao.getDescricao());
            stmt.executeUpdate();
        }
    }

    // Método para atualizar uma bandeira de cartão existente
    public void atualizar(BandeiraCartao bandeiraCartao) throws SQLException {
        String sql = "UPDATE bandeira_cartao SET descricao = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, bandeiraCartao.getDescricao());
            stmt.setInt(2, bandeiraCartao.getId());
            stmt.executeUpdate();
        }
    }

    // Método para deletar uma bandeira de cartão
    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM bandeira_cartao WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    // Método para buscar uma bandeira de cartão pelo ID
    public BandeiraCartao buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM bandeira_cartao WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    BandeiraCartao bandeiraCartao = new BandeiraCartao();
                    bandeiraCartao.setId(rs.getInt("id"));
                    bandeiraCartao.setDescricao(rs.getString("descricao"));
                    return bandeiraCartao;
                }
            }
        }
        return null;  // Retorna null se não encontrar o ID
    }

    // Método para listar todas as bandeiras de cartão
    public List<BandeiraCartao> listarTodos() throws SQLException {
        List<BandeiraCartao> bandeiras = new ArrayList<>();
        String sql = "SELECT * FROM bandeira_cartao";
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                BandeiraCartao bandeiraCartao = new BandeiraCartao();
                bandeiraCartao.setId(rs.getInt("id"));
                bandeiraCartao.setDescricao(rs.getString("descricao"));
                bandeiras.add(bandeiraCartao);
            }
        }
        return bandeiras;
    }
}
