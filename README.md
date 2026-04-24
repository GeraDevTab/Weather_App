# 🌤️ Weather App (Java)

Aplicación sencilla en Java que permite consultar el clima actual de una ciudad ingresada por el usuario. La aplicación utiliza la API de Open-Meteo para obtener datos meteorológicos en tiempo real.

---

## 📌 Características

- 🔎 Búsqueda de ciudades por nombre
- 🌍 Obtención automática de coordenadas (latitud y longitud)
- 🌡️ Consulta de temperatura actual
- ☁️ Descripción del estado del clima
- ⚠️ Manejo básico de errores (ciudades inválidas, fallos de red, etc.)

---

## 🛠️ Tecnologías utilizadas

- Java (JDK 8 o superior)
- API REST (Open-Meteo)
- `HttpURLConnection` para solicitudes HTTP
- Librería `org.json` para manejo de JSON

---

## 📁 Estructura del proyecto
weather-app/
│
├── src/
│ ├── main/
│ │ └── java/com/tuusuario/weatherapp/
│ │ ├── Main.java
│ │ ├── WeatherService.java
│ │
│ └── resources/
│
├── pom.xml
└── README.md


---

## ⚙️ Configuración

### 1. Clonar el repositorio

```bash
git clone https://github.com/tuusuario/weather-app.git
cd weather-app'''

⚠️ Manejo de errores

La aplicación contempla:

Ciudad vacía o inválida
Ciudad no encontrada
Errores HTTP (API no disponible)
Problemas de red

Ejemplo: