package javacheatsheet.patterns.decorator;

public class PlainTextMessage extends Message {

	private String text;

    public PlainTextMessage(String text) {
        this.text = text;
    }

    @Override
    public String format() {
        return text;
    }
}
