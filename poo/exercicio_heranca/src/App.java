import exercicio2e3.Fornecedor;

public class App {
    public static void main(String[] args) throws Exception {
        Fornecedor fornecedor = new Fornecedor("Paulo Victor", "000000000", "Pedreira", 1000.00, 500.00);

        System.out.println("Dados do fornecedor");
        System.out.println("Nome: " + fornecedor.getNome());
        System.out.println("Telefone: " + fornecedor.getTelefone());
        System.out.println("Endereço: " + fornecedor.getEndreco());
        System.out.println("Crédito: " + fornecedor.getValorCredito());
        System.out.println("Divida: " + fornecedor.getValorDivida());
        System.out.println("Valor do saldo: " + fornecedor.getSaldo());

    }
}
