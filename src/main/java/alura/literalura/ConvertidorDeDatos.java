package alura.literalura;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ConvertidorDeDatos implements IConvertidorDeDatos {

    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public <T> T getData(String json, Class<T> tClass) {
        if (json == null || json.trim().isEmpty()) {
            throw new RuntimeException("El contenido JSON está vacío o es nulo");
        }

        System.out.println("JSON a convertir: " + json.substring(0, Math.min(json.length(), 200)) + "...");

        try {
            return objectMapper.readValue(json, tClass);
        } catch (JsonProcessingException e) {
            System.out.println("Error al procesar JSON: " + e.getMessage());
            System.out.println("JSON problemático: " + json);
            throw new RuntimeException("Error al convertir JSON", e);
        }

    }
}

//package alura.literalura;
//
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//
//public class ConvertidorDeDatos implements IConvertidorDeDatos {
//
//    private ObjectMapper objectMapper = new ObjectMapper();
//
//    @Override
//    public <T> T getData(String json, Class<T> tClass) {
//        System.out.println("🔄 Iniciando conversión JSON...");
//        System.out.println("📊 Tamaño del JSON: " + (json != null ? json.length() : "NULL"));
//
//        if (json == null || json.trim().isEmpty()) {
//            System.out.println("❌ JSON está vacío o nulo");
//            throw new RuntimeException("JSON vacío o nulo");
//        }
//
//        try {
//            T resultado = objectMapper.readValue(json, tClass);
//            System.out.println("✅ Conversión exitosa a: " + tClass.getSimpleName());
//            return resultado;
//        } catch (JsonProcessingException e) {
//            System.out.println("💥 Error al parsear JSON: " + e.getMessage());
//            System.out.println("🔍 JSON problemático (primeros 500 chars): " +
//                    json.substring(0, Math.min(500, json.length())));
//            throw new RuntimeException(e);
//        }
//    }
//}
