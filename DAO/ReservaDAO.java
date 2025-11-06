import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAO {
    private Connection connection;

    public ReservaDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE: Inserir uma nova reserva no banco de dados
    public void create(Reserva reserva) throws SQLException {
        String sql = "INSERT INTO reserva (saldo, taxa, reservacol, conta_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, reserva.getSaldo());
            statement.setDouble(2, reserva.getTaxa());
            statement.setString(3, reserva.getReservacol());
            statement.setInt(4, reserva.getConta_id().getId()); // Relacionando com a tabela Conta
            statement.executeUpdate();
        }
    }

    // READ: Buscar uma reserva pelo ID
    public Reserva read(int id) throws SQLException {
        String sql = "SELECT * FROM reserva WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Reserva reserva = new Reserva();
                reserva.setId(resultSet.getInt("id"));
                reserva.setSaldo(resultSet.getDouble("saldo"));
                reserva.setTaxa(resultSet.getDouble("taxa"));
                reserva.setReservacol(resultSet.getString("reservacol"));

                // Definir o objeto Conta associado (supondo que tenha um ContaDAO para buscar a conta)
                Conta conta = new Conta(); // ou buscar conta pelo ContaDAO
                conta.setId(resultSet.getInt("conta_id"));
                reserva.setConta_id(conta);

                return reserva;
            }
        }
        return null;
    }

    // READ ALL: Buscar todas as reservas
    public List<Reserva> readAll() throws SQLException {
        List<Reserva> reservas = new ArrayList<>();
        String sql = "SELECT * FROM reserva";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                Reserva reserva = new Reserva();
                reserva.setId(resultSet.getInt("id"));
                reserva.setSaldo(resultSet.getDouble("saldo"));
                reserva.setTaxa(resultSet.getDouble("taxa"));
                reserva.setReservacol(resultSet.getString("reservacol"));

                // Definir o objeto Conta associado
                Conta conta = new Conta();
                conta.setId(resultSet.getInt("conta_id"));
                reserva.setConta_id(conta);

                reservas.add(reserva);
            }
        }
        return reservas;
    }

    // UPDATE: Atualizar uma reserva existente
    public void update(Reserva reserva) throws SQLException {
        String sql = "UPDATE reserva SET saldo = ?, taxa = ?, reservacol = ?, conta_id = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, reserva.getSaldo());
            statement.setDouble(2, reserva.getTaxa());
            statement.setString(3, reserva.getReservacol());
            statement.setInt(4, reserva.getConta_id().getId()); // Relacionando com a tabela Conta
            statement.setInt(5, reserva.getId());
            statement.executeUpdate();
        }
    }

    // DELETE: Deletar uma reserva pelo ID
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM reserva WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
