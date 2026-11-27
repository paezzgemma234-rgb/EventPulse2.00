# EventPulse — Documentación de Mockups y Referencias Visuales

Documentación oficial del sistema de diseño, pantallas y referencias visuales de la aplicación **EventPulse: Festivales de Arte Digital**.

---

## 1. Referencias Visuales Generales

Las siguientes imágenes corresponden a las maquetas visuales de alta fidelidad utilizadas como guía durante la maquetación y desarrollo en Jetpack Compose.

### Mockup General 1 — Desglose de 10 Pantallas y Sistema de Diseño
![Mockup General 1 EventPulse — Desglose de Pantallas](eventpulse_mockup_01.png)

### Mockup General 2 — Tema Neón Cyberpunk (8 Pantallas de Referencia)
![Mockup General 2 EventPulse — Tema Cyberpunk Neón](eventpulse_mockup_02.png)

---

## 2. Documentación de Pantallas

### 1. Splash / Inicio de Bienvenida
- **Objetivo**: Presentar la identidad visual de marca al abrir la aplicación y permitir al usuario iniciar la experiencia.
- **Elementos Visuales**:
  - Fondo oscuro profundo (`#050510`).
  - Isotipo `EventPulseAppIconCard` con marco squircle y resplandor neón animado.
  - Logo oficial `EventPulseLogoHeader` (isotipo 'E' + pulso cardíaco ECG + texto *"Event"* en blanco y *"Pulse"* en degradado neón).
  - Subtítulo *"Festivales de Arte Digital"*.
  - Botón principal de acción `NeonButton("COMENZAR")`.
- **Referencia**: Pantalla 1 en `eventpulse_mockup_01.png` y vista Splash en `SplashScreen.kt`.

### 2. Home Screen (Pantalla Principal)
- **Objetivo**: Explorar la oferta de festivales, instalaciones inmersivas y eventos destacados.
- **Elementos Visuales**:
  - Encabezado con marca oficial `EventPulseLogoHeader`, botón de menú de filtros `🎛️`, botón de salida `🚪` y badge `LIVE`.
  - Barra de búsqueda redondeada `CyberSearchBar` (*"Buscar experiencias, artistas..."*).
  - Selector horizontal de categorías en píldoras redondeadas `GlassChip` (`Todas`, `Inmersivas`, `Electrónica`, `Arte Generativo`, `VR/AR`, `Performances`).
  - Sección `DESTACADOS` con carrusel horizontal `HeroEventCard`.
  - Sección `EXPERIENCIAS & FESTIVALES` con feed adaptativo de tarjetas `EventFeedCard` acompañadas de la insignia de fecha magenta `DateBadge` (`OCT 28`).
- **Referencia**: Pantalla 2 en `eventpulse_mockup_01.png` y Pantalla 1 en `eventpulse_mockup_02.png`.

### 3. Cronograma / Schedule Screen
- **Objetivo**: Visualizar y monitorear la programación artística por días y escenarios en tiempo real.
- **Elementos Visuales**:
  - Título *"MONITOR EN VIVO - Cronograma de Domos"* con indicador `LIVE METER`.
  - Tarjeta de frecuencia del festival con ecualizador animado `AudioPulseVisualizer` (*"98.4 dB / 432 Hz Sync"*).
  - Selector horizontal de días calendario `ScheduleDayCard` (`Jue 23 Oct`, `Vie 24 Oct`, `Sáb 25 Oct`, `Dom 26 Oct`) con destacado en gradiente rosa/violeta para la selección activa.
  - Chips horizontales de escenarios (`Dome 360°`, `Darkroom Lab`, `Cyber Stage Principal`).
  - Tarjetas de actuación `StageCard` ordenadas cronológicamente con nombre de artista, badges de escenario, contenedor de horario `AcidLime` (`🕒 20:00 - 21:30`) y medidor de intensidad de pulso (*"PULSE INTENSITY: 98%"*).
