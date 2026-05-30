package javacheatsheet.patterns.decorator;

public class ItalicDecorator extends MessageDecorator {

    public ItalicDecorator(Message message) {
        super(message);
    }

    @Override
    public String format() {
        return "<i>" + message.format() + "</i>";
    }

}
