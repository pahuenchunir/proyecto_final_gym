# Ficha de propuesta: Gimnasio

**Asignatura:** DSY1102 Programación Orientada a Objetos, Evaluación Final Transversal

**Variante:** Regla R2 (límite por entidad relacionada) | Interfaz I1 (tema acorde al contexto)

## Negocio

Un gimnasio de barrio que ofrece tres tipos de planes: musculación con máquinas, clases grupales y entrenamiento personalizado. Hoy anota las inscripciones de sus clientes en un cuaderno, lo que provoca cobros mal calculados, códigos repetidos y clientes con más planes de los permitidos. Necesita una aplicación de escritorio para registrar las inscripciones, conocer su estado y calcular la mensualidad de cada una.

## Elemento principal y tipos (C1)

**Inscripción**, con estos datos comunes:

| Dato | Regla |
|---|---|
| Código | Ver C5 |
| Cliente | Cliente ya registrado o registrado en el momento |
| Meses contratados | Entero entre 1 y 12 |
| Estado | Ver C6 |

| Tipo | Dato propio 1 | Dato propio 2 |
|---|---|---|
| Musculación | Horario: Mañana, Tarde o Libre | Días por semana: 2 a 7 |
| Clase grupal | Disciplina: Spinning, Yoga, Zumba o Pilates | Clases por semana: 1 a 5 |
| Personalizado | Nivel: Principiante, Intermedio o Avanzado | Sesiones por semana: 1 a 5 |

## Valor calculado (C2): mensualidad

| Tipo | Regla |
|---|---|
| Musculación | $20.000 + $3.000 por cada día por semana |
| Clase grupal | $15.000 + $6.000 por cada clase por semana |
| Personalizado | $35.000 + $12.000 por cada sesión por semana; +20 % si el nivel es Avanzado |

## Comportamiento común (C3)

Interfaz **ConEntrenador**, con el método `calcularHorasEntrenador()`: las horas semanales con un instructor. La implementan **Clase grupal** (1 hora por clase) y **Personalizado** (1 hora por sesión). Musculación no la implementa porque el cliente entrena solo.

## Entidad relacionada (C4)

**Cliente**: RUT (formato `12345678-9`, sin puntos), nombre completo y teléfono de 9 dígitos. Un cliente puede tener varias inscripciones.

## Identificador único (C5)

Código de inscripción: prefijo de tres letras según el tipo, guion y cuatro dígitos. No se repite y no se puede modificar después de registrarlo.

- Musculación: `MUS-0001`
- Clase grupal: `GRU-0001`
- Personalizado: `PER-0001`

## Estado (C6)

Pendiente, Activa, Congelada y Finalizada, en ese orden. Toda inscripción nueva se registra como **Pendiente**.

## Variantes

- **R2:** un cliente puede tener como máximo **3 inscripciones**.
- **R3** (no sorteada): no aplica.
