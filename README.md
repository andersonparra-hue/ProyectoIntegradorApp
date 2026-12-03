# 📱 Proyecto Integrador Final — Aplicación Android Modular (MVVM)

Aplicación móvil nativa desarrollada en **Kotlin** y **Jetpack Compose** bajo el patrón arquitectónico **MVVM**, integrando monitoreo de hardware en tiempo real, persistencia local en SQLite y consumo/envío de datos hacia servicios web REST.

---

## 👥 Integrantes del Equipo
* **Anderson Parra Guerrero**
* **Kimberly Dayana Munoz Bravo**
* **Jaime Eduardo Jaramillo Peña**

---

## 🎯 Descripción Funcional

La aplicación utiliza un `Scaffold` con barra de navegación inferior (`NavigationBar` de Material 3) y `NavHost` con preservación de estado (`saveState` / `restoreState`) para alternar entre tres módulos principales:

1. **📍 Monitoreo Físico (Sensores):**
    * Captura en tiempo real de los ejes $X, Y, Z$ y magnitud vectorial mediante `SensorManager` (`Sensor.TYPE_ACCELEROMETER`).
    * Gestión eficiente de batería y ciclo de vida con `DisposableEffect` y `LifecycleEventObserver`, registrando el sensor al entrar y liberándolo automáticamente (`unregisterListener`) en `onDispose` o al pausar la app.

2. **💾 Gestión Local de Pacientes (Room Database):**
    * Persistencia local en SQLite mediante `@Entity` (`PacienteEntity`), `@Dao` reactivo con `Flow` (`PacienteDao`) y `@Database` (`AppDatabase`).
    * Formulario con validación de campos e inserción/eliminación en tiempo real sobre un `LazyColumn` conectado a un `StateFlow`.

3. **🌐 Consultas y Reportes en Red (Retrofit + Coroutines):**
    * Cliente HTTP configurado con `Retrofit` y `GsonConverterFactory` conectado a JSONPlaceholder.
    * Operaciones asíncronas `@GET` (consulta de reportes) y `@POST` (publicación de nuevo reporte) mediante corrutinas en `viewModelScope`.
    * Manejo reactivo de estados de interfaz mediante una `sealed interface` (`Cargando`, `Exito`, `Error`).

---

## 🏗️ Estructura de Paquetes y Flujo de Datos MVVM

```text
com.example.proyectointegradorapp
├── data
│   ├── local          # PacienteEntity, PacienteDao, AppDatabase (Room SQLite)
│   └── remote         # ApiService, RetrofitClient (Retrofit + Gson)
├── model              # SensorData, ReportePost
├── navigation         # BottomNavItem, MainScreen (Scaffold + NavHost)
├── ui.theme           # Color, Theme, Type (Material 3)
├── view               # SensorScreen, PacientesScreen, RedScreen (Jetpack Compose)
└── viewmodel          # SensorViewModel, PacienteViewModel, RedViewModel, RedUiState
```

### Diagrama de Flujo de Datos (MVVM)

```mermaid
flowchart LR
    subgraph View ["Capa View (Jetpack Compose)"]
        S1[SensorScreen]
        S2[PacientesScreen]
        S3[RedScreen]
    end

    subgraph ViewModel ["Capa ViewModel (Estado Reactivo)"]
        VM1[SensorViewModel\nStateFlow]
        VM2[PacienteViewModel\nStateFlow]
        VM3[RedViewModel\nSealed Interface UIState]
    end

    subgraph Data ["Capa Model & Data Sources"]
        HW[SensorManager\nAcelerómetro X,Y,Z]
        DB[(Room Database\nSQLite Local)]
        API((Retrofit REST API\n@GET / @POST))
    end

    HW -->|SensorEventListener| S1
    S1 -->|actualizarLectura| VM1
    VM1 -->|collectAsState| S1

    S2 -->|Eventos UI| VM2
    VM2 <-->|Suspend / Flow| DB
    VM2 -->|collectAsState| S2

    S3 -->|Eventos UI| VM3
    VM3 <-->|Corrutinas HTTP| API
    VM3 -->|collectAsState| S3
```

---

## 📸 Evidencias de Funcionamiento

| Ícono Personalizado (Launcher) | Pestaña 1: Sensores (Acelerómetro) |
| :---: | :---: |
| ![Ícono App](screenshots/captura_icono.jpeg) | ![Sensores](screenshots/captura_sensores.jpeg) |

| Pestaña 2: Pacientes (Room SQLite) | Pestaña 3: Red (@GET y @POST) |
| :---: | :---: |
| ![Pacientes](screenshots/captura_pacientes.jpeg) | ![Red Exito](screenshots/captura_red_exito.jpeg) |

| Pestaña 3: Manejo de Error Sin Conexión |
| :---: |
| ![Red Error](screenshots/captura_red_error.jpeg) |