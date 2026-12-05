package trafico;
public final class ColaVehiculos {
    private Vehiculo[] datos=new Vehiculo[8];
    private int frente=0, cantidad=0;
    public void encolar(Vehiculo v) {
        if (cantidad==datos.length) ampliar();
        datos[(frente+cantidad)%datos.length]=v;
        cantidad++;
    }
    public Vehiculo desencolar() {
        if (cantidad==0) return null;
        Vehiculo v=datos[frente]; datos[frente]=null;
        frente=(frente+1)%datos.length; cantidad--; return v;
    }
    public int size() { return cantidad; }
    public Vehiculo ver(int i) {
        if(i<0 || i>=cantidad) throw new IndexOutOfBoundsException();
        return datos[(frente+i)%datos.length];
    }
    private void ampliar() {
        Vehiculo[] nueva=new Vehiculo[datos.length*2];
        for(int i=0;i<cantidad;i++) nueva[i]=ver(i);
        datos=nueva; frente=0;
    }
}
