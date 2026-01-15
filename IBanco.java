public interface IBanco {
    void criarConta(String  tipo, String cliente);
    void removerConta(Integer num);
    Conta encontrarConta(int numero);
    void imprimirExtrato(String nome);
    void adicionarCliente(String nome);
    void removerCliente(String nome);
    void imprimirClientes();
}
