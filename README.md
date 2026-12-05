# ADB APK Manager

App Android (Kotlin + Jetpack Compose) para instalar APK, APKS, XAPK y APKM en otros
dispositivos Android (móviles, tablets, Android TV y TV Box) mediante ADB, **sin PC**.
Usa el cliente ADB integrado [Kadb](https://github.com/flyfishxu/Kadb) 2.1.5.

## Compilar sin instalar nada (GitHub Actions)

1. Crea un repositorio en GitHub (público = minutos gratis) y sube **todo el contenido de esta carpeta**
   (incluida la carpeta oculta `.github`).
2. Ve a la pestaña **Actions** → «Compilar APK» → espera a que termine (unos 5–10 min la primera vez).
3. Entra en la ejecución y descarga el artefacto **AdbApkManager-debug** (contiene `app-debug.apk`).
4. Instala el APK en tu móvil (permite «orígenes desconocidos»).

Si el flujo falla, abre el paso «Compilar APK de depuración» y copia las líneas que empiezan por `e:`:
indican el archivo y la línea exactos.

## Compilar en Android Studio

Abre la carpeta, deja que sincronice (generará el Gradle Wrapper) y ejecuta `assembleDebug`.
Requiere JDK 17 o superior.

## Estructura

- `adb/` motor ADB (`AdbEngine` es el único archivo que toca Kadb), USB OTG, operaciones de paquetes, clave cifrada con Keystore.
- `pkg/` análisis de APK/split/XAPK/APKM, selección de componentes según el dispositivo, instalador.
- `data/` Room (perfiles de dispositivos y registro) y ajustes.
- `ui/` pantallas Compose (Inicio, Instalar, Apps, Registro, Ajustes), navegable con táctil, mando y teclado.

## Cómo instala

1. Envía los APK a `/data/local/tmp` del destino.
2. APK normal → `pm install`; paquetes divididos → `pm install-multiple` con los componentes que necesita el dispositivo
   (ABI, densidad e idioma), nunca split por split.
3. Verifica que el paquete exista; solo entonces lo da por instalado. Borra los temporales.

## Puntos a revisar si falla la compilación

La API de Kadb se escribió a partir de su documentación pública, sin poder compilar contra ella. Si hay errores,
casi seguro están en `adb/AdbEngine.kt`:

- `KadbCert.importIdentity(...)`, `exportIdentityOrNull()` y `ensureReady()` (clave persistente).
- `KadbUsb.devices(manager)` / `KadbUsb.create(context, device)` (USB OTG).
- `Kadb.pair(host, port, code)` (emparejamiento Android 11+).
