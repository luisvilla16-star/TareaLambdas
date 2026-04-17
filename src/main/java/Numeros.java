import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

public class Numeros {

    public static void multiplicarArrayList(ArrayList<Integer> lista, int factor) {
        System.out.println("Multiplicador");
        System.out.println("Resultado antes de modificar: " + lista);

        lista.replaceAll(n -> n * factor);

        System.out.println("Resultado despues de modificar: " + lista);
    }

    public static HashSet<Integer> cuadradosUnicos(ArrayList<Integer> lista) {
        System.out.println("Cuadrados unicos");
        System.out.println("Resultado antes de modificar: " + lista);
        HashSet<Integer> lista1 = lista.stream().filter(n -> n % 2 == 0).map(n -> n * n).collect(Collectors.toCollection(HashSet::new));
        System.out.println("Resultado despues de modificar: " + lista1);
        return lista1;
    }

    public static void modificadorInventario(HashMap<String, Double> lista3) {
        BiConsumer<String, Double> imprimirConDescuento = (clave, valor) -> {
            double precioConDescuento = valor - (valor * 0.10);
            System.out.println("Producto: " + clave +
                    "  Precio con descuento: " + precioConDescuento);
        };
        lista3.forEach(imprimirConDescuento);

    }

}