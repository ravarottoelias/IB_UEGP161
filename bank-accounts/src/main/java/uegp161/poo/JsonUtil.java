package uegp161.poo;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;

import com.google.gson.Gson;

public class JsonUtil {

    private static final Gson gson = new Gson();

    public static <T> T leerLista(String archivo, Type tipo) {

        InputStream is = JsonUtil.class.getClassLoader()
                .getResourceAsStream(archivo);

        if (is == null) {
            throw new RuntimeException("No se encontró " + archivo);
        }

        Reader reader = new InputStreamReader(is, StandardCharsets.UTF_8);

        return gson.fromJson(reader, tipo);
    }
}