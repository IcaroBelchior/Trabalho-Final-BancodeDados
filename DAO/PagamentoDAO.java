import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PagamentoDAO {
    private Connection connection;

    public PagamentoDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE: Inserir um novo pagamento no banco de dados
    public void create(Pagamento pagamento) throws SQLException {
        String sql = "INSERT INTO pagamento (valor_total, data_pagamento, valor_parcial, fatura_cartao_id, boleto_customizado_id) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, pagamento.getValorTotal());
            statement.setDate(2, new java.sql.Date(pagamento.getDataPagamento().getTime()));
            statement.setString(3, pagamento.getValorParcial());
            statement.setInt(4, pagamento.getFaturaCartaoId().getId());
            statement.setInt(5, pagamento.getBoletoCustomizadoId().getId());
            statement.executeUpdate();
        }
    }

    // READ: Buscar um pagamento pelo ID
    public Pagamento read(int id) throws SQLException {
        String sql = "SELECT * FROM pagamento WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Pagamento pagamento = new Pagamento();
                pagamento.setId(resultSet.getInt("id"));
                pagamento.setValorTotal(resultSet.getString("valor_total"));
                pagamento.setDataPagamento(resultSet.getDate("data_pagamento"));
                pagamento.setValorParcial(resultSet.getString("valor_parcial"));

                FaturaCartaoDAO faturaCartaoDAO = new FaturaCartaoDAO(connection);
                FaturaCartao faturaCartao = faturaCartaoDAO.read(resultSet.getInt("fatura_cartao_id"));
                pagamento.setFaturaCartaoId(faturaCartao);

                BoletoCustomizadoDAO boletoCustomizadoDAO = new BoletoCustomizadoDAO(connection);
                BoletoCustomizado boletoCustomizado = boletoCustomizadoDAO.read(resultSet.getInt("boleto_customizado_id"));
                pagamento.setBoletoCustomizadoId(boletoCustomizado);

                return pagamento;
            }
        }
        return null;
    }

    // READ ALL: Buscar todos os pagamentos
    public List<Pagamento> readAll() throws SQLException {
        List<Pagamento> pagamentos = new ArrayList<>();
        String sql = "SELECT * FROM pagamento";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                Pagamento pagamento = new Pagamento();
                pagamento.setId(resultSet.getInt("id"));
                pagamento.setValorTotal(resultSet.getString("valor_total"));
                pagamento.setDataPagamento(resultSet.getDate("data_pagamento"));
                pagamento.setValorParcial(resultSet.getString("valor_parcial"));

                FaturaCartaoDAO faturaCartaoDAO = new FaturaCartaoDAO(connection);
                FaturaCartao faturaCartao = faturaCartaoDAO.read(resultSet.getInt("fatura_cartao_id"));
                pagamento.setFaturaCartaoId(faturaCartao);

                BoletoCustomizadoDAO boletoCustomizadoDAO = new BoletoCustomizadoDAO(connection);
                BoletoCustomizado boletoCustomizado = boletoCustomizadoDAO.read(resultSet.getInt("boleto_customizado_id"));
                pagamento.setBoletoCustomizadoId(boletoCustomizado);

                pagamentos.add(pagamento);
            }
        }
        return pagamentos;
    }

    // UPDATE: Atualizar um pagamento existente
    public void update(Pagamento pagamento) throws SQLException {
        String sql = "UPDATE pagamento SET valor_total = ?, data_pagamento = ?, valor_parcial = ?, fatura_cartao_id = ?, boleto_customizado_id = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, pagamento.getValorTotal());
            statement.setDate(2, new java.sql.Date(pagamento.getDataPagamento().getTime()));
            statement.setString(3, pagamento.getValorParcial());
            statement.setInt(4, pagamento.getFaturaCartaoId().getId());
            statement.setInt(5, pagamento.getBoletoCustomizadoId().getId());
            statement.setInt(6, pagamento.getId());
            statement.executeUpdate();
        }
    }

    // DELETE: Deletar um pagamento pelo ID
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM pagamento WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}


