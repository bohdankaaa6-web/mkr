public class BaseTextMessage implements Message {
    private String text;

    public BaseTextMessage(String text) {
        this.text = text;
    }

    @Override
    public String getContent() {
        // Повертає оригінальний текст.
        return this.text;
    }
}