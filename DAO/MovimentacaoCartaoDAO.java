import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovimentacaoCartaoDAO {
    private Connection connection;

    public MovimentacaoCartaoDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE: Inserir uma nova movimentação de cartão no banco de dados
    public void create(MovimentacaoCartao movimentacao) throws SQLException {
        String sql = "INSERT INTO movimentacao_cartao (data_movimentacao, valor, cartao_transacao_id, tipo_movimentacao) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setTimestamp(1, Timestamp.valueOf(movimentacao.getDataMovimentacao()));
            statement.setDouble(2, movimentacao.getValor());
            statement.setInt(3, movimentacao.getCartaoTransacaoId().getId()); // Supondo que CartaoTransacao tenha o método getId()
            statement.setString(4, movimentacao.getTipoMovimentacao());
            statement.executeUpdate();
        }
    }

    // READ: Buscar uma movimentação de cartão pelo ID
    public MovimentacaoCartao read(int id) throws SQLException {
        String sql = "SELECT * FROM movimentacao_cartao WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                MovimentacaoCartao movimentacao = new MovimentacaoCartao();
                movimentacao.setId(resultSet.getInt("id"));
                movimentacao.setDataMovimentacao(resultSet.getTimestamp("data_movimentacao").toLocalDateTime());
                movimentacao.setValor(resultSet.getDouble("valor"));

                // Aqui você precisaria buscar a transação associada usando CartaoTransacaoDAO
                // movimentacao.setCartaoTransacaoId(cartaoTransacaoDAO.read(resultSet.getInt("cartao_transacao_id")));

                movimentacao.setTipoMovimentacao(resultSet.getString("tipo_movimentacao"));
                return movimentacao;
            }
        }
        return null;
    }

    // READ ALL: Buscar todas as movimentações de cartão
    public List<MovimentacaoCartao> readAll() throws SQLException {
        List<MovimentacaoCartao> movimentacoes = new ArrayList<>();
        String sql = "SELECT * FROM movimentacao_cartao";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                MovimentacaoCartao movimentacao = new MovimentacaoCartao();
                movimentacao.setId(resultSet.getInt("id"));
                movimentacao.setDataMovimentacao(resultSet.getTimestamp("data_movimentacao").toLocalDateTime());
                movimentacao.setValor(resultSet.getDouble("valor"));

                // Aqui você precisaria buscar a transação associada usando CartaoTransacaoDAO
                // movimentacao.setCartaoTransacaoId(cartaoTransacaoDAO.read(resultSet.getInt("cartao_transacao_id")));

                movimentacao.setTipoMovimentacao(resultSet.getString("tipo_movimentacao"));
                movimentacoes.add(movimentacao);
            }
        }
        return movimentacoes;
    }

    // UPDATE: Atualizar uma movimentação de cartão existente
    public void update(MovimentacaoCartao movimentacao) throws SQLException {
        String sql = "UPDATE movimentacao_cartao SET data_movimentacao = ?, valor = ?, cartao_transacao_id = ?, tipo_movimentacao = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setTimestamp(1, Timestamp.valueOf(movimentacao.getDataMovimentacao()));
            statement.setDouble(2, movimentacao.getValor());
            statement.setInt(3, movimentacao.getCartaoTransacaoId().getId());
            statement.setString(4, movimentacao.getTipoMovimentacao());
            statement.setInt(5, movimentacao.getId());
            statement.executeUpdate();
        }
    }

    // DELETE: Deletar uma movimentação de cartão pelo ID
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM movimentacao_cartao WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
