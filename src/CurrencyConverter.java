import com.google.gson.Gson;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class CurrencyConverter {

    private static final String API_KEY = "5cafb4355720610a42f46f49";
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/";

    public static double convert(String from, String to, double amount) {
        try {
            URL url = new URL(API_URL + from);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            InputStreamReader reader = new InputStreamReader(connection.getInputStream());
            ApiResponse response = new Gson().fromJson(reader, ApiResponse.class);
            reader.close();

            if ("success".equals(response.getResult())) {
                double rate = response.getConversion_rates().get(to);
                return amount * rate;
            } else {
                throw new RuntimeException("Error en la API: " + response.getResult());
            }
        } catch (Exception e) {
            throw new RuntimeException("Error en la conversión: " + e.getMessage());
        }
    }
}