public class MyArray<T> {
    private Object[] elements;
    private int tamanho;

    public MyArray(){
        elements = new Object[10];
        tamanho = 0;
    }

    public void add(T element){
        if(tamanho == elements.length || tamanho < elements.length){
            capacityIncrease();
        }
        elements[tamanho++] = element;
    }

    public void add(int index, T element) {
        if (index < 0 || index > tamanho) {
            throw new IndexOutOfBoundsException("Invalid index " + index);
        }
        if (tamanho == elements.length) {
            capacityIncrease();
        }
        for (int i = tamanho; i > index; i--) {
            elements[i] = elements[i - 1];
        }
        elements[index] = element;
        tamanho++;
    }

    public void set(int index, T element){
        if (index < 0 || index >= tamanho){
            throw new IndexOutOfBoundsException("Invalid index " + index);
        }
        elements[index] = element;
    }

    public T get(int index){
        if (index < 0 || index >= tamanho){
            throw new IndexOutOfBoundsException("Invalid index " + index);
        }
        return (T) elements[index];
    }

    public boolean contains(Object o) {
        for (int i = 0; i < tamanho; i++) {
            if (elements[i].equals(o)) {
                return true;
            }
        }
        return false;
    }

    public int indexOf(Object o) {
        for (int i = 0; i < tamanho; i++) {
            if (elements[i].equals(o)) {
                return i;
            }
        }
        return -1;
    }



    public void remove(int index){
        if (index < 0 || index >= tamanho){
            throw new IndexOutOfBoundsException("Invalid index " + index);
        }
        for (int i = index; i < tamanho - 1; i++){
            elements[i] = elements[i+1];
        }
        elements[--tamanho] = null;
    }

    public boolean remove(Object o) {
        for (int i = 0; i < tamanho; i++) {
            if (elements[i].equals(o)) {
                remove(i);
                return true;
            }
        }
        return false;
    }


    public int size() {
        return tamanho;
    }

    public Object[] toArray() {
        Object[] result = new Object[tamanho];
        for (int i = 0; i < tamanho; i++) {
            result[i] = elements[i];
        }
        return result;
    }



    private void capacityIncrease(){
        int newCapacity = elements.length + elements.length / 2;
        Object[] newArray = new Object[newCapacity];
        for (int i = 0; i < elements.length; i++) {
            newArray[i] = elements[i];
        }
        elements = newArray;
    }
}
