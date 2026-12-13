
public class Hotel {

    private int id;
    private String name;
    private int companyID;
    private double price;
    private String facilities;
    private double rating;

    public Hotel(int id, String name, int companyID, double price, String facilities, double rating) {
        this.id = id;
        this.name = name;
        this.companyID = companyID;
        this.price = price;
        this.facilities = facilities;
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCompanyID() {
        return companyID;
    }

    public void setCompanyID(int companyID) {
        this.companyID = companyID;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getFacilities() {
        return facilities;
    }

    public void setFacilities(String facilities) {
        this.facilities = facilities;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

}
