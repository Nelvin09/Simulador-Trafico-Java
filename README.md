# Simulador de tráfico en una intersección

Proyecto final individual — Algoritmos y Estructuras de Datos, UTP, 2026.

**Estudiante:** Tocas Galarza Nelvin Gregory.

Aplicación de escritorio Java Swing que simula cuatro direcciones de circulación mediante colas circulares dinámicas, atención FIFO por categoría, prioridad para emergencias y semáforos coordinados.

## Funcionalidades

- Registro manual de vehículos normales y de emergencia.
- Ocho colas circulares (dos por dirección); ampliación dinámica sin perder el orden.
- Semáforos Norte/Sur y Este/Oeste con fases de 10 segundos virtuales.
- Modos manual, bajo, moderado y alto; inicio, pausa, reinicio y cambio manual de luz.
- Indicadores de vehículos pendientes, atendidos y espera promedio.

## Ejecutar en Apache NetBeans

Requisitos: JDK 8 o superior, NetBeans con soporte Maven y entorno gráfico. Maven puede descargar complementos la primera vez.

1. En GitHub, seleccionar Code > Download ZIP y descomprimir.
2. En NetBeans, File > Open Project y elegir la carpeta que contiene pom.xml.
3. Ejecutar con F6 (clase principal trafico.Main).

También se puede ejecutar desde una terminal con Maven instalado:

```bash
mvn clean package
java -jar target/simulador-trafico-2.0.jar
```

## Demostración

1. Reiniciar, seleccionar Manual y registrar V1 normal al Norte, V2 normal al Este y V3 emergencia al Norte.
2. Pulsar Paso +1 s. Cruza V3 en t=1 y V1 en t=2.
3. Avanzar hasta t=11: V2 cruza después del cambio de fase al final de t=10.
4. Resultado: 3 atendidos, 0 pendientes y espera promedio de 4.67 s (14/3).

## Pruebas reproducibles

Desde la raíz del proyecto:

```bash
javac -encoding UTF-8 -d out src/main/java/trafico/*.java evidencias/Comparacion.java
java -cp out trafico.PruebaSimulador
java -cp out Comparacion
```

| Escenario determinista (60 s virtuales) | Llegadas | Atendidos | Pendientes | Espera media |
|---|---:|---:|---:|---:|
| Una llegada por dirección cada 4 s | 60 | 56 | 4 | 4.43 s |
| Una llegada por dirección cada 1 s | 240 | 120 | 120 | 16.00 s |

Resultados detallados: [evidencias/Resultados_pruebas.txt](evidencias/Resultados_pruebas.txt).

## Estructura y complejidad

- Main / VentanaPrincipal: inicio e interfaz gráfica.
- Simulador: generación probabilística de llegadas.
- Interseccion: registro, atención, reloj y estadísticas.
- ColaVehiculos: arreglo circular con crecimiento al doble.
- Semaforo: control de las dos fases.
- Vehiculo / Direccion: modelo de datos.
- PruebaSimulador: pruebas de FIFO, expansión, prioridad, luz y estadísticas.

Encolar es O(1) amortizado (O(n) al ampliar); desencolar y consultar tamaño son O(1). La atención por paso recorre cuatro direcciones fijas. La memoria depende de la capacidad reservada de las ocho colas.

## Alcance y limitaciones

Modelo didáctico, no controlador vial real. No simula giros, peatones, luces amarillas ni despeje. Las emergencias tienen prioridad únicamente con verde y pueden retrasar a vehículos normales. El promedio incluye solo vehículos atendidos. La vista dibuja hasta seis vehículos por carril, mientras el contador muestra todos. Los escenarios aleatorios no representan datos de tráfico reales.
