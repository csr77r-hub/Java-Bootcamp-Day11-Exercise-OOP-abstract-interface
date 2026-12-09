public abstract class Product {
    private String name;
    private double prise;

   public Product(){

   }
    public Product(String name,double prise){
       this.name=name;
       this.prise=prise;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public double getPrise() {
        return prise;
    }
    public void setPrise(double prise) {
        this.prise = prise;
    }

    public abstract double getDiscount();
}
