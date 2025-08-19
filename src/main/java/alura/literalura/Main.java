package alura.literalura;

import alura.literalura.libro.Libro;
import alura.literalura.libro.LibroRepositorio;

import java.util.List;
import java.util.Scanner;

public class Main {

    private final String URL_BASE = "https://gutendex.com/books/?search=";
    private Scanner entrada = new Scanner(System.in);
    private ConsumidorApi consumidorApi = new ConsumidorApi();
    private ConvertidorDeDatos convertidorDeDatos = new ConvertidorDeDatos();
    private Integer salida = 1;
    private LibroRepositorio repository;
    private List<Libro> libros;
    private Integer opcion;

    public Main(LibroRepositorio repositorio) {
        this.repository = repositorio;
    }

    public void showMenu(){
        System.out.println();

        while (salida != 0){
            System.out.println("""
                Escoge la acción que quieres realizar:
                
                1. Buscar libro por titulo
                2. Listar libros
                """);
            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion){
                case 1:
                    buscarLibro();
                    break;

                case 2:
                    mostrarLibros();
                    break;
            }
        }
    }

    public Libro obtenerDatosApi(){
        System.out.println("Escribe el libro que quieres buscar");
        String libroBuscado = entrada.nextLine();
        entrada.nextLine();

        String busqueda = consumidorApi.getData(URL_BASE + libroBuscado.replace(" ", "%20"));
        DtoListaDeLibrosApi listaDeLibros = convertidorDeDatos.getData(busqueda, DtoListaDeLibrosApi.class);
        return listaDeLibros.libros().stream().map(l -> new Libro(l)).findFirst().get();
    }

    public void buscarLibro(){
        Libro libroBuscado = obtenerDatosApi();
        repository.save(libroBuscado);
        System.out.println(libroBuscado.toString());
    }

    public void mostrarLibros() {
        libros = repository.findAll().stream().toList();
        libros.forEach(System.out::println);
    }
}
//package alura.literalura;
//
//import alura.literalura.libro.Libro;
//
//public class Main {
//
//    public void showMenu(){
//        System.out.println("🚀 Iniciando aplicación Literalura...");
//
//        ConsumidorApi consumidorApi = new ConsumidorApi();
//        ConvertidorDeDatos convertidorDeDatos = new ConvertidorDeDatos();
//
//        // URL exacta que funciona en Postman
//        String url = "http://gutendex.com/books/?search=moby%20dick";
//        System.out.println("🔍 Buscando libros con: " + url);
//
//        try {
//            String request = consumidorApi.getData(url);
//
//            if (request == null || request.trim().isEmpty()) {
//                System.out.println("❌ No se recibió respuesta de la API");
//                return;
//            }
//
//            System.out.println("✅ Respuesta recibida, convirtiendo JSON...");
//            Test libroApis = convertidorDeDatos.getData(request, Test.class);
//
//            System.out.println("📚 Libros encontrados: " +
//                    (libroApis.libros() != null ? libroApis.libros().size() : "0"));
//
//            if (libroApis.libros() != null && !libroApis.libros().isEmpty()) {
//                Libro libro = libroApis.libros().stream()
//                        .map(l -> new Libro(l))
//                        .findFirst().get();
//
//                System.out.println("📖 Primer libro: " + libro.getTitulo());
//                System.out.println("👨‍💼 Autores: " + libro.getAutores().size());
//            } else {
//                System.out.println("⚠️ No se encontraron libros en la respuesta");
//            }
//
//        } catch (Exception e) {
//            System.out.println("💥 Error: " + e.getMessage());
//            e.printStackTrace();
//        }
//    }
//}