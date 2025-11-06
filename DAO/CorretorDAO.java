import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CorretorDAO {
    private Connection connection;

    public CorretorDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE: Inserir um novo Corretor no banco de dados
    public void create(Corretor corretor) throws SQLException {
        String sql = "INSERT INTO corretor (nome) VALUES (?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, corretor.getNome());
            statement.executeUpdate();
        }
    }

    // READ: Buscar um Corretor específico pelo ID
    public Corretor read(int id) throws SQLException {
        String sql = "SELECT * FROM corretor WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Corretor corretor = new Corretor();
                corretor.setId(resultSet.getInt("id"));
                corretor.setNome(resultSet.getString("nome"));
                return corretor;
            }
        }
        return null;
    }

    // READ ALL: Buscar todos os corretores
    public List<Corretor> readAll() throws SQLException {
        List<Corretor> corretores = new ArrayList<>();
        String sql = "SELECT * FROM corretor";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                Corretor corretor = new Corretor();
                corretor.setId(resultSet.getInt("id"));
                corretor.setNome(resultSet.getString("nome"));
                corretores.add(corretor);
            }
        }
        return corretores;
    }

    // UPDATE: Atualizar um Corretor existente
    public void update(Corretor corretor) throws SQLException {
        String sql = "UPDATE corretor SET nome = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, corretor.getNome());
            statement.setInt(2, corretor.getId());
            statement.executeUpdate();
        }
    }

    // DELETE: Deletar um Corretor pelo ID
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM corretor WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
