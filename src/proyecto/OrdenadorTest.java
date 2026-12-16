package proyecto;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class OrdenadorTest {

    @Test
    void deberiaOrdenarConBurbuja() {
        int[] desordenado = {5, 1, 4, 2, 8};
        Ordenador.burbuja(desordenado);
        assertArrayEquals(new int[]{1, 2, 4, 5, 8}, desordenado);
    }

    @Test
    void deberiaOrdenarConInsercion() {
        int[] desordenado = {5, 1, 4, 2, 8};
        Ordenador.insercion(desordenado);
        assertArrayEquals(new int[]{1, 2, 4, 5, 8}, desordenado);
    }

    @Test
    void deberiaManejarCasosBordeEnAmbosAlgoritmos() {
        int[] vacio = {};
        Ordenador.burbuja(vacio);
        assertArrayEquals(new int[]{}, vacio);

        int[] unElemento = {42};
        Ordenador.insercion(unElemento);
        assertArrayEquals(new int[]{42}, unElemento);

        int[] inversoConDuplicados = {9, 4, 4, 2, 1};
        Ordenador.insercion(inversoConDuplicados);
        assertArrayEquals(new int[]{1, 2, 4, 4, 9}, inversoConDuplicados);
    }

    @Test
    void deberiaDemostrarDiferenciaDeOperacionesEntreBurbujaEInsercion() {
    	int[] datosParaBurbuja = {8, 5, 4, 2, 1};
    	int[] datosParaInsercion = {8, 5, 4, 2, 1};

        Ordenador.Metricas metricaBurbuja = Ordenador.burbuja(datosParaBurbuja);
        Ordenador.Metricas metricaInsercion = Ordenador.insercion(datosParaInsercion);

        assertArrayEquals(datosParaBurbuja, datosParaInsercion);
        assertTrue(metricaInsercion.movimientos < metricaBurbuja.movimientos,
                "Inserción debería mover menos elementos que Burbuja");
    }
}