public class EncryptionDecorator extends MessageDecorator {

    public EncryptionDecorator(Message decoratedMessage) {
        super(decoratedMessage);
    }

    @Override
    public String getContent() {
        String originalContent = super.getContent();
        // Проста імітація шифрування (зсув на 1)
        StringBuilder encryptedText = new StringBuilder();
        for (char c : originalContent.toCharArray()) {
            encryptedText.append((char) (c + 1));
        }
        return "[Encrypted: " + encryptedText.toString() + "]";
    }
}