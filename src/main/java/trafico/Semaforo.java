package trafico;
public final class Semaforo {
    private boolean norteSur=true;
    private int transcurrido=0;
    public static final int DURACION=10;
    public boolean verde(Direccion d) {
        return norteSur==(d==Direccion.NORTE || d==Direccion.SUR);
    }
    public void cambiar() { norteSur=!norteSur; transcurrido=0; }
    public void avanzar() { if(++transcurrido>=DURACION) cambiar(); }
    public int restante() { return DURACION-transcurrido; }
    public String fase() { return norteSur?"Norte / Sur":"Este / Oeste"; }
}
