public class Main {

    public static void main(String[] args) {
        ejercicio1();
        ejercicio2();
        ejercicio3();
        ejercicio4();
        ejercicio5();
        ejercicio6();
    }

    static void ejercicio1() {
        System.out.println("=== Ejercicio 1 ===");
        Pila pila = new Pila();
        pila.push(1);
        pila.push(2);
        pila.push(3);
        pila.push(4);
        while (!pila.estaVacia()) {
            System.out.print(pila.pop() + " ");
        }
        System.out.println("\n");
    }

    static void ejercicio2() {
        System.out.println("=== Ejercicio 2 ===");
        PilaChar pila = new PilaChar();
        pila.push('J');
        pila.push('A');
        pila.push('V');
        pila.push('A');
        String resultado = "";
        while (!pila.estaVacia()) {
            resultado += pila.pop();
        }
        System.out.println(resultado + "\n");
    }

    static void ejercicio3() {
        System.out.println("=== Ejercicio 3 ===");
        PilaString historial = new PilaString();
        historial.push("Inicio");
        historial.push("Google");
        historial.push("YouTube");

        System.out.println("Pagina actual: " + historial.peek());

        String salio = historial.pop();
        System.out.println("Atras: sale " + salio + ", quedas en " + historial.peek());

        salio = historial.pop();
        System.out.println("Atras: sale " + salio + ", quedas en " + historial.peek());
        System.out.println();
    }

    static void ejercicio4() {
        System.out.println("=== Ejercicio 4 ===");
        Cola turnos = new Cola();
        turnos.enqueue(101);
        turnos.enqueue(102);
        turnos.enqueue(103);

        System.out.println("Se atendio el turno " + turnos.dequeue());

        turnos.enqueue(104);
        System.out.println("Sigue el turno " + turnos.peek());
        System.out.println();
    }

    static void ejercicio5() {
        System.out.println("=== Ejercicio 5 ===");
        Cola impresion = new Cola();
        impresion.enqueue(11);
        impresion.enqueue(12);
        impresion.enqueue(13);

        System.out.println("Se imprimio el trabajo " + impresion.dequeue());
        System.out.println("Se imprimio el trabajo " + impresion.dequeue());
        System.out.println("Sigue el trabajo " + impresion.peek());
        System.out.println();
    }

    static void ejercicio6() {
        System.out.println("=== Ejercicio 6 ===");
        System.out.println("Deshacer en Word (Ctrl+Z): pila, porque lo ultimo que hiciste es lo primero que se deshace.");
        System.out.println("La fila de las tortillas: cola, porque atienden primero al que llego primero.");
        System.out.println("La impresora del laboratorio: cola, porque imprime los trabajos en el orden en que se mandaron.");
        System.out.println("El boton atras del navegador: pila, porque regresa primero a la ultima pagina visitada.");
        System.out.println("Una pila de platos: pila, porque se usa primero el ultimo plato que se puso arriba.");
        System.out.println("Clientes esperando respuesta en un chat de ventas: cola, porque se responde primero al que escribio primero.");
        System.out.println();
    }
}
