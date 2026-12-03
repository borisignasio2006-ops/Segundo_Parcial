# Documento de Diseño de Arquitectura - Segundo Parcial (Grupo 2)

**Aplicación:** Explorador de Naturaleza y Clima  
**Paquete base:** `com.example.segundo_parcial`  
**Materia:** Programación III (UPB) - Docente: Johnn Hidalgo  

---

## 1. Diagrama de Clases (Mermaid)

Para mayor claridad y legibilidad, la arquitectura del sistema se presenta dividida en sus 4 capas principales:

### 1.1 Capa de Dominio y Repositorios

```mermaid
classDiagram
    direction TB

    %% Modelos de Dominio
    class Clima {
        +Double temperatura
        +Int humedad
        +Double velocidadViento
    }

    class RazaPerro {
        +String raza
        +List~String~ subrazas
    }

    class DatoGato {
        +Long id
        +String texto
        +Int longitud
    }

    class ResumenPaseo {
        +Clima clima
        +String recomendacion
        +String razaSugerida
    }

    class FavoritoPerro {
        +String raza
        +List~String~ subrazas
        +String nota
        +Long fechaGuardado
    }

    class FavoritoGato {
        +Long id
        +String texto
        +Int longitud
        +Long fechaGuardado
    }

    class Resultado~T~ {
        <<sealed>>
    }
    class Exito~T~ {
        +T datos
    }
    class Error {
        +String mensaje
    }
    Resultado <|-- Exito
    Resultado <|-- Error

    %% Lógica pura de Dominio
    class RecomendadorDePaseo {
        +evaluarPaseo(Clima clima, List~RazaPerro~ razas) ResumenPaseo
    }

    %% Interfaces de Repositorio (Dominio)
    class ClimaPaseoRepository {
        <<interface>>
        +obtenerResumenPaseo() Resultado~ResumenPaseo~
    }

    class ConsultaMascotasRepository {
        <<interface>>
        +obtenerRazasDePerros() Resultado~List~RazaPerro~~
        +obtenerDatosDeGatos() Resultado~List~DatoGato~~
    }

    class FavoritosMascotasRepository {
        <<interface>>
        +observarPerrosFavoritos() Flow~List~FavoritoPerro~~
        +observarGatosFavoritos() Flow~List~FavoritoGato~~
        +alternarPerroFavorito(RazaPerro raza)
        +alternarGatoFavorito(DatoGato dato)
        +actualizarNotaPerro(String raza, String nota)
        +eliminarPerroFavorito(String raza)
        +eliminarGatoFavorito(Long id)
    }

    %% Implementaciones de Repositorio (Data)
    class ClimaPaseoRepositoryImpl {
        -ClimaApiService climaApi
        -PerrosApiService perrosApi
        -RecomendadorDePaseo recomendador
        +obtenerResumenPaseo() Resultado~ResumenPaseo~
    }

    class MascotasRepositoryImpl {
        -PerrosApiService perrosApi
        -GatosApiService gatosApi
        -PerroFavoritoDao perroDao
        -GatoFavoritoDao gatoDao
        +obtenerRazasDePerros() Resultado~List~RazaPerro~~
        +obtenerDatosDeGatos() Resultado~List~DatoGato~~
        +observarPerrosFavoritos() Flow~List~FavoritoPerro~~
        +observarGatosFavoritos() Flow~List~FavoritoGato~~
        +alternarPerroFavorito(RazaPerro raza)
        +alternarGatoFavorito(DatoGato dato)
        +actualizarNotaPerro(String raza, String nota)
        +eliminarPerroFavorito(String raza)
        +eliminarGatoFavorito(Long id)
    }

    ClimaPaseoRepository <|.. ClimaPaseoRepositoryImpl
    ConsultaMascotasRepository <|.. MascotasRepositoryImpl
    FavoritosMascotasRepository <|.. MascotasRepositoryImpl
    ClimaPaseoRepositoryImpl --> RecomendadorDePaseo
```

---

### 1.2 Capa Remota (Retrofit, ApiServices y DTOs)

