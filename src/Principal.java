import java.io.IOException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        ConsultaApi consulta = new ConsultaApi();
        System.out.println("escriba el numero de la pelicula de SW: ");

        try {
            var buscarPelicula = Integer.valueOf(lectura.nextLine());
                Peliculas peliculas = consulta.buscarPelicula(buscarPelicula);
                System.out.println(peliculas);
                GeneradorDeArchivos generador = new GeneradorDeArchivos();
                 generador.guardarJson(peliculas);
        } catch (NumberFormatException | IOException e){
                System.out.println("numero no encontrado "+e.getMessage());
        }
        catch (RuntimeException e){
                System.out.println(e.getMessage());
                System.out.println("finalizo la aplicacion: ");
        }
    }
}
