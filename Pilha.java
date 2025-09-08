public class Pilha<T> {

    private Node<T> topo;

    public Pilha() {
        topo = null;
    }

    // empilha um elemento
    public void push(T valor) {
        Node<T> novo = new Node<>(valor);
        novo.previous = topo;
        topo = novo;
    }

    // desempilha o elemento do topo
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Pilha vazia");
        }
        T valor = topo.data;
        topo = topo.previous;
        return valor;
    }

    // consulta o topo
    public T peek() {
        return isEmpty() ? null : topo.data;
    }

    // verifica se a pilha ta vazia
    public boolean isEmpty() {
        return topo == null;
    }

    // mostra os elementos da pilha
    public void exibe() {
        Node<T> atual = topo;
        System.out.println("Elementos na pilha:");
        while (atual != null) {
            System.out.println(atual.data);
            atual = atual.previous;
        }
    }
}