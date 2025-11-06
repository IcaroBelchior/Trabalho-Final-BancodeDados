import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PessoaDAO {
    private Connection connection;

    public PessoaDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE: Inserir uma nova pessoa no banco de dados
    public void create(Pessoa pessoa) throws SQLException {
        String sql = "INSERT INTO pessoa (nome, cpf) VALUES (?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, pessoa.getNome());
            statement.setString(2, pessoa.getCpf());
            statement.executeUpdate();
        }
    }

    // READ: Buscar uma pessoa pelo ID
    public Pessoa read(int id) throws SQLException {
        String sql = "SELECT * FROM pessoa WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Pessoa pessoa = new Pessoa();
                pessoa.setId(resultSet.getInt("id"));
                pessoa.setNome(resultSet.getString("nome"));
                pessoa.setCpf(resultSet.getString("cpf"));
                return pessoa;
            }
        }
        return null;
    }

    // READ ALL: Buscar todas as pessoas
    public List<Pessoa> readAll() throws SQLException {
        List<Pessoa> pessoas = new ArrayList<>();
        String sql = "SELECT * FROM pessoa";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                Pessoa pessoa = new Pessoa();
                pessoa.setId(resultSet.getInt("id"));
                pessoa.setNome(resultSet.getString("nome"));
                pessoa.setCpf(resultSet.getString("cpf"));
                pessoas.add(pessoa);
            }
        }
        return pessoas;
    }

    // UPDATE: Atualizar uma pessoa existente
    public void update(Pessoa pessoa) throws SQLException {
        String sql = "UPDATE pessoa SET nome = ?, cpf = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, pessoa.getNome());
            statement.setString(2, pessoa.getCpf());
            statement.setInt(3, pessoa.getId());
            statement.executeUpdate();
        }
    }

    // DELETE: Deletar uma pessoa pelo ID
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM pessoa WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
