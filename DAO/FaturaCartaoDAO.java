import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FaturaCartaoDAO {
    private Connection connection;

    public FaturaCartaoDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE: Inserir uma nova FaturaCartao no banco de dados
    public void create(FaturaCartao fatura) throws SQLException {
        String sql = "INSERT INTO fatura_cartao (mes_referencia, ano_referencia, valor, data_pagamento, cartao_credito_id) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, fatura.getMesReferencia());
            statement.setString(2, fatura.getAnoReferencia());
            statement.setString(3, fatura.getValor());
            statement.setDate(4, new java.sql.Date(fatura.getDataPagamento().getTime()));
            statement.setInt(5, fatura.getCartaoCreditoId().getId());  // Supondo que CartaoCredito tem o método getId()
            statement.executeUpdate();
        }
    }

    // READ: Buscar uma FaturaCartao específica pelo ID
    public FaturaCartao read(int id) throws SQLException {
        String sql = "SELECT * FROM fatura_cartao WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                FaturaCartao fatura = new FaturaCartao();
                fatura.setId(resultSet.getInt("id"));
                fatura.setMesReferencia(resultSet.getString("mes_referencia"));
                fatura.setAnoReferencia(resultSet.getString("ano_referencia"));
                fatura.setValor(resultSet.getString("valor"));
                fatura.setDataPagamento(resultSet.getDate("data_pagamento"));

                // Aqui você deve buscar a entidade CartaoCredito
                // fatura.setCartaoCreditoId(cartaoCreditoDAO.read(resultSet.getInt("cartao_credito_id")));

                return fatura;
            }
        }
        return null;
    }

    // READ ALL: Buscar todas as faturas
    public List<FaturaCartao> readAll() throws SQLException {
        List<FaturaCartao> faturas = new ArrayList<>();
        String sql = "SELECT * FROM fatura_cartao";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                FaturaCartao fatura = new FaturaCartao();
                fatura.setId(resultSet.getInt("id"));
                fatura.setMesReferencia(resultSet.getString("mes_referencia"));
                fatura.setAnoReferencia(resultSet.getString("ano_referencia"));
                fatura.setValor(resultSet.getString("valor"));
                fatura.setDataPagamento(resultSet.getDate("data_pagamento"));

                // Buscar CartaoCredito correspondente
                // fatura.setCartaoCreditoId(cartaoCreditoDAO.read(resultSet.getInt("cartao_credito_id")));

                faturas.add(fatura);
            }
        }
        return faturas;
    }

    // UPDATE: Atualizar uma FaturaCartao existente
    public void update(FaturaCartao fatura) throws SQLException {
        String sql = "UPDATE fatura_cartao SET mes_referencia = ?, ano_referencia = ?, valor = ?, data_pagamento = ?, cartao_credito_id = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, fatura.getMesReferencia());
            statement.setString(2, fatura.getAnoReferencia());
            statement.setString(3, fatura.getValor());
            statement.setDate(4, new java.sql.Date(fatura.getDataPagamento().getTime()));
            statement.setInt(5, fatura.getCartaoCreditoId().getId());
            statement.setInt(6, fatura.getId());
            statement.executeUpdate();
        }
    }

    // DELETE: Deletar uma FaturaCartao pelo ID
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM fatura_cartao WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
