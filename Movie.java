public class Movie extends Product{
private String director;

    public Movie() {

    }
    public Movie(String name,double prise,String director) {
        super(name, prise);
        this.director=director;
    }

    public String getDirector() {
        return director;
    }
    public void setDirector(String director) {
        this.director = director;
    }


    @Override
    public double getDiscount() {
        double milt;
        if (getPrise() >= 100) {
            milt = getPrise() * 0.10;
            return getPrise() - milt;
        }else{
            return getPrise();
        }
    }
}
