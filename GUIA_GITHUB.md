# Guía práctica: crear y sincronizar proyectos con GitHub

Esta guía cubre los casos habituales para crear un repositorio, subir un proyecto existente y mantenerlo actualizado. Los comandos se ejecutan desde una terminal (por ejemplo, la terminal integrada de VS Code).

## 1. Requisitos y conceptos básicos

Instala Git y, opcionalmente, GitHub CLI (`gh`). Comprueba que están disponibles:

```bash
git --version
gh --version
```

Configura el nombre y el correo que aparecerán en tus commits:

```bash
git config --global user.name "Tu Nombre"
git config --global user.email "tu-correo@example.com"
```

Para autenticar GitHub CLI:

```bash
gh auth login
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
gh repo create MI_USUARIO/MI_REPO --public
```

Para que sea privado:

```bash
gh repo create MI_USUARIO/MI_REPO --private
```

Para crear un repo remoto y subir desde una carpeta local que ya es un repositorio Git y tiene al menos un commit:

```bash
gh repo create MI_USUARIO/MI_REPO --public --source=. --remote=origin --push
```

Usa `--private` en lugar de `--public` si no quieres que el código sea visible públicamente.

## 3. Carpeta local vacía y repositorio remoto vacío

Un repositorio Git no puede subir una carpeta sin archivos ni commits. Crea primero un archivo inicial, como un README:

```bash
mkdir mi-proyecto
cd mi-proyecto
git init -b main
printf "# Mi proyecto\n" > README.md
git add README.md
git commit -m "Añade README inicial"
git remote add origin https://github.com/MI_USUARIO/MI_REPO.git
git push -u origin main
```

Si prefieres SSH, cambia la URL del remoto:

```bash
git remote add origin git@github.com:MI_USUARIO/MI_REPO.git
```

El comando `git push -u` publica la rama y la vincula con su rama remota. En los siguientes envíos bastará normalmente con `git push`.

## 4. Carpeta con código y repositorio remoto vacío

Abre la terminal en la carpeta raíz del proyecto. Antes de empezar, comprueba que es la carpeta correcta y que no contiene ya un repositorio Git:

```bash
pwd
git status
```

Si `git status` indica que no es un repositorio, inicialízalo. Comprueba también que el `.gitignore` excluye binarios, dependencias, archivos temporales y secretos:

```bash
git init -b main
git status --short
git add .
git diff --cached --stat
git diff --cached
git commit -m "Añade proyecto inicial"
git remote add origin https://github.com/MI_USUARIO/MI_REPO.git
git push -u origin main
```

Revisa `git diff --cached` antes del commit: `git add .` prepara todo lo que no esté ignorado. Si el proyecto contiene muchos archivos generados, es preferible añadir solo lo necesario, por ejemplo:

```bash
git add src README.md .gitignore
```

Si ya existe un remoto:

```bash
git remote -v
```

No vuelvas a ejecutar `git remote add origin` si `origin` ya existe. Para corregir su URL:

```bash
git remote set-url origin https://github.com/MI_USUARIO/MI_REPO.git
```

## 5. Repo remoto vacío y carpeta con código (alternativa con `gh`)

Desde la carpeta del proyecto, si todavía no tiene historial Git, inicialízala y crea el primer commit:

```bash
git init -b main
git add .
git commit -m "Añade proyecto inicial"
```

Después crea el repo remoto y sube la rama:

```bash
gh repo create MI_USUARIO/MI_REPO --public --source=. --remote=origin --push
```

Esta alternativa equivale a crear el repo en la web, añadir `origin` y ejecutar el primer `git push`.

## 6. Repo remoto con README, licencia u otro commit inicial

Si GitHub ya contiene un README, `.gitignore` o licencia, **no es un repo remoto vacío**: tiene al menos un commit. La forma recomendada de evitar historiales incompatibles es clonar primero y copiar dentro los archivos del proyecto:

```bash
git clone https://github.com/MI_USUARIO/MI_REPO.git
cd MI_REPO
```

Copia el código a esta carpeta clonada, revisa los cambios y súbelos:

```bash
git status --short
git add src README.md .gitignore
git diff --cached
git commit -m "Añade el código del proyecto"
git push
```

Si ya tienes el código en otra carpeta, copia únicamente los archivos necesarios; no copies la carpeta `.git` del otro proyecto.

### Si ya inicializaste el código local y ambos historiales son independientes

Puede ocurrir que tanto la carpeta local como GitHub tengan commits iniciales distintos. Primero descarga y revisa el estado:

```bash
git remote add origin https://github.com/MI_USUARIO/MI_REPO.git
git fetch origin
git log --oneline --graph --all
```

