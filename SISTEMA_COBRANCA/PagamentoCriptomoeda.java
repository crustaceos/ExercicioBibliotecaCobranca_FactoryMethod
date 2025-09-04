package SISTEMA_COBRANCA;

public class PagamentoCriptomoeda implements Pagamento {

    private double saldoCarteira;

    public PagamentoCriptomoeda(double saldoCarteira) {

        this.saldoCarteira = saldoCarteira;

    }

    private boolean validarSaldo(double valor) {

        return saldoCarteira >= valor;

    }

    @Override
    public String processarPagamento(double valor) {

        if (validarSaldo(valor)) {
            saldoCarteira -= valor;
            return "Pagamento de R$" + valor + " realizado com Criptomoeda. Saldo restante: R$" + saldoCarteira;
        } 
        else {
            return "Saldo insuficiente na carteira digital.";
        }
    }
}

