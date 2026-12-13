# Grupo 7 — MPAZ PRO 3.º: Apoyo didáctico y seguimiento del aprendizaje

## Integrantes

- Camilo Alarcón (CamiloAlarcon23) — ca.alarconv@duocuc.cl
- Sebastián Maquera — se.maquera@duocuc.cl
- Jonathan Ulloa (ulloanjo2025) — jo.ulloan@duocuc.cl

## Caso

- **Organización:** Escuela Escritora Marcela Paz, San Bernardo
- **Asignatura:** DSY1105 — Desarrollo de Aplicaciones Móviles
- **Carrera:** Ingeniería en Informática, Duoc UC

## Descripción

MPAZ PRO 3.º es una aplicación Android educativa para apoyar el aprendizaje y el seguimiento de estudiantes de 3.º básico. Organiza contenidos y actividades por Objetivos de Aprendizaje, entrega retroalimentación y permite consultar información pedagógica.

La aplicación incluye los perfiles de estudiante, docente y UTP. Room conserva información local para que parte del contenido siga disponible cuando no hay conexión. La administración remota de estudiantes y la sincronización con los microservicios requieren internet.

## Funcionalidades

- Acceso a los perfiles de estudiante, docente y UTP.
- Consulta de contenidos y Objetivos de Aprendizaje.
- Actividades con retroalimentación para estudiantes.
- Administración de estudiantes desde el perfil docente.
- Revisión y autorización de contenidos desde el perfil UTP.
- Registro del progreso y consulta de reportes pedagógicos.
- Apoyo auditivo con funciones de audio y texto a voz.
- Consulta del clima y recompensa de Pokémon.

## Arquitectura y tecnologías

La aplicación está desarrollada en Kotlin con Jetpack Compose y Material Design 3. Utiliza una estructura MVVM:

- `ui`: pantallas y componentes visuales.
- `viewmodel`: estado y lógica de presentación.
- `data/local`: base de datos Room, entidades y DAO.
- `data/remote`: configuración de Retrofit, DTO y servicios HTTP.
- `data/repository`: coordinación entre datos locales y remotos.
- `model`: modelos y reglas de negocio.
- `navigation`: rutas de navegación.
- `util`: utilidades, incluido el manejo de audio.

Los ViewModels exponen estado mediante `StateFlow`. Room conserva información local; Retrofit consume los microservicios y las API externas.

## Estructura de la aplicación

```text
Proeyecto-Eva-3/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/cl/duoc/mpazest3/
│   │   │   │   ├── data/
│   │   │   │   │   ├── local/
│   │   │   │   │   │   ├── dao/
│   │   │   │   │   │   ├── entity/
│   │   │   │   │   │   └── seed/
│   │   │   │   │   ├── remote/
│   │   │   │   │   └── repository/
│   │   │   │   ├── model/
│   │   │   │   ├── navigation/
│   │   │   │   ├── ui/
│   │   │   │   │   ├── components/
│   │   │   │   │   ├── screen/
│   │   │   │   │   └── theme/
│   │   │   │   ├── util/
│   │   │   │   ├── viewmodel/
│   │   │   │   └── MainActivity.kt
│   │   │   ├── res/
│   │   │   └── AndroidManifest.xml
│   │   ├── test/
│   │   └── androidTest/
│   └── build.gradle.kts
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Backend, microservicios y API externas

El código fuente de los microservicios Spring Boot se encuentra en un repositorio independiente:

[MPAZ-PRO3-Microservicios en GitHub](https://github.com/ulloanjo2025/MPAZ-PRO3-Microservicios.git)

- `ms-contenido`, puerto `8081`: la app consulta el contenido mediante `GET /api/contenido`.
- `ms-seguimiento`, puerto `8082`: la app consulta y administra estudiantes mediante `GET`, `POST`, `PUT` y `DELETE` en `/api/estudiantes`. También utiliza `POST /api/estudiantes/login` y operaciones sobre `/api/intentos`.
- **Open-Meteo:** API externa para consultar el clima.
- **PokéAPI:** API externa para obtener información de Pokémon.

Las direcciones base de los microservicios se configuran en `app/src/main/java/cl/duoc/mpazest3/data/remote/ApiConfig.kt`. La dirección pública debe coincidir con la instancia AWS vigente.

## Cómo ejecutar la aplicación

1. Abrir Android Studio.
2. Seleccionar **Open** y elegir la carpeta raíz `Proeyecto-Eva-3`.
3. Esperar a que Gradle termine la sincronización.
4. Iniciar un emulador Android o conectar un dispositivo con depuración USB.
5. Seleccionar la configuración `app` y presionar **Run**.

Para utilizar las funciones remotas, los microservicios deben estar disponibles y las direcciones de `ApiConfig.kt` deben ser correctas. Las instrucciones para iniciarlos están en el README del repositorio de microservicios.

## Pruebas y cobertura

Las pruebas unitarias están en `app/src/test`. Para ejecutarlas en Windows desde la raíz del proyecto, se puede usar:

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

En la ejecución más reciente se aprobaron **88 pruebas**, sin fallos.

La cobertura de líneas obtenida con Android Studio fue:

| Área | Cobertura |
|---|---:|
| `model` | 90 % |
| `viewmodel` | 92 % |
| `data/repository` | 94 % |
| Proyecto completo | 24 % |

La cobertura global incluye pantallas, navegación y otras clases que no se cubrieron con estas pruebas unitarias. Estos porcentajes corresponden a la ejecución realizada sobre la versión actual del proyecto.
## APK

El APK firmado se entrega como archivo de distribución separado del código fuente. La llave `.jks` y sus contraseñas no deben publicarse en este repositorio.

## Material complementario

Documento con la Especificación de Requisitos de Software (ERS), arquitectura técnica y material complementario de la asignatura:

https://docs.google.com/document/d/1uA38YsV7oN5Pky360Ku_H9u-j19vd7M9LDZfU69sz7w/edit?usp=drive_web
