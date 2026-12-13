/************************************************/
/* Program Assignment: THEAW THAI STORE #8      */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 22/10/2025                             */
/* Description:                                 */
/*  This class handles the hotel booking page    */
/*  where users can view hotels, make bookings,  */
/*  modify booking quantities, and save results. */
/*                                               */
/*  Functions included:                          */
/*   - printHotels(): Display list of hotels     */
/*   - printGuide(): Show booking instructions   */
/*   - render(): Main page loop handling user    */
/*     input, loading/saving bookings, and       */
/*     interacting with ManageBooking.java       */
/************************************************/

package booking;

import java.util.ArrayList;
import java.util.Scanner;
import hotel.Hotel;
import hotel.ManageHotel;
import page.Page;
import user.User;

public class BookingPage {
    public static void printHotels(Hotel[] hotels, boolean isDollar) {
        // อัตราแลกเปลี่ยน: 1 ดอลลาร์ = 33 บาท
        double rate = isDollar ? 1.0 / 33.0 : 1.0;

        // พิมพ์หัวตาราง
        System.out.println("============ Hotels ============");
        System.out.printf("%-5s %-25s %-15s %-35s %-6s%n",
                "#", "Name", "Price/Day", "Facilities", "Rating");

        // วนลูปแสดงข้อมูลแต่ละโรงแรม
        if (hotels != null) {
            for (int i = 0; i < hotels.length; i++) {
                System.out.printf("%-5d %-25s %-15.2f %-35s %-6.2f%n",
                        i + 1, // ลำดับที่
                        hotels[i].getName(), // ชื่อโรงแรม
                        hotels[i].getPrice() * rate, // ราคาต่อวัน
                        hotels[i].getFacilities(), // สิ่งอำนวยความสะดวก
                        hotels[i].getRating()); // คะแนนรีวิว
            }
        }
        System.out.println("===============================");
    }

    /** แสดงคู่มือวิธีการจองโรงแรม */
    private static void printGuide() {
        System.out.println("============ Booking Guide ============\r\n"
                + "To book hotels:\r\n"
                + "\tEnter hotel number and the amount of rooms you want to book.\r\n"
                + "\tExample : 1 3 (Book 3 rooms from Urban Stay)\r\n"
                + "To change booking:\r\n"
                + "\t+ to increase rooms.\r\n"
                + "\tExample : 1 +1 ( Add 1 booking to Urban Stay : total of 4 )\r\n"
                + "\t- to decrease rooms.\r\n"
                + "\tExample : 1 -3 ( Remove 3 booking from Urban Stay : total of 1)\r\n"
                + "====================================");
    }

    public static Page displayPage(User user) throws Exception {
        Scanner sc = new Scanner(System.in);
        String control = "";

        // โหลดข้อมูลการจองทั้งหมดจากไฟล์
        ArrayList<Booking> allBookings = ManageBooking.readBookingsFormText();

        // โหลดและแสดงรายการโรงแรมทั้งหมด
        Hotel[] hotels = ManageHotel.getHotelsList();
        hotels = ManageHotel.sortByIndexASC(hotels);
        printHotels(hotels, false);

        // === ลูปหลักของหน้า Booking ===
        while (true) {
            System.out.println("\nOptions :");
            System.out.println("1. Display Hotels");
            System.out.println("2. Booking Guide");
            System.out.println("Q. Exit");
            System.out.print("Select : ");
            control = sc.nextLine().trim(); // รับค่าคำสั่งจากผู้ใช้

            switch (control.toUpperCase()) {
                case "1": // แสดงรายชื่อโรงแรมอีกครั้ง
                    printHotels(hotels, false);
                    break;

                case "2": // แสดงคู่มือการใช้งาน
                    printGuide();
                    break;

                case "Q": // กด Q เพื่อออกจากหน้านี้
                    ManageBooking.writeBookingToFile(allBookings); // เขียนข้อมูลกลับลงไฟล์
                    System.out.println("Booking saved.");
                    return Page.HOME; // กลับหน้า Home

                default:
                    try {
                        // ตรวจสอบรูปแบบ input เช่น "1 2" หรือ "5 -2"
                        String[] parts = control.split(" ");
                        if (parts.length == 2) {
                            int hotelIndex = Integer.parseInt(parts[0]); // index โรงแรม
                            int bookingQty = Integer.parseInt(parts[1]); // จำนวนที่เพิ่ม/ลด

                            // ตรวจสอบว่าหมายเลขโรงแรมถูกต้องหรือไม่
                            if (hotelIndex >= 1 && hotelIndex <= hotels.length) {
                                String hotelId = hotels[hotelIndex - 1].getId(); // หา hotelId จาก index
                                ManageBooking.updateBooking(allBookings, hotelId, bookingQty, user);
                            } else {
                                System.out.println("Input Invalid!");
                            }
                        } else {
                            System.out.println("Input Invalid!");
                        }
                    } catch (Exception e) {
                        System.out.println("Input Invalid!");
                    }
                    break;
            }
        }
    }
}
