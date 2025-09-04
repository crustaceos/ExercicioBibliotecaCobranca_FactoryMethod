package SISTEMA_COBRANCA;

public class PagamentoPayPal implements Pagamento {

    private String email;

    public PagamentoPayPal(String email) {

        this.email = email;

    }

    private boolean validarConta() {

        return email != null && email.contains("@");

    }

    @Override
    public String processarPagamento(double valor) {

        if (validarConta()) {
            return "Pagamento de R$" + valor + " confirmado pelo PayPal (" + email + ").";
        } 
        else {
            return "Conta PayPal inválida.";
        }
        
    }
}

