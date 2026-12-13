public class Uesr {
    private String id;
    private String firstname;
    private String lastname;
    private String email;
    private String password;
    private String card;

    private String phone;
    private String vouncher;

    Uesr(String id, String firstname, String lastname, String email, String password,String card, String phone, String vouncher) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.password = password;
        this.card = card;
        this.phone = phone;
        this.vouncher = vouncher;
    }

    public String getCard() {
        return card;
    }

    public void setCard(String card) {
        this.card = card;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getVouncher() {
        return vouncher;
    }

    public void setVouncher(String vouncher) {
        this.vouncher = vouncher;
    }

}
