import trafico.*;
public class Comparacion {
    public static void main(String[] args) {
        for (int intervalo : new int[]{4,1}) {
            Interseccion s = new Interseccion(); int llegadas = 0;
            for (int t=0; t<60; t++) {
                if (t % intervalo == 0) for (Direccion d: Direccion.values()) {
                    s.registrar(d, false); llegadas++;
                }
                s.paso();
            }
            System.out.printf(java.util.Locale.US,"intervalo=%d llegadas=%d atendidos=%d pendientes=%d promedio=%.2f total=%d%n",intervalo,llegadas,s.atendidos(),s.pendientes(),s.promedio(),s.totalEspera());
        }
    }
}
