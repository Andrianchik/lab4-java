public class Main {

    // === Клас Product ===
    static class Product {
        private int id;
        private String name;
        private String upc;
        private String manufacturer;
        private double price;
        private int shelfLife; // термін зберігання (дні)
        private int quantity;

        // Конструктор
        public Product(int id, String name, String upc, String manufacturer, double price, int shelfLife, int quantity) {
            setId(id);
            setName(name);
            setUpc(upc);
            setManufacturer(manufacturer);
            setPrice(price);
            setShelfLife(shelfLife);
            setQuantity(quantity);
        }

        // Геттери і Сеттери
        public int getId() {
            return id;
        }

        public void setId(int id) {
            if (id > 0)
                this.id = id;
            else
                System.out.println("❌ Некоректний ID");
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            if (name != null && !name.isEmpty())
                this.name = name;
            else
                System.out.println("❌ Назва товару не може бути порожньою");
        }

        public String getUpc() {
            return upc;
        }

        public void setUpc(String upc) {
            if (upc != null && upc.length() == 12)
                this.upc = upc;
            else
                System.out.println("❌ UPC має містити 12 цифр");
        }

        public String getManufacturer() {
            return manufacturer;
        }

        public void setManufacturer(String manufacturer) {
            if (manufacturer != null && !manufacturer.isEmpty())
                this.manufacturer = manufacturer;
            else
                System.out.println("❌ Виробник не вказаний");
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            if (price > 0)
                this.price = price;
            else
                System.out.println("❌ Ціна має бути більшою за 0");
        }

        public int getShelfLife() {
            return shelfLife;
        }

        public void setShelfLife(int shelfLife) {
            if (shelfLife > 0)
                this.shelfLife = shelfLife;
            else
                System.out.println("❌ Термін зберігання має бути позитивним");
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            if (quantity >= 0)
                this.quantity = quantity;
            else
                System.out.println("❌ Кількість не може бути від’ємною");
        }

        @Override
        public String toString() {
            return "Product [ID=" + id + ", Назва=" + name + ", UPC=" + upc + ", Виробник=" + manufacturer +
                    ", Ціна=" + price + " грн, Термін зберігання=" + shelfLife + " днів, Кількість=" + quantity + "]";
        }
    }

    // === Клас ProductArray ===
    static class ProductArray {
        private Product[] arr;
        private int nElems;

        public ProductArray(int max) {
            arr = new Product[max];
            nElems = 0;
        }

        public void insert(Product p) {
            if (nElems < arr.length) {
                arr[nElems] = p;
                nElems++;
            } else {
                System.out.println("⚠ Масив заповнений");
            }
        }

        // Вивести всі товари
        public void displayAll() {
            for (int i = 0; i < nElems; i++) {
                System.out.println(arr[i]);
            }
        }

        // Вивести товари за назвою
        public void displayByName(String name) {
            System.out.println("\n🔍 Список товарів із назвою: " + name);
            boolean found = false;
            for (int i = 0; i < nElems; i++) {
                if (arr[i].getName().equalsIgnoreCase(name)) {
                    System.out.println(arr[i]);
                    found = true;
                }
            }
            if (!found)
                System.out.println("❌ Товари з назвою '" + name + "' не знайдено");
        }
    }

    // === Головний метод ===
    public static void main(String[] args) {
        ProductArray shop = new ProductArray(5);

        shop.insert(new Product(1, "Молоко", "123456789012", "Галичина", 38.5, 7, 120));
        shop.insert(new Product(2, "Хліб", "234567890123", "КиївХліб", 18.0, 3, 50));
        shop.insert(new Product(3, "Молоко", "345678901234", "Ферма", 40.0, 10, 70));
        shop.insert(new Product(4, "Кава", "456789012345", "Jacobs", 220.0, 365, 30));

        System.out.println("=== Всі товари ===");
        shop.displayAll();

        shop.displayByName("Молоко");
    }
}
