// Conta.java
public abstract class Conta {
    protected String agencia;
    protected int numero;
    protected double saldo;
    protected Cliente titular;

    public Conta(String agencia, int numero, Cliente titular) {
        this.agencia = agencia;
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0.0;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso.");
        } else {
            System.out.println("Valor inválido para depósito.");
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado com sucesso.");
            return true;
        } else {
            System.out.println("Saldo insuficiente ou valor inválido.");
            return false;
        }
    }

    public void transferir(Conta destino, double valor) {
        if (sacar(valor)) {
            destino.depositar(valor);
            System.out.println("Transferência de R$" + valor + " para " + destino.titular.getNome() + " concluída.");
        }
    }

    public void imprimirExtrato() {
        System.out.println("=== Extrato da Conta ===");
        System.out.println("Titular: " + titular.getNome());
        System.out.println("Agência: " + agencia + " | Número: " + numero);
        System.out.println("Saldo: R$" + saldo);
    }
}
