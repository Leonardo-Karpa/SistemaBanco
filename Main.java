public class Main {

    public static void main(String[] args) {

        // --- Criação das contas ---
        ContaBancaria contaBasica     = new ContaBancaria("Ana Silva", 500.00);
        ContaCorrente contaCorrente   = new ContaCorrente("Bruno Costa", 1000.00, 500.00);
        ContaPoupanca contaPoupanca   = new ContaPoupanca("Carla Mendes", 2000.00, 0.5);

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║      SISTEMA BANCÁRIO - JAVA OOP     ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // --- Operações na ContaBancaria ---
        System.out.println("──── CONTA BANCÁRIA (Ana Silva) ────");
        contaBasica.depositar(200.00);
        contaBasica.sacar(100.00);
        contaBasica.sacar(800.00); // deve falhar: saldo insuficiente
        System.out.println(contaBasica.extrato());

        System.out.println();

        // --- Operações na ContaCorrente ---
        System.out.println("──── CONTA CORRENTE (Bruno Costa) ────");
        contaCorrente.depositar(300.00);
        contaCorrente.sacar(1200.00); // usa o limite
        contaCorrente.sacar(700.00);  // deve falhar: limite insuficiente
        System.out.println(contaCorrente.extrato());

        System.out.println();

        // --- Operações na ContaPoupanca ---
        System.out.println("──── CONTA POUPANÇA (Carla Mendes) ────");
        contaPoupanca.depositar(500.00);
        contaPoupanca.renderJuros();
        contaPoupanca.sacar(300.00);
        System.out.println(contaPoupanca.extrato());

        System.out.println();

        // --- Polimorfismo com vetor de ContaBancaria e for-each ---
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     EXTRATOS VIA POLIMORFISMO        ║");
        System.out.println("╚══════════════════════════════════════╝");

        ContaBancaria[] contas = { contaBasica, contaCorrente, contaPoupanca };

        for (ContaBancaria conta : contas) {
            System.out.println();
            System.out.println(conta.extrato()); // chama o extrato() correto de cada tipo
            System.out.println("--------------------------------------");
        }
    }
}
