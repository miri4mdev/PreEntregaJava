import java.util.ArrayList;

class Pedido {

    private int id;
    private ArrayList<DetallePedido> detalles;

    public Pedido(int id) {
        this.id = id;
        this.detalles = new ArrayList<>();
    }

    public void agregarDetalle(DetallePedido detalle) {
        detalles.add(detalle);
    }

    public double calcularTotal() {
        double total = 0;
        for (DetallePedido d : detalles) {
            total += d.calcularSubtotal();
        }
        return total;
    }

    @Override
    public String toString() {
        String texto = "Pedido #" + id + "\n";

        for (DetallePedido d : detalles) {
            texto += " - " + d + "\n";
        }

        texto += "TOTAL: $" + calcularTotal();
        return texto;
    }
}
