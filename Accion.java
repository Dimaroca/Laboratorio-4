interface Accion{
    public void publicar(int id, String nombre, int tipo, float cat1, int cat2);
    public void editar(int id, String nombre, int tipo, float cat1, int cat2);
    public void eliminar(int id);
    public Contenido buscar(int id);
}