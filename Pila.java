public class Pila {

    private String[] datos;
    private int tope;

    public Pila(int tamaño) {
        datos = new String[tamaño];
        tope = -1;
    }

    public void push(String valor) {
        if (tope < datos.length - 1) {
            datos[++tope] = valor;
        } else {
            System.out.println("La pila está llena");
        }
    }

    public String pop() {
        if (!isEmpty()) {
            return datos[tope--];
        }
        return null;
    }

    public String peek() {
        if (!isEmpty()) {
            return datos[tope];
        }
        return null;
    }

    public boolean isEmpty() {
        return tope == -1;
    }

    public void limpiar() {
        tope = -1;
    }
}