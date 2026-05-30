package javacheatsheet.patterns.decorator;

public class TextDecoratorDemo {

	public static void main(String[] args) {
		Message message = new BoldDecorator(new ItalicDecorator(new PlainTextMessage("Hello")));
		System.out.println(message.format());
	}

}
