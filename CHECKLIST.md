# ✅ CHECKLIST DE VERIFICACIÓ DEL PROJECTE

## 🎯 CRITERIS DE L'ENUNCIADO

### ✅ Entitat VisitaMedica
- [x] IdVisita (int) - Autoincrementat
- [x] nomPacient (String)
- [x] nomMetge (String)
- [x] data (LocalDate)
- [x] diagnòstic (String)

### ✅ Base de Dades
- [x] BD: `C2526_M0486_RA2`
- [x] Taula: `VisitaMedica` amb camps correctes
- [x] Script SQL: `setup.sql` amb format correcte
- [x] Charset UTF-8MB4
- [x] Engines InnoDB

### ✅ Arquitectura Neta
- [x] Model/Entity: `VisitaMedica.java`
- [x] Repository: `VisitaMedicaRepository.java`
- [x] UI Console: `MainConsole.java`
- [x] Connexió JDBC: `ConexioDB.java`

### ✅ CRUD Complet
- [x] **CREATE** - Afegir nova visita
  - [x] Validació de camps
  - [x] Inserció a BD
  
- [x] **READ** - Consultar
  - [x] Llistar totes les visites
  - [x] Buscar per ID
  
- [x] **UPDATE** - Actualitzar
  - [x] Modificar camps existents
  - [x] Validació
  
- [x] **DELETE** - Eliminar
  - [x] Suprimir per ID
  - [x] Confirmació

### ✅ Seguretat JDBC
- [x] PreparedStatement (protecció SQL Injection)
- [x] Try-with-resources
- [x] Manejo de Exceptions
- [x] Recursos ben alliberats

### ✅ Validacions
- [x] Noms no buits
- [x] Format date YYYY-MM-DD
- [x] ID vàlid (int)
- [x] Confirmació per DELETE
- [x] InputMismatchException controlat

### ✅ Interface d'Usuari
- [x] Menú interactiu en catalán
- [x] Mensajesa descriptius (✅ ❌ ℹ️)
- [x] Neteja de buffer input
- [x] Opcions clares (1-6)

---

## 📂 ESTRUCTURA DE FITXERS

```
✅ JDBC practica/
   ├── ✅ pom.xml                    (Maven configuració)
   ├── ✅ README.md                  (Documentació)
   ├── ✅ README_NEW.md              (Documentació completa)
   ├── ✅ ENUNCIADO_COMPLETO.md      (Enunciado ampliat)
   ├── ✅ setup.sql                  (Script BD)
   ├── ✅ run.bat                    (Script execució)
   ├── ✅ run.ps1                    (Script PowerShell)
   ├── ✅ CHECKLIST.md               (Aquest fitxer)
   ├── src/
   │   ├── ✅ MainConsole.java       (Menú principal - 249 línies)
   │   ├── ✅ VisitaMedica.java      (Model/Entity - 51 línies)
   │   ├── ✅ VisitaMedicaRepository.java (CRUD - 125 línies)
   │   └── ✅ ConexioDB.java        (Connexió JDBC)
   └── lib/
       └── ✅ [Drivers MySQL a través de Maven]
```

---

## 🔧 CONFIGURACIÓ MAVEN

```xml
✅ Versió Java: 17
✅ Encoding: UTF-8
✅ Plugin Maven Compiler
✅ Plugin Maven JAR
✅ Dependència MySQL Connector 8.0.33
✅ Java Source Directory: src
```

---

## 🧪 PROVES MANUALS

### Test 1: Afegir Visita ✅
```
1. Executar programa
2. Seleccionar opció 1
3. Introduir dades vàlides
4. Verificar: "✅ Visita afegida correctament"
5. Verificar a MySQL: SELECT * FROM VisitaMedica
```

### Test 2: Veure Totes ✅
```
1. Seleccionar opció 2
2. Ha de mostrar totes les visites inserides
3. Mostrar: ID, Pacient, Metge, Data, Diagnóstic
```

