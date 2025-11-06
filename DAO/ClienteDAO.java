import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    private Connection connection;

    public ClienteDAO(Connection connection) {
        this.connection = connection;
    }

    public void create(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO cliente (fator_risco, renda_mensal, pessoa_id) VALUES (?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, cliente.getFator_Risco());
            statement.setDouble(2, cliente.getRendaMensal());
            statement.setInt(3, cliente.getPessoa_Id().getId()); // Supondo que Pessoa tem um método getId()
            statement.executeUpdate();
        }
    }

    public Cliente read(int id) throws SQLException {
        String sql = "SELECT * FROM cliente WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Cliente cliente = new Cliente();
                cliente.setId(resultSet.getInt("id")); // Supondo que Cliente também tenha um método setId()
                cliente.setFator_Risco(resultSet.getString("fator_risco"));
                cliente.setRendaMensal(resultSet.getDouble("renda_mensal"));
                // Aqui você deve buscar a Pessoa correspondente e configurar a referência
                // cliente.setPessoa_Id(pessoaDAO.read(resultSet.getInt("pessoa_id"))); // Exemplo se você tiver um PessoaDAO
                return cliente;
            }
        }
        return null;
    }

    public List<Cliente> readAll() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM cliente";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                Cliente cliente = new Cliente();
                cliente.setId(resultSet.getInt("id")); // Supondo que Cliente também tenha um método setId()
                cliente.setFator_Risco(resultSet.getString("fator_risco"));
                cliente.setRendaMensal(resultSet.getDouble("renda_mensal"));
                // Aqui também pode buscar a Pessoa correspondente
                // cliente.setPessoa_Id(pessoaDAO.read(resultSet.getInt("pessoa_id")));
                clientes.add(cliente);
            }
        }
        return clientes;
    }

    public void update(Cliente cliente) throws SQLException {
        String sql = "UPDATE cliente SET fator_risco = ?, renda_mensal = ?, pessoa_id = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, cliente.getFator_Risco());
            statement.setDouble(2, cliente.getRendaMensal());
            statement.setInt(3, cliente.getPessoa_Id().getId()); // Supondo que Pessoa tem um método getId()
            statement.setInt(4, cliente.getId()); // Supondo que Cliente tenha um método getId()
            statement.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM cliente WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
