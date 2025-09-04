package SISTEMA_COBRANCA;

public class FactoryApplePay extends PagamentoFactory {

    private String idDispositivo;

    public FactoryApplePay(String idDispositivo) {

        this.idDispositivo = idDispositivo;

    }

    @Override
    public Pagamento criarPagamento() {

        return new PagamentoApplePay(idDispositivo);
        
    }
}

