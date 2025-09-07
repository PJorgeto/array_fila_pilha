public class Fila<T> {

    private Node<T> inicio;
    private Node<T> fim;

    public Fila() {
        inicio = null;
        fim = null;
    }

    // Enfileira um elemento
    public void enqueue(T valor) {
        Node<T> novo = new Node<>(valor);
        if (isEmpty()) {
            inicio = novo;
            fim = novo;
        } else {
            fim.previous = novo;
            fim = novo;
        }
    }

    // Desenfileira o primeiro elemento
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila vazia");
        }
        T valor = inicio.data;
        inicio = inicio.previous;
        if (inicio == null) {
            fim = null;
        }
        return valor;
    }

    // Consulta o primeiro elemento sem remover
    public T peek() {
        return isEmpty() ? null : inicio.data;
    }

    // Verifica se a fila está vazia
    public boolean isEmpty() {
        return inicio == null;
    }

    // Exibe os elementos da fila
    public void exibe() {
        Node<T> atual = inicio;
        System.out.println("Elementos na fila:");
        while (atual != null) {
            System.out.println(atual.data);
            atual = atual.previous;
        }
    }
}
