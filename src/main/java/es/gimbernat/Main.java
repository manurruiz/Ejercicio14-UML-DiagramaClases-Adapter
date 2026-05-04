package es.gimbernat;

public class Main {
    public static void main(String[] args) {
        StripeAPI stripe = new StripeAPI();
        PasarelaPago adapter = new StripeAdapter(stripe);

        PedidoService pedidoService = new PedidoService(adapter);
        pedidoService.pagarPedido(49.99);
    }
}