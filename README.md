# 🏰 Hogwarts Java Project

Proyecto académico desarrollado en **Java** como parte del ciclo **DAM (Desarrollo de Aplicaciones Multiplataforma)**.  
El objetivo es construir una aplicación tipo **CRUD** conectada a **MySQL**, siguiendo una arquitectura **MVC**, que más adelante evolucionará a una interfaz gráfica con **Swing**.

---

## ✨ Descripción del proyecto

La aplicación gestiona un pequeño universo inspirado en *Harry Potter*, con las siguientes entidades:

- 🧙 Wizard (magos)
- 🪄 Wand (varitas)
- 🏠 House (casas)

Actualmente, la aplicación funciona por **consola**, permitiendo realizar operaciones CRUD completas sobre los magos.

---

## 🧱 Arquitectura del proyecto (MVC)

El proyecto sigue el patrón **MVC (Model – View – Controller)**:

### 📦 Models
Clases que representan las entidades del dominio:
- `Wizard`
- `Wand`
- `House`

Incluyen atributos, constructores, getters/setters y `toString()`.

---

### 🗄️ DAO (Data Access Object)
Clases responsables de la comunicación con la base de datos:
- `WizardDAO`
- `WandDAO`
- `HouseDAO`

Contienen exclusivamente lógica SQL:
- `INSERT`
- `SELECT`
- `UPDATE`
- `DELETE`

---

### 🧠 Controllers
Clases intermediarias entre la vista y los DAO:
- `WizardController`

Se encargan de:
- Validar datos
- Gestionar excepciones
- Aplicar reglas de negocio
- Llamar
