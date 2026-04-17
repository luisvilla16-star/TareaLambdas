import java.util.*;
import java.util.stream.Collectors;

public class Cadenas {

    public static void filtroSelectivo(ArrayList<String> lista2, char letra, int longitud) {
        System.out.println("Filtro selectivo");
        System.out.println("Resultado antes de modificar: " + lista2);
        lista2.removeIf(n ->  n == null ||
                (n.length() > 0 && Character.toLowerCase(n.charAt(0)) == Character.toLowerCase(letra))
                        || n.length() < longitud || n.toLowerCase().contains("taco"));
        System.out.println("Resultado despues de modificar: " + lista2);
    }

    public static ArrayList<String> conversorMayusculas(ArrayList<String> lista2) {
        System.out.println("Conversor a Mayusculas");
        System.out.println("Resultado antes de modificar: " + lista2);
        ArrayList<String> lista3 = lista2.stream().map(n -> {
            if (n == null) {
                return null;
            } else {
                return n.toUpperCase();
            }
        }).collect(Collectors.toCollection(ArrayList::new));

        System.out.println("Resultado despues de modificar: " + lista3);
        return lista3;
    }

    public static HashMap<String, Integer> mapaLongitudes(ArrayList<String> lista2) {

        Map<String, Integer> mapa = lista2.stream()
                .filter(n -> n != null)
                .collect(Collectors.toMap(
                        palabra -> palabra,
                        palabra -> palabra.length(),
                        (valor1, valor2) -> valor1
                ));

        return new HashMap<>(mapa);
    }

    public static HashMap<String, Integer> contadorFrecuencias(ArrayList<String> lista2) {
        HashMap<String, Integer> mapa = new HashMap<>();
        lista2.forEach((String f) -> {
            mapa.merge(f, 1, (viejo, nuevo) -> viejo + nuevo);
        });
        return mapa;
    }

    public static ArrayList<String> clasificadorPalabras(HashMap<String, Integer> mapa, int umbral) {
        ArrayList<String> lista4 = mapa.entrySet().stream().filter(x -> x.getValue() < umbral).map(x -> x.getKey()).collect(Collectors.toCollection(ArrayList::new));
        return lista4;
    }

    public static HashSet<String> deduplicacionPalabras(String frase, int n) {
        HashSet<String> lista5 = Arrays.stream(frase.split("\\s+")).map(s -> s.toLowerCase()).filter(s -> s.length() >= n).collect(Collectors.toCollection(HashSet::new));
        return lista5;
    }

    public static void topeFrecuencias(HashMap<String, Integer> mapa, int n) {
        mapa.replaceAll((k, v) -> {
            if (v > n) {
                return n;
            } else {
                return v;
            }
        });
    }
}