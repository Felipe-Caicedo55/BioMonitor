

\# 📱 BioMonitor



\## Proyecto Integrador Final - Desarrollo de Aplicativos Móviles



\*\*Universidad Tecnológica de Pereira\*\*  

\*\*Programa de Ingeniería Electrónica\*\*



\### Integrantes



\- Andrés Felipe Caicedo Méndez



\## 1. Descripción del proyecto



BioMonitor es una aplicación Android desarrollada en Kotlin y Jetpack Compose que integra el monitoreo físico mediante sensores, la gestión local de pacientes y la comunicación con servicios web.



El aplicativo utiliza la arquitectura MVVM para separar la interfaz gráfica, la lógica de presentación y el acceso a los datos, facilitando el mantenimiento y la organización del código.



BioMonitor es un prototipo académico y no constituye un dispositivo médico de diagnóstico.



\## 2. Tecnologías utilizadas



| Tecnología | Aplicación |

|---|---|

| Kotlin | Lenguaje de programación |

| Jetpack Compose | Interfaz gráfica |

| Material 3 | Diseño visual |

| MVVM | Arquitectura del software |

| Navigation Compose | Navegación entre pantallas |

| Room Database | Persistencia local |

| SQLite | Almacenamiento de pacientes |

| Retrofit | Comunicación HTTP |

| Gson | Conversión de datos JSON |

| Corrutinas | Operaciones asíncronas |

| StateFlow y Flow | Gestión reactiva del estado |

| SensorManager | Adquisición del acelerómetro |

| Git y GitHub | Control de versiones |



\## 3. Funcionalidades



\### 3.1. Monitoreo físico



\- Adquisición del acelerómetro en tiempo real.

\- Visualización de los ejes X, Y y Z en m/s².

\- Cálculo de la magnitud de aceleración.

\- Indicadores gráficos bidireccionales.

\- Identificación del estado del sensor.

\- Gestión del ciclo de vida mediante DisposableEffect.

\- Liberación del listener al cambiar de pantalla.

\- Detención del monitoreo al minimizar la aplicación.

\- Reactivación automática al regresar.



La magnitud se calcula mediante:



$$

a = \\sqrt{a\_x^2+a\_y^2+a\_z^2}

$$



\### 3.2. Gestión local de pacientes



\- Registro de nombre, documento y edad.

\- Almacenamiento persistente mediante Room y SQLite.

\- Consulta reactiva mediante Flow.

\- Visualización de registros mediante LazyColumn.

\- Contador automático de pacientes.

\- Validación de campos del formulario.

\- Prevención de documentos duplicados.

\- Eliminación individual con confirmación.



\### 3.3. Consultas y reportes en red



\- Comunicación con una API REST mediante Retrofit.

\- Consulta de publicaciones mediante HTTP GET.

\- Envío de nuevos reportes mediante HTTP POST.

\- Conversión de respuestas mediante Gson.

\- Ejecución asíncrona mediante corrutinas.

\- Manejo de estados Cargando, Éxito y Error.

\- Recuperación ante fallos de conexión.

\- Visualización de la respuesta del servidor.



API utilizada:



https://jsonplaceholder.typicode.com/



JSONPlaceholder es una API de pruebas. Las solicitudes POST simulan la creación de registros, pero no los almacenan permanentemente en el servidor.



\## 4. Arquitectura MVVM



La aplicación está organizada siguiendo el patrón Model-View-ViewModel.



```mermaid

flowchart TD

&#x20;   A\["View - Jetpack Compose"]

&#x20;   B\["ViewModel - StateFlow"]

&#x20;   C\["Capa de datos"]

&#x20;   D\["SensorManager"]

&#x20;   E\["Room Database"]

&#x20;   F\["Retrofit"]

&#x20;   G\["Acelerómetro"]

&#x20;   H\["SQLite"]

&#x20;   I\["API REST"]

&#x20;   J\["Model - Entidades y estados"]



&#x20;   A <--> B

&#x20;   B <--> C

&#x20;   B <--> J

&#x20;   C --> D

&#x20;   C --> E

&#x20;   C --> F

&#x20;   D <--> G

&#x20;   E <--> H

&#x20;   F <--> I

```



\### Organización de paquetes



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

├── ui/

│   └── theme/

├── view/

│   ├── pacientes/

│   │   └── PacientesScreen.kt

│   ├── reportes/

│   │   └── ReportesScreen.kt

│   └── sensores/

│       └── SensoresScreen.kt

├── viewmodel/

