package javacheatsheet.patterns.decorator;

public abstract class MessageDecorator extends Message {
    protected Message message;

    public MessageDecorator(Message message) {
        this.message = message;
    }
}
