package BehavioralDesignPattern.Strategy.Example1;

public class BubbleSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] arr) {
        System.out.println("Bubble Sort");
    }
}
