# Mechamod (Fabric 1.21.1 + GeckoLib 4.9.4)

## Primer arranque
1. JDK 21 instalado.
2. Este zip NO incluye el Gradle wrapper. Opciones:
   - `gradle wrapper --gradle-version 9.1.0` dentro de la carpeta, o
   - genera un esqueleto en https://fabricmc.net/develop/template (1.21.1) y copia encima
     `src/`, `build.gradle`, `gradle.properties` y `settings.gradle`.
3. `./gradlew runClient`
4. En creativo: pestaña de huevos generadores -> "Huevo generador de Mecha". Clic derecho para montarlo.

## Siguiente paso
Sustituye `geo/entity/mech.geo.json`, `animations/entity/mech.animation.json` y
`textures/entity/mech.png` por los exportados desde Blockbench (modelo "Bedrock/GeckoLib").
Mantén los nombres de animación `animation.mech.idle` y `animation.mech.walk`.
