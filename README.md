# Explorador de Naturaleza y Clima - Segundo Parcial (Grupo 2)

**Asignatura:** PROGRAMACIÓN III (UPB)  
**Docente:** Johnn Hidalgo  
**Paquete Base:** `com.example.segundo_parcial`  
**Repositorio GitHub:** [Segundo_Parcial](https://github.com/borisignasio2006-ops/Segundo_Parcial.git)  

---

## 📱 Descripción del Proyecto

**Explorador de Naturaleza y Clima** es una aplicación móvil Android desarrollada en Kotlin utilizando **Jetpack Compose**, **Material 3**, **Retrofit**, **Corrutinas / Flow**, **Room Database (KSP)** y arquitectura **MVVM + SOLID**.

La aplicación consulta información en tiempo real de 3 APIs REST públicas y permite guardar razas de perros y datos curiosos de gatos en una base de datos local SQLite para su acceso sin conexión a internet.

---

## 🌐 Consumo de APIs (Las 3 APIs)

| API | Nombre | Base URL | Ruta / Endpoint | Parámetros / Propósito |
| :--- | :--- | :--- | :--- | :--- |
| **API 1** | Open-Meteo | `https://api.open-meteo.com/` | `v1/forecast` | `latitude=-16.5&longitude=-68.15&current=temperature_2m,relative_humidity_2m,wind_speed_10m&timezone=America%2FLa_Paz` <br> *(Clima actual en La Paz)* |
| **API 2** | Dog CEO | `https://dog.ceo/` | `api/breeds/list/all` | *(Lista completa de razas y subrazas de perros)* |
| **API 3** | Cat Facts | `https://catfact.ninja/` | `facts` | `limit=10` <br> *(Datos curiosos sobre gatos)* |

---

## 🏗️ Arquitectura de Repositorios (Requisito Central)

La aplicación utiliza **EXACTAMENTE dos repositorios** con responsabilidades bien delimitadas:

```
                  ┌───────────────────────────────┐
                  │      ClimaPaseoRepository     │ (Interfaz)
                  └───────────────┬───────────────┘
                                  │
                                  ▼
                    ┌───────────────────────────┐
                    │ ClimaPaseoRepositoryImpl  │ (Repositorio 1)
                    └─────────────┬─────────────┘
                                  │
                   ┌──────────────┴──────────────┐
                   ▼                             ▼
           [API 1 Open-Meteo]           [API 2 Dog CEO]
```

```
           ┌────────────────────────────┐     ┌─────────────────────────────┐
           │ ConsultaMascotasRepository │     │ FavoritosMascotasRepository │ (Interfaces ISP)
           └─────────────┬──────────────┘     └──────────────┬──────────────┘
                         │                                   │
                         └─────────────────┬─────────────────┘
                                           ▼
                             ┌───────────────────────────┐
                             │   MascotasRepositoryImpl  │ (Repositorio 2)
                             └─────────────┬─────────────┘
                                           │
                ┌──────────────────────────┼──────────────────────────┐
                ▼                          ▼                          ▼
        [API 2 Dog CEO]           [API 3 Cat Facts]           [Room Database]
```

---

## 🏛️ Patrón MVVM y Principios SOLID

### MVVM (Model-View-ViewModel)
- **Model:** Clases de dominio (`Clima`, `RazaPerro`, `DatoGato`, `ResumenPaseo`), DTOs, DAOs de Room y Repositorios. Desacoplados de Jetpack Compose.
- **ViewModel:** Exponen `UiState` (data class inmutable) mediante `StateFlow` y responden a eventos del usuario usando `viewModelScope`.
- **View:** Pantallas compuestas (`ClimaScreen`, `PerrosScreen`, `GatosScreen`, `FavoritosScreen`) que consumen el estado con `collectAsState()` sin realizar llamadas a API ni BD.

### Principios SOLID
- **S (Responsabilidad Única):** Clases pequeñas enfocadas en una sola tarea (`RecomendadorDePaseo`, DTOs, Repositorios, ViewModels, Composables).
- **O (Abierto/Cerrado):** `Resultado<out T>` sellado y `RecomendadorDePaseo` permiten extensión sin modificar el código consumidor.
- **L (Sustitución de Liskov):** Repositorios sustituibles por sus contratos de interfaz.
- **I (Segregación de Interfaces):** `MascotasRepositoryImpl` implementa dos interfaces pequeñas (`ConsultaMascotasRepository` y `FavoritosMascotasRepository`).
- **D (Inversión de Dependencias):** ViewModels dependen de interfaces de dominio inyectadas mediante `AppContainer` y `ViewModelFactory`.

---

## 📂 Estructura de Paquetes

```text
com.example.segundo_parcial/
├── ExploradorApplication.kt          # Instancia global del AppContainer
├── MainActivity.kt                   # Punto de entrada y Scaffold principal
├── di/
│   ├── AppContainer.kt               # Inyección manual de Retrofit, Room y Repositorios
│   └── ViewModelFactory.kt           # Fábrica de ViewModels
├── domain/
│   ├── RecomendadorDePaseo.kt        # Lógica pura de recomendación de paseo
│   ├── model/                        # Modelos inmutables de dominio (Clima, RazaPerro, etc.)
│   └── repository/                   # Interfaces (ClimaPaseoRepository, ConsultaMascotasRepository, FavoritosMascotasRepository)
├── data/
│   ├── remote/                       # DTOs, Retrofit interfaces (ClimaApiService, PerrosApiService, GatosApiService) y RetrofitClient
│   ├── local/                        # Room Database (ExploradorDatabase), Entidades (PerroFavoritoEntity, GatoFavoritoEntity) y DAOs
│   ├── mapper/                       # Mapeadores DTO <-> Dominio <-> Entity
│   └── repository/                   # ClimaPaseoRepositoryImpl y MascotasRepositoryImpl
├── ui/
│   ├── clima/                        # ClimaScreen y ClimaViewModel
│   ├── perros/                       # PerrosScreen y PerrosViewModel
│   ├── gatos/                        # GatosScreen y GatosViewModel
│   ├── favoritos/                    # FavoritosScreen y FavoritosViewModel
│   ├── components/                   # IndicadorDeCarga, MensajeDeError
│   └── navigation/                   # AppNavigation con barra inferior (4 destinos)
└── util/
    └── Resultado.kt                  # Sealed class genérica para Éxito y Error
```

---

## 📊 Matriz de Cumplimiento de Checkpoints

| Checkpoint | Descripción | Archivos donde se cumple |
| :--- | :--- | :--- |
| **Checkpoint 1** (20 pts) | Diseño de clases y base de datos | - [`docs/DISENO.md`](docs/DISENO.md)<br>- [`util/Resultado.kt`](app/src/main/java/com/example/segundo_parcial/util/Resultado.kt)<br>- [`domain/model/*`](app/src/main/java/com/example/segundo_parcial/domain/model/)<br>- [`domain/repository/*`](app/src/main/java/com/example/segundo_parcial/domain/repository/)<br>- [`domain/RecomendadorDePaseo.kt`](app/src/main/java/com/example/segundo_parcial/domain/RecomendadorDePaseo.kt) |
| **Checkpoint 2** (40 pts) | Implementación de APIs y Arquitectura | - [`AndroidManifest.xml`](app/src/main/AndroidManifest.xml)<br>- [`data/remote/*`](app/src/main/java/com/example/segundo_parcial/data/remote/)<br>- [`data/mapper/Mapeadores.kt`](app/src/main/java/com/example/segundo_parcial/data/mapper/Mapeadores.kt)<br>- [`data/repository/ClimaPaseoRepositoryImpl.kt`](app/src/main/java/com/example/segundo_parcial/data/repository/ClimaPaseoRepositoryImpl.kt)<br>- [`data/repository/MascotasRepositoryImpl.kt`](app/src/main/java/com/example/segundo_parcial/data/repository/MascotasRepositoryImpl.kt)<br>- [`di/*`](app/src/main/java/com/example/segundo_parcial/di/)<br>- [`ui/*`](app/src/main/java/com/example/segundo_parcial/ui/) |
| **Checkpoint 3** (40 pts) | Base de datos Room y Persistencia local | - [`gradle/libs.versions.toml`](gradle/libs.versions.toml) (KSP + Room 2.8.5)<br>- [`data/local/entity/*`](app/src/main/java/com/example/segundo_parcial/data/local/entity/)<br>- [`data/local/dao/*`](app/src/main/java/com/example/segundo_parcial/data/local/dao/)<br>- [`data/local/ExploradorDatabase.kt`](app/src/main/java/com/example/segundo_parcial/data/local/ExploradorDatabase.kt)<br>- [`ui/favoritos/FavoritosScreen.kt`](app/src/main/java/com/example/segundo_parcial/ui/favoritos/FavoritosScreen.kt) |

---

## 🚀 Cómo Ejecutar la Aplicación

1. Abrir el proyecto en **Android Studio** (versión compatible con Gradle 9 y Kotlin 2.2).
2. Asegurar una conexión a internet activa para el primer consumo de las APIs.
3. Seleccionar el módulo `:app` y un emulador con API 24 o superior.
4. Presionar **Run 'app'** (`Shift + F10`).
