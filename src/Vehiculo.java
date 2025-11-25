import java.util.Objects;

abstract class Vehiculo implements Identificable, Mantenible{
    private String marca;
    private String modelo;
    private String patente;
    private String tipo;
    private double kilometraje;
    private int año;

    public Vehiculo(String marca, String modelo, String patente, String tipo, double kilometraje, int año) {
        this.marca = marca;
        this.modelo = modelo;
        this.patente = patente;
        this.tipo = tipo;
        this.kilometraje = kilometraje;
        this.año = año;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(double kilometraje) {
        this.kilometraje = kilometraje;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vehiculo vehiculo = (Vehiculo) o;
        return Objects.equals(patente, vehiculo.patente);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(patente);
    }

    public static boolean validarPatente(String p) {
        if (p == null) return false;
        String s = p.trim().toUpperCase();
        return s.matches("[A-Z]{3}\\d{3}");
    }

    @Override
    public double calcularCostoMantenimiento() {
        return 500 + (kilometraje * 0.05);
    }
    @Override
    public String getIdentificador() {
        return patente;
    }

    public String info() {
        return String.format("%s %s (%d) - %s - km:%d - PAT: %s", marca, modelo, año, tipo, kilometraje, patente);
    }

    public String info(boolean full) {
        if (full) {
            return String.format("Marca: %s\nModelo: %s\nAño: %d\nTipo: %s\nPatente: %s\nKilometraje: %d\n",
                    marca, modelo, año, tipo, patente, kilometraje);
        } else return info();
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", patente='" + patente + '\'' +
                ", tipo='" + tipo + '\'' +
                ", kilometraje=" + kilometraje +
                '}';
    }
}
