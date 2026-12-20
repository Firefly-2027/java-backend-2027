public class Book {
    String title;
    String author;
    double price;

    // 无参构造
    public Book() {
        this.price = 0.0;
    }

    // 带参构造
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void showInfo() {
        System.out.println("《" + title + "》- 作者：" + author + "，价格：" + price + "元");
    }

    public void discount(double rate) {
        this.price = this.price * rate;
    }

    public static void main(String[] args) {
        Book b1 = new Book("Java编程思想", "Bruce Eckel", 108.0);
        Book b2 = new Book();
        b2.title = "未命名";
        b2.author = "佚名";

        b1.showInfo();
        b2.showInfo();

        b1.discount(0.8);
        b1.showInfo();  // 打折后
    }
}