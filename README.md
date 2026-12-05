# 📱 BioMonitor

## Proyecto Integrador Final — Desarrollo de Aplicativos Móviles

**Universidad Tecnológica de Pereira**  
**Programa de Ingeniería Electrónica**

**Integrante:** Andrés Felipe Caicedo Méndez

## 1. Descripción del proyecto

BioMonitor es una aplicación Android desarrollada en Kotlin y Jetpack Compose que integra el monitoreo físico mediante sensores, la gestión local de pacientes y la comunicación con servicios web. Utiliza la arquitectura MVVM para separar la interfaz gráfica, la lógica de presentación y el acceso a los datos.

Es un prototipo académico, no un dispositivo médico de diagnóstico. Las pruebas utilizan exclusivamente datos ficticios.

## 2. Tecnologías utilizadas

| Tecnología | Aplicación |
|---|---|
| Kotlin | Lenguaje de programación |
| Jetpack Compose y Material 3 | Interfaz gráfica |
| MVVM | Arquitectura del software |
| Navigation Compose | Navegación entre pestañas |
| Room Database y SQLite | Persistencia local |
| Retrofit y Gson | Comunicación HTTP y conversión JSON |
| Corrutinas | Operaciones asíncronas |
| StateFlow y Flow | Gestión reactiva del estado |
| SensorManager | Adquisición del acelerómetro |
| Git y GitHub | Control de versiones |

## 3. Funcionalidades

### 3.1. Monitoreo físico

- Lectura en tiempo real de los ejes X, Y y Z del acelerómetro en m/s².
- Cálculo de la magnitud e indicadores gráficos bidireccionales.
- Gestión del ciclo de vida mediante `DisposableEffect` y eventos de ciclo de vida.
- Liberación del listener al cambiar de pantalla, detención al minimizar y reactivación al regresar.

La magnitud de aceleración, que incluye el efecto de la gravedad, se calcula mediante:

$$
a = \sqrt{a_x^2+a_y^2+a_z^2}
$$

### 3.2. Gestión local de pacientes

- Registro de nombre, documento y edad mediante un formulario validado.
- Persistencia local mediante Room y SQLite.
- Consulta reactiva mediante `Flow`, visualización con `LazyColumn` y contador automático.
- Prevención de documentos duplicados mediante un índice único.
- Eliminación individual con confirmación.

### 3.3. Consultas y reportes en red

- Cliente HTTP Retrofit con `GsonConverterFactory`.
- Consulta GET de publicaciones y envío POST de reportes mediante funciones suspendidas y corrutinas.
- Estados Cargando, Éxito y Error definidos mediante `sealed interface`.
- Visualización de la respuesta del servidor y recuperación ante fallos de conexión.

