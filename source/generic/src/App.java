 

// File: GenericDemo.java

//   Interface dan Generic Classes
interface Storage<T> {
    void addItem(T item);
    T getItem();
}

//   Generic Class sederhana
class Box<T> implements Storage<T> {
    private T item;

    @Override
    public void addItem(T item) {
        this.item = item;
    }

    @Override
    public T getItem() {
        return item;
    }

    @Override
    public String toString() {
        return "Box berisi: " + item;
    }
}

//   Inheritance and Generic Classes
class NumberBox<T extends Number> extends Box<T> {
    public double doubleValue() {
        return getItem().doubleValue() * 2;
    }
}

//   Multiple Type Parameters
class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public void showTypes() {
        System.out.println("Tipe K: " + key.getClass().getName());
        System.out.println("Tipe V: " + value.getClass().getName());
    }

    @Override
    public String toString() {
        return "Pair{" + key + " = " + value + "}";
    }
}

//   Generic Method
class Utility {
    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }

    //   Wildcard Parameter
    public static void showBox(Box<?> box) {
        System.out.println("Isi box (tipe tidak diketahui): " + box.getItem());
    }
}

//   Main Class
public class App {
    public static void main(String[] args) {
        // Generic Class
        Box<String> stringBox = new Box<>();
        stringBox.addItem("Halo Dunia");
        System.out.println(stringBox);

        // Inheritance & Generic Class
        NumberBox<Integer> intBox = new NumberBox<>();
        intBox.addItem(42);
        System.out.println("Nilai asli: " + intBox.getItem());
        System.out.println("Dua kali lipat: " + intBox.doubleValue());

        // Multiple Type Parameters
        Pair<String, Integer> data = new Pair<>("Umur", 25);
        data.showTypes();
        System.out.println(data);

        // Generic Method
        Integer[] angka = {1, 2, 3, 4, 5};
        String[] kata = {"A", "B", "C"};
        System.out.println("Array Integer:");
        Utility.printArray(angka);
        System.out.println("Array String:");
        Utility.printArray(kata);

        // Wildcard Parameter
        Utility.showBox(stringBox);
        Utility.showBox(intBox);
    }
}
