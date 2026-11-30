import java.util.ArrayList;
import java.util.List;

// 1. Interfaz comun para operaciones de inventario
interface Inventariable {
    double calcularValorInventario();
    boolean verificarDisponibilidad(int cantidadSolicitada);
}

// 2. Clase abstracta base con atributos y metodos comunes
abstract class Producto implements Inventariable {
    protected String codigo;
    protected String nombre;
    protected double precioBase;
    protected int stock;

    public Producto(String codigo, String nombre, double precioBase, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    // Metodos abstractos: cada subclase define su comportamiento polimorfico
    public abstract double calcularPrecioFinal();
    public abstract void mostrarDetalle();

    @Override
    public double calcularValorInventario() {
        return calcularPrecioFinal() * stock;
    }

    @Override
    public boolean verificarDisponibilidad(int cantidadSolicitada) {
        return stock >= cantidadSolicitada && cantidadSolicitada > 0;
    }

    public String getNombre() {
        return nombre;
    }
}

// 3. Subclase Electronico (+16% sobre precio base)
class Electronico extends Producto {
    private int mesesGarantia;

    public Electronico(String codigo, String nombre, double precioBase, int stock, int mesesGarantia) {
        super(codigo, nombre, precioBase, stock);
        this.mesesGarantia = mesesGarantia;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase * 1.16;
    }

    @Override
    public void mostrarDetalle() {
        System.out.printf("[ELECTRONICO] %s - %s | Garantia: %d meses | Precio Final: $%.2f | Stock: %d | Valor Inv: $%.2f%n",
                codigo, nombre, mesesGarantia, calcularPrecioFinal(), stock, calcularValorInventario());
    }
}

// 4. Subclase Alimento (-10% si es perecedero)
class Alimento extends Producto {
    private String fechaCaducidad;
    private boolean esPerecedero;

    public Alimento(String codigo, String nombre, double precioBase, int stock, String fechaCaducidad, boolean esPerecedero) {
        super(codigo, nombre, precioBase, stock);
        this.fechaCaducidad = fechaCaducidad;
        this.esPerecedero = esPerecedero;
    }

    @Override
    public double calcularPrecioFinal() {
        return esPerecedero ? precioBase * 0.90 : precioBase;
    }

    @Override
    public void mostrarDetalle() {
        String tipo = esPerecedero ? "Perecedero" : "No perecedero";
        System.out.printf("[ALIMENTO]    %s - %s (%s) | Caduca: %s | Precio Final: $%.2f | Stock: %d | Valor Inv: $%.2f%n",
                codigo, nombre, tipo, fechaCaducidad, calcularPrecioFinal(), stock, calcularValorInventario());
    }
}

// 5. Subclase Ropa (+8% sobre precio base)
class Ropa extends Producto {
    private String talla;
    private String material;

    public Ropa(String codigo, String nombre, double precioBase, int stock, String talla, String material) {
        super(codigo, nombre, precioBase, stock);
        this.talla = talla;
        this.material = material;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase * 1.08;
    }

    @Override
    public void mostrarDetalle() {
        System.out.printf("[ROPA]        %s - %s | Talla: %s (%s) | Precio Final: $%.2f | Stock: %d | Valor Inv: $%.2f%n",
                codigo, nombre, talla, material, calcularPrecioFinal(), stock, calcularValorInventario());
    }
}

// 6. Clase principal que demuestra polimorfismo y pruebas de stock
public class Main {
    public static void main(String[] args) {
        List<Producto> inventario = new ArrayList<>();

        inventario.add(new Electronico("ELEC-01", "Laptop Lenovo ThinkPad", 15000.00, 5, 12));
        inventario.add(new Alimento("ALIM-01", "Leche Entera 1L", 28.00, 40, "2026-12-10", true));
        inventario.add(new Alimento("ALIM-02", "Arroz Integral 1kg", 35.00, 25, "2027-08-15", false));
        inventario.add(new Ropa("ROPA-01", "Chamarra Deportiva", 850.00, 12, "M", "Poliester"));

        System.out.println("=== REPORTE GENERAL DE INVENTARIO (POLIMORFISMO) ===");
        double valorTotalAlmacen = 0;

        for (Producto prod : inventario) {
            prod.mostrarDetalle();
            valorTotalAlmacen += prod.calcularValorInventario();
        }

        System.out.printf("%nValor total del inventario: $%.2f%n", valorTotalAlmacen);

        System.out.println("\n=== PRUEBA DE DISPONIBILIDAD DE STOCK ===");
        Producto laptop = inventario.get(0);
        System.out.println("Hay 3 unidades de " + laptop.getNombre() + "?: " + laptop.verificarDisponibilidad(3));
        System.out.println("Hay 10 unidades de " + laptop.getNombre() + "?: " + laptop.verificarDisponibilidad(10));
    }
}
// Rama desarrollo-polimorfismo con pruebas
