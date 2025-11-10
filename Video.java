import java.util.ArrayList;

public class Video extends Contenido implements Accion{
    private float duracion;
    private int resolucion;
    ArrayList<Video> video = new ArrayList<>();

    public Video(int id, String nombre, int tipo, float duracion, int resolucion){
        super(id, nombre, tipo);
        this.duracion=duracion;
        this.resolucion=resolucion;
    }

    public void setDuracion(float dur){
        duracion=dur;
    }

    public void setResolucion(int res){
        resolucion=res;
    }

    public float getDuracion(){
        return duracion;
    }

    public int getResolucion(){
        return resolucion;
    }

    @Override
    public void publicar(int id, String nombre, int tipo, float cat1, int cat2){
        Video vid = new Video(id, nombre, tipo, cat1, cat2);
        video.add(vid);
    }

    @Override
    public void editar(int id, String nombre, int tipo, float cat1, int cat2){
        int cont=0;
        for(int i=0; i<video.size(); i++){
            if(id==video.get(i).getID()){
                cont=i;
            }
        }
        video.get(cont).setNombre(nombre);
        video.get(cont).setTipo(tipo);
        video.get(cont).setDuracion(cat1);
        video.get(cont).setResolucion(cat2);
    }

    @Override
    public void eliminar(int id){
        for(int i=0; i<video.size(); i++){
            if(id==video.get(i).getID()){
                video.remove(i);
            }
        }
    }

    @Override
    public Contenido buscar(int id){
        int cont=0;
        for(int i=0; i<video.size(); i++){
            if(id==video.get(i).getID()){
                cont=i;
            }
        }
        return video.get(cont);
    }
}