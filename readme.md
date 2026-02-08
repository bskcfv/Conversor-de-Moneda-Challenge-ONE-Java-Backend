
<div align="center">
  <img src="https://github.com/user-attachments/assets/55231116-b6bf-4fec-ab6f-505625c33381" alt="logo_alura" width="250" height="125" />
</div>

# Conversor de Moneda — Challenge ONE | Java Backend

<p>
  <img src="https://img.shields.io/badge/Status-Finalizado-green" />
  <img src="https://img.shields.io/badge/Release-Feb2026-blue" />
</p>

## Descripción del Proyecto

Aplicación desarrollada en **Java** con **Interfaz de Línea de Comandos (CLI)** cuyo objetivo es realizar conversiones de moneda consumiendo una API externa.

Este proyecto fue realizado como parte del **Challenge ONE** y demuestra el uso de:

* Consumo de APIs REST
* Manejo de JSON en Java
* Persistencia de datos en archivos
* Organización de código en capas
* Uso de Records y Colecciones
* Manejo de excepciones personalizadas

La API utilizada es **ExchangeRate API** para obtener tasas de conversión en tiempo real.

---

## Funcionalidades

* Conversión entre monedas soportadas
* Validación de códigos de moneda ingresados por el usuario
* Registro del historial de conversiones
* Persistencia del historial en archivo JSON
* Creación automática de directorios y archivos si no existen

---

## Estructura del Proyecto

```
├── 📁 src
│   ├── 📁 main
│   │   ├── 📁 java
│   │   │   └── 📁 com
│   │   │       └── 📁 converter
│   │   │           ├── 📁 exception
│   │   │           │   └── ☕ cashException.java
│   │   │           ├── 📁 model
│   │   │           │   ├── ☕ Mount.java
│   │   │           │   ├── ☕ cmd.java
│   │   │           │   ├── ☕ codes.java
│   │   │           │   ├── ☕ converter.java
│   │   │           │   ├── ☕ history.java
│   │   │           │   └── ☕ printer.java
│   │   │           └── ☕ Main.java
│   │   └── 📁 resources
│   └── 📁 test
│       └── 📁 java
├── ⚙️ .gitignore
├── ⚙️ pom.xml
└── 📝 README.md
```

---

## Descripción de Clases

| Clase                  | Responsabilidad                                                             |
| ---------------------- | --------------------------------------------------------------------------- |
| **Mount.java**         | Record que representa la respuesta de conversión recibida desde la API      |
| **cmd.java**           | Gestiona la interacción con el usuario desde la terminal                    |
| **codes.java**         | Recibe y almacena los códigos de monedas soportadas (USD, COP, EUR, etc.)   |
| **converter.java**     | Lógica principal de conversión, validación de monedas y conexión con la API |
| **history.java**       | Modelo que representa un registro de conversión realizada                   |
| **printer.java**       | Manejo de archivos JSON: crear, leer, escribir y mostrar historial          |
| **cashException.java** | Excepción personalizada para errores relacionados con monedas no válidas    |

---

## Librerías Externas

### **Gson**

Usada para la serialización y deserialización de objetos Java a JSON y viceversa.

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.13.2</version>
</dependency>
```

---

## Tecnologías Utilizadas

* Java 17+
* Maven
* Gson
* ExchangeRate API

---


## Autor

**Cristian Valderrama**
📧 [cristianvalderrama1014@gmail.com](mailto:cristianvalderrama1014@gmail.com)
🌐 [GitHub: bskcfv](https://github.com/bskcfv)
