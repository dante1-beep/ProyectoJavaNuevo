package proyecto;

public class Ordenador {

    public static class Metricas {
        public final int comparaciones;
        public final int movimientos;

        public Metricas(int comparaciones, int movimientos) {
            this.comparaciones = comparaciones;
            this.movimientos = movimientos;
        }
    }

    public static Metricas burbuja(int[] arreglo) {
        int comparaciones = 0;
        int movimientos = 0;
        int n = arreglo.length;

        for (int i = 0; i < n - 1; i++) {
            boolean huboIntercambio = false;
            for (int j = 0; j < n - 1 - i; j++) {
                comparaciones++;
                if (arreglo[j] > arreglo[j + 1]) {
                    int temporal = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temporal;
                    movimientos += 3;
                    huboIntercambio = true;
                }
            }
            if (!huboIntercambio) {
                break;
            }
        }
        return new Metricas(comparaciones, movimientos);
    }

    public static Metricas insercion(int[] arreglo) {
        int comparaciones = 0;
        int movimientos = 0;
        int n = arreglo.length;

        for (int i = 1; i < n; i++) {
            int clave = arreglo[i];
            movimientos++;
            int j = i - 1;

            while (j >= 0) {
                comparaciones++;
                if (arreglo[j] > clave) {
                    arreglo[j + 1] = arreglo[j];
                    movimientos++;
                    j--;
                } else {
                    break;
                }
            }
            arreglo[j + 1] = clave;
            movimientos++;
        }
        return new Metricas(comparaciones, movimientos);
    }
}