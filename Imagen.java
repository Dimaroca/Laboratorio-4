import java.util.ArrayList;

public class Imagen extends Contenido implements Accion{
    private float tamaño;
    private int resolucion;
    ArrayList<Imagen> imagen = new ArrayList<>();

    public Imagen(int id, String nombre, int tipo, float tamaño, int resolucion){
        super(id, nombre, tipo);
        this.tamaño=tamaño;
        this.resolucion=resolucion;
    }

    public void setTamaño(float size){
        tamaño=size;
    }

    public void setResolucion(int res){
        resolucion=res;
    }

    public float getTamaño(){
        return tamaño;
    }

    public int getResolucion(){
        return resolucion;
    }

    @Override
    public void publicar(int id, String nombre, int tipo, float cat1, int cat2){
        Imagen img = new Imagen(id, nombre, tipo, cat1, cat2);
        imagen.add(img);
    }

    @Override
    public void editar(int id, String nombre, int tipo, float cat1, int cat2){
        int cont=0;
        for(int i=0; i<imagen.size(); i++){
            if(id==imagen.get(i).getID()){
                cont=i;
            }
        }
        imagen.get(cont).setNombre(nombre);
        imagen.get(cont).setTipo(tipo);
        imagen.get(cont).setTamaño(cat1);
        imagen.get(cont).setResolucion(cat2);
    }

    @Override
    public void eliminar(int id){
        for(int i=0; i<imagen.size(); i++){
            if(id==imagen.get(i).getID()){
                imagen.remove(i);
            }
        }
    }

    @Override
    public Contenido buscar(int id){
        int cont=0;
        for(int i=0; i<imagen.size(); i++){
            if(id==imagen.get(i).getID()){
                cont=i;
            }
        }
        return imagen.get(cont);
    }
}