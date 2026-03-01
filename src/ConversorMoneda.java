import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ConversorMoneda {

    private static final String API_KEY = "3b173d1e37f422cbd224e32e";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/";

    // Obtiene la tasa de cambio de una moneda base hacia una moneda destino
    private double obtenerTasa(String monedaBase, String monedaDestino) throws Exception {
        String url = BASE_URL + monedaBase;

        HttpClient cliente = HttpClient.newHttpClient();

        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> respuesta = cliente.send(solicitud, HttpResponse.BodyHandlers.ofString());

        if (respuesta.statusCode() != 200) {
            throw new Exception("Error al conectar con la API. Código: " + respuesta.statusCode());
        }

        JsonObject json = JsonParser.parseString(respuesta.body()).getAsJsonObject();

        String resultado = json.get("result").getAsString();
        if (!resultado.equals("success")) {
            throw new Exception("La API devolvió un error: " + resultado);
        }

        JsonObject tasas = json.getAsJsonObject("conversion_rates");

        if (!tasas.has(monedaDestino)) {
            throw new Exception("Moneda no encontrada: " + monedaDestino);
        }

        return tasas.get(monedaDestino).getAsDouble();
    }

    // Realiza la conversión según la opción seleccionada
    public String convertir(int opcion, double valor) throws Exception {
        String monedaOrigen;
        String monedaDestino;
        String nombreOrigen;
        String nombreDestino;

        switch (opcion) {
            case 1 -> { monedaOrigen = "USD"; monedaDestino = "ARS"; nombreOrigen = "Dólar (USD)"; nombreDestino = "Peso Argentino (ARS)"; }
            case 2 -> { monedaOrigen = "ARS"; monedaDestino = "USD"; nombreOrigen = "Peso Argentino (ARS)"; nombreDestino = "Dólar (USD)"; }
            case 3 -> { monedaOrigen = "USD"; monedaDestino = "BRL"; nombreOrigen = "Dólar (USD)"; nombreDestino = "Real Brasileño (BRL)"; }
            case 4 -> { monedaOrigen = "BRL"; monedaDestino = "USD"; nombreOrigen = "Real Brasileño (BRL)"; nombreDestino = "Dólar (USD)"; }
            case 5 -> { monedaOrigen = "USD"; monedaDestino = "COP"; nombreOrigen = "Dólar (USD)"; nombreDestino = "Peso Colombiano (COP)"; }
            case 6 -> { monedaOrigen = "COP"; monedaDestino = "USD"; nombreOrigen = "Peso Colombiano (COP)"; nombreDestino = "Dólar (USD)"; }
            default -> throw new Exception("Opción inválida.");
        }

        double tasa = obtenerTasa(monedaOrigen, monedaDestino);
        double valorConvertido = valor * tasa;

        return String.format("""
                
                ✅ Conversión exitosa:
                %.2f %s = %.2f %s
                (Tasa de cambio: 1 %s = %.4f %s)
                """,
                valor, nombreOrigen,
                valorConvertido, nombreDestino,
                monedaOrigen, tasa, monedaDestino);
    }
}