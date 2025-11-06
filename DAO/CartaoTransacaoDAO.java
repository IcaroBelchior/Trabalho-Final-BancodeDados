import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CartaoTransacaoDAO {

    private Connection connection;

    public CartaoTransacaoDAO(Connection connection) {
        this.connection = connection;
    }

    // Método para inserir uma nova transação de cartão
    public void inserir(CartaoTransacao cartaoTransacao) throws SQLException {
        String sql = "INSERT INTO cartao_transacao (tipo_cartao, cvc, numero_cartao, nome_cartao, tipo_transacao, cartao_credito_id, bandeira_cartao_id, is_internacional) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, cartaoTransacao.getTipoCartao());
            stmt.setString(2, cartaoTransacao.getCvc());
            stmt.setString(3, cartaoTransacao.getNumeroCartao());
            stmt.setString(4, cartaoTransacao.getNomeCartao());
            stmt.setString(5, cartaoTransacao.getTipoTransacao());
            stmt.setInt(6, cartaoTransacao.getCartaoId().getId());
            stmt.setInt(7, cartaoTransacao.getBandeiraCartaoId().getId());
            stmt.setBoolean(8, cartaoTransacao.isInternacional());
            stmt.executeUpdate();
        }
    }

    // Método para atualizar uma transação de cartão existente
    public void atualizar(CartaoTransacao cartaoTransacao) throws SQLException {
        String sql = "UPDATE cartao_transacao SET tipo_cartao = ?, cvc = ?, numero_cartao = ?, nome_cartao = ?, tipo_transacao = ?, cartao_credito_id = ?, bandeira_cartao_id = ?, is_internacional = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, cartaoTransacao.getTipoCartao());
            stmt.setString(2, cartaoTransacao.getCvc());
            stmt.setString(3, cartaoTransacao.getNumeroCartao());
            stmt.setString(4, cartaoTransacao.getNomeCartao());
            stmt.setString(5, cartaoTransacao.getTipoTransacao());
            stmt.setInt(6, cartaoTransacao.getCartaoId().getId());
            stmt.setInt(7, cartaoTransacao.getBandeiraCartaoId().getId());
            stmt.setBoolean(8, cartaoTransacao.isInternacional());
            stmt.setInt(9, cartaoTransacao.getId());
            stmt.executeUpdate();
        }
    }

    // Método para deletar uma transação de cartão pelo ID
    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM cartao_transacao WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    // Método para buscar uma transação de cartão pelo ID
    public CartaoTransacao buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM cartao_transacao WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    CartaoTransacao cartaoTransacao = new CartaoTransacao();
                    cartaoTransacao.setId(rs.getInt("id"));
                    cartaoTransacao.setTipoCartao(rs.getString("tipo_cartao"));
                    cartaoTransacao.setCvc(rs.getString("cvc"));
                    cartaoTransacao.setNumeroCartao(rs.getString("numero_cartao"));
                    cartaoTransacao.setNomeCartao(rs.getString("nome_cartao"));
                    cartaoTransacao.setTipoTransacao(rs.getString("tipo_transacao"));

                    // Carregar o CartaoCredito
                    CartaoCredito cartaoCredito = new CartaoCredito();
                    cartaoCredito.setId(rs.getInt("cartao_credito_id"));
                    cartaoTransacao.setCartaoId(cartaoCredito);

                    // Carregar a BandeiraCartao
                    BandeiraCartao bandeiraCartao = new BandeiraCartao();
                    bandeiraCartao.setId(rs.getInt("bandeira_cartao_id"));
                    cartaoTransacao.setBandeiraCartaoId(bandeiraCartao);

                    cartaoTransacao.setInternacional(rs.getBoolean("is_internacional"));

                    return cartaoTransacao;
                }
            }
        }
        return null;
    }

    // Método para listar todas as transações de cartão
    public List<CartaoTransacao> listarTodos() throws SQLException {
        List<CartaoTransacao> transacoes = new ArrayList<>();
        String sql = "SELECT * FROM cartao_transacao";
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                CartaoTransacao cartaoTransacao = new CartaoTransacao();
                cartaoTransacao.setId(rs.getInt("id"));
                cartaoTransacao.setTipoCartao(rs.getString("tipo_cartao"));
                cartaoTransacao.setCvc(rs.getString("cvc"));
                cartaoTransacao.setNumeroCartao(rs.getString("numero_cartao"));
                cartaoTransacao.setNomeCartao(rs.getString("nome_cartao"));
                cartaoTransacao.setTipoTransacao(rs.getString("tipo_transacao"));

                // Carregar o CartaoCredito
                CartaoCredito cartaoCredito = new CartaoCredito();
                cartaoCredito.setId(rs.getInt("cartao_credito_id"));
                cartaoTransacao.setCartaoId(cartaoCredito);

                // Carregar a BandeiraCartao
                BandeiraCartao bandeiraCartao = new BandeiraCartao();
                bandeiraCartao.setId(rs.getInt("bandeira_cartao_id"));
                cartaoTransacao.setBandeiraCartaoId(bandeiraCartao);

                cartaoTransacao.setInternacional(rs.getBoolean("is_internacional"));

                transacoes.add(cartaoTransacao);
            }
        }
        return transacoes;
    }

}
