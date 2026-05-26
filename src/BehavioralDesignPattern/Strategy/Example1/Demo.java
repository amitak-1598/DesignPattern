package BehavioralDesignPattern.Strategy.Example1;

public class Demo {

	public static void main(String[] args) {

		int[] arr = { 5, 2, 9, 1, 7 };

		// Using Quick Sort Strategy
		SortContext context = new SortContext(new QuickSortStrategy());

		context.sortArray(arr);

		// Dynamically changing strategy
		context = new SortContext(new BubbleSortStrategy());

		context.sortArray(arr);
	}
}
