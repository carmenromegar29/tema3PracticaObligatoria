# ♡ Homi — Encuentra tu lugar especial

Aplicación de consola, escrita en Java, para gestionar el alquiler de viviendas vacacionales. Es la **Práctica Obligatoria del Tema 3 de Programación (Programación Orientada a Objetos)**.

Homi simula una pequeña plataforma de alojamientos con tres tipos de perfil: quien busca alojamiento (**usuario**), quien ofrece su vivienda (**propietario**) y quien supervisa el sistema (**administrador**).

---

## Índice

1. [¿Para qué sirve?](#para-qué-sirve)
2. [Requisitos mínimos](#requisitos-mínimos)
3. [Cómo ejecutar el programa](#cómo-ejecutar-el-programa)
4. [Manual de uso](#manual-de-uso)
5. [Límites y reglas del programa](#límites-y-reglas-del-programa)
6. [Cómo funciona por dentro](#cómo-funciona-por-dentro)
7. [Ejecutar desde el código fuente](#ejecutar-desde-el-código-fuente-opcional)
8. [Problemas habituales](#problemas-habituales)

---

## ¿Para qué sirve?

Con Homi se puede:

- **Como usuario:** registrarse, buscar alojamiento por ciudad y fechas, reservar, consultar y cancelar sus reservas y editar su perfil.
- **Como propietario:** registrarse, dar de alta su vivienda, consultar sus reservas y bloquear fechas en las que la vivienda no esté disponible.
- **Como administrador:** ver todas las viviendas, usuarios y reservas del sistema, y cancelar reservas.

El programa comprueba por sí solo que la vivienda esté libre en las fechas elegidas y que quepan todos los huéspedes, y calcula el precio total de cada reserva (precio por noche × número de noches).

---

## Requisitos mínimos

Para usar los archivos de la carpeta `ejecutable`:

| Requisito | Detalle |
|---|---|
| Sistema operativo | Windows (10 u 11). El ejecutable incluye un entorno de Java para Windows. |
| Java instalado | **No hace falta.** La carpeta `runtime` ya incluye Java 25. |
| Espacio en disco | Unos 50 MB. |
| Terminal | La ventana de comandos que abre el `.bat` (admite UTF-8 para ver bien los marcos y los símbolos ♡). |

> Si quieres ejecutar el programa desde el código fuente en lugar del ejecutable, necesitas el **JDK 25** (ver [más abajo](#ejecutar-desde-el-código-fuente-opcional)).

---

## Cómo ejecutar el programa

La carpeta `ejecutable` contiene:

```
ejecutable/
├── tema3PracticaObligatoria.bat   ← archivo para lanzar el programa
├── tema3PracticaObligatoria.jar   ← el programa compilado
└── runtime/                       ← Java 25 incluido (no tocar)
```

### Pasos

1. **Descarga el repositorio** (botón *Code → Download ZIP* en GitHub, o `git clone`) y descomprímelo si hace falta.
2. Abre la carpeta **`ejecutable`**.
3. Haz **doble clic en `tema3PracticaObligatoria.bat`**. Se abrirá una ventana de consola con el menú principal.
4. Para cerrar el programa, entra como administrador y elige **[6] Apagar el programa** (ver [Manual de uso](#menú-de-administrador)).

> ⚠️ **Mantén juntos** el `.bat`, el `.jar` y la carpeta `runtime`. El `.bat` busca el `.jar` y Java en su propia carpeta; si los separas, no arrancará.

> 💡 Si Windows muestra un aviso de seguridad al abrir el `.bat`, pulsa *Más información → Ejecutar de todas formas*.

---

## Manual de uso

Al arrancar, el programa pregunta:

```
¿Quieres arrancar el programa con valores de prueba? (s/n):
```

- Responde **`s`** para empezar con datos de ejemplo ya cargados (recomendado para probarlo).
- Responde **`n`** para empezar con el sistema vacío (solo existe el administrador).

### Datos de prueba (opción `s`)

| Rol | Nombre | Email | Contraseña | Datos extra |
|---|---|---|---|---|
| Usuario | Pepe | `pepe@gmail.com` | `pass` | Tiene una reserva de 4 noches en el *Piso en Granada* |
| Propietario | Lola | `lola@gmail.com` | `pass` | Vivienda: *Piso en Granada* (Granada, 5 huéspedes, 40 €/noche) |
| Propietario | Juan | `juan@gmail.com` | `pass` | Vivienda: *Castillo imperial* (Granada, 12 huéspedes, 150 €/noche) |

### Administrador (siempre existe)

| Nombre | Email | Contraseña |
|---|---|---|
| Carlos | `admin@gmail.com` | `admin` |

### Cómo moverse por los menús

Todos los menús se manejan **escribiendo el número de la opción** y pulsando **Enter**. En las pantallas que piden datos, normalmente puedes escribir **`salir`** (o **`cancelar`** en el registro) para volver atrás.

---

### Menú principal

```
[1] Iniciar sesión
[2] Registrarse como usuario
[3] Registrarse como propietario
```

**Iniciar sesión:** introduce tu email y contraseña. El programa detecta solo si eres usuario, propietario o administrador y te lleva a tu menú.

**Registrarse (usuario o propietario):**
1. Escribe tu email (o `cancelar` para volver). No puede estar ya en uso.
2. Escribe tu nombre y tu teléfono.
3. Crea tu contraseña y repítela (tienen que coincidir).
4. Verás el mensaje *¡Registro completado con éxito!* y volverás al menú principal para iniciar sesión.

---

### Menú de usuario

```
[1] Buscar un alojamiento
[2] Ver mis reservas
[3] Cancelar una reserva
[4] Ver mi perfil
[5] Modificar mi perfil
[6] Cerrar sesión
```

**[1] Buscar un alojamiento y reservar**
1. Escribe la **ciudad** donde quieres alojarte (por ejemplo, `Granada`), o `salir` para cancelar.
2. Indica la **fecha de entrada** escribiendo por separado el año, el mes y el día (números).
3. Indica el **número de noches** y el **número de huéspedes**.
4. El programa mostrará los alojamientos de esa ciudad en tres grupos:
   - Con disponibilidad en tus fechas y espacio suficiente.
   - Sin disponibilidad en esas fechas, pero con espacio.
   - Para menos huéspedes de los que buscas.
5. Si hay alguno disponible, escribe el **ID** del alojamiento que quieres reservar (o `salir`).
6. Aparecerá la ficha de tu reserva con el precio por noche y el total.

**[2] Ver mis reservas:** muestra la ficha de cada reserva activa (ID, vivienda, noches, fechas de entrada y salida, huéspedes y precios).

**[3] Cancelar una reserva:** se listan tus reservas; escribe el **ID** de la que quieras cancelar y confirma con `s`. Con `salir` vuelves al menú.

**[4] Ver mi perfil:** muestra tu nombre, identificador, email y teléfono.

**[5] Modificar mi perfil:** permite cambiar el nombre, el email, el teléfono o la clave. Antes de aplicar cada cambio, el programa muestra el valor anterior y el nuevo y pide confirmación (`s`/`n`).

---

### Menú de propietario

```
[1] Añadir vivienda
[2] Ver mi vivienda y sus reservas
[3] Editar mi vivienda
[4] Establecer un periodo de no disponibilidad para mi vivienda
[5] Ver mi perfil
[6] Modificar mi perfil
[7] Cerrar sesión
```

**[1] Añadir vivienda:** el programa pide, uno a uno, el **nombre**, la **localidad**, la **dirección**, el **número máximo de huéspedes** y el **precio por noche**. Cada dato se valida (no puede estar vacío; los huéspedes y el precio deben ser mayores que 0). Puedes escribir `salir` para cancelar. Al final se muestra un resumen y se pregunta **¿Guardar vivienda? (s/n)**.

**[2] Ver mi vivienda y sus reservas:** muestra los datos de tu vivienda y las reservas (y periodos de no disponibilidad) que tiene.

**[3] Editar mi vivienda:** *opción presente en el menú pero todavía sin desarrollar en esta versión.* Solo indica si aún no has creado tu vivienda.

**[4] Establecer un periodo de no disponibilidad:** sirve para bloquear fechas (por ejemplo, por obras o uso personal). Introduce el año, mes y día de inicio y el número de noches. Si el periodo se solapa con una reserva existente, el programa muestra un error y no lo crea.

**[5] y [6] Perfil:** igual que en el usuario. Para cambiar la clave, el programa pide primero la clave actual y después la nueva dos veces.

---

### Menú de administrador

```
[1] Ver todas las viviendas en alquiler
[2] Ver todos los usuarios del sistema
[3] Ver todas las reservas de viviendas
[4] Cancelar una reserva
[5] Cerrar sesión
[6] Apagar el programa
```

- **[1]–[3]:** listados completos de viviendas, usuarios y reservas del sistema.
- **[4] Cancelar una reserva:** muestra todas las reservas; escribe el ID de la que quieras anular y confirma con `s`.
- **[5] Cerrar sesión:** vuelve al menú principal.
- **[6] Apagar el programa:** cierra la aplicación. **Es la única opción del programa que lo termina** (el menú principal no tiene opción de salir).

---

## Límites y reglas del programa

Al ser una práctica de aprendizaje, el programa tiene límites fijos:

- Máximo **2 usuarios** y **2 propietarios** registrados.
- Cada propietario puede tener **1 vivienda**.
- Cada vivienda admite como máximo **2 reservas** a la vez (los periodos de no disponibilidad cuentan como una reserva).
- Cada usuario puede tener como máximo **2 reservas** activas.
- El **email** debe ser único en todo el sistema y el **teléfono** debe tener al menos 9 caracteres al modificarlo.
- **Los datos no se guardan:** todo vive en la memoria del programa. Al cerrarlo se pierde lo registrado (por eso existe la opción de valores de prueba).

---

## Cómo funciona por dentro

El programa sigue el enfoque de **programación orientada a objetos**: cada concepto del negocio es una clase con sus atributos y métodos.

| Clase | Qué representa |
|---|---|
| `Usuario` | Persona que busca y reserva alojamientos. Guarda hasta 2 reservas. |
| `Propietario` | Persona que ofrece una vivienda. Puede crearla, editarla y bloquear fechas. |
| `Administrador` | Supervisa viviendas, usuarios y reservas. |
| `Vivienda` | Alojamiento con nombre, localidad, dirección, huéspedes máximos, precio por noche y hasta 2 reservas. Sabe si está disponible y si caben los huéspedes. |
| `Reserva` | Una estancia (o un periodo de no disponibilidad): fechas, noches, huéspedes y precios. Comprueba si se solapa con otra. |
| `Menus` | Textos de todos los menús que se muestran por pantalla. |
| `Validators` | Comprobaciones de los datos de una vivienda (no vacío, mayor que 0). |
| `Utils` | Utilidades: limpiar pantalla y "pulse una tecla para continuar". |

`Main` es el programa principal: muestra el menú, lee lo que escribe la persona, identifica su perfil y llama a los métodos de las clases anteriores. Cada usuario, propietario, vivienda y reserva recibe automáticamente un **identificador** numérico al crearse.

### Estructura del proyecto

```
tema3PracticaObligatoria/
├── ejecutable/            ← programa listo para usar (.bat + .jar + Java)
└── src/
    ├── Main.java          ← programa principal
    ├── Menus/Menus.java
    ├── Modelos/           ← Administrador, Propietario, Reserva, Usuario, Vivienda
    ├── Utils/Utils.java
    ├── Validators/Validators.java
    └── MainPruebas.java, pruebaReservas.java, comprobarDisponibilidad.java   ← archivos de pruebas
```

---

## Ejecutar desde el código fuente (opcional)

Necesitas el **JDK 25** o superior (el código usa `main` sin clase explícita y la clase `IO`, propias de Java 25).

**Con IntelliJ IDEA:** abre la carpeta del proyecto, configura el JDK 25 y ejecuta `Main`.

**Desde la terminal**, dentro de la carpeta `src`:

```bash
javac -d ../out Main.java Menus/Menus.java Modelos/*.java Utils/Utils.java Validators/Validators.java
java -cp ../out Main
```

---

## Problemas habituales

| Problema | Solución |
|---|---|
| Se ven símbolos raros en lugar de los marcos y corazones | Ejecuta el programa con el `.bat` (activa UTF-8). Si usas otra consola, activa la codificación UTF-8. |
| La ventana se cierra al instante | Ejecuta el `.bat` desde una terminal (`cmd`) para ver el mensaje de error. Comprueba que `runtime` y el `.jar` están junto al `.bat`. |
| El programa se cierra con un error al escribir | En los menús y en las fechas hay que escribir **solo números**. Si escribes letras, el programa se detiene. |
| "Número máximos de usuarios/propietarios alcanzado" | Es un límite del programa (2 de cada). Reinícialo para empezar de cero. |
