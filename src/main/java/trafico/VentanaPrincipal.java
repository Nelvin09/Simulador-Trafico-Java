package trafico;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Locale;
public final class VentanaPrincipal extends JFrame {
    private final Simulador sim=new Simulador();
    private final JComboBox<Direccion> direccion=new JComboBox<>(Direccion.values());
    private final JComboBox<String> escenario=new JComboBox<>(new String[]{"Manual","Bajo","Moderado","Alto"});
    private final JCheckBox urgente=new JCheckBox("Emergencia");
    private final JLabel resumen=new JLabel(), fase=new JLabel();
    private final JTextArea log=new JTextArea(7,40);
    private final Cruce dibujo=new Cruce();
    private final Timer timer=new Timer(1000,e->avanzar());
    public VentanaPrincipal(){
        super("Grupo 10 | Simulador de tráfico"); setDefaultCloseOperation(EXIT_ON_CLOSE); setSize(1000,720); setMinimumSize(new Dimension(850,600)); setLocationRelativeTo(null);
        JPanel raiz=new JPanel(new BorderLayout(10,10)); raiz.setBorder(BorderFactory.createEmptyBorder(12,12,12,12)); setContentPane(raiz);
        JPanel superior=new JPanel(new BorderLayout()); JPanel controles=new JPanel(new FlowLayout(FlowLayout.LEFT));
        controles.add(new JLabel("Dirección:")); controles.add(direccion); controles.add(urgente);
        boton(controles,"Registrar",()->{Vehiculo v=sim.cruce.registrar((Direccion)direccion.getSelectedItem(),urgente.isSelected()); anotar("Llega "+v+" por "+v.direccion); actualizar();});
        controles.add(escenario); boton(controles,"Paso +1 s",()->avanzar()); boton(controles,"Cambiar luz",()->{sim.cruce.semaforo.cambiar(); actualizar();});
        JPanel acciones=new JPanel(new FlowLayout(FlowLayout.LEFT)); boton(acciones,"Iniciar",()->timer.start()); boton(acciones,"Pausar",()->timer.stop()); boton(acciones,"Reiniciar",()->{timer.stop();sim.reiniciar();log.setText("");actualizar();}); acciones.add(fase);
        superior.add(controles,BorderLayout.NORTH); superior.add(acciones,BorderLayout.SOUTH); raiz.add(superior,BorderLayout.NORTH); raiz.add(dibujo,BorderLayout.CENTER);
        JPanel abajo=new JPanel(new BorderLayout()); resumen.setFont(new Font("SansSerif",Font.BOLD,15)); abajo.add(resumen,BorderLayout.NORTH); log.setEditable(false); abajo.add(new JScrollPane(log),BorderLayout.CENTER); raiz.add(abajo,BorderLayout.SOUTH); actualizar();
    }
    private void boton(JPanel p,String titulo,Runnable r){JButton b=new JButton(titulo); b.addActionListener(e->r.run());p.add(b);}
    private void anotar(String s){log.append("[t="+sim.cruce.reloj()+"] "+s+"\n");log.setCaretPosition(log.getDocument().getLength());}
    private void avanzar(){List<String> eventos=sim.avanzar(escenario.getSelectedIndex()); for(String e:eventos)anotar(e); actualizar();}
    private void actualizar(){Interseccion i=sim.cruce; fase.setText("Verde: "+i.semaforo.fase()+" | Cambio en "+i.semaforo.restante()+" s"); resumen.setText(String.format(Locale.US,"Tiempo: %d s    |    En espera: %d    |    Atendidos: %d    |    Espera media: %.2f s",i.reloj(),i.pendientes(),i.atendidos(),i.promedio()));dibujo.repaint();}
    private final class Cruce extends JPanel {
        Cruce(){setBackground(new Color(18,33,45));}
        protected void paintComponent(Graphics g){super.paintComponent(g); Graphics2D a=(Graphics2D)g.create();a.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);int w=getWidth(),h=getHeight(),x=w/2,y=h/2,r=45;
            a.setColor(new Color(57,70,81));a.fillRect(x-r,0,2*r,h);a.fillRect(0,y-r,w,2*r);a.setColor(new Color(140,150,160));a.setStroke(new BasicStroke(2));a.drawLine(x,0,x,y-r);a.drawLine(x,y+r,x,h);a.drawLine(0,y,x-r,y);a.drawLine(x+r,y,w,y);
            carril(a,Direccion.NORTE,x-23,y-r-18,0,-24);carril(a,Direccion.SUR,x+23,y+r+18,0,24);carril(a,Direccion.ESTE,x+r+18,y-23,30,0);carril(a,Direccion.OESTE,x-r-18,y+23,-30,0);
            etiqueta(a,Direccion.NORTE, x+62,24);etiqueta(a,Direccion.SUR,x+62,h-14);etiqueta(a,Direccion.OESTE,12,y-60);etiqueta(a,Direccion.ESTE,w-150,y+72);a.dispose();}
        void carril(Graphics2D a,Direccion d,int x,int y,int dx,int dy){a.setColor(sim.cruce.semaforo.verde(d)?new Color(52,211,153):new Color(248,88,88));a.fillOval(x-7,y-7,14,14);List<Vehiculo> fila=sim.cruce.fila(d);for(int j=0;j<Math.min(fila.size(),6);j++){Vehiculo v=fila.get(j);int px=x+dx*(j+1),py=y+dy*(j+1);a.setColor(v.emergencia?new Color(251,191,36):new Color(94,179,244));a.fillRoundRect(px-10,py-8,20,16,5,5);a.setColor(Color.BLACK);a.setFont(new Font("SansSerif",Font.PLAIN,9));a.drawString(""+v.id,px-5,py+3);}}
        void etiqueta(Graphics2D a,Direccion d,int x,int y){a.setColor(Color.WHITE);a.setFont(new Font("SansSerif",Font.BOLD,13));a.drawString(d+": "+sim.cruce.espera(d),x,y);}
    }
}
