import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItensFaturaDAO {
    private Connection connection;

    public ItensFaturaDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE: Inserir um novo item de fatura no banco de dados
    public void create(ItensFatura item) throws SQLException {
        String sql = "INSERT INTO itens_fatura (descricao, fatura_cartao_id) VALUES (?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, item.getDescricao());
            statement.setInt(2, item.getFaturaCartaoId().getId());  // Supondo que FaturaCartao tem o método getId()
            statement.executeUpdate();
        }
    }

    // READ: Buscar um item de fatura específico pelo ID
    public ItensFatura read(int id) throws SQLException {
        String sql = "SELECT * FROM itens_fatura WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                ItensFatura item = new ItensFatura();
                item.setId(resultSet.getInt("id"));
                item.setDescricao(resultSet.getString("descricao"));

                // Buscar a fatura relacionada
                // item.setFaturaCartaoId(faturaCartaoDAO.read(resultSet.getInt("fatura_cartao_id")));

                return item;
            }
        }
        return null;
    }

    // READ ALL: Buscar todos os itens de fatura
    public List<ItensFatura> readAll() throws SQLException {
        List<ItensFatura> itens = new ArrayList<>();
        String sql = "SELECT * FROM itens_fatura";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                ItensFatura item = new ItensFatura();
                item.setId(resultSet.getInt("id"));
                item.setDescricao(resultSet.getString("descricao"));

                // Buscar a fatura relacionada
                // item.setFaturaCartaoId(faturaCartaoDAO.read(resultSet.getInt("fatura_cartao_id")));

                itens.add(item);
            }
        }
        return itens;
    }

    // UPDATE: Atualizar um item de fatura existente
    public void update(ItensFatura item) throws SQLException {
        String sql = "UPDATE itens_fatura SET descricao = ?, fatura_cartao_id = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, item.getDescricao());
            statement.setInt(2, item.getFaturaCartaoId().getId());
            statement.setInt(3, item.getId());
            statement.executeUpdate();
        }
    }

    // DELETE: Deletar um item de fatura pelo ID
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM itens_fatura WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
    
}
