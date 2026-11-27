# EventPulse — Festivales de Arte Digital

**EventPulse** es una aplicación móvil nativa para Android desarrollada en Kotlin y Jetpack Compose, diseñada para la exploración de festivales internacionales de arte digital, instalaciones inmersivas, música electrónica y performances audiovisuales.

---

## Características Principales

- **Identidad Visual Cyberpunk Cinematic**: Sistema de diseño en modo oscuro (`#050510` / `#080B18`) con paleta de acentos neón en gradiente (*#FF19B8 Rosa -> #922BFF Violeta -> #315BFF Azul -> #00D9FF Cian*).
- **Logo Oficial de Marca**: Isotipo estilizado de la letra 'E' atravesado por una onda de frecuencia cardíaca ECG (`EventPulseLogoSymbol`).
- **Navegación de 5 Pestañas**:
  1. **Inicio** 🏠: Banner destacador, buscador de experiencias, selector de categorías en píldora y feed de festivales.
  2. **Cronograma** 📅: Selector horizontal de días calendario (`Jue 23 Oct`, `Vie 24 Oct`..), escenarios (`Dome 360°`, `Darkroom Lab`..), ordenamiento cronológico por horario e indicador de intensidad de pulso.
  3. **Mapa de la Sede** 🗺️: Plano vectorial interactivo (`ic_venue_map.xml`) con sectores iluminados, leyenda de 6 zonas y mapa ampliable en diálogo.
  4. **Favoritos** ❤️: Gestión personal de eventos guardados con actualización en tiempo real.
  5. **Mis Pases** 🎟️: Entradas digitales CyberPass con badge `ACTIVO`, código QR de acceso y opción segura de **eliminación individual** con confirmación.
- **Módulo de Autenticación**:
  - Pantalla de **Login** con validación de correo y contraseña.
  - Pantalla de **Registro** con nombre completo, correo, contraseña, confirmación y aceptación de términos.
  - Pantalla de **Recuperación de Contraseña** con envío de enlace.
  - Estado reactivo `AuthUiState` y `AuthViewModel` preparado para integración futura con Firebase Auth / API REST.
- **Persistencia Local Offline**: Base de datos **Room** (`AppDatabase`) para almacenamiento y consulta offline de eventos, favoritos y pases digitales.
- **Estados de Interfaz (`UiState<T>`)**: Manejo reactivo de `Loading` (spinner anular de gradiente), `Success`, `Empty` y `Error/Offline` (con estado de reconexión y botón `🔄 Reintentar`).
- **Diseño Responsive & Animaciones**: Adaptable a celulares pequeños, medianos, grandes y tablets mediante `LazyVerticalGrid` y `Modifier.animateItem()`.

---

## Stack Tecnológico

- **Lenguaje**: Kotlin (1.9+)
- **UI Framework**: Jetpack Compose con Material Design 3
- **Arquitectura**: Unidirectional Data Flow (UDF), Clean Architecture & MVVM
- **Componentes Jetpack**:
  - Navigation Compose
  - ViewModel & StateFlow
  - Room Database 2.8.5 (vía KSP)
  - Coroutines & Flow
- **Serialización**: Gson 2.12.1 (TypeConverters de Room)

---

## Estructura del Proyecto

```
com.seminario2026.eventpulse
├── data
│   ├── EventRepository.kt            # Interfaz y repositorio de datos
│   └── local
│       ├── AppDatabase.kt            # Base de datos Room singleton
│       ├── Converters.kt             # TypeConverters con Gson
│       ├── EventDao.kt               # DAO de eventos y favoritos
│       ├── EventEntity.kt            # Entidad SQLite de eventos
│       ├── TicketDao.kt              # DAO de pases digitales
│       └── TicketEntity.kt           # Entidad SQLite de pases
├── model
│   └── Models.kt                     # Data classes del dominio
├── navigation
│   └── Navigation.kt                 # Sealed class Screen y rutas
├── ui
│   ├── AuthUiState.kt                # Sealed interface de estados de autenticación
│   ├── AuthViewModel.kt             # ViewModel de Login, Registro y Recuperación
│   ├── MainViewModel.kt             # ViewModel principal de eventos y pases
│   ├── UiState.kt                    # Sealed interface de estados generales de UI
│   ├── components
│   │   ├── CyberComponents.kt        # Chips, barras, diálogos y estados
│   │   └── LogoComponents.kt         # Isotipo y cabeceras oficiales de marca
│   ├── screens
│   │   ├── EventDetailScreen.kt      # Detalle del evento y carrusel de artistas
│   │   ├── FavoritesScreen.kt        # Pantalla de favoritos
│   │   ├── FilterModalScreen.kt      # Modal de filtros de categoría y fecha
│   │   ├── ForgotPasswordScreen.kt   # Pantalla de recuperación de contraseña
│   │   ├── HomeScreen.kt             # Pantalla de inicio y feed adaptativo
│   │   ├── LoginScreen.kt            # Pantalla de inicio de sesión
│   │   ├── RegisterScreen.kt         # Pantalla de registro de usuario
│   │   ├── SavedTicketsScreen.kt     # Pantalla de pases digitales y eliminación
│   │   ├── ScheduleScreen.kt         # Cronograma por días y escenarios
│   │   └── VenueMapScreen.kt         # Pantalla del mapa de la sede
│   └── theme
│       ├── Color.kt                  # Paleta neón de marca
│       ├── Theme.kt                  # Configuración de EventPulseTheme
│       └── Type.kt                   # Jerarquía tipográfica
└── MainActivity.kt                   # Punto de entrada, NavHost y CyberBottomNavigation
```

---

## Requisitos e Instalación

### Requisitos Previos
- Android Studio Ladybug (2024.2.1+) o posterior.
- JDK 17 o superior.
- SDK de Android Min API 24 (Android 7.0) / Target API 35 (Android 15).

### Cómo Ejecutar en Android Studio
1. Clona o abre la carpeta del proyecto `EventPulse` en Android Studio.
2. Espera a que Gradle sincronice las dependencias (`gradle_sync`).
3. Conecta un dispositivo físico Android o inicia un Emulador (AVD).
4. Ejecuta la aplicación presionando `Run 'app'` (`Shift + F10`).

### Cómo Generar el APK
1. En Android Studio, ve a **Build** > **Build Bundle(s) / APK(s)** > **Build APK(s)**.
2. Una vez finalizado, ubica el archivo APK generado en:
   `app/build/outputs/apk/debug/app-debug.apk`
3. Instala el APK en cualquier dispositivo Android habilitando la opción "Instalar aplicaciones de fuentes desconocidas".

---

## Estado de Autenticación y Persistencia

- **Autenticación**: Módulo base completo implementado con lógica local simulada y validaciones en tiempo real (email, contraseñas $\ge 6$ caracteres, coincidencia y aceptación de términos), preparado para futura integración transparente con Firebase Auth o API REST.
- **Persistencia**: Totalmente funcional y persistente mediante Room Database local (`eventpulse_database`).

---

## Mockups y Referencias Visuales

Los diseños y referencias visuales de EventPulse se encuentran documentados en:

👉 [Ver documentación de mockups](mockups/mockup.md)

---

## Créditos y Licencia

Desarrollado para el seminario de desarrollo móvil nativo Android 2026. Todos los derechos reservados.
