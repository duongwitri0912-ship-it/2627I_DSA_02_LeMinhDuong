import java.util.NoSuchElementException;

public class Bai1_3_14 {
    private String[] a;
    private int head;
    private int n;

    public Bai1_3_14() {
        a = new String[2];
        head = 0;
        n = 0;
    }

    public boolean isEmpty() {
        return n == 0;
    }

    public int size() {
        return n;
    }

    private void resize(int capacity) {
        String[] copy = new String[capacity];
        for (int i = 0; i < n; i++) {
            copy[i] = a[(head + i) % a.length];
        }
        a = copy;
        head = 0;
    }

    public void enqueue(String item) {
        if (n == a.length) resize(2 * a.length);
        a[(head + n) % a.length] = item;
        n++;
    }

    public String dequeue() {
        if (isEmpty()) throw new NoSuchElementException("Queue rỗng");
        String item = a[head];
        a[head] = null;
        head = (head + 1) % a.length;
        n--;
        if (n > 0 && n == a.length / 4) resize(a.length / 2);
        return item;
    }

    public static void main(String[] args) {
        Bai1_3_14 q = new Bai1_3_14();
        String[] words = {"to", "be", "or", "not", "to", "be"};
        for (String w : words) q.enqueue(w);
        while (!q.isEmpty()) System.out.print(q.dequeue() + " ");
        System.out.println();
    }
}