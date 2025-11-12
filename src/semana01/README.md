# ✅ Actividad 1: Identificación de Objetos

A continuación, se presentan cinco objetos reales pertenecientes al dominio **Movilidad Plus**, con sus respectivos atributos y métodos.

---

## 🧍 Objeto 1: Paciente

**¿Qué es?**  
Persona que asiste a la clínica para recibir atención ortopédica o de rehabilitación.

**Características:**
- idPaciente
- nombre
- edad
- tipoLesión
- teléfono

**Comportamientos:**
- registrar()
- solicitarCita()
- actualizarDatos()

---

## 👨‍⚕️ Objeto 2: Ortopedista

**¿Qué es?**  
Médico especializado en diagnosticar y tratar lesiones óseas o musculares.

**Características:**
- idOrtopedista
- nombre
- especialidad
- horarioAtención

**Comportamientos:**
- diagnosticar()
- prescribirTratamiento()
- realizarCirugía()

---

## 🏥 Objeto 3: Cita Ortopédica

**¿Qué es?**  
Consulta médica programada entre el paciente y el ortopedista.

**Características:**
- códigoCita
- fecha
- paciente
- ortopedista
- diagnóstico
- tratamiento

**Comportamientos:**
- agendar()
- consultar()
- facturar()

---

## 🦵 Objeto 4: Prótesis

**¿Qué es?**  
Dispositivo médico diseñado para reemplazar una parte del cuerpo o ayudar en la movilidad del paciente.

**Características:**
- idProtesis
- tipo
- material
- medidas
- pacienteAsociado

**Comportamientos:**
- fabricar()
- ajustar()
- reparar()

---

## 🧘 Objeto 5: Sesión de Rehabilitación

**¿Qué es?**  
Terapia física o de movimiento que ayuda al paciente a recuperar su movilidad.

**Características:**
- idSesion
- tipoTerapia
- duraciónMinutos
- paciente
- fisioterapeuta

**Comportamientos:**
- iniciarSesion()
- registrarProgreso()
- finalizarSesion()

---

# ✅ Actividad 2: Comparación de Paradigmas

## 🧩 En Programación Estructurada

Se usan variables y funciones independientes, sin agrupar datos ni comportamientos.

```java
// Manejo estructurado
String codigo = "ORTHO-001";
String diagnostico = "Fractura de Tibia";
String tratamiento = "Yeso e inmovilización";

void mostrarCita() {
    System.out.println("Código: " + codigo);
    System.out.println("Diagnóstico: " + diagnostico);
    System.out.println("Tratamiento: " + tratamiento);
}
