# Guía práctica: crear y sincronizar proyectos con GitHub

Esta guía cubre los casos habituales para crear un repositorio, subir un proyecto existente y mantenerlo actualizado. Los comandos se ejecutan desde una terminal (por ejemplo, la terminal integrada de VS Code).

## 1. Requisitos y conceptos básicos

Instala Git y, opcionalmente, GitHub CLI (`gh`). Comprueba que están disponibles:

```bash
# Muestra la versión instalada de Git.
git --version
# Muestra la versión de GitHub CLI, si está instalada.
gh --version
```

Configura el nombre y el correo que aparecerán en tus commits:

```bash
# Configura el nombre que se incluirá en los commits de todos tus repositorios.
git config --global user.name "Tu Nombre"
# Configura el correo asociado a tus commits.
git config --global user.email "tu-correo@example.com"
```

Para autenticar GitHub CLI:

```bash
# Inicia sesión en GitHub CLI; permite elegir HTTPS o SSH y completar la autenticación.
gh auth login
# Comprueba la cuenta activa y el estado de autenticación.
gh auth status
```

Elige GitHub.com y HTTPS o SSH según prefieras. Con HTTPS, GitHub CLI o un gestor de credenciales guarda la autenticación; no uses tu contraseña de GitHub como contraseña de Git. Con SSH, crea una clave y añade su clave pública a la configuración de tu cuenta de GitHub.

Términos que se usan en esta guía:

- **Repositorio local**: la carpeta de tu ordenador que contiene los archivos y el historial Git.
- **Repositorio remoto**: el repositorio alojado en GitHub.
- **Commit**: un conjunto de cambios guardado en el historial.
- **Rama**: una línea de trabajo, normalmente llamada `main`.
- **`origin`**: nombre habitual del repositorio remoto.

## 2. Crear un repositorio en GitHub

### Opción A: desde la web

1. En GitHub, selecciona **New repository**.
2. Escribe el nombre y, si quieres, una descripción.
3. Elige si será público o privado.
4. Decide si quieres que GitHub cree un README, un `.gitignore` o una licencia.
5. Selecciona **Create repository**.

Si vas a subir un proyecto local que ya tiene archivos, crear el repo **sin** README, `.gitignore` ni licencia evita que GitHub genere un commit inicial separado. Si ya creaste alguno de esos archivos, consulta el caso de repositorio remoto inicializado más abajo.

### Opción B: con GitHub CLI

Crea un repositorio remoto vacío:

```bash
# Crea el repositorio remoto público MI_REPO bajo MI_USUARIO.
gh repo create MI_USUARIO/MI_REPO --public
```

Para que sea privado:

```bash
# Crea el repositorio remoto privado MI_REPO bajo MI_USUARIO.
gh repo create MI_USUARIO/MI_REPO --private
```

Para crear un repo remoto y subir desde una carpeta local que ya es un repositorio Git y tiene al menos un commit:

```bash
# Crea un repo público, usa la carpeta actual como origen, configura origin y sube la rama actual.
gh repo create MI_USUARIO/MI_REPO --public --source=. --remote=origin --push
```

Usa `--private` en lugar de `--public` si no quieres que el código sea visible públicamente.

## 3. Carpeta local vacía y repositorio remoto vacío

Un repositorio Git no puede subir una carpeta sin archivos ni commits. Crea primero un archivo inicial, como un README:

```bash
# Crea una carpeta nueva para el proyecto.
mkdir mi-proyecto
# Entra en la carpeta que acabas de crear.
cd mi-proyecto
# Inicializa Git y establece main como rama inicial.
git init -b main
# Crea un README inicial con un título.
printf "# Mi proyecto\n" > README.md
# Añade el README al área de preparación del próximo commit.
git add README.md
# Guarda el README en el historial local con un mensaje descriptivo.
git commit -m "Añade README inicial"
# Configura origin con la URL HTTPS del repo vacío de GitHub.
git remote add origin https://github.com/MI_USUARIO/MI_REPO.git
# Publica main y configura su seguimiento para futuros pull y push.
git push -u origin main
```

Si prefieres SSH, cambia la URL del remoto:

```bash
# Configura origin usando SSH en lugar de HTTPS.
git remote add origin git@github.com:MI_USUARIO/MI_REPO.git
```