```mermaid
classDiagram
    direction TB

    %% DTOs
    class ClimaRespuestaDto {
        +DatosClimaActualDto actual
    }

    class DatosClimaActualDto {
        +Double temperatura
        +Int humedad
        +Double viento
    }

    class PerrosRespuestaDto {
        +Map~String_List~String~~ mensaje
        +String estado
    }

    class GatosRespuestaDto {
        +List~ItemDatoGatoDto~ datos
    }

    class ItemDatoGatoDto {
        +String texto
        +Int longitud
    }

    ClimaRespuestaDto --> DatosClimaActualDto
    GatosRespuestaDto --> ItemDatoGatoDto

    %% ApiServices (Retrofit)
    class ClimaApiService {
        <<interface>>
        +obtenerClimaActual(Double latitud, Double longitud, String current, String timezone) ClimaRespuestaDto
    }

    class PerrosApiService {
        <<interface>>
        +obtenerTodasLasRazas() PerrosRespuestaDto
    }

    class GatosApiService {
        <<interface>>
        +obtenerDatosCuriosos(Int limite) GatosRespuestaDto
    }

    ClimaApiService --> ClimaRespuestaDto
    PerrosApiService --> PerrosRespuestaDto
    GatosApiService --> GatosRespuestaDto

    %% Singleton RetrofitClient
    class RetrofitClient {
        <<object>>
        +ClimaApiService climaApiService
        +PerrosApiService perrosApiService
        +GatosApiService gatosApiService
    }

    RetrofitClient --> ClimaApiService
    RetrofitClient --> PerrosApiService
    RetrofitClient --> GatosApiService

    %% Repositorios consumiendo los ApiServices
    ClimaPaseoRepositoryImpl --> ClimaApiService
    ClimaPaseoRepositoryImpl --> PerrosApiService
    MascotasRepositoryImpl --> PerrosApiService
    MascotasRepositoryImpl --> GatosApiService
```

---

### 1.3 Capa Local (Room, Entidades y DAOs)

```mermaid
classDiagram
    direction TB

    %% Entidades de Room
    class PerroFavoritoEntity {
        +String raza
        +String subrazas
        +String nota
        +Long fechaGuardado
    }

    class GatoFavoritoEntity {
        +Long id
        +String texto
        +Int longitud
        +Long fechaGuardado
    }

    %% DAOs de Room
    class PerroFavoritoDao {
        <<interface>>
        +observarTodos() Flow~List~PerroFavoritoEntity~~
        +insertar(PerroFavoritoEntity entidad)
        +actualizarNota(String raza, String nota)
        +eliminar(String raza)
        +existe(String raza) Boolean
    }

    class GatoFavoritoDao {
        <<interface>>
        +observarTodos() Flow~List~GatoFavoritoEntity~~
        +insertar(GatoFavoritoEntity entidad)
        +eliminarPorTexto(String texto)
        +eliminarPorId(Long id)
        +buscarPorTexto(String texto) GatoFavoritoEntity
    }

    PerroFavoritoDao --> PerroFavoritoEntity
    GatoFavoritoDao --> GatoFavoritoEntity

    %% ExploradorDatabase
    class ExploradorDatabase {
        <<abstract>>
        +perroFavoritoDao() PerroFavoritoDao
        +gatoFavoritoDao() GatoFavoritoDao
        +obtenerBaseDatos(Context context)$ ExploradorDatabase
    }

    ExploradorDatabase --> PerroFavoritoDao
    ExploradorDatabase --> GatoFavoritoDao

    %% Repositorio consumiendo los DAOs
    MascotasRepositoryImpl --> PerroFavoritoDao
    MascotasRepositoryImpl --> GatoFavoritoDao
```

---

### 1.4 Capa de Presentación (ViewModels, UiState y DI)

