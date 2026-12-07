public class CalculadoraFactura {
    public double calcularSubtotalConDescuento(Factura factura, PoliticaDescuento politica) {
        return factura.getMontoBase() - politica.calcularDescuento(factura.getMontoBase());
    }

    public double calcularIva(double subtotal) {
        return subtotal * 0.15;
    }

    public double calcularTotal(Factura factura, PoliticaDescuento politica) {
        double subtotal = calcularSubtotalConDescuento(factura, politica);
        return subtotal + calcularIva(subtotal);
    }
}
