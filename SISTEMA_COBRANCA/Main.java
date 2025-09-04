package SISTEMA_COBRANCA;

public class Main {
    public static void main(String[] args) {

        PagamentoService service = new PagamentoService();

        service.processarPagamento(new FactoryCartaoCredito("1634267890123453"), 150.00);

        service.processarPagamento(new FactoryPayPal("james@gmail.com"), 75.00);

        service.processarPagamento(new FactoryCriptomoeda(500.00), 300.00);

        service.processarPagamento(new FactoryApplePay("APPLE-12345"), 50.00);
    }
}