API utilizada: [JSONPlaceholder](https://jsonplaceholder.typicode.com/).

Esta API simula la creación de registros mediante POST, pero no los almacena permanentemente en el servidor.

## 4. Arquitectura MVVM

La vista envía acciones al ViewModel, que coordina la capa de datos y expone estados reactivos para actualizar la interfaz. La navegación utiliza `Scaffold`, `NavigationBar` y `NavHost`.

```mermaid
flowchart TD
    V[View - Jetpack Compose] -->|Acciones| VM[ViewModel]
    VM -->|StateFlow| V
    VM <--> S[AcelerometroManager]
    S <--> H[SensorManager - Acelerometro]
    VM <--> P[PacienteRepository]
    P <--> D[PacienteDao]
    D <--> R[Room - SQLite]
    VM <--> Q[ReporteRepository]
    Q <--> T[Retrofit - Gson]
    T <--> A[API REST]
    M[Model - Entidades y estados] --- VM
```

### Organización de paquetes

```text
com.biomonitor/
├── data/
│   ├── local/
│   │   ├── AppDatabase.kt
│   │   ├── PacienteDao.kt
│   │   ├── PacienteEntity.kt
│   │   └── PacienteRepository.kt
│   ├── remote/
│   │   ├── ReporteApi.kt
│   │   ├── ReporteRepository.kt
│   │   └── RetrofitClient.kt
│   └── sensores/
│       └── AcelerometroManager.kt
├── model/
│   ├── Aceleracion.kt
│   ├── EstadoRed.kt
│   └── Reporte.kt
├── navigation/
│   ├── BioMonitorApp.kt
│   ├── BioMonitorNavHost.kt
│   └── Rutas.kt
├── ui/theme/
├── view/
│   ├── pacientes/PacientesScreen.kt
│   ├── reportes/ReportesScreen.kt
│   └── sensores/SensoresScreen.kt
├── viewmodel/
│   ├── PacienteViewModel.kt
│   ├── ReporteViewModel.kt
│   └── SensoresViewModel.kt
└── MainActivity.kt
```

## 5. Evidencias de funcionamiento

### Monitoreo físico

<img src="docs/images/biomonitor_monitoreo.webp" alt="Monitoreo físico" width="280">

Lecturas de los tres ejes y magnitud de aceleración.

### Ciclo de vida del sensor

![Registros de Logcat](docs/images/biomonitor_logcat_sensores.webp)

Activación, detención y liberación del listener del acelerómetro.

### Gestión local de pacientes

<img src="docs/images/biomonitor_formulario_pacientes.webp" alt="Formulario" width="280"> <img src="docs/images/biomonitor_lista_pacientes.webp" alt="Lista de pacientes" width="280">

Registro y consulta reactiva de pacientes ficticios almacenados en SQLite.

### Validación de documentos duplicados

<img src="docs/images/biomonitor_documento_duplicado.webp" alt="Documento duplicado" width="280">

El sistema impide registrar documentos que ya existen.

### Consultas y reportes

<img src="docs/images/biomonitor_reporte_post.webp" alt="Respuesta POST" width="280">

Se comprobó la consulta de 100 publicaciones mediante GET y la respuesta del servidor al enviar un reporte mediante POST (ID 101).

### Manejo de errores y recuperación

<img src="docs/images/biomonitor_error_conexion.webp" alt="Error de conexión" width="280"> <img src="docs/images/biomonitor_conexion_recuperada.webp" alt="Conexión recuperada" width="280">

Detección de fallos de comunicación y recuperación de la conexión con la API.

## 6. Pruebas realizadas

| Prueba | Resultado |
|---|---|
| Navegación entre las tres pestañas | Correcto |
| Lectura de aceleración en tres ejes | Correcto |
| Representación de valores negativos | Correcto |
| Activación, detención y liberación del sensor | Correcto |
| Registro y consulta reactiva de pacientes | Correcto |
| Prevención de documentos duplicados | Correcto |
| Conservación de registros | Correcto |
| Eliminación individual | Correcto |
| Conservación del formulario entre pestañas | Correcto |
| Consulta HTTP GET | Correcto |
| Envío HTTP POST | Correcto |
| Manejo de errores y recuperación de conexión | Correcto |

Las pruebas funcionales se realizaron en el emulador Pixel 7 de Android Studio con datos ficticios. No se realizaron mediciones directas de consumo energético ni pruebas en un dispositivo físico.

## 7. Instalación y ejecución

### Requisitos

- Android Studio y Android SDK compatible con la configuración del proyecto.
- Android 8.0 (API 26) o superior.
- Emulador o dispositivo Android compatible con acelerómetro.
- Conexión a Internet para consultar y enviar reportes.

### Procedimiento

1. Clonar o descargar el repositorio.
2. Abrir la carpeta BioMonitor en Android Studio.
3. Sincronizar las dependencias de Gradle.
4. Seleccionar un emulador o dispositivo Android.
5. Ejecutar la aplicación mediante **Run**.

## 8. Control de versiones

Se utilizó Git siguiendo la convención Conventional Commits. Los principales hitos del desarrollo fueron:

| Commit | Descripción |
|---|---|
| `8618739` | feat: initialize BioMonitor project and dependencies |
| `116dca9` | feat: implement MVVM package structure and bottom navigation |
| `a455bc3` | feat: implement real-time accelerometer monitoring and lifecycle management |
| `9b6e5f1` | feat: implement local patient management with Room database |
| `a04dedb` | feat: integrate REST API with Retrofit and coroutines |

## 9. Conclusiones

BioMonitor integra adquisición de sensores, persistencia local y servicios web dentro de una aplicación Android funcional. La separación de responsabilidades mediante MVVM facilita el mantenimiento del código y la gestión reactiva de los datos. Las pruebas en el emulador permitieron comprobar las tres funcionalidades principales y el manejo del ciclo de vida del sensor y de los errores de comunicación HTTP.

## 10. Referencias

- [Android Developers](https://developer.android.com/)
- [Jetpack Compose](https://developer.android.com/compose)
- [Room Database](https://developer.android.com/training/data-storage/room)
- [Retrofit](https://square.github.io/retrofit/)
- [JSONPlaceholder](https://jsonplaceholder.typicode.com/)
- [Kotlin](https://kotlinlang.org/)
- [Conventional Commits](https://www.conventionalcommits.org/)
