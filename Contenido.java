public class Contenido{
    protected int id;
    protected String nombre;
    protected int tipo;

    public Contenido(int id, String nombre, int tipo){
        this.id=id;
        this.nombre=nombre;
        this.tipo=tipo;
    }

    public void setID(int dni){
        id=dni;
    }

    public void setNombre(String nom){
        nombre=nom;
    }

    public void setTipo(int type){
        tipo=type;
    }

    public int getID(){
        return id;
    }
    
    public String getNombre(){
        return nombre;
    }

    public int getTipo(){
        return tipo;
    }
}