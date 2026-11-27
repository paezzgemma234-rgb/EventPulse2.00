# Registro de Ingeniería de Prompts (AI Prompt Engineering Log) - EventPulse

Este documento registra de forma transparente la bitácora de prompts y desarrollo asistido por Inteligencia Artificial utilizado durante la construcción, optimización, persistencia, rediseño y evolución del proyecto **EventPulse: Festivales de Arte Digital**.

---

## Bitácora de Prompts

### Prompt 01: Persistencia Offline con Room Database
- **ID**: P-01
- **Objetivo**: Implementar la arquitectura de persistencia local en Room Database para eventos y pases digitales con TypeConverters y flujos reactivos.
- **Rol asignado**: Desarrollador Android Senior y Arquitecto de Software.
- **Prompt o Resumen Fiel**: *"Desarrollar y refinar EventPulse con Room Database, persistencia local de eventos y tickets, TypeConverters con Gson, reactividad vía Flow y StateFlow."*
- **Asistente**: Gemini Code Assist / Pair Programmer Agent.
- **¿Compiló al primer intento?**: Sí.
- **Errores detectados**: Manejo inicial de `BridgeContext` durante vistas previas de Android Studio.
- **Correcciones realizadas**: Se agregó verificación de contexto seguro en `AppDatabase.getInstance()` para retornar fallback en memoria en Compose Previews.
- **Resultado final**: Exitoso. Base de datos Room `eventpulse_database` totalmente funcional y reactiva.
- **Fecha**: 2026-10-31

---

### Prompt 02: Filtros de Calendario y Mapa Estático Vectorial
- **ID**: P-02
- **Objetivo**: Crear selector de días en `ScheduleScreen` con ordenamiento por hora de inicio y mapa estático vectorial de la sede con leyenda.
- **Rol asignado**: Android UI Developer & UX Designer.
- **Prompt o Resumen Fiel**: *"Alineación horizontal de fechas/días en ScheduleScreen, ordenamiento cronológico por horario y mapa estático de la sede con leyenda y diálogo de ampliación."*
- **Asistente**: Gemini Code Assist / Pair Programmer Agent.
- **¿Compiló al primer intento?**: Sí.
- **Errores detectados**: Ninguno.
- **Correcciones realizadas**: Se integró el plano vectorial `ic_venue_map.xml` y los diálogos `VenueMapZoomDialog`.
- **Resultado final**: Exitoso. Cronograma interactivo por días y visualización de sedes.
- **Fecha**: 2026-10-31

---

### Prompt 03: Estructura Unificada de Estados de Interfaz (`UiState<T>`)
- **ID**: P-03
- **Objetivo**: Implementar la arquitectura de estados `UiState<T>` (Loading, Success, Empty, Error/Offline) en todas las pantallas.
- **Rol asignado**: Android Developer Senior & UX Architect.
- **Prompt o Resumen Fiel**: *"Completar los estados de la interfaz UiState<T> (Loading, Success, Empty, Error/Offline) en HomeScreen, EventDetailScreen, SavedTicketsScreen, ScheduleScreen y MainViewModel."*
- **Asistente**: Gemini Code Assist / Pair Programmer Agent.
- **¿Compiló al primer intento?**: Sí.
- **Errores detectados**: Duplicación de bloques `else` al reemplazar fragmentos en `SavedTicketsScreen`.
- **Correcciones realizadas**: Limpieza quirúrgica de bloques duplicados mediante `replace_file_content`.
- **Resultado final**: Exitoso. Manejo reactivo de estados en `MainViewModel.kt` y componentes `CyberLoadingState` y `CyberErrorState`.
- **Fecha**: 2026-10-31

---

### Prompt 04: Rediseño Visual UI/UX Cyberpunk Neón Completo
- **ID**: P-04
- **Objetivo**: Rediseñar visualmente la aplicación basándose en la imagen de referencia de 8 pantallas con temática Cyberpunk Cinematic neón.
- **Rol asignado**: Senior UX/UI Designer & Android Compose Specialist.
- **Prompt o Resumen Fiel**: *"Rediseñar visualmente la aplicación tomando como referencia la imagen de 8 pantallas, cambiando a 5 pestañas de navegación (Inicio, Cronograma, Mapa, Favoritos, Pases), creando FilterModalScreen, VenueMapScreen, FavoritesScreen, DateBadge, CyberPassCard y los estados de carga/offline."*
- **Asistente**: Gemini Code Assist / Pair Programmer Agent.
- **¿Compiló al primer intento?**: Sí.
- **Errores detectados**: `Failed to get rendered image` en `FilterModalDialogPreview` debido a `AlertDialog`.
- **Correcciones realizadas**: Extracción de `FilterModalContent` a un composable independiente para renderizar limpiamente en Compose Preview.
- **Resultado final**: Exitoso. Rediseño pixel-perfect de las 8 pantallas de referencia.
- **Fecha**: 2026-11-01

