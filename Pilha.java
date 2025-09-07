public class Pilha<T> {

    private Node<T> topo;

    public Pilha() {
        topo = null;
    }

    // Empilha um elemento
    public void push(T valor) {
        Node<T> novo = new Node<>(valor);
        novo.previous = topo;
        topo = novo;
    }

    // Desempilha o elemento do topo
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Pilha vazia");
        }
        T valor = topo.data;
        topo = topo.previous;
        return valor;
    }

    // Consulta o topo sem remover
    public T peek() {
        return isEmpty() ? null : topo.data;
    }

    // Verifica se a pilha está vazia
    public boolean isEmpty() {
        return topo == null;
    }

    // Exibe os elementos da pilha
    public void exibe() {
        Node<T> atual = topo;
        System.out.println("Elementos na pilha:");
        while (atual != null) {
            System.out.println(atual.data);
            atual = atual.previous;
        }
    }
}
