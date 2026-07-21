Proyecto probado desde GitHub web
# Máquina de Café — Proyecto TDD


Implementación en Java del ejercicio de TDD "Máquina de Café", basada en la historia de usuario,
el diagrama de secuencia y el diagrama de clases del documento original, más un pipeline de
CI (integración continua) con GitHub Actions.

## Estructura

```
src/main/java/com/tdd/cafe/
  Vaso.java
  Cafetera.java
  Azucarero.java
  MaquinaDeCafe.java
src/test/java/com/tdd/cafe/
  TestVaso.java
  TestCafetera.java
  TestAzucarero.java
  TestMaquinaDeCafe.java
.github/workflows/ci-pipeline.yml
pom.xml
```

## Reglas de negocio implementadas

- `getTipoDeVaso("pequeno" | "mediano" | "grande")` devuelve el `Vaso` correspondiente.
- `getVasoDeCafe(vaso, cantidadVasos, cantidadAzucar)`:
  1. Si no hay suficientes vasos → `"No hay Vasos"`.
  2. Si no hay suficiente café → `"No hay Cafe"`.
  3. Si no hay suficiente azúcar → `"No hay Azucar"`.
  4. Si todo está disponible, descuenta vasos, café y azúcar, y devuelve `"Felicitaciones"`.

## Cómo correr las pruebas localmente

Requiere Maven y JDK 11+.

```bash
mvn test
```

## Cómo subir esto a GitHub y activar el pipeline de CI/CD

1. **Crear el repositorio en GitHub** (si no existe) y clonarlo localmente, o inicializar git
   dentro de esta carpeta:
   ```bash
   git init
   git remote add origin https://github.com/<tu-usuario>/<tu-repo>.git
   ```

2. **Versionar el código:**
   ```bash
   git checkout -b develop
   git add .
   git commit -m "Implementacion TDD maquina de cafe + pipeline CI"
   git push -u origin develop
   ```

3. **Crear una rama de feature, hacer un cambio y un Pull Request** (para cumplir con el
   requisito de al menos un commit y un PR):
   ```bash
   git checkout -b feature/nueva-funcionalidad
   # hacer un cambio pequeño, por ejemplo en el README
   git add .
   git commit -m "Ajuste menor"
   git push -u origin feature/nueva-funcionalidad
   ```
   Luego, en GitHub, abrir un Pull Request de `feature/nueva-funcionalidad` hacia `develop` (o `main`).

4. **El workflow ya está incluido** en `.github/workflows/ci-pipeline.yml`. En cuanto hagas
   `push` o abras el Pull Request, GitHub Actions lo ejecutará automáticamente: no hace falta
   crearlo manualmente desde la pestaña Actions, ya viene en el repositorio.

5. **Verificar la ejecución:**
   - Ve a la pestaña **Actions** de tu repositorio en GitHub.
   - Deberías ver el workflow **"CI Pipeline"** corriendo (o ya finalizado en verde ✅).
   - Puedes hacer clic en la ejecución para ver el detalle de cada paso: checkout, setup de
     JDK, compilación (`mvn compile`) y pruebas (`mvn test`).

## Entregable

- Enlace al repositorio de GitHub con este workflow.
- Captura de pantalla de la pestaña **Actions** mostrando el pipeline en verde.
