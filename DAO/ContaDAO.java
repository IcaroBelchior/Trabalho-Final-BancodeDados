import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContaDAO {
    private Connection connection;

    public ContaDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE: Inserir uma nova Conta no banco de dados
    public void create(Conta conta) throws SQLException {
        String sql = "INSERT INTO conta (saldo, limite_negativo, cliente_id, tipo_conta_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, conta.getSaldo());
            statement.setDouble(2, conta.getLimiteNegativo());
            statement.setInt(3, conta.getClienteId().getId()); // Supondo que Cliente tem o método getId()
            statement.setInt(4, conta.getTipoContaId().getId()); // Supondo que TipoConta tem o método getId()
            statement.executeUpdate();
        }
    }

    // READ: Buscar uma Conta específica pelo ID
    public Conta read(int id) throws SQLException {
        String sql = "SELECT * FROM conta WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Conta conta = new Conta();
                conta.setId(resultSet.getInt("id"));
                conta.setSaldo(resultSet.getDouble("saldo"));
                conta.setLimiteNegativo(resultSet.getDouble("limite_negativo"));
                
                // Aqui você deve buscar as entidades Cliente e TipoConta
                // conta.setClienteId(clienteDAO.read(resultSet.getInt("cliente_id"))); // Exemplo se você tiver um ClienteDAO
                // conta.setTipoContaId(tipoContaDAO.read(resultSet.getInt("tipo_conta_id"))); // Exemplo se você tiver um TipoContaDAO
                
                return conta;
            }
        }
        return null;
    }

    // READ ALL: Buscar todas as contas
    public List<Conta> readAll() throws SQLException {
        List<Conta> contas = new ArrayList<>();
        String sql = "SELECT * FROM conta";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                Conta conta = new Conta();
                conta.setId(resultSet.getInt("id"));
                conta.setSaldo(resultSet.getDouble("saldo"));
                conta.setLimiteNegativo(resultSet.getDouble("limite_negativo"));
                
                // Buscar Cliente e TipoConta correspondentes
                // conta.setClienteId(clienteDAO.read(resultSet.getInt("cliente_id")));
                // conta.setTipoContaId(tipoContaDAO.read(resultSet.getInt("tipo_conta_id")));

                contas.add(conta);
            }
        }
        return contas;
    }

    // UPDATE: Atualizar uma Conta existente
    public void update(Conta conta) throws SQLException {
        String sql = "UPDATE conta SET saldo = ?, limite_negativo = ?, cliente_id = ?, tipo_conta_id = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, conta.getSaldo());
            statement.setDouble(2, conta.getLimiteNegativo());
            statement.setInt(3, conta.getClienteId().getId());
            statement.setInt(4, conta.getTipoContaId().getId());
            statement.setInt(5, conta.getId());
            statement.executeUpdate();
        }
    }

    // DELETE: Deletar uma Conta pelo ID
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM conta WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
