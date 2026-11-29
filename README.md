# Sistema de Procesamiento de Pagos

## Descripción

Este proyecto consiste en un sistema de procesamiento de pagos desarrollado en Java. Permite gestionar diferentes medios de pago, validar sus condiciones particulares, calcular comisiones, controlar los saldos disponibles y generar comprobantes de las operaciones realizadas.

El sistema utiliza una clase abstracta y herencia para implementar distintos métodos de pago con reglas específicas.

## Funcionamiento del programa

El sistema contempla tres medios de pago:

- **Tarjeta de débito:** aplica una comisión del 1% y valida que el número de tarjeta tenga 16 dígitos y la clave interbancaria tenga 22 caracteres.
- **Criptomoneda:** aplica una comisión del 0,5%, establece un monto mínimo de una unidad y determina las confirmaciones requeridas según la red blockchain.
- **Billetera virtual:** aplica una comisión del 2% y controla que las operaciones no superen el límite diario establecido.

### Flujo de procesamiento

1. Se crean tres medios de pago con sus respectivos titulares, monedas y saldos.
2. Se define una colección de operaciones con los montos que se intentarán cobrar.
3. Cada operación pasa por las validaciones generales y particulares de su medio de pago.
4. Se calcula la comisión correspondiente.
5. Se verifica que exista saldo suficiente para cubrir el monto y la comisión.
6. Si el cobro es aprobado, se descuenta el total y se genera un comprobante con una referencia única.
7. Si el cobro es rechazado, se muestra el motivo.
8. Finalmente, se presenta un resumen de operaciones y los saldos restantes.

## Clases principales

| Clase | Responsabilidad |
|---|---|
| `MedioPago` | Clase abstracta que define el proceso general de cobro y las operaciones comunes. |
| `PagoTarjetaDebito` | Implementa los pagos con tarjeta de débito y sus validaciones. |
| `PagoCriptomoneda` | Gestiona pagos con criptomonedas y reglas de confirmación de red. |
| `PagoBilleteraVirtual` | Controla comisiones y límites diarios de una billetera virtual. |
| `Main` | Crea los medios de pago, ejecuta las operaciones y muestra los resultados. |

## Conceptos de programación aplicados

- **Abstracción:** `MedioPago` define una estructura común para los diferentes métodos de pago.
- **Herencia:** las clases concretas extienden `MedioPago`.
- **Encapsulamiento:** se utilizan atributos privados, protegidos y métodos públicos para organizar el acceso a los datos.
- **Polimorfismo:** los diferentes medios de pago implementan sus propias versiones de los métodos abstractos.
- **Sobrescritura (`@Override`):** cada clase adapta métodos como `calcularComision()`, `validarReglasPropias()` y `getDetalleProtocolo()`.
- **Métodos abstractos:** obligan a cada medio de pago a definir sus propias reglas.
- **Método plantilla:** `procesarCobro()` establece un flujo general de ejecución que utiliza los métodos específicos de cada subclase.
- **Arreglos:** se utilizan para almacenar los medios de pago y los montos de las operaciones.
- **Ciclos:** se recorren las operaciones para procesar los cobros y calcular los resultados.
- **Estructuras condicionales:** permiten validar montos, saldos y límites.

## Reglas y comisiones

| Medio de pago | Comisión | Regla particular |
|---|---:|---|
| Tarjeta de débito | 1% | Tarjeta de 16 caracteres y clave de 22 caracteres. |
| Criptomoneda | 0,5% | Monto mínimo de 1 unidad. |
| Billetera virtual | 2% | Respeta el límite diario de operaciones. |

## Datos de prueba

| Medio | Titular | Saldo inicial | Moneda |
|---|---|---:|---|
| Tarjeta de débito | Laura Gómez | 100.000 | ARS |
| Criptomoneda | Carlos Pérez | 500 | USDT |
| Billetera virtual | Marta Díaz | 40.000 | ARS |

### Operaciones programadas

| Operación | Medio de pago | Monto |
|---|---|---:|
| 1 | Tarjeta de débito | 25.000 ARS |
| 2 | Criptomoneda | 150 USDT |
| 3 | Billetera virtual | 20.000 ARS |
| 4 | Criptomoneda | 400 USDT |
| 5 | Billetera virtual | 15.000 ARS |

## Resultado esperado

El programa procesa cinco operaciones:

- **Cobros aprobados:** 3.
- **Cobros rechazados:** 2.

Los rechazos se producen porque:
- La segunda operación de criptomoneda supera el saldo disponible.
- La segunda operación de la billetera virtual supera el límite diario establecido.

### Saldos finales esperados

| Medio de pago | Saldo restante |
|---|---:|
| Tarjeta de débito | 74.750 ARS |
| Criptomoneda | 349,25 USDT |
| Billetera virtual | 19.600 ARS |

Los comprobantes muestran el estado de cada operación, el titular, la referencia, el monto, la comisión y el saldo restante cuando el cobro es aprobado.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Programación orientada a objetos.
- Arreglos y estructuras de control.

## Ejecución

1. Abrir el proyecto en IntelliJ IDEA.
2. Verificar que las cinco clases estén dentro del proyecto.
3. Ejecutar el método `main()` de la clase `Main`.
4. Observar los comprobantes de pagos aprobados y rechazados.
5. Revisar el resumen de operaciones y los saldos finales.

## Objetivo del ejercicio

Aplicar los conceptos de programación orientada a objetos mediante un sistema de pagos que utiliza abstracción, herencia y polimorfismo para implementar diferentes medios de pago, cada uno con sus propias comisiones, validaciones y reglas de funcionamiento.

## Estructura del proyecto

```text
SistemaProcesamientoPagos/
├── src/
│   ├── MedioPago.java
│   ├── PagoTarjetaDebito.java
│   ├── PagoCriptomoneda.java
│   ├── PagoBilleteraVirtual.java
│   └── Main.java
└── README.md
```

## Capturas de pantalla

Agregar capturas de pantalla de la ejecución en IntelliJ IDEA, mostrando:

- Los comprobantes de operaciones aprobadas.
- Los motivos de los cobros rechazados.
- El resumen de cobros.
- Los saldos finales de cada medio de pago.

**Nombre sugerido para el repositorio:** `sistema-procesamiento-pagos`
