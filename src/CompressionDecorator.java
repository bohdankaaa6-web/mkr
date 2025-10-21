public class CompressionDecorator extends MessageDecorator {

    public CompressionDecorator(Message decoratedMessage) {
        super(decoratedMessage);
    }

    @Override
    public String getContent() {
        String originalContent = super.getContent();
        // Видалення зайвих пробілів (заміна послідовностей пробілів на один пробіл)
        String compressedText = originalContent.replaceAll("\\s+", " ").trim();
        return compressedText;
    }
}