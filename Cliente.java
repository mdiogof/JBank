import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nome;
    private List<Conta> contasList = new ArrayList<>();

    public Cliente(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
    public List<Conta> getContasList() {
        return contasList;
    }

    public void vincularConta(Conta conta) {
        contasList.add(conta);
    }

    public void removerConta(Conta conta) {
        contasList.remove(conta);
    }

    @Override
    public String toString() {
        return "Cliente [nome=" + nome + ", " + contasList + "]";
    }
}