Si Git indica que los historiales no comparten un ancestro, puedes unirlos explícitamente:

```bash
git pull origin main --allow-unrelated-histories
```

Si aparecen conflictos, edita los archivos marcados, elimina los marcadores `<<<<<<<`, `=======` y `>>>>>>>`, y después termina la integración:

```bash
git add ARCHIVO_RESUELTO
git commit
git push -u origin main
```

No uses `git push --force` para resolver un rechazo: puede borrar commits remotos. Si no estás seguro de qué historial conservar, detente y revisa `git log --graph --all` antes de continuar.

## 7. Clonar un proyecto existente

Para descargar un repositorio a una carpeta nueva:

```bash
git clone https://github.com/MI_USUARIO/MI_REPO.git
cd MI_REPO
```

Para clonar con SSH:

```bash
git clone git@github.com:MI_USUARIO/MI_REPO.git
```

`git clone` configura `origin` automáticamente. No ejecutes `git init` dentro de la carpeta clonada.

## 8. Flujo habitual para actualizar el proyecto

Antes de editar, trae los cambios publicados por otras personas:

```bash
git status
git pull --rebase
```

Después de editar, revisa y guarda tus cambios:

```bash
git status --short
git diff
git add ARCHIVO1 ARCHIVO2
git diff --cached
git commit -m "Describe brevemente el cambio"
git push
```

Puedes usar `git add .` para preparar todos los archivos no ignorados, pero revisa siempre `git status` y `git diff --cached` antes de confirmar el commit.

Si `git pull --rebase` indica que hay cambios locales sin guardar, no los descartes. Puedes confirmarlos en un commit o guardarlos temporalmente:

```bash
git stash push -m "Cambios en curso"
git pull --rebase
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
git switch main
git pull --rebase
git switch -c feature/nombre-del-cambio
```

Confirma tus cambios y publica la rama:

```bash
git add ARCHIVOS
git commit -m "Describe el cambio"
git push -u origin feature/nombre-del-cambio
```

En GitHub, abre un **Pull request** desde esa rama hacia `main`. Tras revisar y fusionar el pull request:

```bash
git switch main
git pull --rebase
git branch -d feature/nombre-del-cambio
```

## 10. Actualizar la URL del remoto

Consulta los remotos configurados:

```bash
git remote -v
```

Cambia la URL de `origin` entre HTTPS y SSH, o si el repositorio se movió:

```bash
git remote set-url origin git@github.com:MI_USUARIO/MI_REPO.git
```

Verifica el cambio:

```bash
git remote -v
```

## 11. Ignorar archivos y proteger secretos

Añade un `.gitignore` en la raíz del proyecto **antes** de hacer `git add`. Ejemplo para un proyecto Java:

```gitignore
*.class
bin/
target/
.idea/
.vscode/*
!.vscode/settings.json
.env
.DS_Store
```

Adapta las reglas a tu proyecto; no ignores archivos de configuración que sí necesites compartir.

No subas contraseñas, tokens, claves privadas, archivos `.env` con credenciales, datos personales ni dependencias descargadas innecesarias. Si un secreto ya se publicó, borrarlo en un commit posterior no basta: revócalo o cámbialo inmediatamente y trata el valor anterior como comprometido.

Si un archivo ya está bajo seguimiento, añadirlo al `.gitignore` no lo quita del repositorio. Para dejar de seguirlo sin borrarlo de tu carpeta:

```bash
git rm --cached RUTA_DEL_ARCHIVO
git commit -m "Deja de versionar archivo local"
git push
```

## 12. Publicar una etiqueta de versión

Para marcar una versión:

```bash
git tag -a v1.0.0 -m "Versión 1.0.0"
git push origin v1.0.0
```

## 13. Comandos de diagnóstico útiles

```bash
git status --short --branch
git branch --show-current
git remote -v
git log --oneline --graph --decorate -10
git diff
git diff --cached
```

- **`rejected` o `non-fast-forward`**: el remoto tiene commits que aún no tienes. Ejecuta `git pull --rebase`, resuelve conflictos si los hay y vuelve a intentar `git push`.
- **`Authentication failed`**: revisa `gh auth status` o la configuración de la clave SSH.
- **`remote origin already exists`**: consulta `git remote -v`; usa `git remote set-url` si necesitas cambiar el remoto.
- **`src refspec main does not match any`**: todavía no hay un commit local o tu rama tiene otro nombre. Comprueba `git status` y `git branch --show-current`.
- **Cambios que no aparecen**: comprueba que no estén ignorados con `git status --ignored --short` y revisa el `.gitignore`.
