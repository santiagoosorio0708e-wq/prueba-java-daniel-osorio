import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Solución de la Parte 1: Ejercicios de lógica.
 */
public class Ejercicios {

    /**
     * 1.1 Calcula y muestra el mayor, menor, promedio (2 decimales) y cantidad de pares
     * sin utilizar streams ni Arrays.sort.
     */
    public static void mostrarEstadisticas(int[] numeros) {
        if (numeros == null || numeros.length == 0) {
            throw new IllegalArgumentException("El arreglo no puede ser nulo ni estar vacío.");
        }

        // Arrancamos con el primer elemento como referencia para comparar el resto
        int mayor = numeros[0];
        int menor = numeros[0];
        long suma = 0; // Usamos long por si la suma crece mucho
        int pares = 0;

        // Recorremos el arreglo una sola vez para sacar todos los datos sin ordenar ni usar streams
        for (int numero : numeros) {
            if (numero > mayor) {
                mayor = numero;
            }
            if (numero < menor) {
                menor = numero;
            }
            if (numero % 2 == 0) {
                pares++;
            }
            suma += numero;
        }

        // Convertimos a double antes de dividir para no perder los decimales
        double promedio = (double) suma / numeros.length;
        // Locale.US asegura que el decimal salga con punto (6.40) sin importar el idioma del sistema
        System.out.printf(
                Locale.US,
                "Mayor: %d | Menor: %d | Promedio: %.2f | Pares: %d%n",
                mayor, menor, promedio, pares
        );
    }

    /**
     * 1.2 Determina si un texto es palíndromo ignorando mayúsculas y espacios.
     */
    public static boolean esPalindromo(String texto) {
        if (texto == null) {
            return false;
        }

        // Comparamos desde los extremos hacia el centro para no crear cadenas nuevas
        int izquierda = 0;
        int derecha = texto.length() - 1;

        while (izquierda < derecha) {
            // Si encontramos espacios, avanzamos el puntero sin comparar
            char charIzq = texto.charAt(izquierda);
            if (Character.isWhitespace(charIzq)) {
                izquierda++;
                continue;
            }

            char charDer = texto.charAt(derecha);
            if (Character.isWhitespace(charDer)) {
                derecha--;
                continue;
            }

            // Comparamos en minúscula para ignorar diferencias entre mayúsculas y minúsculas
            if (Character.toLowerCase(charIzq) != Character.toLowerCase(charDer)) {
                return false;
            }
            izquierda++;
            derecha--;
        }

        return true;
    }

    /**
     * 1.3 Cuenta cuántas veces aparece cada palabra en un texto sin distinguir mayúsculas.
     */
    public static Map<String, Integer> contarPalabras(String texto) {
        // LinkedHashMap guarda el conteo respetando el orden en que aparece cada palabra
        Map<String, Integer> conteo = new LinkedHashMap<>();
        if (texto == null || texto.isBlank()) {
            return conteo;
        }

        // Pasamos todo a minúsculas y separamos por cualquier carácter que no sea letra ni número
        String[] palabras = texto.toLowerCase(Locale.ROOT).trim().split("[^\\p{L}\\p{N}]+");
        for (String palabra : palabras) {
            if (!palabra.isEmpty()) {
                // Si ya estaba en el mapa le sumamos 1; si no, arranca en 0 + 1
                conteo.put(palabra, conteo.getOrDefault(palabra, 0) + 1);
            }
        }
        return conteo;
    }

    /**
     * 1.4 Elimina elementos duplicados de un arreglo conservando el orden de primera aparición.
     */
    public static int[] eliminarDuplicados(int[] numeros) {
        if (numeros == null || numeros.length == 0) {
            return new int[0];
        }

        // LinkedHashSet descarta repetidos automáticamente manteniendo el orden original
        Set<Integer> unicos = new LinkedHashSet<>();
        for (int numero : numeros) {
            unicos.add(numero);
        }

        // Pasamos los elementos únicos del Set al nuevo arreglo int[]
        int[] resultado = new int[unicos.size()];
        int indice = 0;
        for (int numero : unicos) {
            resultado[indice++] = numero;
        }
        return resultado;
    }

    /**
     * 1.5 Valida una contraseña (mín. 8 caracteres, 1 mayúscula, 1 minúscula y 1 número)
     * indicando qué regla(s) incumple si no es válida.
     */
    public static String validarContrasena(String contrasena) {
        if (contrasena == null || contrasena.isEmpty()) {
            return "No válida: la contraseña está vacía";
        }

        // Vamos guardando cada regla que no se cumpla para dar un mensaje preciso
        List<String> faltantes = new ArrayList<>();
        if (contrasena.length() < 8) {
            faltantes.add("debe tener al menos 8 caracteres");
        }

        boolean tieneMayuscula = false;
        boolean tieneMinuscula = false;
        boolean tieneNumero = false;

        // Revisamos carácter por carácter qué requisitos cumple la contraseña
        for (int i = 0; i < contrasena.length(); i++) {
            char c = contrasena.charAt(i);
            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            } else if (Character.isLowerCase(c)) {
                tieneMinuscula = true;
            } else if (Character.isDigit(c)) {
                tieneNumero = true;
            }
        }

        if (!tieneMayuscula) {
            faltantes.add("falta una letra mayúscula");
        }
        if (!tieneMinuscula) {
            faltantes.add("falta una letra minúscula");
        }
        if (!tieneNumero) {
            faltantes.add("falta un número");
        }

        // Si la lista quedó vacía es porque pasó todas las validaciones
        if (faltantes.isEmpty()) {
            return "Válida";
        }
        return "No válida: " + String.join(", ", faltantes);
    }

    public static void main(String[] args) {
        System.out.println("=== 1.1 Estadísticas de un arreglo ===");
        int[] arregloEstadisticas = {4, 9, 2, 7, 10};
        System.out.print(Arrays.toString(arregloEstadisticas) + " -> ");
        mostrarEstadisticas(arregloEstadisticas);

        System.out.println("\n=== 1.2 Palíndromo ===");
        System.out.println("\"Anita lava la tina\" -> " + esPalindromo("Anita lava la tina"));
        System.out.println("\"Java\" -> " + esPalindromo("Java"));

        System.out.println("\n=== 1.3 Contador de palabras ===");
        String frase = "El perro y el gato";
        System.out.println("\"" + frase + "\" -> " + contarPalabras(frase));

        System.out.println("\n=== 1.4 Eliminar duplicados ===");
        int[] conDuplicados = {3, 1, 3, 2, 1, 5};
        System.out.println(Arrays.toString(conDuplicados) + " -> " + Arrays.toString(eliminarDuplicados(conDuplicados)));

        System.out.println("\n=== 1.5 Validar contraseña ===");
        System.out.println("\"campus2026\" -> " + validarContrasena("campus2026"));
        System.out.println("\"Campus2026\" -> " + validarContrasena("Campus2026"));
    }
}
