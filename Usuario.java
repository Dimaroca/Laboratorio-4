public class Usuario{
    private String nombre;
    private String contraseña;
    private int tipo;

    public Usuario(String nombre, String contraseña, int tipo){
        this.nombre=nombre;
        this.contraseña=contraseña;
        this.tipo=tipo;
    }

    public String getContraseña(){
        return contraseña;
    }
    
    public String getNombre(){
        return nombre;
    }

    public int getTipo(){
        return tipo;
    }
}