```mermaid
classDiagram
    direction TB

    %% UiState Data Classes
    class ClimaUiState {
        +Boolean estaCargando
        +String error
        +ResumenPaseo resumenPaseo
    }

    class PerrosUiState {
        +Boolean estaCargando
        +String error
        +List~RazaPerro~ razas
        +String busqueda
        +Set~String~ favsSet
    }

    class GatosUiState {
        +Boolean estaCargando
        +String error
        +List~DatoGato~ datos
        +Set~String~ favsSet
    }

    class FavoritosUiState {
        +List~FavoritoPerro~ perrosFavs
        +List~FavoritoGato~ gatosFavs
    }

    %% ViewModels
    class ClimaViewModel {
        -ClimaPaseoRepository repository
        +StateFlow~ClimaUiState~ uiState
        +cargarClimaYPaseo()
    }

    class PerrosViewModel {
        -ConsultaMascotasRepository consultaRepo
        -FavoritosMascotasRepository favoritosRepo
        +StateFlow~PerrosUiState~ uiState
        +cargarRazas()
        +actualizarBusqueda(String nuevaConsulta)
        +alternarFavorito(RazaPerro razaPerro)
    }

    class GatosViewModel {
        -ConsultaMascotasRepository consultaRepo
        -FavoritosMascotasRepository favoritosRepo
        +StateFlow~GatosUiState~ uiState
        +cargarDatosGatos()
        +alternarFavorito(DatoGato datoGato)
    }

    class FavoritosViewModel {
        -FavoritosMascotasRepository favoritosRepo
        +StateFlow~FavoritosUiState~ uiState
        +actualizarNotaPerro(String raza, String nuevaNota)
        +eliminarPerroFavorito(String raza)
        +eliminarGatoFavorito(Long id)
    }

    ClimaViewModel --> ClimaUiState
    PerrosViewModel --> PerrosUiState
    GatosViewModel --> GatosUiState
    FavoritosViewModel --> FavoritosUiState

    ClimaViewModel --> ClimaPaseoRepository
    PerrosViewModel --> ConsultaMascotasRepository
    PerrosViewModel --> FavoritosMascotasRepository
    GatosViewModel --> ConsultaMascotasRepository
    GatosViewModel --> FavoritosMascotasRepository
    FavoritosViewModel --> FavoritosMascotasRepository

    %% Contenedor DI
    class AppContainer {
        <<interface>>
        +ClimaPaseoRepository climaPaseoRepository
        +ConsultaMascotasRepository consultaMascotasRepository
        +FavoritosMascotasRepository favoritosMascotasRepository
    }

    class DefaultAppContainer {
        -ExploradorDatabase database
        +ClimaPaseoRepository climaPaseoRepository
        +ConsultaMascotasRepository consultaMascotasRepository
        +FavoritosMascotasRepository favoritosMascotasRepository
    }

    class ViewModelFactory {
        -AppContainer appContainer
        +create(Class~T~ modelClass) T
    }

    AppContainer <|.. DefaultAppContainer
    ViewModelFactory --> AppContainer
```

---

## 2. Diagrama Entidad-Relación y DDL de Base de Datos (Room)

### 2.1 Diagrama Entidad-Relación (Mermaid)

```mermaid
erDiagram
    PERRO_FAVORITO {
        TEXT raza PK "Nombre de la raza (Clave Primaria)"
        TEXT subrazas "Nombres de subrazas separadas por coma"
        TEXT nota "Nota personal del usuario"
        INTEGER fechaGuardado "Timestamp de guardado en ms"
    }

    GATO_FAVORITO {
        INTEGER id PK "ID autoincremental (Clave Primaria)"
        TEXT texto UK "Texto del dato curioso (Índice Único)"
        INTEGER longitud "Longitud de caracteres del texto"
        INTEGER fechaGuardado "Timestamp de guardado en ms"
    }
```

### 2.2 Sentencias DDL SQL Equivalentes

```sql
-- Tabla para almacenar perros favoritos
CREATE TABLE IF NOT EXISTS perro_favorito (
    raza TEXT NOT NULL PRIMARY KEY,
    subrazas TEXT NOT NULL DEFAULT '',
    nota TEXT NOT NULL DEFAULT '',
    fechaGuardado INTEGER NOT NULL
);

-- Tabla para almacenar datos curiosos de gatos favoritos
CREATE TABLE IF NOT EXISTS gato_favorito (
    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    texto TEXT NOT NULL,
    longitud INTEGER NOT NULL,
    fechaGuardado INTEGER NOT NULL
);

-- Índice único sobre la columna texto para evitar datos de gatos duplicados
CREATE UNIQUE INDEX IF NOT EXISTS index_gato_favorito_texto ON gato_favorito (texto);
```

