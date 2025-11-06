import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO {
    private Connection connection;

    public CompraDAO(Connection connection) {
        this.connection = connection;
    }

    public void create(Compra compra) throws SQLException {
        String sql = "INSERT INTO compra (valor, quantidade_parcela, taxa_parcelamento, credor, cartao_transacao_id, corretor_id, data_compra) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, compra.getValor());
            statement.setInt(2, compra.getQuantidadeParcela());
            statement.setDouble(3, compra.getTaxaParcelamento());
            statement.setString(4, compra.getCredor());
            statement.setInt(5, compra.getCartaoTransacaoId().getId()); // Supondo que CartaoTransacao tenha um método getId()
            statement.setInt(6, compra.getCorretorId().getId()); // Supondo que Corretor tenha um método getId()
            statement.setDate(7, new java.sql.Date(compra.getDataCompra().getTime()));
            statement.executeUpdate();
        }
    }

    public Compra read(int id) throws SQLException {
        String sql = "SELECT * FROM compra WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Compra compra = new Compra();
                compra.setId(resultSet.getInt("id"));
                compra.setValor(resultSet.getDouble("valor"));
                compra.setQuantidadeParcela(resultSet.getInt("quantidade_parcela"));
                compra.setTaxaParcelamento(resultSet.getDouble("taxa_parcelamento"));
                compra.setCredor(resultSet.getString("credor"));
                
                // Aqui você deve buscar os objetos CartaoTransacao e Corretor correspondentes
                // compra.setCartaoTransacaoId(cartaoTransacaoDAO.read(resultSet.getInt("cartao_transacao_id"))); // Exemplo se você tiver um CartaoTransacaoDAO
                // compra.setCorretorId(corretorDAO.read(resultSet.getInt("corretor_id"))); // Exemplo se você tiver um CorretorDAO
                
                compra.setDataCompra(resultSet.getDate("data_compra"));
                return compra;
            }
        }
        return null;
    }

    public List<Compra> readAll() throws SQLException {
        List<Compra> compras = new ArrayList<>();
        String sql = "SELECT * FROM compra";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                Compra compra = new Compra();
                compra.setId(resultSet.getInt("id"));
                compra.setValor(resultSet.getDouble("valor"));
                compra.setQuantidadeParcela(resultSet.getInt("quantidade_parcela"));
                compra.setTaxaParcelamento(resultSet.getDouble("taxa_parcelamento"));
                compra.setCredor(resultSet.getString("credor"));
                
                // Aqui você deve buscar os objetos CartaoTransacao e Corretor correspondentes
                // compra.setCartaoTransacaoId(cartaoTransacaoDAO.read(resultSet.getInt("cartao_transacao_id")));
                // compra.setCorretorId(corretorDAO.read(resultSet.getInt("corretor_id")));

                compra.setDataCompra(resultSet.getDate("data_compra"));
                compras.add(compra);
            }
        }
        return compras;
    }

    public void update(Compra compra) throws SQLException {
        String sql = "UPDATE compra SET valor = ?, quantidade_parcela = ?, taxa_parcelamento = ?, credor = ?, cartao_transacao_id = ?, corretor_id = ?, data_compra = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, compra.getValor());
            statement.setInt(2, compra.getQuantidadeParcela());
            statement.setDouble(3, compra.getTaxaParcelamento());
            statement.setString(4, compra.getCredor());
            statement.setInt(5, compra.getCartaoTransacaoId().getId()); // Supondo que CartaoTransacao tenha um método getId()
            statement.setInt(6, compra.getCorretorId().getId()); // Supondo que Corretor tenha um método getId()
            statement.setDate(7, new java.sql.Date(compra.getDataCompra().getTime()));
            statement.setInt(8, compra.getId());
            statement.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM compra WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
