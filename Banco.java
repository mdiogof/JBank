import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;
import java.util.List;

public class Banco implements IBanco{
    private Map<Integer, Conta> contaMap;
    public Set<Cliente> clienteSet;

    public Banco() {
        this.contaMap = new HashMap<>();
        this.clienteSet = new HashSet<>();
    }

    @Override
    public void criarConta(String  tipo, String cliente) {
        Conta conta;
        Cliente clienteParaVincular = null;

        for(Cliente cli : clienteSet) {
            if(cli.getNome().equalsIgnoreCase(cliente)) {
                clienteParaVincular = cli;
                break;
            }
        }

        if(tipo.equalsIgnoreCase("corrente") && clienteParaVincular != null) {
            conta = new ContaCorrente();
            contaMap.put(conta.numero, conta);
            clienteParaVincular.vincularConta(conta);
        } else if (tipo.equalsIgnoreCase("poupanca") && clienteParaVincular != null) {
            conta = new ContaPoupanca();
            contaMap.put(conta.numero, conta);
            clienteParaVincular.vincularConta(conta);
        } else {
            System.out.println("Tipo inválido.");
        }
    }

    @Override
    public void removerConta(Integer num) {
        Conta conta = contaMap.remove(num);

        if (conta != null) {
            for (Cliente cli : clienteSet) {
                cli.removerConta(conta);
            }
        }
    }

    @Override
    public Conta encontrarConta(int numero) {
        return contaMap.get(numero);
    }

    public void imprimirExtrato(String nome) {
        Cliente eCliente = null;
        List<Conta> contasList = new ArrayList<>();

        for(Cliente cli : clienteSet) {
            if(cli.getNome().equalsIgnoreCase(nome)) {
                eCliente = cli;
                break;
            }
        }

        contasList = eCliente.getContasList();

        for(Conta c : contasList) {
            if(c instanceof ContaCorrente) {
                ((ContaCorrente)c).imprimirExtrato();
            } else {
                ((ContaPoupanca)c).imprimirExtrato();
            }
        }
    }

    @Override
    public void adicionarCliente(String nome) {
        clienteSet.add(new Cliente(nome));
    }

    @Override
    public void removerCliente(String nome) {
        Cliente clienteParaRemover = null;
        for(Cliente cli : clienteSet) {
            if(cli.getNome().equalsIgnoreCase(nome)) {
                clienteParaRemover = cli;
                break;
            }
        }
        clienteSet.remove(clienteParaRemover);
    }

    @Override
    public void imprimirClientes() {
        System.out.println(clienteSet);
    }
}
