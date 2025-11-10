import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        int opcion=0;
        Scanner sc = new Scanner(System.in);
        Articulo articulo = null;
        Video video = null;
        Imagen imagen = null;

        while(opcion!=2){
            System.out.println("SELECCIONE UNA OPCION");
            System.out.println("1) Iniciar Sesion");
            System.out.println("2) Salir");
            opcion = sc.nextInt();
            
            switch(opcion){
                case 1:
                    System.out.println("Ingrese su usuario");
                    String usuario = sc.nextLine();
                    System.out.println("Ingrese su contraseña");
                    String contraseña = sc.nextLine();
                    System.out.println("SELECCIONE SU TIPO DE USUARIO");
                    System.out.println("1) Normal");
                    System.out.println("2) Administrador");
                    int tipo = sc.nextInt();
                    Usuario user = new Usuario(usuario, contraseña, tipo);
                    int opc=0;
                    int op=0;

                    switch(tipo){
                        case 1:
                            while(opc!=3){
                                System.out.println("SELECCIONE UNA OPCION");
                                System.out.println("1) Publicar publicación");
                                System.out.println("2) Eliminar publicación");
                                System.out.println("3) Salir");
                                op = sc.nextInt();

                                switch (op){
                                    case 1:
                                        System.out.println("Seleccione el tipo de publicacion");
                                        System.out.println("1) Articulo");
                                        System.out.println("2) Imagen");
                                        System.out.println("3) Video");
                                        int tipoPublicacion = sc.nextInt();

                                        switch(tipoPublicacion){
                                            case 1:
                                                System.out.println("Ingrese un ID para su publicacion");
                                                int idArticulo = sc.nextInt();
                                                System.out.println("Ingrese un nombre para su publicacion");
                                                String nombreArticulo = sc.nextLine();
                                                System.out.println("Ingrese el precio su publicacion");
                                                float precioArticulo = sc.nextInt();
                                                System.out.println("Ingrese la categoria su publicacion");
                                                System.out.println("1) Comida");
                                                System.out.println("2) Ropa");
                                                System.out.println("3) Electronicos");
                                                int categoria = sc.nextInt();
                                                articulo.publicar(idArticulo, nombreArticulo, tipoPublicacion, precioArticulo, categoria);
                                            break;
                                            case 2:
                                                System.out.println("Ingrese un ID para su publicacion");
                                                int idImagen = sc.nextInt();
                                                System.out.println("Ingrese un nombre para su publicacion");
                                                String nombreImagen = sc.nextLine();
                                                System.out.println("Ingrese el tamaño de su publicacion con el formato 00.00");
                                                float tamañoImagen = sc.nextInt();
                                                System.out.println("Ingrese la resolucion su publicacion");
                                                int resolucionImagen = sc.nextInt();
                                                imagen.publicar(idImagen, nombreImagen, tipoPublicacion, tamañoImagen, resolucionImagen);
                                            break;
                                            case 3:
                                                System.out.println("Ingrese un ID para su publicacion");
                                                int idVideo = sc.nextInt();
                                                System.out.println("Ingrese un nombre para su publicacion");
                                                String nombreVideo = sc.nextLine();
                                                System.out.println("Ingrese la duracion de su publicacion con el formato 00.00");
                                                float duracionVideo = sc.nextInt();
                                                System.out.println("Ingrese la resolucion su publicacion");
                                                int resolucionVideo = sc.nextInt();
                                                imagen.publicar(idVideo, nombreVideo, tipoPublicacion, duracionVideo, resolucionVideo);
                                            break;
                                        }
                                    break;
                                    case 2:
                                        System.out.println("Seleccione el tipo de publicacion");
                                        System.out.println("1) Articulo");
                                        System.out.println("2) Imagen");
                                        System.out.println("3) Video");
                                        int tipoEliminar = sc.nextInt();

                                        switch(tipoEliminar){
                                            case 1:
                                                System.out.println("Ingrese el ID de su publicacion");
                                                int idArticulo = sc.nextInt();
                                                articulo.eliminar(idArticulo);
                                            break;
                                            case 2:
                                                System.out.println("Ingrese el ID de su publicacion");
                                                int idImagen = sc.nextInt();
                                                imagen.eliminar(idImagen);
                                            break;
                                            case 3:
                                                System.out.println("Ingrese el ID de su publicacion");
                                                int idVideo = sc.nextInt();
                                                video.eliminar(idVideo);
                                            break;
                                        }
                                    break;
                                }
                            }
                        break;
                        case 2:
                            while(opc!=5){
                                System.out.println("SELECCIONE UNA OPCION");
                                System.out.println("1) Publicar publicación");
                                System.out.println("2) Eliminar publicación");
                                System.out.println("3) Buscar publicación");
                                System.out.println("4) Editar publicación");
                                System.out.println("5) Salir");
                                op = sc.nextInt();

                                switch (op){
                                    case 1:
                                        System.out.println("Seleccione el tipo de publicacion");
                                        System.out.println("1) Articulo");
                                        System.out.println("2) Imagen");
                                        System.out.println("3) Video");
                                        int tipoPublicacion = sc.nextInt();

                                        switch(tipoPublicacion){
                                            case 1:
                                                System.out.println("Ingrese un ID para su publicacion");
                                                int idArticulo = sc.nextInt();
                                                System.out.println("Ingrese un nombre para su publicacion");
                                                String nombreArticulo = sc.nextLine();
                                                System.out.println("Ingrese el precio su publicacion");
                                                float precioArticulo = sc.nextInt();
                                                System.out.println("Ingrese la categoria su publicacion");
                                                System.out.println("1) Comida");
                                                System.out.println("2) Ropa");
                                                System.out.println("3) Electronicos");
                                                int categoria = sc.nextInt();
                                                articulo.publicar(idArticulo, nombreArticulo, tipoPublicacion, precioArticulo, categoria);
                                            break;
                                            case 2:
                                                System.out.println("Ingrese un ID para su publicacion");
                                                int idImagen = sc.nextInt();
                                                System.out.println("Ingrese un nombre para su publicacion");
                                                String nombreImagen = sc.nextLine();
                                                System.out.println("Ingrese el tamaño de su publicacion con el formato 00.00");
                                                float tamañoImagen = sc.nextInt();
                                                System.out.println("Ingrese la resolucion su publicacion");
                                                int resolucionImagen = sc.nextInt();
                                                imagen.publicar(idImagen, nombreImagen, tipoPublicacion, tamañoImagen, resolucionImagen);
                                            break;
                                            case 3:
                                                System.out.println("Ingrese un ID para su publicacion");
                                                int idVideo = sc.nextInt();
                                                System.out.println("Ingrese un nombre para su publicacion");
                                                String nombreVideo = sc.nextLine();
                                                System.out.println("Ingrese la duracion de su publicacion con el formato 00.00");
                                                float duracionVideo = sc.nextInt();
                                                System.out.println("Ingrese la resolucion su publicacion");
                                                int resolucionVideo = sc.nextInt();
                                                imagen.publicar(idVideo, nombreVideo, tipoPublicacion, duracionVideo, resolucionVideo);
                                            break;
                                        }
                                    break;
                                    case 2:
                                        System.out.println("Seleccione el tipo de publicacion");
                                        System.out.println("1) Articulo");
                                        System.out.println("2) Imagen");
                                        System.out.println("3) Video");
                                        int tipoEliminar = sc.nextInt();

                                        switch(tipoEliminar){
                                            case 1:
                                                System.out.println("Ingrese el ID de su publicacion");
                                                int idArticulo = sc.nextInt();
                                                articulo.eliminar(idArticulo);
                                            break;
                                            case 2:
                                                System.out.println("Ingrese el ID de su publicacion");
                                                int idImagen = sc.nextInt();
                                                imagen.eliminar(idImagen);
                                            break;
                                            case 3:
                                                System.out.println("Ingrese el ID de su publicacion");
                                                int idVideo = sc.nextInt();
                                                video.eliminar(idVideo);
                                            break;
                                        }
                                    break;
                                    case 3:
                                        System.out.println("Seleccione el tipo de publicacion");
                                        System.out.println("1) Articulo");
                                        System.out.println("2) Imagen");
                                        System.out.println("3) Video");
                                        int tipoBuscar = sc.nextInt();

                                        switch(tipoBuscar){
                                            case 1:
                                                System.out.println("Ingrese el ID de su publicacion");
                                                int idArticulo = sc.nextInt();
                                                System.out.println(articulo.buscar(idArticulo));
                                            break;
                                            case 2:
                                                System.out.println("Ingrese el ID de su publicacion");
                                                int idImagen = sc.nextInt();
                                                System.out.println(imagen.buscar(idImagen));
                                            break;
                                            case 3:
                                                System.out.println("Ingrese el ID de su publicacion");
                                                int idVideo = sc.nextInt();
                                                System.out.println(video.buscar(idVideo));
                                            break;
                                        }
                                    break;
                                    case 4:
                                        System.out.println("Seleccione el tipo de publicacion");
                                        System.out.println("1) Articulo");
                                        System.out.println("2) Imagen");
                                        System.out.println("3) Video");
                                        int tipoEditar = sc.nextInt();

                                        switch(tipoEditar){
                                            case 1:
                                                System.out.println("Ingrese el ID de su publicacion");
                                                int idArticulo = sc.nextInt();
                                                System.out.println("Ingrese un nombre para su publicacion");
                                                String nombreArticulo = sc.nextLine();
                                                System.out.println("Ingrese el precio su publicacion");
                                                float precioArticulo = sc.nextInt();
                                                System.out.println("Ingrese la categoria su publicacion");
                                                System.out.println("1) Comida");
                                                System.out.println("2) Ropa");
                                                System.out.println("3) Electronicos");
                                                int categoria = sc.nextInt();
                                                articulo.editar(idArticulo, nombreArticulo, tipoEditar, precioArticulo, categoria);
                                            break;
                                            case 2:
                                                System.out.println("Ingrese el ID de su publicacion");
                                                int idImagen = sc.nextInt();
                                                System.out.println("Ingrese un nombre para su publicacion");
                                                String nombreImagen = sc.nextLine();
                                                System.out.println("Ingrese el tamaño de su publicacion con el formato 00.00");
                                                float tamañoImagen = sc.nextInt();
                                                System.out.println("Ingrese la resolucion su publicacion");
                                                int resolucionImagen = sc.nextInt();
                                                imagen.editar(idImagen, nombreImagen, tipoEditar, tamañoImagen, resolucionImagen);
                                            break;
                                            case 3:
                                                System.out.println("Ingrese el ID de su publicacion");
                                                int idVideo = sc.nextInt();
                                                System.out.println("Ingrese un nombre para su publicacion");
                                                String nombreVideo = sc.nextLine();
                                                System.out.println("Ingrese la duracion de su publicacion con el formato 00.00");
                                                float duracionVideo = sc.nextInt();
                                                System.out.println("Ingrese la resolucion su publicacion");
                                                int resolucionVideo = sc.nextInt();
                                                imagen.editar(idVideo, nombreVideo, tipoEditar, duracionVideo, resolucionVideo);
                                            break;
                                        }
                                    break;
                                }
                            }
                        break;
                    }
                break;
            }
            
        }
    }
}