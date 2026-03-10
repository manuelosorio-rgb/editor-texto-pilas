public class EditorTexto {

    private Pila undoStack;
    private Pila redoStack;

    public EditorTexto(int tamaño) {
        undoStack = new Pila(tamaño);
        redoStack = new Pila(tamaño);
    }

    public void escribir(String texto) {
        undoStack.push(texto);
        redoStack.limpiar();
    }

    public void deshacer() {
        if (!undoStack.isEmpty()) {
            String accion = undoStack.pop();
            redoStack.push(accion);
            System.out.println("Se deshizo: " + accion);
        } else {
            System.out.println("Nada que deshacer");
        }
    }

    public void rehacer() {
        if (!redoStack.isEmpty()) {
            String accion = redoStack.pop();
            undoStack.push(accion);
            System.out.println("Se rehizo: " + accion);
        } else {
            System.out.println("Nada que rehacer");
        }
    }

    public void mostrarTexto() {

        if (undoStack.isEmpty()) {
            System.out.println("No hay texto");
            return;
        }

        System.out.println("Texto actual:");

        Pila auxiliar = new Pila(100);

        while (!undoStack.isEmpty()) {
            String linea = undoStack.pop();
            auxiliar.push(linea);
        }

        while (!auxiliar.isEmpty()) {
            String linea = auxiliar.pop();
            System.out.println(linea);
            undoStack.push(linea);
        }
    }
}