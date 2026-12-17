# Modelo entidad-relación (gimnasio_fx)

```mermaid
erDiagram
    CLIENTE ||--o{ INSCRIPCION : "tiene"
    INSCRIPCION ||--o| MUSCULACION : "es"
    INSCRIPCION ||--o| CLASE_GRUPAL : "es"
    INSCRIPCION ||--o| PERSONALIZADO : "es"

    CLIENTE {
        INT id_cliente PK
        VARCHAR rut UK
        VARCHAR nombre
        VARCHAR telefono
    }
    INSCRIPCION {
        VARCHAR codigo PK
        INT id_cliente FK
        INT meses
        VARCHAR estado
    }
    MUSCULACION {
        VARCHAR codigo PK, FK
        VARCHAR horario
        INT dias_semana
    }
    CLASE_GRUPAL {
        VARCHAR codigo PK, FK
        VARCHAR disciplina
        INT clases_semana
    }
    PERSONALIZADO {
        VARCHAR codigo PK, FK
        VARCHAR nivel
        INT sesiones_semana
    }
```

## Decisiones de normalización

- **Cliente** e **inscripción** van en tablas separadas: los datos del cliente se guardan una sola vez y cada inscripción solo guarda `id_cliente` (relación uno a muchos).
- La herencia del modelo se guarda como **una tabla por subtipo**: `inscripcion` tiene los datos comunes y cada subtabla (`musculacion`, `clase_grupal`, `personalizado`) tiene los datos propios de su tipo, con `codigo` como clave primaria y foránea a la vez. Así ninguna fila tiene columnas vacías de otros tipos.
- El tipo no se guarda como columna: se deduce de la subtabla que tiene la fila (y coincide con el prefijo del código). Guardarlo aparte sería un dato redundante.
- La **mensualidad** no se guarda: es un valor calculado a partir de los datos de cada tipo.
- Cada tabla tiene clave primaria, todos los atributos dependen solo de ella y no hay dependencias transitivas (3FN).
