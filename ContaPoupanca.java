public class ContaPoupanca extends Conta{
    @Override
    protected String getTipo() {
        return "Conta Poupança";
    }

    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Poupanca ===");
        imprimirInfosComuns();
    }
}
