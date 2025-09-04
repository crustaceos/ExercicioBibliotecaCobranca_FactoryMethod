package SISTEMA_COBRANCA;

public class PagamentoCartaoCredito implements Pagamento {

    private String numeroCartao;

    public PagamentoCartaoCredito(String numeroCartao) {

        this.numeroCartao = numeroCartao;

    }

    private boolean validarCartao() {

        return numeroCartao != null && numeroCartao.length() == 16;

    }

    @Override
    public String processarPagamento(double valor) {

        if (validarCartao()) {
            return "Pagamento de R$" + valor + " aprovado no Cartão de Crédito.";
        } 
        else {
            return "Número de cartão inválido.";
        }
    }
}

