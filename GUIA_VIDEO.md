# 🎬 GUIA PER GRABAR EL VÍDEO EXPLICATIU

## 📹 Informació del Vídeo

- **Durada:** 3-5 minuts
- **Format:** MP4 o similar (YouTube-compatible)
- **Resolució:** Mínimo 1080p (1920x1080)
- **Audio:** Clar i sense soroll de fons
- **Idioma:** Català (recomendable)

---

## 🎯 ESTRUCTURA RECOMANADA DEL VÍDEO

### Part 1: Introducció (30 segons)
```
"Hola, sóc [TU NOM] i aquesat és el meu projecte de JDBC.
He creat una aplicació de consola que gestiona visites mèdiques
usant la base de dades MySQL i arquitectura neta."
```

### Part 2: Explicació de l'Arquitectura (1:00 minuto)
Mostrar els fitxers i explicar:

1. **VisitaMedica.java** (Model)
   - "Aquesta és la classe que representa una visita mèdica"
   - Mostrar els camps: IdVisita, nomPacient, nomMetge, data, diagnostic
   - Mostrar getters/setters

2. **VisitaMedicaRepository.java** (CRUD)
   - "Aquí tenim la lògica de la base de dades"
   - Mostrar mètodes: crear(), obtenirTotes(), buscarPerID(), actualitzar(), eliminar()

3. **ConexioDB.java** (Connexió)
   - "Aquesta classe connecta amb MySQL"

4. **MainConsole.java** (UI)
   - "Aquesta és la interfície d'usuari"

### Part 3: Demostració de l'Execució (2:00-3:00 minutos)

**3a. Inici del programa:**
```
Executar: .\run.ps1 o mvn exec:java -Dexec.mainClass="MainConsole"
Mostrar menú: 6 opcions del CRUD
```

**3b. Provar CREATE (Afegir Visita):**
```
1. Seleccionar "1. Afegir Visita"
2. Introduir dades d'exemple:
   - Nom pacient: "Biel Garcia"
   - Nom metge: "Dr. Josep Martín"
   - Data: "2026-02-23"
   - Diagnóstic: "Grip"
3. Mostrar mensaje: "✅ Visita afegida correctament"
```

**3c. Provar READ (Veure totes):**
```
1. Seleccionar "2. Veure totes les visites"
2. Mostrar el llistat amb la visita afegida
3. Explicar: "Aquí veiem totes les visites de la BD"
```

**3d. Provar READ (Buscar per ID):**
```
1. Seleccionar "3. Buscar visita per ID"
2. Introduir ID: "1"
3. Mostrar la visita trobada
```

**3e. Provar UPDATE (Actualitzar):**
```
1. Seleccionar "4. Actualitzar Visita"
2. Introduir ID: "1"
3. Mostrar dades actuals
4. Actualitzar algun camp (ej: diagnóstic)
5. Mostrar: "✅ Visita actualitzada correctament"
6. Veure els canvis seleccionant "2. Veure totes"
```

**3f. Provar DELETE (Eliminar):**
```
1. Afegir una nova visita (per demostrar delete)
   - Opció 1: Afegir visita de test
2. Seleccionar "5. Eliminar Visita"
3. Introduir ID: (de la visita de test)
4. Mostrar visita a eliminar
5. Confirmar: "S"
6. Mostrar: "✅ Visita eliminada correctament"
```

### Part 4: Explicació de Seguretat (30 segons)
```
"El codi usa PreparedStatement per protegir-se contra SQL Injection,
validacions robustes de entrada, i manejo correcte d'excepcions.
Toto els recursos es tanquen automàticament amb try-with-resources."
```

### Part 5: Tancament (30 segons)
```
Seleccionar "6. Sortir"
"Gràcies per veure el vídeo. Qualsevol pregunta sobre el codi,
podeu mirar el README.md que inclou tota la documentació necessària."
```

---

## 🛠️ EINES PER GRABAR

