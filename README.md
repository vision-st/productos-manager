# ProductosManager

Aplicación de escritorio en Java con interfaz gráfica (Swing) que permite gestionar una lista de productos, guardando y leyendo datos desde un archivo de texto plano.

---

## Descripcion

**ProductosManager** es un proyecto educativo desarrollado en Java como parte del curso de Fundamentos de Programacion en DUOC UC. Su objetivo es practicar el uso de:

- Interfaces graficas con **Java Swing**
- Persistencia de datos usando **archivos de texto**
- Separacion de responsabilidades mediante clases de servicio
- Modelado de datos con clases POJO

---

## Estructura del proyecto

```
ProductosManager/
├── src/
│   └── main/
│       └── java/
│           ├── Main.java            # Punto de entrada de la aplicacion
│           ├── VentanaPrincipal.java # Interfaz grafica (JFrame)
│           ├── Producto.java        # Modelo de datos
│           └── ArchivoService.java  # Logica de lectura/escritura en archivo
├── productos.txt                    # Archivo de datos (se genera al ejecutar)
└── pom.xml                          # Configuracion Maven
```

---

## Como funciona

### Clases principales

#### `Producto.java`
Representa un producto con dos atributos:
- `nombre` (String): nombre del producto
- `precio` (double): precio del producto

Incluye dos metodos clave:
- `toFileFormat()`: convierte el producto a una cadena de texto para guardar en archivo, con formato `nombre,precio`
- `fromFile(String linea)`: metodo estatico que reconstruye un `Producto` a partir de una linea del archivo

#### `ArchivoService.java`
Servicio encargado de la persistencia. Opera sobre el archivo `productos.txt`:
- `guardarProducto(Producto p)`: escribe un producto al final del archivo
- `obtenerProductos()`: lee el archivo linea por linea y retorna una lista de productos

#### `VentanaPrincipal.java`
Ventana principal de la aplicacion con:
- Campo de texto para el **nombre** del producto
- Campo de texto para el **precio** del producto
- Boton **Guardar**: lee los campos e invoca `ArchivoService` para persistir el producto
- Boton **Listar**: carga todos los productos desde el archivo y los muestra en un area de texto

#### `Main.java`
Punto de entrada que simplemente instancia y muestra `VentanaPrincipal`.

---

## Requisitos

- Java 17 o superior (el proyecto esta configurado para Java 24)
- Maven 3.x
- IDE recomendado: IntelliJ IDEA

---

## Como ejecutar

1. Clonar el repositorio:
   ```bash
   git clone git@github.com:vision-st/productos-manager.git
   cd productos-manager
   ```

2. Compilar con Maven:
   ```bash
   mvn compile
   ```

3. Ejecutar la clase `Main`:
   - Desde el IDE: clic derecho en `Main.java` → **Run**
   - Desde terminal: `mvn exec:java -Dexec.mainClass=Main`

---

## Flujo de uso

1. Ingresar el **nombre** y el **precio** del producto en los campos de texto
2. Presionar **Guardar** para registrar el producto en `productos.txt`
3. Presionar **Listar** para visualizar todos los productos guardados en el area de texto

---

## Problema a resolver (actividad para alumnos)

### Descripcion del bug

Al ejecutar la aplicacion y guardar multiples productos, se observa que al presionar **Listar** solo aparece un producto (o ninguno), a pesar de haber guardado varios.

Si se abre el archivo `productos.txt` directamente, se puede ver que su contenido luce asi:

```
tomate,2000.0lechuga,500.0zanahoria,300.0
```

En lugar de:

```
tomate,2000.0
lechuga,500.0
zanahoria,300.0
```

### Tarea

1. Analiza el metodo `guardarProducto` en la clase `ArchivoService.java`
2. Identifica por que todos los productos quedan escritos en una sola linea
3. Aplica la correccion necesaria para que cada producto quede en su propia linea
4. Verifica que al presionar **Listar** se muestren correctamente todos los productos guardados

> **Pista:** Revisa como se escribe la informacion en el archivo. Un archivo de texto organizado por registros necesita un caracter especial entre cada uno de ellos.

---

## Licencia

Proyecto educativo DUOC UC — Uso libre para fines academicos.