El comando `git push -u` publica la rama y la vincula con su rama remota. En los siguientes envíos bastará normalmente con `git push`.

## 4. Carpeta con código y repositorio remoto vacío

Abre la terminal en la carpeta raíz del proyecto. Antes de empezar, comprueba que es la carpeta correcta y que no contiene ya un repositorio Git:

```bash
# Muestra la ruta de la carpeta actual para confirmar dónde estás trabajando.
pwd
# Comprueba si la carpeta ya pertenece a un repo Git y muestra su estado.
git status
```

Si `git status` indica que no es un repositorio, inicialízalo. Comprueba también que el `.gitignore` excluye binarios, dependencias, archivos temporales y secretos:

```bash
# Inicializa el repositorio local con main como rama inicial.
git init -b main
# Muestra qué archivos Git detecta antes de añadirlos.
git status --short
# Prepara todos los archivos no ignorados de la carpeta actual.
git add .
# Resume los archivos y cambios que están preparados para el commit.
git diff --cached --stat
# Muestra detalladamente los cambios preparados para que puedas revisarlos.
git diff --cached
# Guarda los cambios preparados en el historial local.
git commit -m "Añade proyecto inicial"
# Asocia el repo local con el repo remoto de GitHub.
git remote add origin https://github.com/MI_USUARIO/MI_REPO.git
# Sube la rama main y configura su seguimiento remoto.
git push -u origin main
```

Revisa `git diff --cached` antes del commit: `git add .` prepara todo lo que no esté ignorado. Si el proyecto contiene muchos archivos generados, es preferible añadir solo lo necesario, por ejemplo:

```bash
# Añade solo código fuente, README y reglas de exclusión al commit.
git add src README.md .gitignore
```

Si ya existe un remoto:

```bash
# Muestra las URL y los nombres de los remotos configurados.
git remote -v
```

No vuelvas a ejecutar `git remote add origin` si `origin` ya existe. Para corregir su URL:

```bash
# Cambia la URL del remoto origin a la URL HTTPS correcta.
git remote set-url origin https://github.com/MI_USUARIO/MI_REPO.git
```

## 5. Repo remoto vacío y carpeta con código (alternativa con `gh`)

Desde la carpeta del proyecto, si todavía no tiene historial Git, inicialízala y crea el primer commit:

```bash
# Inicializa Git y selecciona main como rama inicial.
git init -b main
# Prepara los archivos no ignorados del proyecto.
git add .
# Crea el commit inicial necesario antes de subir el proyecto.
git commit -m "Añade proyecto inicial"
```

Después crea el repo remoto y sube la rama:

```bash
# Crea el repo remoto público desde la carpeta actual y publica su rama actual.
gh repo create MI_USUARIO/MI_REPO --public --source=. --remote=origin --push
```

Esta alternativa equivale a crear el repo en la web, añadir `origin` y ejecutar el primer `git push`.

## 6. Repo remoto con README, licencia u otro commit inicial

Si GitHub ya contiene un README, `.gitignore` o licencia, **no es un repo remoto vacío**: tiene al menos un commit. La forma recomendada de evitar historiales incompatibles es clonar primero y copiar dentro los archivos del proyecto:

```bash
# Descarga el repositorio remoto a una carpeta nueva con el mismo nombre.
git clone https://github.com/MI_USUARIO/MI_REPO.git
# Entra en la carpeta que acaba de crear git clone.
cd MI_REPO
```

Copia el código a esta carpeta clonada, revisa los cambios y súbelos:

```bash
# Comprueba qué archivos se copiaron o modificaron en la carpeta clonada.
git status --short
# Prepara el código y documentación seleccionados para el commit.
git add src README.md .gitignore
# Revisa el contenido que se va a guardar antes de confirmar.
git diff --cached
# Guarda el código del proyecto en el historial.
git commit -m "Añade el código del proyecto"
# Publica el commit en la rama remota configurada.
git push
```

Si ya tienes el código en otra carpeta, copia únicamente los archivos necesarios; no copies la carpeta `.git` del otro proyecto.

### Si ya inicializaste el código local y ambos historiales son independientes

