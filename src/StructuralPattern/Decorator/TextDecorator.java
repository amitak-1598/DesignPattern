package StructuralPattern.Decorator;

public abstract class TextDecorator implements TextView {

	protected final TextView inner;

	public TextDecorator(TextView inner) {
		this.inner = inner;
	}
}
