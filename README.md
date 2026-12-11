# Simulador de Atención Bancaria y Turnos

Sistema de escritorio desarrollado en Java (Swing) aplicando Programación Orientada a Objetos para la gestión de colas de atención, prioridades de clientes y cálculo dinámico de comisiones en una sucursal bancaria.

## Integrantes
- **Jorge Alejandro Cabrera Aguirre** (`20252001151`) — Arquitectura del modelo POO, creación de los Paquetes: Modelo y Servicio, lógica de negocio, cola de prioridades y control de versiones.
- **Dan Kenneth Murillo Martinez** (`20242030370`) — Creación del Proyecto en NetBeans, Paquete Vistas, Diseño y desarrollo de interfaces gráficas (Java Swing).

## Arquitectura del Proyecto
- **`Modelo`**: Jerarquía de clases con herencia, abstracción y polimorfismo (`TicketAtencion`, `TicketCaja`, `TicketCreditos`, `TicketPlataforma`).
- **`Servicio`**: Lógica de gestión de cola de espera, atención por prioridad (`VIP`, `Tercera edad / Preferencial`, `Cliente Regular`), historial y recaudación (`GestorSucursal`).
- **`Vistas`**: Interfaz gráfica compuesta por cuatro módulos sincronizados (`Turno`, `ControlesSelecion`, `Despacho` y `Dobletabla`).

## Requisitos y Ejecución
1. Abrir el proyecto en **Apache NetBeans IDE** (JDK 17 o superior).
2. Verificar que la clase principal sea **`Vistas.Despacho`** (*Properties > Run > Main Class*).
3. Ejecutar el proyecto con **`F6`**.
