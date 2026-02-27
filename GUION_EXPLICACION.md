# 📝 GUION DE EXPLICACIÓN - PRÁCTICA JDBC

## ⏱️ DURACIÓN TOTAL: 5-7 minutos

---

## 🎯 PARTE 1: PRESENTACIÓN (30-45 segundos)

### Introducción
```
"Hola, soy [TU NOMBRE]. Les presento mi práctica de JDBC: 
una aplicación completa de gestión de visitas médicas en MySQL.

Este proyecto demuestra un CRUD (Create, Read, Update, Delete) 
implementado siguiendo una arquitectura limpia con patrones 
profesionales de desarrollo Java."
```

**Puntos a enfatizar:**
- Qué es JDBC (Java Database Connectivity)
- Propósito del proyecto: gesionar visitas médicas
- Arquitectura de capas utilizada

---

## 📐 PARTE 2: ARQUITECTURA Y ESTRUCTURA (1:30-2:00 minutos)

### 2.1 Mostrar la estructura del proyecto

**En pantalla:**
```
Archivos principales:
- VisitaMedica.java          → Modelo de datos
- ConexioDB.java            → Conexión a la BD
- VisitaMedicaRepository.java → Lógica CRUD
- MainConsole.java          → Interfaz de usuario
```

### 2.2 Explicar cada capa

#### **Capa Model: VisitaMedica.java** (20-30 seg)
```
"Esta clase representa una visita médica con estos atributos:
- ID: identificador único
- Nombre Paciente: quién es paciente
- Nombre Médico: médico que atiende
- Fecha: cuándo fue la visita
- Diagnóstico: resultado de la evaluación

Incluye constructores sobrecargados para flexibilidad
y getters/setters para acceder a los datos."
```

**Mostrar en código:**
- Constructor vacío
- Constructor completo
- Constructor sin ID (para nuevas visitas)

#### **Capa Acceso a Datos: ConexioDB.java** (20-30 seg)
```
"Esta clase gestiona la conexión a MySQL.
Centraliza las credenciales en un único lugar:

- URL: jdbc:mysql://localhost:3306/C2526_M0486_RA2
- Usuario: root
- Contraseña: root

Usa DriverManager para obtener conexiones reutilizables."
```

**Mostrar en código:**
```java
public static Connection getConnection() throws SQLException {
    return DriverManager.getConnection(URL, USER, PASSWORD);
}
```

#### **Capa Repositorio: VisitaMedicaRepository.java** (45-60 seg)
```
"El repositorio es el 'guardia' de la base de datos.
Contiene TODOS los métodos para manipular visitas:

1️⃣ CREATE - crear(): Inserta nuevas visitas
2️⃣ READ   - obtenirTodas(): Listar todas las visitas
3️⃣ READ   - buscarPorId(): Buscar una visita específica
4️⃣ UPDATE - actualizar(): Modificar datos existentes
5️⃣ DELETE - eliminar(): Borrar une visita

Cada método usa PreparedStatement para seguridad
contra SQL Injection y maneja excepciones apropiadamente."
```

**Puntos clave a destacar:**
- Try-with-resources: cierre automático de conexiones
- PreparedStatement: parámetros seguros (?)
- Manejo de excepciones
- Validaciones

#### **Capa Presentación: MainConsole.java** (20-30 seg)
```
"Esta es la interfaz de usuario en consola.
Presenta un menú con 6 opciones y valida todas las entradas.

El usuario puede:
1. Agregar visita
2. Ver todas las visitas
3. Buscar por ID
4. Actualizar visita
5. Eliminar visita
6. Salir

Incluye validación de fechas y manejo de errores."
```

---

## 🚀 PARTE 3: DEMOSTRACIÓN FUNCIONAL (2:30-3:30 minutos)

### 3.1 Iniciación de la aplicación (15 seg)

**Acción:**
```powershell
.\run.ps1
# O manualmente:
# mvn compile exec:java -Dexec.mainClass="MainConsole"
```

**Resultado esperado:**
```
╔═════════════════════════════════════╗
║     CRUD VISITES MÈDIQUES          ║
╠═════════════════════════════════════╣
║ 1. Afegir Visita                    ║
║ 2. Veure totes les visites          ║
║ 3. Buscar visita per ID             ║
║ 4. Actualitzar Visita               ║
║ 5. Eliminar Visita                  ║
║ 6. Sortir                           ║
╚═════════════════════════════════════╝
```

### 3.2 CREATE - Agregar Visita (45 seg)

**Narración:**
```
"Primero, vamos a agregar una nueva visita médica.
Selecciono la opción 1 y rellenaremos los datos de ejemplo."
```

**Acciones:**
```
Opción: 1
Nom pacient: Joan Martinez García
Nom metge: Dra. Maria Lopez
Data (yyyy-MM-dd): 2026-02-27
Diagnóstic: Grip estacional
```

**Resultado esperado:**
```
✅ Visita afegida correctament!
```

---

### 3.3 READ - Listar Todas (30 seg)

**Narración:**
```
"Ahora vemos TODAS las visitas almacenadas en la BD.
Esta es la operación READ más simple."
```

**Acciones:**
```
Opción: 2
```

**Resultado esperado:**
```
┌─────────────────────────────────────────────┐
│         TOTES LES VISITES MÈDIQUES          │
└─────────────────────────────────────────────┘

ID | Pacient  | Doctor  | Data      | Diagnóstico
1  | Joan M.  | Dra.    | 2026-02-27| Grip
```

---

### 3.4 READ - Buscar por ID (30 seg)

**Narración:**
```
"También podemos buscar una visita específica por su ID.
Esto es útil cuando necesitamos información de UN paciente."
```

