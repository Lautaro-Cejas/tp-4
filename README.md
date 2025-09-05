# Trabajo Práctico 4 - Programación Orientada a Objetos II

## 📚 Descripción
Trabajo práctico de Programación II que profundiza en los conceptos avanzados de la Programación Orientada a Objetos (POO) en Java, incluyendo el uso de `this`, constructores, sobrecarga de métodos, encapsulamiento y miembros estáticos.

## 🎯 Objetivos
- Comprender y aplicar la palabra clave `this`
- Implementar constructores y sobrecarga de constructores
- Desarrollar métodos sobrecargados con diferentes parámetros
- Aplicar el encapsulamiento completo con getters y setters
- Utilizar miembros estáticos para funcionalidad de clase
- Implementar el método `toString()` para representación de objetos

## 📋 Sistema Implementado

### Sistema de Gestión de Empleados
**Clase:** `Empleado`
- **Atributos privados:** id, nombre, puesto, salario
- **Atributo estático:** totalEmpleados (contador global)
- **Constructores sobrecargados:**
  - Constructor completo: recibe todos los parámetros
  - Constructor simplificado: solo nombre y puesto (valores automáticos)
- **Métodos sobrecargados:**
  - `actualizarSalario(double porcentaje)` - Aumento por porcentaje
  - `actualizarSalario(int cantidadFija)` - Aumento por cantidad fija
- **Método estático:** `mostrarTotalEmpleados()` - Retorna contador global
- **toString():** Representación legible del objeto
- **Encapsulamiento:** Getters y setters con validaciones

## 🚀 Cómo ejecutar

### Requisitos
- Java JDK 8 o superior
- IDE como Eclipse, IntelliJ IDEA, NetBeans o editor + terminal

### Pasos
1. Clona este repositorio:
```bash
git clone https://github.com/Lautaro-Cejas/tp-4.git
```

2. Navega al directorio:
```bash
cd tp-4
```

3. Compila el archivo Java:
```bash
javac src/TrabajoPractico4.java
```

4. Ejecuta el programa:
```bash
java -cp src TrabajoPractico4
```

## 📖 Estructura del Proyecto
```
tp-4/
│
├── src/
│   └── TrabajoPractico4.java
├── docs/
│   ├── Trabajo Práctico 4 - POO - Lautaro Cejas - COM 2.docx
│   └── Trabajo Práctico 4 - POO - Lautaro Cejas - COM 2.pdf
├── README.md
└── .gitignore
```

## 🔍 Conceptos de POO II Aplicados

### Conceptos Avanzados
- ✅ **Palabra clave `this`** - Referencia al objeto actual
- ✅ **Constructores sobrecargados** - Múltiples formas de crear objetos
- ✅ **Métodos sobrecargados** - Mismo nombre, diferentes parámetros
- ✅ **Miembros estáticos** - Atributos y métodos de clase
- ✅ **toString()** - Representación legible de objetos
- ✅ **Encapsulamiento completo** - Control total de acceso a datos

### Técnicas Implementadas
- ✅ **Uso correcto de `this`** - Diferenciación de parámetros y atributos
- ✅ **Sobrecarga de constructores** - Flexibilidad en la creación
- ✅ **Sobrecarga de métodos** - Adaptabilidad funcional
- ✅ **Validaciones avanzadas** - Getters y setters con control
- ✅ **Contadores estáticos** - Seguimiento global de instancias
- ✅ **Modularidad** - Código organizado y reutilizable

## 👨‍💻 Autor
Nombre completo: Lautaro Ariel Cejas  
Modalidad: A Distancia  
Materia: Programación II  
Trabajo Práctico 4: POO

---
*Desarrollado como parte del programa de Tecnicatura Universitaria en Programación - Programación II*