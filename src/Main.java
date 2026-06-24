//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Product phone = new Product(4647, "Poco F3", 67_000, "мобильный телефон");
        System.out.println(phone);

        Product copyphone = new Product(4647, "Poco F3", 67_000, "мобильный телефон");
        Product copyphone2 = new Product(4647, "Poco F4", 64_000, "мобильный телефон");
        System.out.println("Результат первого сравнения объектов Product - " + phone.equals(copyphone));
        System.out.println("Результат второго сравнения объектов Product - " + phone.equals(copyphone2));

        int[] backet = {44, 55, 66, 22,14,243};
        Order client = new Order("Виталий", backet);
        System.out.println(client);

        Order client1 = new Order("Виталий", backet);
        Order client2 = new Order("Александр", backet);
        System.out.println("Результат первого сравнения объектов Order - " + client.equals(client1));
        System.out.println("Результат второго сравнения объектов Order - " + client.equals(client2));
    }
}