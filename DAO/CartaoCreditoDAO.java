import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CartaoCreditoDAO {

    private Connection connection;

    // Construtor para inicializar a conexão com o banco de dados
    public CartaoCreditoDAO(Connection connection) {
        this.connection = connection;
    }

    // Método para inserir um novo cartão de crédito
    public void inserir(CartaoCredito cartaoCredito) throws SQLException {
        String sql = "INSERT INTO cartao_credito (data_fechamento, limite_credito, categoria_cartao_id, conta_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDate(1, new java.sql.Date(cartaoCredito.getDataFechamento().getTime()));
            stmt.setDouble(2, cartaoCredito.getLimiteCredito());
            stmt.setInt(3, cartaoCredito.getCategoriaCartaoId().getId());
            stmt.setInt(4, cartaoCredito.getContaId().getId());
            stmt.executeUpdate();
        }
    }

    // Método para atualizar um cartão de crédito existente
    public void atualizar(CartaoCredito cartaoCredito) throws SQLException {
        String sql = "UPDATE cartao_credito SET data_fechamento = ?, limite_credito = ?, categoria_cartao_id = ?, conta_id = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDate(1, new java.sql.Date(cartaoCredito.getDataFechamento().getTime()));
            stmt.setDouble(2, cartaoCredito.getLimiteCredito());
            stmt.setInt(3, cartaoCredito.getCategoriaCartaoId().getId());
            stmt.setInt(4, cartaoCredito.getContaId().getId());
            stmt.setInt(5, cartaoCredito.getId());
            stmt.executeUpdate();
        }
    }

    // Método para deletar um cartão de crédito pelo ID
    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM cartao_credito WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    // Método para buscar um cartão de crédito pelo ID
    public CartaoCredito buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM cartao_credito WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    CartaoCredito cartaoCredito = new CartaoCredito();
                    cartaoCredito.setId(rs.getInt("id"));
                    cartaoCredito.setDataFechamento(rs.getDate("data_fechamento"));
                    cartaoCredito.setLimiteCredito(rs.getDouble("limite_credito"));

                    // Carregar a CategoriaCartao
                    CategoriaCartao categoriaCartao = new CategoriaCartao();
                    categoriaCartao.setId(rs.getInt("categoria_cartao_id"));
                    cartaoCredito.setCategoriaCartaoId(categoriaCartao);

                    // Carregar a Conta
                    Conta conta = new Conta();
                    conta.setId(rs.getInt("conta_id"));
                    cartaoCredito.setContaId(conta);

                    return cartaoCredito;
                }
            }
        }
        return null;
    }

    // Método para listar todos os cartões de crédito
    public List<CartaoCredito> listarTodos() throws SQLException {
        List<CartaoCredito> cartoesCredito = new ArrayList<>();
        String sql = "SELECT * FROM cartao_credito";
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                CartaoCredito cartaoCredito = new CartaoCredito();
                cartaoCredito.setId(rs.getInt("id"));
                cartaoCredito.setDataFechamento(rs.getDate("data_fechamento"));
                cartaoCredito.setLimiteCredito(rs.getDouble("limite_credito"));

                // Carregar a CategoriaCartao
                CategoriaCartao categoriaCartao = new CategoriaCartao();
                categoriaCartao.setId(rs.getInt("categoria_cartao_id"));
                cartaoCredito.setCategoriaCartaoId(categoriaCartao);

                // Carregar a Conta
                Conta conta = new Conta();
                conta.setId(rs.getInt("conta_id"));
                cartaoCredito.setContaId(conta);

                cartoesCredito.add(cartaoCredito);
            }
        }
        return cartoesCredito;
    }
}