Puede ocurrir que tanto la carpeta local como GitHub tengan commits iniciales distintos. Primero descarga y revisa el estado:

```bash
# Añade el remoto de GitHub al proyecto local.
git remote add origin https://github.com/MI_USUARIO/MI_REPO.git
# Descarga las ramas y commits remotos sin cambiar todavía los archivos locales.
git fetch origin
# Muestra el historial de todas las ramas para comparar ambos historiales.
git log --oneline --graph --all
```

Si Git indica que los historiales no comparten un ancestro, puedes unirlos explícitamente:

```bash
# Integra main aunque el historial local y el remoto empezaran por separado.
git pull origin main --allow-unrelated-histories
```

Si aparecen conflictos, edita los archivos marcados, elimina los marcadores `<<<<<<<`, `=======` y `>>>>>>>`, y después termina la integración:

```bash
# Marca como resuelto el archivo después de editar y quitar los marcadores de conflicto.
git add ARCHIVO_RESUELTO
# Guarda el resultado de la integración de los dos historiales.
git commit
# Publica main y establece su seguimiento remoto.
git push -u origin main
```

No uses `git push --force` para resolver un rechazo: puede borrar commits remotos. Si no estás seguro de qué historial conservar, detente y revisa `git log --graph --all` antes de continuar.

## 7. Clonar un proyecto existente

Para descargar un repositorio a una carpeta nueva:

```bash
# Clona el repo remoto por HTTPS y crea una carpeta local con su contenido.
git clone https://github.com/MI_USUARIO/MI_REPO.git
# Entra en la carpeta local recién clonada.
cd MI_REPO
```

Para clonar con SSH:

```bash
# Clona el mismo repo usando SSH en vez de HTTPS.
git clone git@github.com:MI_USUARIO/MI_REPO.git
```

`git clone` configura `origin` automáticamente. No ejecutes `git init` dentro de la carpeta clonada.

## 8. Flujo habitual para actualizar el proyecto

Antes de editar, trae los cambios publicados por otras personas:

```bash
# Muestra el estado local antes de sincronizar.
git status
# Trae los cambios de la rama remota y reaplica encima los commits locales.
git pull --rebase
```

Después de editar, revisa y guarda tus cambios:

```bash
# Muestra los archivos modificados, añadidos o eliminados.
git status --short
# Revisa las modificaciones que todavía no se han preparado.
git diff
# Prepara únicamente los dos archivos indicados.
git add ARCHIVO1 ARCHIVO2
# Revisa los cambios preparados para el próximo commit.
git diff --cached
# Guarda los cambios preparados con un mensaje descriptivo.
git commit -m "Describe brevemente el cambio"
# Publica los commits locales en el remoto de seguimiento.
git push
```

Puedes usar `git add .` para preparar todos los archivos no ignorados, pero revisa siempre `git status` y `git diff --cached` antes de confirmar el commit.

Si `git pull --rebase` indica que hay cambios locales sin guardar, no los descartes. Puedes confirmarlos en un commit o guardarlos temporalmente:

```bash
# Guarda temporalmente los cambios sin commit con una etiqueta descriptiva.
git stash push -m "Cambios en curso"
# Actualiza la rama aplicando los commits locales sobre la versión remota.
git pull --rebase
# Recupera los cambios que se guardaron temporalmente.
git stash pop
```

Si al actualizar aparecen conflictos:

1. Abre cada archivo indicado por Git y resuelve las secciones conflictivas.
2. Marca los archivos resueltos con `git add ARCHIVO`.
3. Continúa el rebase con `git rebase --continue`, o cancélalo con `git rebase --abort` si necesitas volver al estado anterior.
4. Cuando el rebase termine, ejecuta `git push`.

## 9. Trabajar con ramas y pull requests

Para hacer un cambio separado sin modificar directamente `main`:

```bash
# Cambia a main antes de crear una rama de trabajo.
git switch main
# Actualiza main con los cambios remotos antes de bifurcarla.
git pull --rebase
# Crea y selecciona una rama independiente para el nuevo trabajo.
git switch -c feature/nombre-del-cambio
```

Confirma tus cambios y publica la rama:

