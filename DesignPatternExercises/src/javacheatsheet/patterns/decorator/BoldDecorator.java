package javacheatsheet.patterns.decorator;

public class BoldDecorator extends MessageDecorator {

    public BoldDecorator(Message message) {
        super(message);
    }

    @Override
    public String format() {
        return "<b>" + message.format() + "</b>";
    }

}
