public class Instruments {
    private String name;
    private double price;

    public Instruments(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {  this.price = price;
    }

    public void displayInfo() {
        System.out.println("Nama Alat Musik : " + name);
        System.out.println("Harga           : Rp" + price);
    }
}