```bash
# Prepara los archivos modificados para el commit de esta rama.
git add ARCHIVOS
# Guarda los cambios en el historial de la rama.
git commit -m "Describe el cambio"
# Publica la rama y configura su seguimiento en origin.
git push -u origin feature/nombre-del-cambio
```

En GitHub, abre un **Pull request** desde esa rama hacia `main`. Tras revisar y fusionar el pull request:

```bash
# Vuelve a main después de fusionar el pull request en GitHub.
git switch main
# Descarga la versión de main que ya incluye el pull request fusionado.
git pull --rebase
# Elimina la rama local que ya se integró.
git branch -d feature/nombre-del-cambio
```

## 10. Actualizar la URL del remoto

Consulta los remotos configurados:

```bash
# Muestra los nombres y URL de todos los remotos locales.
git remote -v
```

Cambia la URL de `origin` entre HTTPS y SSH, o si el repositorio se movió:

```bash
# Cambia origin para que use la URL SSH del repositorio.
git remote set-url origin git@github.com:MI_USUARIO/MI_REPO.git
```

Verifica el cambio:

```bash
# Confirma que origin apunta a la URL SSH esperada.
git remote -v
```

## 11. Ignorar archivos y proteger secretos

Añade un `.gitignore` en la raíz del proyecto **antes** de hacer `git add`. Ejemplo para un proyecto Java:

```gitignore
# Ignora todos los archivos de bytecode compilado de Java.
*.class
# Ignora la carpeta de salida compilada habitual de VS Code.
bin/
# Ignora la carpeta de salida de compilaciones Maven.
target/
# Ignora la configuración privada del IDE IntelliJ.
.idea/
# Ignora los ajustes locales de VS Code por defecto.
.vscode/*
# Mantiene compartido el archivo de ajustes de proyecto indicado.
!.vscode/settings.json
# Ignora archivos locales que pueden contener variables o secretos.
.env
# Ignora metadatos creados por macOS.
.DS_Store
```

Adapta las reglas a tu proyecto; no ignores archivos de configuración que sí necesites compartir.

No subas contraseñas, tokens, claves privadas, archivos `.env` con credenciales, datos personales ni dependencias descargadas innecesarias. Si un secreto ya se publicó, borrarlo en un commit posterior no basta: revócalo o cámbialo inmediatamente y trata el valor anterior como comprometido.

Si un archivo ya está bajo seguimiento, añadirlo al `.gitignore` no lo quita del repositorio. Para dejar de seguirlo sin borrarlo de tu carpeta:

```bash
# Quita el archivo del índice de Git, pero lo conserva en el disco local.
git rm --cached RUTA_DEL_ARCHIVO
# Guarda en el historial que el archivo deja de estar versionado.
git commit -m "Deja de versionar archivo local"
# Publica la eliminación del seguimiento en GitHub.
git push
```

## 12. Publicar una etiqueta de versión

Para marcar una versión:

```bash
# Crea una etiqueta anotada para identificar la versión 1.0.0.
git tag -a v1.0.0 -m "Versión 1.0.0"
# Publica esa etiqueta concreta en GitHub.
git push origin v1.0.0
```

## 13. Comandos de diagnóstico útiles

```bash
# Muestra rama actual y archivos modificados en formato breve.
git status --short --branch
# Indica qué rama está seleccionada.
git branch --show-current
# Muestra los remotos configurados.
git remote -v
# Presenta los últimos diez commits con ramas y etiquetas.
git log --oneline --graph --decorate -10
# Muestra cambios que aún no están preparados para commit.
git diff
# Muestra cambios preparados para el próximo commit.
git diff --cached
```

- **`rejected` o `non-fast-forward`**: el remoto tiene commits que aún no tienes. Ejecuta `git pull --rebase`, resuelve conflictos si los hay y vuelve a intentar `git push`.
- **`Authentication failed`**: revisa `gh auth status` o la configuración de la clave SSH.
- **`remote origin already exists`**: consulta `git remote -v`; usa `git remote set-url` si necesitas cambiar el remoto.
- **`src refspec main does not match any`**: todavía no hay un commit local o tu rama tiene otro nombre. Comprueba `git status` y `git branch --show-current`.
- **Cambios que no aparecen**: comprueba que no estén ignorados con `git status --ignored --short` y revisa el `.gitignore`.
