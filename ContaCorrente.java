public class ContaCorrente extends ContaBancaria {

    private double limite;

    public ContaCorrente(String titular, double saldoInicial, double limite) {
        super(titular, saldoInicial);
        this.limite = limite;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido. Deve ser maior que zero.");
            return;
        }
        if (valor > getSaldo() + limite) {
            System.out.println("Limite insuficiente. Disponível: R$ " +
                               String.format("%.2f", getSaldo() + limite));
            return;
        }
        setSaldo(getSaldo() - valor);
        System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado com sucesso.");
    }

    @Override
    public String extrato() {
        return "=== EXTRATO - CONTA CORRENTE ===" +
               "\nTitular : " + getTitular() +
               "\nSaldo   : R$ " + String.format("%.2f", getSaldo()) +
               "\nLimite  : R$ " + String.format("%.2f", limite) +
               "\nDisponív: R$ " + String.format("%.2f", getSaldo() + limite);
    }

    public double getLimite() {
        return limite;
    }
}
