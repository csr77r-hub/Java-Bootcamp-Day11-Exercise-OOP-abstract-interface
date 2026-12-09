public class Book extends Product {
    private String author;

    public Book(){

    }
    public Book(String name,double prise,String author){
         super(name, prise);
         this.author=author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
    public String getAuthor() {
        return author;
    }

    @Override
    public double getDiscount() {
        double milt;
        if (getPrise() >= 150) {
            milt = getPrise() * 0.20;
            return getPrise() - milt;
        }else{
            return getPrise();
        }
    }
}
