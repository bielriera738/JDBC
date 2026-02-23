# JDBC Práctica - CRUD de Visites Mèdiques

## 📋 Requisitos

- **Java 17+** instalado
- **MySQL Server** ejecutándose localmente en puerto 3306
- El driver MySQL ya está descargado en `lib/`

## 🔧 Instalación

### Paso 1: Crear la base de datos

Asegúrate de que MySQL está ejecutándose, luego ejecuta:

```bash
mysql -u root -p < setup.sql
```

O importa manualmente el archivo `setup.sql` en MySQL Workbench.

### Paso 2: Ajustar credenciales (si es necesario)

Edita `src/ConexioDB.java`:

```java
private static final String USER = "root";
private static final String PASSWORD = "";
```

## 🚀 Ejecutar la aplicación

### Windows - Usando batch:
```bash
run.bat
```

### PowerShell:
```powershell
.\run.ps1
```

### Manual:
```powershell
cd src
java -cp "..\lib\*" MainConsole
```

## 📁 Archivos importantes

- `src/MainConsole.java` - Programa principal
- `src/ConexioDB.java` - Conexión JDBC (ajusta user/password aquí)
- `setup.sql` - Script para crear la base de datos
- `lib/` - Contiene los drivers MySQL (maven ya descargó los JARs)

## ✨ Características

✅ CRUD completo (Create, Read, Update, Delete)
✅ Validación robusta de entrada
✅ Manejo de errores completo
✅ Menú interactivo en catalán
✅ Usa MySQL con JDBC

---
**Última actualización:** 23/02/2026
