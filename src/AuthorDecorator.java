public class AuthorDecorator extends MessageDecorator {
    private static final String AUTHOR_NAME = "Журавель Богдана Олексіївна";

    public AuthorDecorator(Message decoratedMessage) {
        super(decoratedMessage);
    }

    @Override
    public String getContent() {
        String originalContent = super.getContent();
        return "[Author: " + AUTHOR_NAME + "] " + originalContent;
    }
}