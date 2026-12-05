package trafico;
import java.util.EnumMap;
import java.util.ArrayList;
import java.util.List;
public final class Interseccion {
    private final EnumMap<Direccion,ColaVehiculos> normales=new EnumMap<>(Direccion.class);
    private final EnumMap<Direccion,ColaVehiculos> urgentes=new EnumMap<>(Direccion.class);
    public final Semaforo semaforo=new Semaforo();
    private int reloj=0, siguiente=1, atendidos=0, totalEspera=0;
    public Interseccion() { for(Direccion d:Direccion.values()){ normales.put(d,new ColaVehiculos()); urgentes.put(d,new ColaVehiculos()); } }
    public Vehiculo registrar(Direccion d, boolean emergencia) {
        Vehiculo v=new Vehiculo(siguiente++,d,reloj,emergencia);
        (emergencia?urgentes:normales).get(d).encolar(v); return v;
    }
    // Cada paso representa un segundo virtual. Pasa como máximo un vehículo por dirección verde.
    public List<String> paso() {
        reloj++; List<String> eventos=new ArrayList<>();
        for(Direccion d:Direccion.values()) {
            if(!semaforo.verde(d)) continue;
            Vehiculo v=urgentes.get(d).desencolar();
            if(v==null) v=normales.get(d).desencolar();
            if(v!=null) { int espera=reloj-v.llegada; atendidos++; totalEspera+=espera;
                eventos.add(v+" pasa por "+d+"; espera: "+espera+" s"); }
        }
        semaforo.avanzar(); return eventos;
    }
    public int espera(Direccion d) { return normales.get(d).size()+urgentes.get(d).size(); }
    public int pendientes() { int n=0; for(Direccion d:Direccion.values())n+=espera(d); return n; }
    public int reloj(){return reloj;} public int atendidos(){return atendidos;} public int totalEspera(){return totalEspera;}
    public double promedio(){return atendidos==0?0:(double)totalEspera/atendidos;}
    public List<Vehiculo> fila(Direccion d){ List<Vehiculo> lista=new ArrayList<>();
        for(ColaVehiculos c:new ColaVehiculos[]{urgentes.get(d),normales.get(d)}) for(int i=0;i<c.size();i++) lista.add(c.ver(i));
        return lista;
    }
}
