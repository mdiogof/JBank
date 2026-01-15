public class ContaCorrente extends Conta{
    @Override
    protected String getTipo() {
        return "Conta Corrente";
    }

    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Corrente ===");
        imprimirInfosComuns();
    }
}
