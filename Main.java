public class Main {
    public static void main(String[] args) {

        Productos producto1 = new Productos();

        producto1.setNombre("Camiseta");
        producto1.setPrecio(20.50);
        producto1.setStock(50);
        producto1.mostrarInformacion();
        double valorInventario = producto1.calcularValorInventario();
        System.out.println("Valor del inventario: " + String.format("%.2f", valorInventario));
        System.out.println("Precio con descuento: " + String.format("%.2f", producto1.descuento(10.0)));
        if (producto1.hayDisponibilidad()) {
            System.out.println("El producto está disponible.");
        } else {
            System.out.println("El producto no está disponible.");
        }
        System.out.println("-----------------------------------\n");

        Productos producto2 = new Productos();

        producto2.setNombre("Pantalón");
        producto2.setPrecio(59);
        producto2.setStock(30);
        producto2.mostrarInformacion();
        valorInventario = producto2.calcularValorInventario();
        System.out.println("Valor del inventario: " + String.format("%.2f", valorInventario));
        System.out.println("Precio con descuento: " + String.format("%.2f", producto2.descuento(15.0)));
        if (producto2.hayDisponibilidad()) {
            System.out.println("El producto está disponible.");
        } else {
            System.out.println("El producto no está disponible.");
        }
        System.out.println("-----------------------------------\n");

        Productos producto3 = new Productos();

        producto3.setNombre("Zapatos");
        producto3.setPrecio(89.99);
        producto3.setStock(0);
        producto3.mostrarInformacion();
        valorInventario = producto3.calcularValorInventario();

        System.out.println("Valor del inventario: " + String.format("%.2f", valorInventario));
        System.out.println("Precio con descuento: " + String.format("%.2f", producto3.descuento(20.0)));
        if (producto3.hayDisponibilidad()) {
            System.out.println("El producto está disponible.");
        } else {
            System.out.println("El producto no está disponible.");
        }
    }
}
