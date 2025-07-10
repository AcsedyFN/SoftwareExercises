package decorator;

public class Main {

	public static void main(String[] args) {
		Message message = new BoldDecorator(new ItalicDecorator(new PlainTextMessage("Hello")));
		System.out.println(message.format());
	}

}