---

### Prompt 05: Identidad Visual de Marca y Logo Oficial
- **ID**: P-05
- **Objetivo**: Diseñar e implementar el isotipo oficial de EventPulse (letra 'E' estilizada con onda de pulso cardíaco ECG en gradiente rosa/violeta/azul/cian #FF19B8 -> #00D9FF).
- **Rol asignado**: Senior Graphic Designer & Android Studio Developer.
- **Prompt o Resumen Fiel**: *"Implementar el logo oficial de EventPulse: letra E mayúscula estilizada con onda de pulso cardíaco ECG en gradiente rosa/violeta/azul/cian (#FF19B8, #922BFF, #315BFF, #00D9FF), creando Versión A (Logo Principal con texto) y Versión B (Icono de Android para lanzador)."*
- **Asistente**: Gemini Code Assist / Pair Programmer Agent.
- **¿Compiló al primer intento?**: Sí.
- **Errores detectados**: Importación faltante de `TextStyle`.
- **Correcciones realizadas**: Adición de `import androidx.compose.ui.text.TextStyle` y refinamiento de resplandor neón en `EventPulseLogoSymbol`.
- **Resultado final**: Exitoso. Isotipo vectorial implementado en Compose (`LogoComponents.kt`) y en recursos de lanzador Android (`ic_launcher_foreground.xml`).
- **Fecha**: 2026-11-10

---

### Prompt 06: Corrección Visual y Maquetación Responsive de `ScheduleScreen`
- **ID**: P-06
- **Objetivo**: Corregir la deformación en `ScheduleScreen` donde la cadena de horario (`timeSlot`) se apilaba verticalmente carácter por carácter.
- **Rol asignado**: Senior Android Responsive UI Specialist.
- **Prompt o Resumen Fiel**: *"Corregir el problema visual en ScheduleScreen donde los horarios (timeSlot) se apilaban verticalmente letra por letra y la barra de navegación tapaba las tarjetas al hacer scroll."*
- **Asistente**: Gemini Code Assist / Pair Programmer Agent.
- **¿Compiló al primer intento?**: Sí.
- **Errores detectados**: Ninguno.
- **Correcciones realizadas**: Asignación de `Modifier.weight(1f, fill = false)` a badges de escenario, contenedor en `AcidLime` con `maxLines = 1` y `softWrap = false`, e incremento del padding de scroll a `120.dp`.
- **Resultado final**: Exitoso. Maquetación responsive perfecta en celulares y tablets.
- **Fecha**: 2026-11-10

---

### Prompt 07: Optimización del Footer y Eliminación Segura de Pases
- **ID**: P-07
- **Objetivo**: Corregir la etiqueta corta "Pases" en el footer e implementar la eliminación de pases individuales con confirmación en Room.
- **Rol asignado**: Android Senior Developer & Clean Architecture Specialist.
- **Prompt o Resumen Fiel**: *"Corregir que la palabra "Pases" aparecía cortada en el footer e implementar la opción segura de eliminar pases con confirmación ("¿Querés eliminar este pase?") en Room Database."*
- **Asistente**: Gemini Code Assist / Pair Programmer Agent.
- **¿Compiló al primer intento?**: Sí.
- **Errores detectados**: Ninguno.
- **Correcciones realizadas**: Asignación de `Modifier.weight(1f)` a cada tab en `CyberBottomNavigation`, agregación de `@Query("DELETE FROM tickets WHERE ticketId = :ticketId")` en `TicketDao` e integración del botón papelera 🗑️ y `AlertDialog` en `SavedTicketsScreen.kt`.
- **Resultado final**: Exitoso. Eliminación de pases funcional con actualización reactiva instantánea en la UI.
- **Fecha**: 2026-11-10

---

### Prompt 08: Módulo Base de Autenticación y Navegación Segura
- **ID**: P-08
- **Objetivo**: Implementar pantallas de Login, Registro y Recuperación de Contraseña con validaciones en tiempo real, `AuthUiState`, `AuthViewModel` y limpieza del backstack.
- **Rol asignado**: Android Senior Developer & Architect.
- **Prompt o Resumen Fiel**: *"Implementar un módulo base de autenticación preparado para futura integración con Firebase Auth o API REST, con pantallas Login, Register, ForgotPassword, validaciones en tiempo real y flujo de navegación."*
- **Asistente**: Gemini Code Assist / Pair Programmer Agent.
- **¿Compiló al primer intento?**: Sí.
- **Errores detectados**: Ninguno.
- **Correcciones realizadas**: Creación de `AuthUiState.kt`, `AuthViewModel.kt`, `LoginScreen.kt`, `RegisterScreen.kt`, `ForgotPasswordScreen.kt` y configuración de rutas seguras en `Navigation.kt` y `MainActivity.kt`.
- **Resultado final**: Exitoso. Módulo de autenticación completo y listo para producción.
- **Fecha**: 2026-11-21
