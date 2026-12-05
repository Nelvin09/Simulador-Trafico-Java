package trafico;
public final class Vehiculo {
    public final int id, llegada;
    public final Direccion direccion;
    public final boolean emergencia;
    public Vehiculo(int id, Direccion direccion, int llegada, boolean emergencia) {
        this.id=id; this.direccion=direccion; this.llegada=llegada; this.emergencia=emergencia;
    }
    public String toString() { return "V"+id+(emergencia?" [E]":""); }
}
