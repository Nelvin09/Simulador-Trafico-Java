package trafico;
public final class PruebaSimulador {
    private static void verificar(boolean ok,String mensaje){if(!ok)throw new AssertionError(mensaje);}
    public static void main(String[] args){
        ColaVehiculos c=new ColaVehiculos(); for(int i=0;i<8;i++)c.encolar(new Vehiculo(i,Direccion.NORTE,0,false));
        for(int i=0;i<4;i++)verificar(c.desencolar().id==i,"FIFO inicial");
        for(int i=8;i<18;i++)c.encolar(new Vehiculo(i,Direccion.NORTE,0,false));
        for(int i=4;i<18;i++)verificar(c.desencolar().id==i,"FIFO tras vuelta y expansión");
        verificar(c.desencolar()==null,"Cola vacía"); System.out.println("OK: cola circular, expansión y FIFO");
        Interseccion s=new Interseccion();s.registrar(Direccion.NORTE,false);s.registrar(Direccion.ESTE,false);s.registrar(Direccion.NORTE,true);
        System.out.println("t=1: "+s.paso()); verificar(s.espera(Direccion.NORTE)==1 && s.espera(Direccion.ESTE)==1,"Prioridad y rojo");
        System.out.println("t=2: "+s.paso());for(int t=3;t<=10;t++)s.paso();verificar(s.semaforo.verde(Direccion.ESTE),"Cambio automático");
        System.out.println("t=11: "+s.paso()); verificar(s.atendidos()==3 && s.pendientes()==0 && s.totalEspera()==14,"Estadísticas");
        System.out.printf(java.util.Locale.US,"Atendidos: %d | Pendientes: %d | Promedio: %.2f s%n",s.atendidos(),s.pendientes(),s.promedio());
        System.out.println("OK: prioridad, semáforo y promedio");
    }
}
