import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;


@SuppressWarnings("unused")

public class Main {
    public static void main(String[] args) {
        try (Connection connection = DatabaseUtil.getConnection()) {
            PessoaDAO pessoaDAO = new PessoaDAO(connection);

            // Criar uma nova pessoa
            Pessoa novaPessoa = new Pessoa();
            novaPessoa.setNome("João Silva");
            novaPessoa.setCpf("123.456.789-00");
            pessoaDAO.create(novaPessoa);
            System.out.println("Pessoa criada com sucesso!");

            // Ler a pessoa recém-criada
            Pessoa pessoaLida = pessoaDAO.read(1); // Supondo que o ID da nova pessoa seja 1
            if (pessoaLida != null) {
                System.out.println("Pessoa lida: " + pessoaLida.getNome() + ", CPF: " + pessoaLida.getCpf());
            } else {
                System.out.println("Pessoa não encontrada.");
            }

            // Atualizar a pessoa
            pessoaLida.setNome("João da Silva");
            pessoaDAO.update(pessoaLida);
            System.out.println("Pessoa atualizada com sucesso!");

            // Ler todas as pessoas
            System.out.println("Lista de todas as pessoas:");
            for (Pessoa pessoa : pessoaDAO.readAll()) {
                System.out.println(pessoa.getId() + ": " + pessoa.getNome() + ", CPF: " + pessoa.getCpf());
            }

            // Deletar a pessoa
            pessoaDAO.delete(pessoaLida.getId());
            System.out.println("Pessoa deletada com sucesso!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}












