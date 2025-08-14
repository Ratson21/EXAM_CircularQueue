//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] angka = {43, 5, 9, 42, 6, 11, 41, 7, 13, 100, 12, 70, 24, 40, 36, 16, 35, 14, 30, 25};

        CircularQueueArray queue = new CircularQueueArray(angka.length);
        for (int num : angka) {
            queue.enqueue(num);
        }
        queue.display();
    }
}