**Acciones:**
```
Opción: 3
ID a buscar: 1
```

**Resultado esperado:**
```
VISITA ENCONTRADA:
- ID: 1
- Pacient: Joan Martinez García
- Metge: Dra. Maria Lopez
- Data: 2026-02-27
- Diagnóstic: Grip estacional
```

---

### 3.5 UPDATE - Actualizar (45 seg)

**Narración:**
```
"Imagine que el diagnóstico fue incorrecto.
Vamos a actualizar la visita con información correcta."
```

**Acciones:**
```
Opción: 4
ID a actualizar: 1

Dades actuals:
- ID: 1
- Pacient: Joan Martinez García
- Metge: Dra. Maria Lopez
- Data: 2026-02-27
- Diagnóstic: Grip estacional

¿Qué camps vols actualitzar?
Nom pacient (actual: Joan Martinez García): [Presionamos Enter]
Nom metge (actual: Dra. Maria Lopez): [Presionamos Enter]
Diagnóstic (actual: Grip estacional): Faringitis
```

**Resultado esperado:**
```
✅ Visita actualitzada correctament!
```

**Validación:**
- Seleccionar opción 2 (Ver todas) para confirmar el cambio

---

### 3.6 DELETE - Eliminar (45 seg)

**Narración:**
```
"Finalmente, demostremos la eliminación.
Primero agregamos una visita de prueba y luego la eliminamos."
```

**Acciones - Paso 1: Agregar nueva**
```
Opción: 1
Nom pacient: Test Pacient
Nom metge: Dr. Test
Data: 2026-02-27
Diagnóstic: Test diagnóstico
```

**Acciones - Paso 2: Eliminar**
```
Opción: 5
ID a eliminar: 2

VISITA A ELIMINAR:
- ID: 2
- Pacient: Test Pacient
- Metge: Dr. Test
- Data: 2026-02-27
- Diagnóstic: Test diagnóstico

¿Estàs segur que vols eliminar aquesta visita? (S/N): S
```

**Resultado esperado:**
```
✅ Visita eliminada correctament!
```

**Validación:**
- Opción 2 para confirmar que la visita ya no existe

---

## 🔒 PARTE 4: CARACTERÍSTICAS DE SEGURIDAD (45-60 seg)

### 4.1 PreparedStatement

```
"El código utiliza PreparedStatement en lugar de Statement.
¿Por qué es importante?

❌ VULNERABLE (Statement):
  String query = "SELECT * FROM visitas WHERE id = " + id;

✅ SEGURO (PreparedStatement):
  String query = "SELECT * FROM visitas WHERE id = ?";
  ps.setInt(1, id);

Esto previene SQL Injection ataques."
```

### 4.2 Try-With-Resources

```
"Los recursos de BD (conexiones, statements, resultados)
se cierran automáticamente:

try (Connection conn = ConexioDB.getConnection();
     PreparedStatement ps = conn.prepareStatement(sql)) {
    // Usa los recursos
} // Se cierran automáticamente, sin necesidad de .close()
```

### 4.3 Validaciones

```
"Validamos todas las entradas del usuario:

✅ Fechas: Usa LocalDate y DateTimeFormatter
✅ Longitud: Validamos que los campos no estén vacíos
✅ Números: Convertimos con try-catch
✅ Excepciones: Capturamos y mostramos mensajes claros"
```

---

## 📚 PARTE 5: CONCLUSIONES (30 seg)

```
"Con esta práctica hemos aprendido:

1. JDBC: Cómo conectar Java con bases de datos
2. CRUD: Las cuatro operaciones fundamentales
3. Arquitectura: Separación de responsabilidades en capas
4. Seguridad: PreparedStatement y validaciones
5. Buenas prácticas: Manejo de recursos y excepciones

Esta es la base para aplicaciones más complejas
con bases de datos en Java profesional."
```

---

## 🎬 GUION TÉCNICO PARA GRABAR

### Antes de grabar:
- [ ] Probar que la BD está creada y accesible
- [ ] Tener datos de prueba preparados
- [ ] Crear un script de prueba (SQL con inserts de ejemplo)
- [ ] Que la consola sea legible (tamaño de fuente adecuado)
- [ ] Audio claro, sin ruidos de fondo

### Durante la grabación:
- [ ] Hablar claro y a ritmo moderado
- [ ] Hacer pausas entre secciones
- [ ] Mostrar el código mientras lo explicas
- [ ] Ejecutar cada operación CRUD
- [ ] Destacar puntos de seguridad

### Después de grabar:
- [ ] Revisar la grabación
- [ ] Crear puntos de capítulo (timestamps)
- [ ] Editar si es necesario
- [ ] Compartir con enlace o archivo

---

## 🎯 PUNTOS CLAVE A RECORDAR

| Concepto | Explicación |
|----------|------------|
| **JDBC** | Tecnología Java para conectar con BD |
| **Driver MySQL** | Software que permite JDBC acceder a MySQL |
| **CRUD** | Create, Read, Update, Delete (4 ops fundamentales) |
| **PreparedStatement** | Forma segura de ejecutar SQL |
| **DAO/Repository** | Patrón para separar acceso a datos |
| **Try-With-Resources** | Cierre automático de recursos |
| **LocalDate** | Tipo Java para fechas (seguro) |

---

## ⏰ RESUMEN DE TIEMPOS

| Sección | Duración |
|---------|----------|
| Presentación | 0:30 |
| Arquitectura | 2:00 |
| Demostración CRUD | 3:00 |
| Seguridad | 0:45 |
| Conclusiones | 0:30 |
| **TOTAL** | **~7:00 minutos** |

---

**Última actualización:** 27/02/2026
