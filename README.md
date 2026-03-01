# 💱 Conversor de Moneda

![Java](https://img.shields.io/badge/Java-17%2B-blue?style=for-the-badge&logo=java)
![ExchangeRate-API](https://img.shields.io/badge/API-ExchangeRate--API-green?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Concluido-brightgreen?style=for-the-badge)

---

## 📌 Descripción

Conversor de Moneda desarrollado en Java como parte del **Challenge Backend - Alura Latam + Oracle ONE**. La aplicación realiza conversiones de divisas en tiempo real consumiendo la API [ExchangeRate-API](https://www.exchangerate-api.com/), presentando al usuario un menú interactivo por consola.

---

## 🖼️ Vista previa

```
**************************************************
Sea bienvenido/a al Conversor de Moneda =]

1) Dólar =>> Peso argentino
2) Peso argentino =>> Dólar
3) Dólar =>> Real brasileño
4) Real brasileño =>> Dólar
5) Dólar =>> Peso colombiano
6) Peso colombiano =>> Dólar
7) Salir
Elija una opción válida:
**************************************************
```

---

## ✅ Funcionalidades

- Conversión en **tiempo real** usando tasas actualizadas de la API
- 6 pares de monedas disponibles:
    - 🇺🇸 Dólar (USD) ↔ 🇦🇷 Peso Argentino (ARS)
    - 🇺🇸 Dólar (USD) ↔ 🇧🇷 Real Brasileño (BRL)
    - 🇺🇸 Dólar (USD) ↔ 🇨🇴 Peso Colombiano (COP)
- Menú interactivo en bucle hasta que el usuario elija salir
- Manejo de errores de entrada y conexión
- Muestra la tasa de cambio utilizada junto al resultado

---

## 🛠️ Tecnologías y herramientas

| Herramienta | Uso |
|---|---|
| Java 17+ | Lenguaje principal |
| `java.net.http.HttpClient` | Solicitudes HTTP a la API |
| `java.net.http.HttpRequest` | Configuración de peticiones GET |
| `java.net.http.HttpResponse` | Gestión de respuestas HTTP |
| Gson (Google) | Parseo y filtrado del JSON de respuesta |
| ExchangeRate-API | Proveedor de tasas de cambio en tiempo real |
| IntelliJ IDEA | IDE de desarrollo |

---

## 📁 Estructura del proyecto

```
ConversorMoneda/
├── src/
│   ├── Main.java             # Punto de entrada, bucle principal e interacción con el usuario
│   ├── Conversor.java        # Clase con el método exibirMenu()
│   └── ConversorMoneda.java  # Lógica de conversión y conexión con la API
├── README.md
```

---

## ⚙️ Cómo ejecutar

### Requisitos previos

- Java 17 o superior instalado
- Biblioteca **Gson** añadida al proyecto ([descargar aquí](https://mvnrepository.com/artifact/com.google.code.gson/gson))
- Clave de API de [ExchangeRate-API](https://www.exchangerate-api.com/) (plan gratuito disponible)

### Pasos

1. Clona el repositorio:
   ```bash
   git clone https://github.com/tu-usuario/conversor-moneda.git
   cd conversor-moneda
   ```

2. Agrega el `.jar` de Gson a tu classpath o configúralo en tu IDE.

3. En `ConversorMoneda.java`, asegúrate de que tu API key esté en la constante:
   ```java
   private static final String API_KEY = "TU_API_KEY_AQUI";
   ```

4. Compila y ejecuta:
   ```bash
   javac -cp gson-2.10.1.jar src/*.java -d out/
   java -cp out/:gson-2.10.1.jar Main
   ```

---

## 🌐 API utilizada

**ExchangeRate-API** — [https://www.exchangerate-api.com/](https://www.exchangerate-api.com/)

- Gratuita para hasta 1.500 solicitudes/mes
- Devuelve tasas de cambio actualizadas en formato JSON
- Documentación Java: [https://www.exchangerate-api.com/docs/java-currency-api](https://www.exchangerate-api.com/docs/java-currency-api)

Ejemplo de respuesta JSON utilizada:
```json
{
  "result": "success",
  "base_code": "USD",
  "conversion_rates": {
    "ARS": 890.50,
    "BRL": 5.05,
    "COP": 3950.00
  }
}
```

---

## 🧠 Aprendizajes del desafío

- Consumo de APIs REST con `HttpClient`, `HttpRequest` y `HttpResponse` nativas de Java
- Parseo de JSON con la biblioteca **Gson** (`JsonParser`, `JsonObject`)
- Diseño modular con clases separadas por responsabilidad
- Manejo de excepciones en operaciones de red
- Interacción con el usuario mediante `Scanner` en consola

---

## 👩‍💻 Desarrollado por

**Diego Lizarraga**

Proyecto desarrollado para el **Challenge ONE - Alura Latam + Oracle Next Education**

---

## 📄 Licencia

Este proyecto es de uso educativo y está abierto para consulta y aprendizaje.