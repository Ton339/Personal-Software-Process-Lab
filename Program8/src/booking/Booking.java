/************************************************/
/* Program Assignment: THEAW THAI STORE #8      */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 22/10/2025                             */
/* Description:                                 */
/*    This class represents a hotel booking     */
/*    record. It stores the hotel ID, the       */
/*    number of bookings, and the user ID of    */
/*    the person who made the booking.          */
/*    It provides getter and setter methods to  */
/*    access and modify each field.             */
/************************************************/

package booking;

public class Booking {
    private String hotelId;
    private int bookingQuantity;
    private String userId;

    public Booking(String hotelId, int bookingQuantity, String userId) {
        this.hotelId = hotelId;
        this.bookingQuantity = bookingQuantity;
        this.userId = userId;
    }

    public String getHotelId() {
        return hotelId;
    }

    public void setHotelId(String hotelId) {
        this.hotelId = hotelId;
    }

    public int getBookingQuantity() {
        return bookingQuantity;
    }

    public void setBookingQuantity(int bookingQuantity) {
        this.bookingQuantity = bookingQuantity;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

}
