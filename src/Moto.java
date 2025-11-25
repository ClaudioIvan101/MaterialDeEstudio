public class Moto extends Vehiculo{
    private int cilindrada;
    private boolean tieneCajaCambio;

    public Moto(String marca, String modelo, String patente, String tipo,
                double kilometraje, int año,
                int cilindrada, boolean tieneCajaCambio) {
        super(marca, modelo, patente, tipo, kilometraje, año);
        this.cilindrada = cilindrada;
        this.tieneCajaCambio = tieneCajaCambio;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public boolean isTieneCajaCambio() {
        return tieneCajaCambio;
    }

    public void setTieneCajaCambio(boolean tieneCajaCambio) {
        this.tieneCajaCambio = tieneCajaCambio;
    }
    @Override
    public double calcularCostoMantenimiento() {
        return 200 + (getKilometraje() * 0.03) + (cilindrada > 250 ? 100 : 0);
    }

    @Override
    public String info() {
        return super.info() + String.format(" [Moto - %dcc - %s]", cilindrada, tieneCajaCambio ? "Caja" : "Automática?");
    }
}
