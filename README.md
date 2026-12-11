<a id="readme-top"></a>

<div align="center">

# ☕ Prueba Práctica de Java - Nivel Básico (Campuslands)

**Ejercicios de lógica en Java 17+ y modelo orientado a objetos para inventario y ventas**

[![GitHub stars](https://img.shields.io/github/stars/santiagoosorio0708e-wq/prueba-java-daniel-osorio?style=for-the-badge)](https://github.com/santiagoosorio0708e-wq/prueba-java-daniel-osorio/stargazers)
[![GitHub forks](https://img.shields.io/github/forks/santiagoosorio0708e-wq/prueba-java-daniel-osorio?style=for-the-badge)](https://github.com/santiagoosorio0708e-wq/prueba-java-daniel-osorio/network/members)
[![GitHub issues](https://img.shields.io/github/issues/santiagoosorio0708e-wq/prueba-java-daniel-osorio?style=for-the-badge)](https://github.com/santiagoosorio0708e-wq/prueba-java-daniel-osorio/issues)
[![License](https://img.shields.io/badge/Licencia-Acad%C3%A9mica-blue?style=for-the-badge)](#contacto)
[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![No Frameworks](https://img.shields.io/badge/Frameworks-Ninguno%20(Java%20Puro)-success?style=for-the-badge)](#construido-con)

</div>

<details>
  <summary>📑 Tabla de Contenidos</summary>
  <ol>
    <li><a href="#acerca-del-proyecto">Acerca del Proyecto</a></li>
    <li><a href="#construido-con">Construido con</a></li>
    <li><a href="#arquitectura-del-sistema">Arquitectura del Sistema</a></li>
    <li><a href="#prerrequisitos">Prerrequisitos</a></li>
    <li><a href="#instalacion">Instalación</a></li>
    <li><a href="#uso-y-caracteristicas">Uso y Características</a></li>
    <li><a href="#pruebas">Pruebas</a></li>
    <li><a href="#hoja-de-ruta">Hoja de Ruta</a></li>
    <li><a href="#contacto">Contacto</a></li>
  </ol>
</details>

---

<a id="acerca-del-proyecto"></a>
## 📖 Acerca del Proyecto

Este repositorio contiene el avance de la **Prueba práctica de Java - Nivel básico** de **Campuslands**, desarrollado en **Java puro (consola)** sin frameworks externos ni base de datos, abarcando la **Parte 1** completa y la sección **2.1 (Modelo)** de la **Parte 2**.

### Estado de cumplimiento de las partes

| Parte | Módulo / Funcionalidad | Estado | Notas |
| :--- | :--- | :---: | :--- |
| **Parte 1** | `Ejercicios` (1.1 Estadísticas, 1.2 Palíndromo, 1.3 Contador de palabras, 1.4 Eliminar duplicados, 1.5 Validar contraseña) | ✅ Completado | Un método estático por ejercicio y ejecución completa en `main`. |
| **Parte 2 (2.1)** | Modelo (`Categoria`, `Producto`, `DetalleVenta`, `Venta`) | ✅ Completado | Encapsulamiento, validaciones con `IllegalArgumentException`, `getSubtotal()`, `getTotal()` y `toString()` legible. |
| **Parte 2 (2.2)** | Excepciones propias (`ProductoNoEncontradoException`, `ProductoDuplicadoException`, `StockInsuficienteException`) | ❌ Pendiente | No implementado en esta entrega. |
| **Parte 2 (2.3)** | Servicios (`InventarioService`, `VentaService`) | ❌ Pendiente | No implementado en esta entrega. |
| **Parte 2 (2.4 - 2.5)** | Menú de consola (`Menu`, `Main`) y datos precargados (`P001`-`P005`) | ❌ Pendiente | No implementado en esta entrega. |
| **Parte 3 (Opcional)** | Streams, archivo CSV, `ProductoPerecedero`, JUnit 5 y Maven/Gradle | ❌ Pendiente | No implementado en esta entrega. |

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>

---

<a id="construido-con"></a>
## 🛠️ Construido con

* **Java SE 17+** (compilado y verificado con **OpenJDK 21 LTS**)
* **Java Collections Framework** (`LinkedHashMap`, `LinkedHashSet`, `ArrayList`, `Collections`)
* **Java Time API** (`LocalDateTime`, `DateTimeFormatter`)
* **Java Text (`DecimalFormat` / `DecimalFormatSymbols`)** para formato de moneda
* **Git & GitHub** con flujo progresivo de *Conventional Commits*

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>

---

<a id="arquitectura-del-sistema"></a>
## 🧱 Arquitectura del Sistema

```text
prueba-java-daniel-osorio/
├── .gitignore
├── README.md
└── src/
    ├── Ejercicios.java                          # Parte 1: 5 ejercicios de lógica y main de prueba
    └── com/campuslands/tienda/
        ├── model/
        │   ├── Categoria.java                   # Enum: ALIMENTOS, BEBIDAS, ASEO, PAPELERIA
        │   ├── Producto.java                    # Atributos privados, validaciones y toString()
        │   ├── DetalleVenta.java                # Producto, cantidad y getSubtotal()
        │   └── Venta.java                       # Consecutivo, fecha, detalles y getTotal()
        └── util/
            └── MonedaUtil.java                  # Formato de moneda ($ 3.500)
```

### Colecciones utilizadas y justificación

| Clase / Método | Colección elegida | Por qué se eligió |
| :--- | :--- | :--- |
| `Ejercicios.contarPalabras` | `LinkedHashMap<String, Integer>` | Permite contabilizar cada palabra en minúsculas en tiempo promedio **O(1)** conservando el orden de primera aparición (`{el=2, perro=1, y=1, gato=1}`). |
| `Ejercicios.eliminarDuplicados` | `LinkedHashSet<Integer>` | Filtra valores repetidos automáticamente en **O(1)** promedio manteniendo el orden exacto de primera aparición. |
| `Ejercicios.validarContrasena` | `ArrayList<String>` | Acumula dinámicamente las reglas incumplidas en orden para construir un mensaje claro cuando hay una o más fallas. |
| `Venta` (`detalles`) | `List<DetalleVenta>` (`Collections.unmodifiableList(new ArrayList<>(...))`) | Conserva el orden secuencial de los ítems de la venta y crea una copia defensiva inmutable para proteger el encapsulamiento de `Venta`. |

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>

---

<a id="prerrequisitos"></a>
## 📋 Prerrequisitos

* **JDK 17 o superior** (`javac` y `java` disponibles en el `PATH`).

Verifica tu instalación ejecutando:

```bash
java -version
javac -version
```

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>

---

<a id="instalacion"></a>
## ⚙️ Instalación

1. **Clona el repositorio:**

   ```bash
   git clone https://github.com/santiagoosorio0708e-wq/prueba-java-daniel-osorio.git
   cd prueba-java-daniel-osorio
   ```

2. **Compila todo el proyecto (`Ejercicios` y `model/`):**

   **En Windows (PowerShell):**
   ```powershell
   javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter "*.java" src | ForEach-Object { $_.FullName })
   ```

   **En Linux / macOS (Bash):**
   ```bash
   javac -encoding UTF-8 -d out $(find src -name "*.java")
   ```

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>

---

<a id="uso-y-caracteristicas"></a>
## 🚀 Uso y Características

### Ejecutar Parte 1 (`Ejercicios`)

```bash
java -cp out Ejercicios
```

**Salida verificada:**

```text
=== 1.1 Estadísticas de un arreglo ===
[4, 9, 2, 7, 10] -> Mayor: 10 | Menor: 2 | Promedio: 6.40 | Pares: 3

=== 1.2 Palíndromo ===
"Anita lava la tina" -> true
"Java" -> false

=== 1.3 Contador de palabras ===
"El perro y el gato" -> {el=2, perro=1, y=1, gato=1}

=== 1.4 Eliminar duplicados ===
[3, 1, 3, 2, 1, 5] -> [3, 1, 2, 5]

=== 1.5 Validar contraseña ===
"campus2026" -> No válida: falta una letra mayúscula
"Campus2026" -> Válida
```

### Modelo de dominio (Parte 2.1)

* **`Categoria`**: define `ALIMENTOS`, `BEBIDAS`, `ASEO` y `PAPELERIA`.
* **`Producto`**: encapsula `codigo` (inmutable tras creación), `nombre`, `categoria`, `precio` y `stock`, validando con `IllegalArgumentException` que código/nombre no estén vacíos, el precio sea mayor que `0` y el stock no sea negativo.
* **`DetalleVenta`**: asocia un `Producto` con una `cantidad` positiva y expone `getSubtotal()`.
* **`Venta`**: registra el número consecutivo, la fecha (`LocalDateTime`), una lista inmutable de `DetalleVenta` y calcula el total mediante `getTotal()`.

### Dificultades encontradas y cómo se resolvieron

1. **Formato decimal dependiente de la configuración regional:** En Windows con idioma español, `String.format("%.2f", 6.4)` produce `6,40` con coma en lugar de `6.40`. **Solución:** Se especificó `Locale.US` en `Ejercicios.mostrarEstadisticas` y se implementó `MonedaUtil` con `DecimalFormatSymbols` explícito (`.` para miles) para formatear precios como `$ 3.500`.
2. **Validación de palíndromo sin generar múltiples cadenas innecesarias:** Se utilizó un recorrido de dos punteros (`izquierda` y `derecha`) saltando espacios con `Character.isWhitespace` y comparando con `Character.toLowerCase`.
3. **Protección de privacidad de correo en GitHub (`GH007`):** Al realizar el primer `push`, GitHub lo rechazó porque el correo personal configurado estaba marcado como privado en la cuenta. **Solución:** Se configuró localmente el correo `noreply` oficial verificado de la cuenta para conservar autoría única en todos los commits.

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>

---

<a id="pruebas"></a>
## 🧪 Pruebas

Las pruebas actuales corresponden a la compilación completa de `src/` (`Ejercicios` y paquete `model`) y a la ejecución de `java -cp out Ejercicios` validando las salidas esperadas de los 5 ejercicios de la Parte 1.

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>

---

<a id="hoja-de-ruta"></a>
## 🗺️ Hoja de Ruta

- [x] **Parte 1:** Ejercicios de lógica (`Ejercicios.java`)
- [x] **Parte 2 (2.1):** Modelo OOP (`Categoria`, `Producto`, `DetalleVenta`, `Venta`)
- [ ] **Parte 2 (2.2):** Excepciones personalizadas (`exception/`)
- [ ] **Parte 2 (2.3):** Servicios (`InventarioService`, `VentaService`)
- [ ] **Parte 2 (2.4 - 2.5):** Menú de consola (`ui/Menu`, `Main`) y datos precargados
- [ ] **Parte 3 (Opcional):** Reportes con Streams, CSV, herencia, JUnit 5 y Maven/Gradle

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>

---

<a id="contacto"></a>
## 📬 Contacto

**Daniel Santiago Osorio Garcés**
* GitHub: [@santiagoosorio0708e-wq](https://github.com/santiagoosorio0708e-wq)
* Repositorio del proyecto: [prueba-java-daniel-osorio](https://github.com/santiagoosorio0708e-wq/prueba-java-daniel-osorio)

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>
