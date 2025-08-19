package alura.literalura;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsumidorApi {

    public String getData(String url){
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = null;
        try {
            response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        String json = response.body();
        return json;

    }

}

//package alura.literalura;
//
//import java.io.IOException;
//import java.net.URI;
//import java.net.http.HttpClient;
//import java.net.http.HttpRequest;
//import java.net.http.HttpResponse;
//
//public class ConsumidorApi {
//
//    public String getData(String url){
//        System.out.println("🔗 URL exacta: " + url);
//
//        try {
//            HttpClient client = HttpClient.newHttpClient();
//            HttpRequest request = HttpRequest.newBuilder()
//                    .uri(URI.create(url))
//                    .header("User-Agent", "Java-HttpClient")
//                    .build();
//
//            System.out.println("📡 Enviando petición HTTP...");
//            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
//
//            System.out.println("📊 Status Code: " + response.statusCode());
//
//            String json = response.body();
//            System.out.println("📦 Response Body Length: " + (json != null ? json.length() : "NULL"));
//
//            if (json != null && json.length() > 0) {
//                System.out.println("📝 Primeros 200 caracteres: " + json.substring(0, Math.min(200, json.length())));
//                System.out.println("📝 Últimos 50 caracteres: " + json.substring(Math.max(0, json.length() - 50)));
//            } else {
//                System.out.println("⚠️ PROBLEMA: Response body está vacío o nulo!");
//            }
//
//            return json;
//
//        } catch (IOException | InterruptedException e) {
//            System.out.println("❌ Error de conexión: " + e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException(e);
//        }
//    }
//}
