import java.util.ArrayList;

public class Reporte extends Contenido implements Accion{
    private float hora;
    private int cambio;
    ArrayList<Reporte> reporte = new ArrayList<>();

    public Reporte(int id, String nombre, int tipo, float hora, int cambio){
        super(id, nombre, tipo);
        this.hora=hora;
        this.cambio=cambio;
    }

    public void setHora(float time){
        hora=time;
    }

    public void setCambio(int cam){
        cambio=cam;
    }

    public float getHora(){
        return hora;
    }

    public int getCambio(){
        return cambio;
    }

    @Override
    public void publicar(int id, String nombre, int tipo, float cat1, int cat2){
        Reporte rep = new Reporte(id, nombre, tipo, cat1, cat2);
        reporte.add(rep);
    }

    @Override
    public void editar(int id, String nombre, int tipo, float cat1, int cat2){
        int cont=0;
        for(int i=0; i<reporte.size(); i++){
            if(id==reporte.get(i).getID()){
                cont=i;
            }
        }
        reporte.get(cont).setNombre(nombre);
        reporte.get(cont).setTipo(tipo);
        reporte.get(cont).setHora(cat1);
        reporte.get(cont).setCambio(cat2);
    }

    @Override
    public void eliminar(int id){
        for(int i=0; i<reporte.size(); i++){
            if(id==reporte.get(i).getID()){
                reporte.remove(i);
            }
        }
    }

    @Override
    public Contenido buscar(int id){
        int cont=0;
        for(int i=0; i<reporte.size(); i++){
            if(id==reporte.get(i).getID()){
                cont=i;
            }
        }
        return reporte.get(cont);
    }
}