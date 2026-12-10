//680610766 Paniti Lertvijitsub

public class Book {
    String title;
    String author;
    double price;

    public Book() {
        this("Unknown title", "Unknown author", 0.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        if (price > 0 )
            this.price = price;
    }

    public String getDetails(){
        return "Title: " + this.title + "\n" +
               "Author : " + this.author + "\n" +
               "Price : " + this.price;
    }

    public void updatePrice(double newPrice) {
        if (newPrice > 0) {
            this.price = newPrice;
        } else {
        System.out.println("\n!!INVALID PRICE CHANGE!!\n");
        }
    }

    public void applyDiscount(double discount_per) {
        System.out.println("DISCOUNT: " + discount_per + "%");
        if(discount_per > 0 && discount_per < 100){
            this.price = this.price * (1 - discount_per/100 );
            System.out.println("NEW PRICE: " + this.price);
        } else {
            System.out.println("ERROR! YOU CAN'T UPDATE PRICE!");
        }
    }

}
