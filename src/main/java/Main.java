import java.util.*;

public class Main {

    public static void main(String[] args) {

        // =========================
        // 1. MULTIPLICAR
        // =========================
        System.out.println("\n===== MULTIPLICAR =====");

        ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        Numeros.multiplicarArrayList(nums, 3);

        // edge case
        ArrayList<Integer> emptyNums = new ArrayList<>();
        Numeros.multiplicarArrayList(emptyNums, 5);

        // =========================
        // 2. FILTRO SELECTIVO
        // =========================
        System.out.println("\n===== FILTRO SELECTIVO =====");

        ArrayList<String> palabras = new ArrayList<>(
                Arrays.asList("Hola", "taco", "Java", "tacones", "AI", "Hi")
        );

        Cadenas.filtroSelectivo(palabras, 'h', 3);

        // edge
        Cadenas.filtroSelectivo(new ArrayList<>(), 'a', 2);

        // =========================
        // 3. MAYÚSCULAS
        // =========================
        System.out.println("\n===== MAYÚSCULAS =====");

        ArrayList<String> listaMayus = new ArrayList<>(
                Arrays.asList("hola", null, "mundo")
        );

        ArrayList<String> resMayus = Cadenas.conversorMayusculas(listaMayus);
        System.out.println("Resultado retornado: " + resMayus);

        // =========================
        // 4. CUADRADOS ÚNICOS
        // =========================
        System.out.println("\n===== CUADRADOS ÚNICOS =====");

        ArrayList<Integer> listaCuad = new ArrayList<>(Arrays.asList(2, 2, 3, 4, 6));
        HashSet<Integer> resCuad = Numeros.cuadradosUnicos(listaCuad);
        System.out.println("Resultado: " + resCuad);

        // =========================
        // 5. MAPA LONGITUDES
        // =========================
        System.out.println("\n===== MAPA LONGITUDES =====");

        ArrayList<String> listaMap = new ArrayList<>(
                Arrays.asList("uno", "dos", null, "tres", "dos")
        );

        System.out.println(Cadenas.mapaLongitudes(listaMap));

        // =========================
        // 6. INVENTARIO
        // =========================
        System.out.println("\n===== INVENTARIO =====");

        HashMap<String, Double> inv = new HashMap<>();
        inv.put("Laptop", 10000.0);
        inv.put("Mouse", 500.0);

        Numeros.modificadorInventario(inv);

        // =========================
        // 7. FRECUENCIAS
        // =========================
        System.out.println("\n===== FRECUENCIAS =====");

        ArrayList<String> freq = new ArrayList<>(Arrays.asList("a", "b", "a", "c", "b", "a"));

        HashMap<String, Integer> mapaFreq = Cadenas.contadorFrecuencias(freq);
        System.out.println("Frecuencias: " + mapaFreq);

        // =========================
        // 8. CLASIFICADOR
        // =========================
        System.out.println("\n===== CLASIFICADOR =====");

        System.out.println(Cadenas.clasificadorPalabras(mapaFreq, 3));

        // =========================
        // 9. DEDUPLICACIÓN
        // =========================
        System.out.println("\n===== DEDUPLICACIÓN =====");

        String frase = "Hola hola mundo mundo java JAVA programación";

        System.out.println(Cadenas.deduplicacionPalabras(frase, 4));

        // =========================
        // 10. TOPE FRECUENCIAS
        // =========================
        System.out.println("\n===== TOPE FRECUENCIAS =====");

        System.out.println("Antes: " + mapaFreq);
        Cadenas.topeFrecuencias(mapaFreq, 2);
        System.out.println("Después: " + mapaFreq);

        // =========================
        // EDGE CASES
        // =========================
        System.out.println("\n===== EDGE CASES =====");

        Cadenas.mapaLongitudes(new ArrayList<>());
        Cadenas.contadorFrecuencias(new ArrayList<>());
        Cadenas.deduplicacionPalabras("", 3);

        System.out.println("OK edge cases");
    }
}