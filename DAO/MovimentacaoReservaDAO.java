import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovimentacaoReservaDAO {
    private Connection connection;

    public MovimentacaoReservaDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE: Inserir uma nova movimentação de reserva no banco de dados
    public void create(MovimentacaoReserva movimentacaoReserva) throws SQLException {
        String sql = "INSERT INTO movimentacao_reserva (data_movimentacao, valor, tipo_movimentacao, reserva_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, new java.sql.Date(movimentacaoReserva.getDataMovimentacao().getTime()));
            statement.setDouble(2, movimentacaoReserva.getValor());
            statement.setString(3, movimentacaoReserva.getTipoMovimentacao());
            statement.setInt(4, movimentacaoReserva.getReservaId().getId());  // Referência ao ID de Reserva
            statement.executeUpdate();
        }
    }

    // READ: Buscar uma movimentação de reserva pelo ID
    public MovimentacaoReserva read(int id) throws SQLException {
        String sql = "SELECT * FROM movimentacao_reserva WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                MovimentacaoReserva movimentacaoReserva = new MovimentacaoReserva();
                movimentacaoReserva.setId(resultSet.getInt("id"));
                movimentacaoReserva.setDataMovimentacao(resultSet.getDate("data_movimentacao"));
                movimentacaoReserva.setValor(resultSet.getDouble("valor"));
                movimentacaoReserva.setTipoMovimentacao(resultSet.getString("tipo_movimentacao"));

                // Carregar a reserva associada
                ReservaDAO reservaDAO = new ReservaDAO(connection);
                Reserva reserva = reservaDAO.read(resultSet.getInt("reserva_id"));
                movimentacaoReserva.setReservaId(reserva);

                return movimentacaoReserva;
            }
        }
        return null;
    }

    // READ ALL: Buscar todas as movimentações de reserva
    public List<MovimentacaoReserva> readAll() throws SQLException {
        List<MovimentacaoReserva> movimentacoes = new ArrayList<>();
        String sql = "SELECT * FROM movimentacao_reserva";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                MovimentacaoReserva movimentacaoReserva = new MovimentacaoReserva();
                movimentacaoReserva.setId(resultSet.getInt("id"));
                movimentacaoReserva.setDataMovimentacao(resultSet.getDate("data_movimentacao"));
                movimentacaoReserva.setValor(resultSet.getDouble("valor"));
                movimentacaoReserva.setTipoMovimentacao(resultSet.getString("tipo_movimentacao"));

                // Carregar a reserva associada
                ReservaDAO reservaDAO = new ReservaDAO(connection);
                Reserva reserva = reservaDAO.read(resultSet.getInt("reserva_id"));
                movimentacaoReserva.setReservaId(reserva);

                movimentacoes.add(movimentacaoReserva);
            }
        }
        return movimentacoes;
    }

    // UPDATE: Atualizar uma movimentação de reserva existente
    public void update(MovimentacaoReserva movimentacaoReserva) throws SQLException {
        String sql = "UPDATE movimentacao_reserva SET data_movimentacao = ?, valor = ?, tipo_movimentacao = ?, reserva_id = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, new java.sql.Date(movimentacaoReserva.getDataMovimentacao().getTime()));
            statement.setDouble(2, movimentacaoReserva.getValor());
            statement.setString(3, movimentacaoReserva.getTipoMovimentacao());
            statement.setInt(4, movimentacaoReserva.getReservaId().getId());  // Referência ao ID de Reserva
            statement.setInt(5, movimentacaoReserva.getId());
            statement.executeUpdate();
        }
    }

    // DELETE: Deletar uma movimentação de reserva pelo ID
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM movimentacao_reserva WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