---

## 3. Diagrama de Flujo de Arquitectura MVVM (Mermaid)

```mermaid
flowchart TD
    subgraph Capa_UI [Capa de Vista - Compose]
        P[Pantalla / UI Composable]
    end

    subgraph Capa_ViewModel [Capa de Presentación - ViewModel]
        VM[ViewModel]
        US[UiState StateFlow]
    end

    subgraph Capa_Dominio [Capa de Dominio]
        IRep[Interfaz de Repositorio]
        RPA[RecomendadorDePaseo]
    end

    subgraph Capa_Datos [Capa de Datos]
        Impl[Repositorio Implementation]
        RET[Retrofit API Service]
        ROOM[Room Database / DAO]
    end

    P -- 1. Envia eventos del usuario --> VM
    VM -- 2. Llama funciones de la interfaz --> IRep
    IRep -- 3. Implementado por --> Impl
    Impl -- 4. Evalua reglas puras --> RPA
    Impl -- 5. Solicitud de red --> RET
    Impl -- 6. Lectura/Escritura reactiva --> ROOM
    Impl -- 7. Devuelve Resultado.Exito / Error --> VM
    VM -- 8. Emite nuevo UiState inmutable --> US
    US -- 9. Recomposición reactiva mediante collectAsState() --> P
```

---

## 4. Dónde se cumple cada principio SOLID

| Principio | Nombre | Explicación en el proyecto | Clase concreta de ejemplo |
| :--- | :--- | :--- | :--- |
| **S** | Single Responsibility | Cada clase posee una única razón para cambiar. Los DTOs manejan la desreferenciación JSON, los Mappers convierten datos, los Repositorios coordinan las fuentes y la UI solo dibuja. | `RecomendadorDePaseo`<br>`ClimaRespuestaDto`<br>`ClimaPaseoRepositoryImpl` |
| **O** | Open/Closed | El diseño está abierto a extensión pero cerrado a modificación. La clase sellada `Resultado<T>` y la lógica de `RecomendadorDePaseo` permiten ampliar comportamiento sin modificar clases consumidoras. | `Resultado<T>`<br>`RecomendadorDePaseo` |
| **L** | Liskov Substitution | Las implementaciones de repositorios pueden ser sustituidas por dobles de prueba (mocks/fakes) manteniendo exactamente el contrato definido por sus interfaces. | `ClimaPaseoRepositoryImpl`<br>`MascotasRepositoryImpl` |
| **I** | Interface Segregation | El `MascotasRepositoryImpl` implementa dos interfaces pequeñas y especializadas (`ConsultaMascotasRepository` y `FavoritosMascotasRepository`), evitando que los ViewModels dependan de métodos que no utilizan. | `ConsultaMascotasRepository`<br>`FavoritosMascotasRepository` |
| **D** | Dependency Inversion | Los ViewModels dependen exclusivamente de interfaces del dominio y no de clases concretas de Retrofit o Room. Las dependencias se ensamblan en `AppContainer`. | `ClimaViewModel` (depende de `ClimaPaseoRepository`)<br>`AppContainer` |

---

## 5. Mapeo de Repositorios y Consumo de APIs

| Repositorio | Interfaces que implementa | Fuentes de datos que consume | APIs / Base de Datos |
| :--- | :--- | :--- | :--- |
| **Repositorio 1**<br>`ClimaPaseoRepositoryImpl` | `ClimaPaseoRepository` | **API 1** + **API 2** | - **API 1:** Open-Meteo (`v1/forecast`) - Clima en La Paz<br>- **API 2:** Dog CEO (`api/breeds/list/all`) - Razas de perros |
| **Repositorio 2**<br>`MascotasRepositoryImpl` | `ConsultaMascotasRepository`<br>`FavoritosMascotasRepository` | **API 2** + **API 3** + **Room Local DB** | - **API 2:** Dog CEO (`api/breeds/list/all`) - Razas de perros<br>- **API 3:** Cat Facts (`facts?limit=10`) - Datos curiosos de gatos<br>- **Room:** `ExploradorDatabase` (`explorador.db`) - Favoritos |
