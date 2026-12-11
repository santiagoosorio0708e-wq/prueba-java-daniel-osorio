<a id="readme-top"></a>

<div align="center">

# 🛒 Prueba Práctica de Java - Nivel Básico (Campuslands)

**Aplicación de consola en Java 17+ para lógica algorítmica e inventario y ventas de una tienda**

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

Este repositorio contiene la solución de la **Prueba práctica de Java - Nivel básico** de **Campuslands**, desarrollada en **Java puro (consola)** sin frameworks externos ni base de datos, cubriendo lógica de programación, programación orientada a objetos, colecciones estándar, manejo de excepciones personalizadas y separación de responsabilidades.

### Estado de cumplimiento de las partes

| Parte | Módulo / Funcionalidad | Estado | Notas |
| :--- | :--- | :---: | :--- |
| **Parte 1** | `Ejercicios` (1.1 Estadísticas, 1.2 Palíndromo, 1.3 Contador de palabras, 1.4 Eliminar duplicados, 1.5 Validar contraseña) | ✅ Completado | Un método estático por ejercicio y ejecución completa en `main`. |
| **Parte 2 (2.1)** | Modelo (`Categoria`, `Producto`, `DetalleVenta`, `Venta`) | ✅ Completado | Encapsulamiento, validaciones con `IllegalArgumentException` y `toString()` legible. |
| **Parte 2 (2.2)** | Excepciones (`ProductoNoEncontradoException`, `ProductoDuplicadoException`, `StockInsuficienteException`) | ✅ Completado | Excepciones propias en el paquete `exception`. |
| **Parte 2 (2.3 y 2.5)** | Servicios (`InventarioService`, `VentaService`) + datos precargados (`P001`-`P005`) | ✅ Completado | Registro atómico de ventas, inventario inicial de `$ 186.400` y stock bajo `< 5` (`P003`, `P005`). |
| **Parte 2 (2.4 y 2.6)** | Menú de consola (`Menu`, `Main`) | ✅ Completado | Opciones `1`-`10` y `0`, resistente a entradas inválidas y formato de moneda `$ 3.500`. |
| **Parte 3 (Opcional)** | Reportes con Streams, persistencia CSV, `ProductoPerecedero`, JUnit 5 y Maven/Gradle | ❌ No implementado | No se abordaron los puntos opcionales para mantener la solución enfocada únicamente en la Parte 1 y Parte 2. |

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>

---

<a id="construido-con"></a>
## 🛠️ Construido con

* **Java SE 17+** (compilado y probado con **OpenJDK 21 LTS**)
* **Java Collections Framework** (`LinkedHashMap`, `ArrayList`, `LinkedHashSet`)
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
        ├── Main.java                            # Punto de entrada de la tienda
        ├── exception/
        │   ├── ProductoDuplicadoException.java
        │   ├── ProductoNoEncontradoException.java
        │   └── StockInsuficienteException.java
        ├── model/
        │   ├── Categoria.java                   # Enum: ALIMENTOS, BEBIDAS, ASEO, PAPELERIA
        │   ├── Producto.java                    # Entidad con validaciones y toString()
        │   ├── DetalleVenta.java                # Producto, cantidad y getSubtotal()
        │   └── Venta.java                       # Consecutivo, fecha, detalles y getTotal()
        ├── service/
        │   ├── InventarioService.java           # Gestión de catálogo, stock y datos precargados
        │   └── VentaService.java                # Registro atómico de ventas y total vendido
        ├── ui/
        │   └── Menu.java                        # Menú de consola con Scanner y control de errores
        └── util/
            └── MonedaUtil.java                  # Formato de moneda ($ 3.500)
