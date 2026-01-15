public class Main {
    public static void main(String[] args) {
        Banco PineBank = new Banco();

        PineBank.adicionarCliente("Diogo");
        PineBank.adicionarCliente("Tania");
        PineBank.imprimirClientes();
        PineBank.criarConta("corrente", "Diogo");
        PineBank.criarConta("poupanca", "Diogo");
        PineBank.criarConta("poupanca", "Tania");
        PineBank.imprimirClientes();
        PineBank.imprimirExtrato("Diogo");
    }
}
