public class ContaPoupanca extends ContaBancaria {

    private double taxaRendimento; // taxa em percentual, ex: 0.5 = 0,5%

    public ContaPoupanca(String titular, double saldoInicial, double taxaRendimento) {
        super(titular, saldoInicial);
        this.taxaRendimento = taxaRendimento;
    }

    public void renderJuros() {
        double juros = getSaldo() * (taxaRendimento / 100);
        setSaldo(getSaldo() + juros);
        System.out.println("Juros de R$ " + String.format("%.2f", juros) +
                           " creditados (taxa: " + taxaRendimento + "%).");
    }

    @Override
    public String extrato() {
        return "=== EXTRATO - CONTA POUPANÇA ===" +
               "\nTitular : " + getTitular() +
               "\nSaldo   : R$ " + String.format("%.2f", getSaldo()) +
               "\nRendimen: " + taxaRendimento + "% ao mês";
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }
}