### Opció 1: OBS Studio (RECOMENDADA - GRATUITA)
1. Descarregar: https://obsproject.com/
2. Crear nova escena
3. Afegir font de pantalla (Screen Capture)
4. Afegir audio del micròfon
5. Pujar a YouTube

### Opció 2: Camtasia
- Gratuïta pel primer mes
- Fàcil d'usar
- Bona qualitat

### Opció 3: ShareX
- Gratuïta
- Senzilla
- Bona per gravacions curtes

### Opció 4: Windows 10/11 Xbox Game Bar
```
Prémer: Windows + G
Clic a "Grabar"
Executar el programa
```

---

## 📝 GUIÓ COMPLET

```
[0:00-0:30] INTRODUCCIÓ

"Hola, sóc [NOM] i aquest és el meu projecte JDBC.
He desenvolupat una aplicació de consola que gestiona visites mèdiques
seguint una arquitectura neta avec MySQL com a base de dades."

---

[0:30-1:30] ARQUITECTURA

"El projecte està estructurat en quatre components principals:

1. VisitaMedica.java - La classe model que representa una visita

   [MOSTRAR FITXER]
   
   Tenim aquests camps:
   - IdVisita (int): identificador únic
   - nomPacient (String): nom del pacient
   - nomMetge (String): nom del metge responsable
   - data (LocalDate): quan va ser la visita
   - diagnostic (String): el diagnóstic

2. VisitaMedicaRepository.java - La capa de dades
   
   [MOSTRAR FITXER]
   
   Aquí tenim les operacions CRUD:
   - crear(): inserir nova visita
   - obtenirTotes(): recuperar totes
   - obtenirPerID(): buscar una específica
   - actualitzar(): modificar dades
   - eliminar(): esborrar una visita

3. ConexioDB.java - Gestioner de connexió
   
   [MOSTRAR FITXER]
   
   Gestiona la connexió a MySQL amb les credencials necessàries

4. MainConsole.java - Interface d'usuari
   
   [MOSTRAR FITXER]
   
   Presenta un menú interactiu al usuari per a totes les accions"

---

[1:30-4:30] DEMOSTRACIÓ

[1:30-1:45] INICI

"Ara executem l'aplicació amb PowerShell:"

mvn exec:java -Dexec.mainClass="MainConsole"

[MOSTRAR MENÚ]

"Com veim, la interfície ofereix 6 opcions:
1. Afegir una nova visita
2. Veure totes les visites
3. Buscar una visita per ID
4. Actualitzar una visita existent
5. Eliminar una visita
6. Sortir del programa"

---

[1:45-2:15] CREATE

"Primer, afegim una nova visita. Selecciono opció 1."

[ESCRIBIR DADES]
Pacient: Biel Garcia
Metge: Dr. Josep Martín
Data: 2026-02-23
Diagnóstic: Inflamació de garganta

"Com veim, la visita s'ha guardat correctament."

---

[2:15-2:30] READ (ALL)

"Ara veiem totes les visites amb l'opció 2."

"Aquí tenim la visita que acabem de crear, amb tots els seus datos."

---

[2:30-2:45] READ (BY ID)

"L'opció 3 permet buscar una visita específica per ID."

ID: 1

"Veiem la visita amb ID 1, que es la que acabem de crear."

---

[2:45-3:15] UPDATE

"L'opció 4 permet actualitzar dades d'una visita.
Suposa que el diagnóstic s'ha corregit."

ID: 1

[MOSTRAR DADES ACTUALS]

"Em permet mantenir o canviar cada camp.
Voy a actualitzar el diagnóstico a 'Grip amb tos'."

"La visita s'ha actualitzat correctament.
Si verifico amb l'opció 2, veig que el diagnóstico ha canviat."

---

[3:15-3:45] DELETE

"L'opció 5 permet eliminar una visita.
Primer, crearè una visita de test para demostrar-ho."

1
Joan Test
Dr. Test
2026-02-23
Visita de prova per eliminar

"Ara tenim dues visites. Selecciono l'opció 5 pour eliminar-ne una."

5
2

"Em demana confirmació. Digo S per confirmara'l."

"La visita s'ha eliminat. Si faig l'opció 2, veig que només queda una."

---

[3:45-4:15] SEGURETAT

"Un punt important del codi és la seguretat.

[MOSTRAR VisitaMedicaRepository.java]

Usem PreparedStatement per a protegir-nos contra SQL Injection.
En lloc de concatenar strings, usem ? com placeholders i després
settem els paràmetres de forma segura.

[MOSTRAR ConexioDB.java]

Els recursos es gestionen amb try-with-resources,
garantint que les connexions es tanquen sempre,
inclus si hai errors.

[MOSTRAR MainConsole.java]

Tenim validacions robustes:
- Camps no poden estar buits
- Les dates s'han de validar
- Demanamos confirmació pels eliminar crítiques"

---

[4:15-5:00] TANCAMENT

"Sortim del programa amb l'opció 6."

"En resum, he desenvolupat una aplicació que:

✅ Segueix arquitectura neta
✅ Implementa CRUD complet
✅ Usa JDBC de forma segura
✅ Té validacions robustes
✅ Ofereix una interfície clara en catalán
✅ Está plenament documentada

Qualsevol pregunta sobre el codi,
podeu consultar el README.md que inclou tota la documentació.

Gràcies per veure."
```