```

### Colecciones utilizadas y justificación

| Clase / Método | Colección elegida | Por qué se eligió |
| :--- | :--- | :--- |
| `InventarioService` (`productos`) | `LinkedHashMap<String, Producto>` | Permite buscar, validar duplicados y eliminar productos por su `codigo` en tiempo promedio **O(1)**, conservando el orden de inserción (`P001` a `P005`) al listar el catálogo. |
| `VentaService` (`ventas`) | `ArrayList<Venta>` | Las ventas se almacenan en orden cronológico consecutivo y se recorren linealmente al consultar el historial o calcular `totalVendido()`; `ArrayList` ofrece inserción al final en **O(1)** amortizado. |
| `Venta` (`detalles`) | `List<DetalleVenta>` (`Collections.unmodifiableList`) | Mantiene el orden de los ítems facturados y evita modificaciones externas sobre los detalles de una venta ya confirmada. |
| `Menu` / `VentaService` (`items`) | `LinkedHashMap<String, Integer>` | Conserva el orden en que el usuario agrega códigos durante una venta y permite acumular cantidades si un mismo código se ingresa más de una vez antes de escribir `FIN`. |
| `Ejercicios.contarPalabras` | `LinkedHashMap<String, Integer>` | Registra la frecuencia de cada palabra en minúsculas manteniendo el orden de primera aparición (`{el=2, perro=1, y=1, gato=1}`). |
| `Ejercicios.eliminarDuplicados` | `LinkedHashSet<Integer>` | Descarta duplicados automáticamente en **O(1)** promedio conservando el orden exacto de primera aparición. |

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

2. **Compila todo el proyecto:**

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

### Ejecutar Parte 2 (`Tienda - Inventario y Ventas`)

```bash
java -cp out com.campuslands.tienda.Main
```

#### Datos precargados iniciales

| Código | Nombre | Categoría | Precio | Stock |
| :---: | :--- | :--- | :---: | :---: |
| `P001` | Arroz 500 g | `ALIMENTOS` | `$ 3.500` | `20` |
| `P002` | Gaseosa 1,5 L | `BEBIDAS` | `$ 4.200` | `12` |
| `P003` | Cuaderno 100 hojas | `PAPELERIA` | `$ 5.000` | `3` |
| `P004` | Jabón en barra | `ASEO` | `$ 2.800` | `15` |
| `P005` | Leche 1 L | `ALIMENTOS` | `$ 4.500` | `2` |

* **Valor total inicial del inventario:** `$ 186.400`
* **Productos con stock bajo (mínimo `5`):** `P003` y `P005`

### Dificultades encontradas y cómo se resolvieron

1. **Atomicidad en `VentaService.registrarVenta`:** Si una venta tiene varios productos y falla el stock en el último, descontar unidades sobre la marcha dejaría el inventario inconsistente. **Solución:** Se dividió `registrarVenta` en dos fases: primero se consolidan códigos repetidos y se validan existencia y stock de **todos** los ítems; solo cuando toda la validación pasa, se descuenta el stock y se guarda la venta.
2. **Lectura robusta con `Scanner` en consola:** Alternar `nextInt()` / `nextDouble()` con `nextLine()` deja saltos de línea pendientes y provoca `InputMismatchException` ante letras o entradas vacías. **Solución:** Toda la lectura de consola en `Menu` se realiza mediante `scanner.nextLine()` dentro de métodos auxiliares (`leerEntero`, `leerDouble`, `leerCategoria`) que capturan `NumberFormatException` y muestran un mensaje claro sin cerrar el programa.
3. **Formato numérico según la configuración regional:** En Windows con idioma español, `String.format("%.2f", 6.4)` usa coma (`6,40`) en lugar de punto (`6.40`), y `NumberFormat` puede variar el separador de miles. **Solución:** Se especificó `Locale.US` en el promedio de `Ejercicios` y se implementó `MonedaUtil` con `DecimalFormatSymbols` explícito (`.` para miles) para garantizar el formato `$ 3.500` y `$ 186.400`.
4. **Protección de privacidad de correo en GitHub (`GH007`):** Al subir el primer commit, GitHub rechazó el `push` porque el correo personal configurado estaba marcado como privado en la cuenta. **Solución:** Se configuró localmente el correo `noreply` oficial verificado de la cuenta para conservar autoría única en todos los commits y permitir el `push` progresivo.

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>

---

<a id="pruebas"></a>
## 🧪 Pruebas

Las funcionalidades se verificaron mediante compilación limpia y pruebas de ejecución en consola cubriendo:
* **Parte 1 (`Ejercicios`):** Ejecución de `java -cp out Ejercicios` validando las salidas exactas de los 5 ejercicios.
* **Parte 2 (`Main` / `Menu`):**
  * Listado de inventario inicial (`P001`-`P005`), valor total (`$ 186.400`) y filtro de stock bajo con mínimo `5` (`P003` y `P005`).
  * Registro de producto, validaciones de código duplicado y precio inválido, búsqueda, filtrado por categoría, actualización de stock (sin permitir negativo) y eliminación.
  * Manejo de entradas no numéricas, opciones inexistentes y códigos de producto inválidos sin cerrar la aplicación.
  * Venta múltiple exitosa (`P001` x2 y `P004` x1 -> `$ 9.800`) y venta rechazada por stock insuficiente (`P001` x1 y `P005` x99) comprobando que no se descontó stock de `P001`.

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>

---

<a id="hoja-de-ruta"></a>
## 🗺️ Hoja de Ruta

- [x] **Parte 1:** Ejercicios de lógica (`Ejercicios.java`)
- [x] **Parte 2:** Modelo OOP, excepciones personalizadas, servicios y menú de consola
- [ ] **Parte 3 (Opcional):** Reportes con Streams, archivo CSV, `ProductoPerecedero`, JUnit 5 y Maven/Gradle

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>

---

<a id="contacto"></a>
## 📬 Contacto

**Daniel Santiago Osorio Garcés**
* GitHub: [@santiagoosorio0708e-wq](https://github.com/santiagoosorio0708e-wq)
* Repositorio del proyecto: [prueba-java-daniel-osorio](https://github.com/santiagoosorio0708e-wq/prueba-java-daniel-osorio)

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>
