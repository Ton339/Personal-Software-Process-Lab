/************************************************/
/* Program Assignment: THEAW THAI STORE #4.1    */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 21/9/2025                              */
/* Description:                                 */
/* This class represents a User entity. It     */
/* stores user information including ID,       */
/* first name, last name, email, password,     */
/* ID card number, phone, and voucher count.   */
/* Provides getters and setters to access and  */
/* modify these attributes.                     */
/************************************************/

package user;

public class User {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String card;
    private String phone;
    private String vouncher;

    public User(String id, String firstName, String lastName, String email, String password, String card, String phone,
            String vouncher) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.card = card;
        this.phone = phone;
        this.vouncher = vouncher;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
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

    public String getCard() {
        return card;
    }

    public void setCard(String card) {
        this.card = card;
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
