# 🕯️ La Cripta del Eco Perdido

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Tipo](https://img.shields.io/badge/G%C3%A9nero-Aventura_Conversacional-4B382A?style=for-the-badge)
![Interfaz](https://img.shields.io/badge/Interfaz-Consola_ANSI-1E1E1E?style=for-the-badge)

> *"Bajo la abadía en ruinas duerme una cripta sellada, y en ella, el Amuleto del Eco. Has descendido a buscarlo... y la puerta de piedra se ha cerrado tras de ti."*

**La Cripta del Eco Perdido** es una aventura conversacional de exploración, puzles y combate por turnos desarrollada en Java para consola. Te pondrás en la piel de un explorador atrapado en las profundidades de una abadía antigua cuyo único objetivo es encontrar el **Amuleto del Eco** y escapar con vida.

---

## ⚔️ Características del juego

* **Exploración interconectada:** 8 estancias únicas conectadas por puntos cardinales con descripciones que cambian si ya las has visitado.
* **Gestión táctica de inventario:** Capacidad limitada a **3 objetos simultáneos**. Deberás decidir qué llevar y qué dejar atrás en cada sala.
* **Mecánicas de entorno:** Salas sumidas en la oscuridad que requieren fuentes de luz encendidas, puertas cerradas con llaves específicas y pistas en manuscritos.
* **Combate por turnos:** Enfréntate al Guardián de piedra de la cripta, donde la iniciativa (quién ataca primero) se decide aleatoriamente al entrar en combate.
* **Interfaz enriquecida en terminal:** Uso de códigos de escape ANSI para resaltar comandos, objetos y direcciones, además de limpiar la pantalla entre acciones.

---

## 🗺️ Mapa de la Cripta (Guía de Exploración)

Si te pierdes entre las sombras o necesitas planificar qué objetos llevar en tu inventario de 3 espacios, consulta el mapa oficial de la cripta:

<p align="center">
  <img src="./Mapa_del_juego.jpeg" alt="Mapa de la Cripta - Guía de Exploración" width="600">
</p>

*(Nota: Contiene spoilers sobre la ubicación de objetos, cerraduras y enemigos).*

---

## 📜 Comandos disponibles

El juego interpreta comandos de texto y atajos rápidos:

| Comando | Atajo | Descripción |
| :--- | :---: | :--- |
| `ir <dirección>` | `n`, `s`, `e`, `o` | Mueve al jugador hacia el norte, sur, este u oeste. |
| `observar` | — | Examina detenidamente el entorno, objetos y enemigos de la sala. |
| `describir` | `d` | Muestra de nuevo la descripción narrativa completa de la habitación. |
| `coger <objeto>` | — | Recoge un objeto de la sala (máximo 3 en el inventario). |
| `soltar <objeto>` | — | Deja un objeto del inventario en la habitación actual. |
| `usar <objeto>` | — | Equipa armas, enciende/apaga antorchas, lee cartas o bebe consumibles. |
| `abrir <dirección>` | — | Abre una puerta cerrada si llevas la llave correspondiente. |
| `atacar` | — | Inicia el combate contra el enemigo presente en la sala. |
| `inventario` | `i` | Muestra los 3 espacios de tu inventario actual. |
| `estado` | — | Muestra tu salud (energía), magia, daño equipado e inventario. |
| `ayuda` | `?` | Despliega la tabla de comandos dentro del juego. |
| `limpiar` | `l` | Limpia el historial de texto de la consola. |
| `salir` | — | Cierra la partida actual. |

---

## 🏗️ Arquitectura del proyecto

El código está estructurado bajo el paquete `com.vestevez.criptadeleco` siguiendo un diseño orientado a objetos:

```text
com.vestevez.criptadeleco/
├── Main.java         # Punto de entrada de la aplicación
├── Juego.java        # Bucle principal, reglas de negocio, eventos y combate
├── Comandos.java     # Parser de entrada de usuario, atajos y colores ANSI
├── Mundo.java        # Construcción del mapa, conexiones, llaves y colocación de items
├── Habitacion.java   # Modelo de salas, salidas, cerraduras e iluminación
├── Jugador.java      # Gestión de estadísticas (energía, daño), movimiento e inventario
├── Enemigo.java      # Lógica de criaturas, daño, agresividad y botín
└── Objeto.java       # Definición de ítems, tipos, usos y estados
```

---

## 🚀 Cómo jugar

1. Clona este repositorio o descarga los archivos fuente.
```bash
# Clonar el repositorio
git clone https://github.com/VegmaCode/CriptaDelEco.git
```
2. Desde la carpeta descargada compila y ejecuta.
```bash
# Compilar y ejecutar
mvn compile exec:java
```

> 💡 **Consejo:** Es necesario tener instalado Maven y ejecutarlo en una terminal compatible con colores ANSI para visualizar correctamente los colores y el limpiado de pantalla.