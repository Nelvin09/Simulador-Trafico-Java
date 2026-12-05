package trafico;
import java.util.Random;
import java.util.List;
public final class Simulador {
    private final Random random=new Random();
    public Interseccion cruce=new Interseccion();
    // 0=manual; 1=bajo; 2=moderado; 3=alto. Probabilidad de llegada por dirección y segundo.
    public List<String> avanzar(int escenario) {
        double p=new double[]{0,.15,.40,.80}[escenario];
        for(Direccion d:Direccion.values()) if(random.nextDouble()<p) cruce.registrar(d,false);
        return cruce.paso();
    }
    public void reiniciar(){cruce=new Interseccion();}
}
