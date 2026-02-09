import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaApi {
   public Peliculas buscarPelicula(int numeroDePelicula)  {
        URI direccion = URI.create("https://swapi.py4e.com/api/films/"+numeroDePelicula+"/");
        //solicitud a la api
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();
        //salida de la api
        try {
        HttpResponse<String> response = null;
            response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
        return new Gson().fromJson(response.body(), Peliculas.class);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
