public class Auto extends Vehiculo{
    private int puertas;
    private boolean esAutomatico;

    public Auto(String marca, String modelo, String patente, String tipo,
                double kilometraje, int año,
                int puertas, boolean esAutomatico) {

        super(marca, modelo, patente, tipo, kilometraje, año);
        this.puertas = puertas;
        this.esAutomatico = esAutomatico;
    }

    public int getPuertas() {
        return puertas;
    }

    public void setPuertas(int puertas) {
        this.puertas = puertas;
    }

    public boolean isEsAutomatico() {
        return esAutomatico;
    }

    public void setEsAutomatico(boolean esAutomatico) {
        this.esAutomatico = esAutomatico;
    }
    // Sobrescribir calcularCostoMantenimiento
    @Override
    public double calcularCostoMantenimiento() {
        double base = super.calcularCostoMantenimiento();
        if (esAutomatico) base += 200; // automático más caro
        return base;
    }

    // Sobrescribir info
    @Override
    public String info() {
        return super.info() + String.format(" [Auto - %d puertas - %s]", puertas, esAutomatico ? "Auto" : "Manual");
    }
}
