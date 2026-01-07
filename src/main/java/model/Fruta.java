package model;

public class Fruta {

    private int id;
    private String nombre;
    private double precioKg;
    private int stockKg;

    public Fruta() {}

    public Fruta(int id, String nombre, double precioKg, int stockKg) {
        this.id = id;
        this.nombre = nombre;
        this.precioKg = precioKg;
        this.stockKg = stockKg;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioKg() {
        return precioKg;
    }

    public void setPrecioKg(double precioKg) {
        this.precioKg = precioKg;
    }

    public int getStockKg() {
        return stockKg;
    }

    public void setStockKg(int stockKg) {
        this.stockKg = stockKg;
    }

    @Override
    public String toString() {
        return id + " | " + nombre + " | " + precioKg + " €/kg | " + stockKg + " kg";
    }

    // Para exportar a TXT
    public String toTxtLine() {
        return id + ";" + nombre + ";" + precioKg + ";" + stockKg;
    }

}