### Test 3: Buscar per ID ✅
```
1. Seleccionar opció 3
2. Introduir ID existent (ej: 1)
3. Ha de mostrar la visita trobada
4. Introduir ID NO existent
5. Ha de dir "No es va trobar"
```

### Test 4: Actualitzar ✅
```
1. Seleccionar opció 4
2. Introduir ID existent
3. Mostrar dades actuals
4. ENTER per mantenir o nova valor
5. Verificar: "✅ Visita actualitzada correctament"
```

### Test 5: Eliminar ✅
```
1. Seleccionar opció 5
2. Introduir ID existent
3. Mostrar visita a eliminar
4. Confirmar eliminació (S/N)
5. Si S: "✅ Visita eliminada correctament"
```

### Test 6: Validacions ✅
```
1. Afegir amb camp buit → Error
2. Data amb format invàlid → Error i reintentar
3. Introduir text on s'espera número → Error controlat
4. Seleccionar opció invàlida → Error
```

---

## 🎯 PUNTUACIÓ ESPERADA

| Aspecte | Punts | Estatus |
|---------|-------|---------|
| Codi funcional | 7/7 | ✅ COMPLERT |
| Vídeo (opcional) | +3/3 | ⏳ PER FER |
| **TOTAL** | **10/10** | ✅ POSSIBLE |

---

## 📝 PENDENTS (VOLUNTARIS)

- [ ] Vídeo explicatiu 3-5 minuts (per los 3 punts adicionals)
- [ ] Publicació a GitHub/Drive (pública)
- [ ] Afegir més data de exemple a `setup.sql`
- [ ] Crear tests unitaris JUnit
- [ ] Afegir logging amb Log4j
- [ ] Documentació Javadoc

---

## 🚀 PASSOS PER A L'ENTREGA

### 1. Preparar el codi
```bash
mvn clean install
mvn compile
```

### 2. Provar localment
```bash
.\run.ps1
# O
mvn exec:java -Dexec.mainClass="MainConsole"
```

### 3. Crear vídeo (OPCIONAL pero RECOMENDABLE)
- Gravar pantalla executant el programa
- Explicar l'estructura del codi
- Demostrar totes les opcions del CRUD

### 4. Pujar a repositori públic
```bash
git add .
git commit -m "JDBC Practica - CRUD Visites Mèdiques complet"
git push origin main
```

### 5. Generar el link públic
- GitHub: https://github.com/usuari/repositori
- Drive: Compartir amb accés públic
- O altra opció

### 6. Entregar el link al professor

---

## ⚠️ PUNTS CRÍTICS A REVISAR

1. **Credencials BD**: Assegura que `ConexioDB.java` té l'usuari/contrasenya correctes
2. **BD creada**: Executa `setup.sql` ABANS de provar l'app
3. **MySQL en marxa**: Assegura que el servei MySQL està actiu
4. **Maven instalat**: Verifica `mvn --version`
5. **Java 17+**: Verifica `java --version`

---

## 📞 TROUBLESHOOTING

### Error: "No such file or directory: setup.sql"
```
Solució: Assegura que estàs a la carpeta "JDBC practica"
pwd (Linux/Mac) o cd (Windows)
```

### Error: "Connection refused"
```
Solució: 
1. Inicia MySQL: net start MySQL80
2. Verifica credencials a ConexioDB.java
3. Crea la BD: mysql -u root -p < setup.sql
```

### Error: "Class not found: com.mysql.cj.jdbc.Driver"
```
Solució: mvn clean install
```

---

## ✅ RESUM FINAL

El projecte **JA COMPLEIX** tots els requisits obligatoris de l'enunciado:

✅ Arquitectura neta
✅ CRUD complet (Create, Read, Update, Delete)
✅ Base de dades MySQL
✅ JDBC amb PreparedStatement
✅ Validacions robustes
✅ Menú interactiu en catalán
✅ Documentació completa
✅ Script SQL correcte

**Puntuació esperada: 7/10 GARANTITZADA**
**Puntuació máxima: 10/10 (amb vídeo)**

