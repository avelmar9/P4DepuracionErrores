

## Evidencias y explicación

### 1. 01_breakpoints.png – Breakpoints colocados
Se colocaron puntos de interrupción en las siguientes líneas:
- Lectura de la nota (`nextDouble()`).
- Validación de la nota (`if (nota < 0 || nota > 10)`).
- Cálculo de suma (`suma = suma + nota`).
- Cálculo de la media (`suma / numAlumnos`).

Esto permitió detener el programa y analizar paso a paso el flujo de ejecución y los valores de las variables.

---

### 2. 02_variables_iteracion.png – Valores en Variables durante el bucle
Se observan los valores de:
- `contador` → número de alumno actual  
- `nota` → nota ingresada  
- `suma` → acumulado de notas  
- `numAlumnos` → total de alumnos  

---

### 3. 03_console_comportamiento.png – Salida con errores detectados
En la consola se muestra:
- Se pide una nota de más.  
- Se suman notas inválidas como 22 al promedio.  


---
## 4. 04_media_corregida.png – Resultado correcto tras corrección
Después de corregir el código:
- Se cambió `while` por un `for` para controlar el número exacto de iteraciones.
- Se añadió validación que vuelve a pedir la nota si es inválida.

El programa ahora calcula correctamente la media y solo acepta valores válidos.

---

### 5. 05_breakpoint_condicional.png – Breakpoint condicional
Se configuró un breakpoint condicional en:
```java
if (nota < 0 || nota > 10)
