import java.util.ArrayList;

public class Articulo extends Contenido implements Accion{
    private float precio;
    private int categoria;
    ArrayList<Articulo> articulo = new ArrayList<>();

    public Articulo(int id, String nombre, int tipo, float precio, int categoria){
        super(id, nombre, tipo);
        this.precio=precio;
        this.categoria=categoria;
    }

    public void setPrecio(float p){
        precio = p;
    }

    public void setCategoria(int cat){
        categoria = cat;
    }

    public float getPrecio(){
        return precio;
    }

    public int getCategoria(){
        return categoria;
    }

    @Override
    public void publicar(int id, String nombre, int tipo, float cat1, int cat2){
        Articulo art = new Articulo(id, nombre, tipo, cat1, cat2);
        articulo.add(art);
    }

    @Override
    public void editar(int id, String nombre, int tipo, float cat1, int cat2){
        int cont=0;
        for(int i=0; i<articulo.size(); i++){
            if(id==articulo.get(i).getID()){
                cont=i;
            }
        }
        articulo.get(cont).setNombre(nombre);
        articulo.get(cont).setTipo(tipo);
        articulo.get(cont).setPrecio(cat1);
        articulo.get(cont).setCategoria(cat2);
    }

    @Override
    public void eliminar(int id){
        for(int i=0; i<articulo.size(); i++){
            if(id==articulo.get(i).getID()){
                articulo.remove(i);
            }
        }
    }

    @Override
    public Contenido buscar(int id){
        int cont=0;
        for(int i=0; i<articulo.size(); i++){
            if(id==articulo.get(i).getID()){
                cont=i;
            }
        }
        return articulo.get(cont);
    }
}