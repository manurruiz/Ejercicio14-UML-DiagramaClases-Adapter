package es.gimbernat;

public class StripeAdapter implements PasarelaPago {
    private StripeAPI stripeAPI;

    public StripeAdapter(StripeAPI stripeAPI) {
    this.stripeAPI = stripeAPI;
    }

    @Override
    public boolean realizarPago(double importe) {
        int amountInCents = (int) (importe * 100);

        String respuesta = stripeAPI.charge(amountInCents, "EUR");

        return "OK".equals(respuesta);
    }
}
