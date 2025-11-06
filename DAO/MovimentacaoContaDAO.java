import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovimentacaoContaDAO {
    private Connection connection;

    public MovimentacaoContaDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE: Inserir uma nova movimentação de conta no banco de dados
    public void create(MovimentacaoConta movimentacao) throws SQLException {
        String sql = "INSERT INTO movimentacao_conta (valor, data_movimentacao, tipo_movimentacao, conta_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, movimentacao.getValor());
            statement.setDate(2, new java.sql.Date(movimentacao.getDataMovimentacao().getTime()));
            statement.setString(3, movimentacao.getTipoMovimentacao());
            statement.setInt(4, movimentacao.getContaId().getId());
            statement.executeUpdate();
        }
    }

    // READ: Buscar uma movimentação de conta pelo ID
    public MovimentacaoConta read(int id) throws SQLException {
        String sql = "SELECT * FROM movimentacao_conta WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                MovimentacaoConta movimentacao = new MovimentacaoConta();
                movimentacao.setId(resultSet.getInt("id"));
                movimentacao.setValor(resultSet.getDouble("valor"));
                movimentacao.setDataMovimentacao(resultSet.getDate("data_movimentacao"));
                movimentacao.setTipoMovimentacao(resultSet.getString("tipo_movimentacao"));

                // Buscar a conta associada
                ContaDAO contaDAO = new ContaDAO(connection);
                Conta conta = contaDAO.read(resultSet.getInt("conta_id"));
                movimentacao.setContaId(conta);

                return movimentacao;
            }
        }
        return null;
    }

    // READ ALL: Buscar todas as movimentações de conta
    public List<MovimentacaoConta> readAll() throws SQLException {
        List<MovimentacaoConta> movimentacoes = new ArrayList<>();
        String sql = "SELECT * FROM movimentacao_conta";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                MovimentacaoConta movimentacao = new MovimentacaoConta();
                movimentacao.setId(resultSet.getInt("id"));
                movimentacao.setValor(resultSet.getDouble("valor"));
                movimentacao.setDataMovimentacao(resultSet.getDate("data_movimentacao"));
                movimentacao.setTipoMovimentacao(resultSet.getString("tipo_movimentacao"));

                // Buscar a conta associada
                ContaDAO contaDAO = new ContaDAO(connection);
                Conta conta = contaDAO.read(resultSet.getInt("conta_id"));
                movimentacao.setContaId(conta);

                movimentacoes.add(movimentacao);
            }
        }
        return movimentacoes;
    }

    // UPDATE: Atualizar uma movimentação de conta existente
    public void update(MovimentacaoConta movimentacao) throws SQLException {
        String sql = "UPDATE movimentacao_conta SET valor = ?, data_movimentacao = ?, tipo_movimentacao = ?, conta_id = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, movimentacao.getValor());
            statement.setDate(2, new java.sql.Date(movimentacao.getDataMovimentacao().getTime()));
            statement.setString(3, movimentacao.getTipoMovimentacao());
            statement.setInt(4, movimentacao.getContaId().getId());
            statement.setInt(5, movimentacao.getId());
            statement.executeUpdate();
        }
    }

    // DELETE: Deletar uma movimentação de conta pelo ID
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM movimentacao_conta WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
