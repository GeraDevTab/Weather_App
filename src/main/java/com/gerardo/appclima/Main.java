package main.java.com.gerardo.appclima;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.json.JSONArray;
import org.json.JSONObject;

public class Main{

    public static JSONObject getWeatherByCity(String city) {
        JSONObject result = new JSONObject();

        try {
            // 1. Validar entrada
            if (city == null || city.trim().isEmpty()) {
                result.put("error", "El nombre de la ciudad está vacío.");
                return result;
            }

            // 2. Obtener coordenadas (Geocoding API)
            String geoUrl = "https://geocoding-api.open-meteo.com/v1/search?name="
                    + city + "&count=1&language=es&format=json";

            String geoResponse = getResponse(geoUrl);
            JSONObject geoJson = new JSONObject(geoResponse);

            if (!geoJson.has("results")) {
                result.put("error", "No se encontró la ciudad.");
                return result;
            }

            JSONArray results = geoJson.getJSONArray("results");
            if (results.length() == 0) {
                result.put("error", "Ciudad no encontrada.");
                return result;
            }

            JSONObject location = results.getJSONObject(0);
            double lat = location.getDouble("latitude");
            double lon = location.getDouble("longitude");
            String cityName = location.getString("name");

            // 3. Obtener clima actual
            String weatherUrl = "https://api.open-meteo.com/v1/forecast?latitude="
                    + lat + "&longitude=" + lon + "&current_weather=true";

            String weatherResponse = getResponse(weatherUrl);
            JSONObject weatherJson = new JSONObject(weatherResponse);

            if (!weatherJson.has("current_weather")) {
                result.put("error", "No se pudo obtener el clima.");
                return result;
            }

            JSONObject current = weatherJson.getJSONObject("current_weather");
            double temperature = current.getDouble("temperature");
            int weatherCode = current.getInt("weathercode");

            // 4. Convertir código a descripción
            String description = getWeatherDescription(weatherCode);

            // 5. Construir JSON final
            result.put("city", cityName);
            result.put("temperature", temperature);
            result.put("description", description);

        } catch (Exception e) {
            result.put("error", "Error de red o fallo en la API: " + e.getMessage());
        }

        return result;
    }

    // Método auxiliar para hacer peticiones HTTP
    private static String getResponse(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);

        int status = conn.getResponseCode();
        if (status != 200) {
            throw new RuntimeException("Error HTTP: " + status);
        }

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(conn.getInputStream())
        );

        StringBuilder response = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            response.append(line);
        }

        reader.close();
        return response.toString();
    }

    // Traducción simple de weather codes
    private static String getWeatherDescription(int code) {
        switch (code) {
            case 0: return "Despejado";
            case 1: return "Mayormente despejado";
            case 2: return "Parcialmente nublado";
            case 3: return "Nublado";
            case 45:
            case 48: return "Niebla";
            case 51:
            case 53:
            case 55: return "Llovizna";
            case 61:
            case 63:
            case 65: return "Lluvia";
            case 71:
            case 73:
            case 75: return "Nieve";
            case 95: return "Tormenta";
            default: return "Condición desconocida";
        }
    }
}