- **Referencia**: Pantalla 3 en `eventpulse_mockup_01.png` y Pantalla 3 en `eventpulse_mockup_02.png`.

### 4. Filtros (Modal de Selección)
- **Objetivo**: Filtrar de forma combinada los eventos por categoría y fecha.
- **Elementos Visuales**:
  - Cabecera con botón de regreso `←`, título *"Filtros"* y botón de reinicio `🔄`.
  - Grupo de categorías en píldoras redondeadas (`Todas`, `Instalaciones Inmersivas`, `Música Electrónica`, `Arte Generativo`, `VR / AR`, `Performances AV`).
  - Grupo de fechas (`Cualquier Fecha`, `En Vivo Ahora`, `Octubre 2026`, `Noviembre 2026`, `Diciembre 2026`).
  - Botón secundario *"Limpiar"* y botón principal de acción *"Aplicar"* con gradiente neón.
- **Referencia**: Pantalla 4 en `eventpulse_mockup_01.png` y Pantalla 2 en `eventpulse_mockup_02.png`.

### 5. Detalle del Evento
- **Objetivo**: Consultar la información técnica completa de un festival seleccionado.
- **Elementos Visuales**:
  - Banner Hero a pantalla completa con foto del festival y botón flotante de favorito ❤️.
  - Título del evento, ubicación (`📍 Centro de Arte Sonoro & Dome 360°, CABA`) y fecha (`📅 28 - 30 OCTUBRE`).
  - Badges de estado (`Música Electrónica`, `En Vivo`).
  - Pestañas de contenido (`INFORMACIÓN`, `CRONOGRAMA`, `ARTISTAS`).
  - Botón de acceso directo `🗺️ Ver Mapa de la Sede >`.
  - Carrusel circular de **Artistas Destacados**.
- **Referencia**: Pantalla 5 en `eventpulse_mockup_01.png` y Pantalla 5 en `eventpulse_mockup_02.png`.

### 6. Mapa de la Sede
- **Objetivo**: Guiar al usuario dentro del recinto del festival.
- **Elementos Visuales**:
  - Título *"UBICACIÓN Y DISTRIBUCIÓN - Mapa de la Sede"*.
  - Plano vectorial cibernético `VenueMapCard` (`ic_venue_map.xml`) con sectores trazados e iluminación por zonas.
  - Insignia destacada `PLANO PROVISIONAL`.
  - Botón de ampliación `🔍 AMPLIAR MAPA` que abre el diálogo expandido `VenueMapZoomDialog`.
  - Leyenda explicativa de 6 zonas (Escenario Principal ★, Espacios AV & Dome 360°, Exposiciones & VR Cube, Áreas de Descanso, Accesos y Salidas, Sanitarios & Bio-Pods).
- **Referencia**: Pantalla 6 en `eventpulse_mockup_01.png` y Pantalla 4 en `eventpulse_mockup_02.png`.

### 7. Favoritos
- **Objetivo**: Consultar la lista personal de eventos guardados por el usuario.
- **Elementos Visuales**:
  - Título *"MI LISTA PERSONAL - Eventos Favoritos"*.
  - Feed de tarjetas de eventos guardados con indicador de estrella / corazón activo.
  - Estado vacío `EmptyStateCard` (*"No hay eventos favoritos"*) cuando la lista está vacía.
- **Referencia**: Pantalla 7 en `eventpulse_mockup_01.png` y Pestaña Favoritos.

### 8. Mis Pases (Entradas Digitales)
- **Objetivo**: Almacenar y presentar las entradas digitales CyberPass obtenidas por el usuario.
- **Elementos Visuales**:
  - Tarjeta de pase digital `CyberPassCard` con ecualizador `EVENTPULSE`, badge `ACTIVO` en píldora magenta, ID del pase (`#PASS-9982-MUTEK`), fecha, zona de acceso y código QR enmarcado en cian/magenta.
  - Botón papelera 🗑️ en la cabecera del pase para **eliminación individual segura**.
  - Cuadro de diálogo de confirmación `AlertDialog` con el mensaje *"¿Querés eliminar este pase?"* y botones *"Cancelar"* y *"Eliminar"*.
  - Botón de acción *"Ver detalle"*.
