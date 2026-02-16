public class Main {
    public static void main(String[] args) {
        Product product1 = new Product(5625856, "ASUS TUF Gaming FX707VJ-HX015", 80900,
                "ноутбуки");
        Product product2 = new Product(5477896, "Keenetic KN-3811 Hopper", 10999,
                "сетевое оборудование");
        Product product3 = new Product(5625856, "ASUS TUF Gaming FX707VJ-HX015", 80900,
                "ноутбуки");

        System.out.println("Список товаров:");
        System.out.println(product1);
        System.out.println(product2);
        System.out.println(product3);

        System.out.println("Сравнение товаров: false - товары разные, true - одинаковые.");
        System.out.println("Сравнение первого товара и второго: " + product1.equals(product2));
        System.out.println("Сравнение первого товара и третьего: " + product1.equals(product3));
        System.out.println("Сравнение второго товара и третьего: " + product2.equals(product3));

        // Сравнение заказов
        Product[] basket1 = {product2, product1};
        Product[] basket2 = {product1, product2};
        Product[] basket3 = {product2, product1};

        Order order1 = new Order("Павел Константинович", basket1);
        Order order2 = new Order("Павел Константинович", basket2);
        Order order3 = new Order("Павел Константинович", basket3);

        System.out.println("Сравнение заказов: false - разные, true - одинаковые");
        System.out.println("Сравнение первого и третьего: " + order1.equals(order3)); // одинаковый набор продуктов
        System.out.println("Сравнение второго и третьего: " + order2.equals(order3)); // разный порядок заказов
    }
}