public class Main {

    public static void main(String[] args) {
        String initialText = "Це дуже  важливе   тестове повідомлення";
        System.out.println("Початковий текст: '" + initialText + "'");
        System.out.println(" ");

        // 1. Створення базового повідомлення
        Message message = new BaseTextMessage(initialText);
        System.out.println("1. Базове повідомлення: " + message.getContent());
        System.out.println(" ");

        // 2. Поетапне застосування декораторів

        // Крок 1: Стискання
        message = new CompressionDecorator(message);
        System.out.println("2. Після стискання (Compression): " + message.getContent());
        System.out.println(" ");

        // Крок 2: Додавання Автора
        message = new AuthorDecorator(message);
        System.out.println("3. Після додавання Автора (Author): " + message.getContent());
        System.out.println(" ");

        // Крок 3: Шифрування
        message = new EncryptionDecorator(message);
        System.out.println("4. Після Шифрування (Encryption): " + message.getContent());
        System.out.println(" ");

        // Крок 4: Дата та час
        message = new TimestampDecorator(message);
        System.out.println("5. Фінальне повідомлення (Timestamp): " + message.getContent());
        System.out.println(" ");


        // Приклад іншої послідовності
        System.out.println("\n Демонстрація іншої послідовності ");

        Message newBase = new BaseTextMessage("Секретний код");

        // 1. Шифрування
        Message m1 = new EncryptionDecorator(newBase);
        System.out.println("1. Шифрування: " + m1.getContent());

        // 2. Дата та час
        Message m2 = new TimestampDecorator(m1);
        System.out.println("2. Дата та час: " + m2.getContent());

        // 3. Автор
        Message m3 = new AuthorDecorator(m2);
        System.out.println("3. Автор: " + m3.getContent());
    }
}