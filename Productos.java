public class Productos {
    private String nombre;
    private double precio;
    private int stock;

    public Productos() {
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Stock: " + stock);
    }

    public double calcularValorInventario() {
        return precio * stock;
    }

    public double descuento(double porcentaje) {
        double descuento = precio * (porcentaje / 100);
        return precio - descuento;
    }

    public boolean hayDisponibilidad() {
        if (stock > 0) {
            return true;
        } else {
            return false;
        }
    }

}