---

## 🚀 PASOS PER PUBLICAR

### Opció A: YouTube (RECOMANADA)
```
1. Crear compte YouTube (si no en tenim)
2. Anar a YouTube Studio
3. Clic "Crear" > "Pujar vídeo"
4. Seleccionar el fitxer MP4
5. Afegir títol: "JDBC Practica - CRUD Visites Mèdiques"
6. Descripció: [Afegir link a GitHub/Drive]
7. Privacitat: "No listado" o "Público"
8. Clic "Publicar"
9. Copiar el link: https://youtu.be/xxxxxxxxxxxx
```

### Opció B: Google Drive
```
1. Anar a Google Drive
2. Pujar el vídeo MP4
3. Clic dret > "Compartir"
4. "Cambiar a cualquiera que tenga el enlace"
5. Cambiar permiso a "Viewer"
6. Copiar el link
```

---

## 📋 CHECKLIST PER GRABAR

- [ ] Programa testejat i funcionant correctament
- [ ] Micròfon provat i funcionant bé
- [ ] Descarregada una eina d'enregistrament
- [ ] Guió preparat i repassat
- [ ] Pantalla amb resolució 1080p
- [ ] Sense notificacions que podin quedar registrades
- [ ] Gravat en 1 o 2 intents (máxim)
- [ ] Vídeo editat i revisat
- [ ] Vídeo publicat en plataforma pública

---

## ⏱️ TEMPS RECOMANAT

- Introducció: 30 segons
- Arquitectura: 1 minuto
- Demostració: 2-3 minutos
- Seguretat: 30 segons
- Tancament: 30 segons
- **TOTAL: 4-5 minutos**

---

## 💡 CONSELLS

✅ Parla clar i no molt depressa
✅ Explica mentre fas, no després
✅ Mostrar els fitxers per consolar (IDE)
✅ Executar l'aplicació a pantalla sencera
✅ Fer proves senzilles i comprensibles
✅ Si cometes un error, continua (era normal)
✅ No incluir pauses llargues
✅ Usa títols o transicions si és possible

---

## 🎁 PUNTS ADICIONALS

El vídeo **SUMA 3 PUNTS** a la nota si:
- ✅ Té entre 3-5 minutos
- ✅ Es veu la pantalla clara
- ✅ S'explica bé el codi i la seva execució
- ✅ Ho gaba la persona que ha desenvolupat
- ✅ En idioma comprensible (català/castellà)
- ✅ Link públic on el professor ho pugilxi obrir

---

**AMB AQUEST VÍDEO POTS ARRIBA A 10/10! 🎯**

