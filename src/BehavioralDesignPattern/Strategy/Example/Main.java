package BehavioralDesignPattern.Strategy.Example;

public class Main {

	public static void main(String[] args) {

		TextEditor editor = new TextEditor(new UpperCaseFormatter());
		editor.publishText("hello world from strategy pattern");

		editor.setFormatter(new LowerCaseFormatter());
		editor.publishText("Hello World From Strategy Pattern");

		editor.setFormatter(new TitleCaseFormatter());
		editor.publishText("hello world from strategy pattern");
	}
}