│   ├── PacienteViewModel.kt

│   ├── ReporteViewModel.kt

│   └── SensoresViewModel.kt

└── MainActivity.kt

```



\## 5. Evidencias de funcionamiento



\### Monitoreo físico



<img src="docs/images/biomonitor\_monitoreo.webp" width="280">



La aplicación presenta las mediciones de los tres ejes del acelerómetro y la magnitud de aceleración en tiempo real.



\### Gestión del ciclo de vida del sensor



!\[Logcat](docs/images/biomonitor\_logcat\_sensores.webp)



Los registros de Logcat permiten comprobar la activación, detención y liberación del listener del acelerómetro.



\### Gestión de pacientes



<img src="docs/images/biomonitor\_formulario\_pacientes.webp" width="280"> <img src="docs/images/biomonitor\_lista\_pacientes.webp" width="280">



Los registros se almacenan localmente mediante Room Database y se presentan de forma reactiva.



\### Validación de documentos duplicados



<img src="docs/images/biomonitor\_documento\_duplicado.webp" width="280">



El sistema impide registrar pacientes con documentos previamente almacenados.



\### Consultas y reportes



<img src="docs/images/biomonitor\_reporte\_post.webp" width="280">



Se comprobó la consulta de 100 publicaciones mediante GET y el envío de un reporte de prueba mediante POST.



\### Manejo de errores de conexión



<img src="docs/images/biomonitor\_error\_conexion.webp" width="280"> <img src="docs/images/biomonitor\_conexion\_recuperada.webp" width="280">



La aplicación detecta errores de comunicación y permite recuperar la conexión con la API.



\## 6. Pruebas realizadas



| Prueba | Resultado |

|---|---|

| Navegación entre las tres pestañas | Correcto |

| Lectura de aceleración en tres ejes | Correcto |

| Representación de valores negativos | Correcto |

| Liberación del sensor | Correcto |

| Registro de múltiples pacientes | Correcto |

| Consulta reactiva de pacientes | Correcto |

| Prevención de documentos duplicados | Correcto |

| Conservación de registros | Correcto |

| Eliminación de pacientes | Correcto |

| Conservación del formulario | Correcto |

| Consulta HTTP GET | Correcto |

| Envío HTTP POST | Correcto |

| Manejo de errores de conexión | Correcto |

| Recuperación de conexión | Correcto |



Las pruebas se realizaron utilizando un emulador Pixel 7 de Android Studio y datos ficticios.



\## 7. Instalación y ejecución



\### Requisitos



\- Android Studio.

\- Android SDK compatible con la configuración del proyecto.

\- Android 8.0 (API 26) o superior.

\- Emulador Android o dispositivo compatible.

\- Conexión a Internet para el módulo de reportes.



\### Procedimiento



1\. Clonar o descargar este repositorio.

2\. Abrir la carpeta BioMonitor en Android Studio.

3\. Sincronizar las dependencias de Gradle.

4\. Seleccionar un emulador o dispositivo Android.

5\. Ejecutar la aplicación mediante Run.



\## 8. Control de versiones



Durante el desarrollo se utilizó Git con la convención Conventional Commits.



| Commit | Descripción |

|---|---|

| 8618739 | feat: initialize BioMonitor project and dependencies |

| 116dca9 | feat: implement MVVM package structure and bottom navigation |

| a455bc3 | feat: implement real-time accelerometer monitoring and lifecycle management |

| 9b6e5f1 | feat: implement local patient management with Room database |

| a04dedb | feat: integrate REST API with Retrofit and coroutines |



\## 9. Conclusiones



El desarrollo de BioMonitor permitió integrar diferentes tecnologías de programación móvil en una aplicación funcional, aplicando arquitectura MVVM, persistencia local, adquisición de sensores y comunicación con servicios web.



La separación de responsabilidades facilitó la implementación independiente de cada módulo y la gestión reactiva de los datos.



Las pruebas realizadas permitieron comprobar el funcionamiento de las tres funcionalidades principales y el manejo del ciclo de vida del acelerómetro, los registros locales y los estados de comunicación HTTP.



\## 10. Referencias



\- Android Developers: https://developer.android.com/

\- Jetpack Compose: https://developer.android.com/compose

\- Room Database: https://developer.android.com/training/data-storage/room

\- Retrofit: https://square.github.io/retrofit/

\- JSONPlaceholder: https://jsonplaceholder.typicode.com/

\- Kotlin: https://kotlinlang.org/

\- Conventional Commits: https://www.conventionalcommits.org/



