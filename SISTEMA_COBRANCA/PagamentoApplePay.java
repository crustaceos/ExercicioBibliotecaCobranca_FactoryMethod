package SISTEMA_COBRANCA;

public class PagamentoApplePay implements Pagamento {

    private String idDispositivo;

    public PagamentoApplePay(String idDispositivo) {

        this.idDispositivo = idDispositivo;

    }

    private boolean validarDispositivo() {

        return idDispositivo != null && idDispositivo.startsWith("APPLE-");

    }

    @Override
    public String processarPagamento(double valor) {

        if (validarDispositivo()) {
            return "Pagamento de R$" + valor + " realizado com Apple Pay (Dispositivo: " + idDispositivo + ").";
        } 
        else {
            return "Dispositivo Apple Pay inválido.";
        }
    }
}