- **Referencia**: Pantalla 6 en `eventpulse_mockup_02.png`.

### 9. Modo Offline / Estado Sin Conexión
- **Objetivo**: Notificar al usuario cuando no dispone de conexión a internet y permitirle consultar los datos guardados en la base de datos local Room.
- **Elementos Visuales**:
  - Icono Wi-Fi desconectado en neón magenta (`📶`).
  - Título *"Sin conexión a internet"*.
  - Mensaje *"Mostramos el último cronograma guardado en tu dispositivo."*.
  - Botón de acción `NeonButton("🔄 Reintentar")`.
  - Tarjeta al pie con el registro del último horario de actualización (`🕒 Última actualización: 24/10/2026 - 19:45 hs`).
- **Referencia**: Pantalla 8 en `eventpulse_mockup_01.png` y Pantalla 8 en `eventpulse_mockup_02.png`.

---

## 3. Identidad Visual y Paleta de Colores

Valores HEX oficiales y aproximaciones del sistema de diseño de EventPulse:

| Rol de Color | Nombre de Variable | Código HEX | Descripción / Uso |
| :--- | :--- | :--- | :--- |
| **Fondo Oscuro Base** | `LogoDarkBackground` | `#050510` | Fondo negro azulado profundo (Splash y Launcher). |
| **Fondo Principal** | `MidnightVoid` | `#080B18` | Fondo general de pantallas y Scaffold. |
| **Superficies** | `DeepSpace` | `#12182A` | Tarjetas, contenedores y modales. |
| **Superficie Secundaria** | `DarkCharcoal` | `#1A1F36` | Campos de texto, chips deseleccionados y botones secundarios. |
| **Rosa Neón** | `LogoPink` / `NeonMagenta` | `#FF19B8` / `#FF2E93` | Acento neón principal, insignias y gradientes. |
| **Violeta Neón** | `LogoViolet` / `ElectricViolet` | `#922BFF` / `#8B5CF6` | Gradientes secundarios y categorías de arte. |
| **Azul Eléctrico** | `LogoElectricBlue` | `#315BFF` | Gradiente medio de marca. |
| **Cian Neón** | `LogoCyan` / `CyberCyan` | `#00D9FF` / `#22D3EE` | Acento neón secundario, enlaces, bordes e iconos activos. |
| **Verde Lima** | `AcidLime` | `#C6F64A` | Horarios, etiquetas de monitoreo y acentos de estado. |
| **Texto Principal** | `SoftWhite` | `#F5F5FA` | Títulos y textos de alto contraste. |
| **Texto Secundario** | `MutedSilver` | `#A7B0C5` | Subtítulos, fechas e información secundaria. |

---

## 4. Componentes y Tipografía

- **Tipografía**: Fuente Sans-Serif moderna (Inter / Montserrat / Monospace para datos técnicos) configurada en `ui/theme/Type.kt`.
- **Botones**: `NeonButton` con degradado horizontal `[#FF19B8, #00D9FF]` y bordes redondeados (`RoundedCornerShape(50)`).
- **Chips**: `GlassChip` en píldora redondeada (`RoundedCornerShape(50)`) con fondo neón en estado activo y transparencia glassmorphic en estado inactivo.
- **Navegación Inferior**: `CyberBottomNavigation` en [MainActivity.kt](file:///C:/Users/ISCOM/AndroidStudioProjects/EventPulse/app/src/main/java/com/seminario2026/eventpulse/MainActivity.kt) con 5 pestañas de igual peso horizontal (`Modifier.weight(1f)`), garantizando la correcta lectura de la etiqueta *"Pases"*.
- **Isotipo de Marca**: `EventPulseLogoSymbol` renderizado mediante Compose Canvas con la letra 'E' estilizada y la onda de pulso cardíaco ECG en gradiente neón.
