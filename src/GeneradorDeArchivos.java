import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;

public class GeneradorDeArchivos {
    public void guardarJson(Peliculas peliculas) throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        FileWriter escritura = null;
        try {
            escritura = new FileWriter(peliculas.title()+".json");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        escritura.write(gson.toJson(peliculas));
        escritura.close();
    }
}
