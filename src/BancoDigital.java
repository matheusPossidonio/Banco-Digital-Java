// BancoDigital.java
public class BancoDigital {
    public static void main(String[] args) {
        // Criando clientes
        Cliente cliente1 = new Cliente("Matheus", "123.456.789-00");
        Cliente cliente2 = new Cliente("Ana", "987.654.321-00");

        // Criando contas
        Conta conta1 = new ContaCorrente("0001", 1001, cliente1);
        Conta conta2 = new ContaPoupanca("0001", 1002, cliente2);

        // Operações
        conta1.depositar(1000);
        conta1.sacar(200);
        conta1.transferir(conta2, 300);

        // Extratos
        conta1.imprimirExtrato();
        conta2.imprimirExtrato();
    }
}
