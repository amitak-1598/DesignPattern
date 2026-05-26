package BehavioralDesignPattern.Strategy.Example1;

public class QuickSortStrategy implements SortStrategy{

	
	@Override
    public void sort(int[] arr) {
        System.out.println("Quick Sort");
    }
}
