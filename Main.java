public class Main {
    public static void main(String[] args) {
        MyArray<String> lista = new MyArray<>();
        lista.add("Ângelo");
        lista.add("Piovezan");
        lista.add("Costa");

        System.out.println(lista.get(0));
        System.out.println(lista.get(1));
        System.out.println(lista.get(2));

        lista.set(1, "Jorgeto");
        System.out.println(lista.get(0));
        System.out.println(lista.get(1));
        System.out.println(lista.get(2));

        lista.remove(1);
        System.out.println(lista.get(0));
        System.out.println(lista.get(1));



    }
}
