/************************************************/
/* Program Assignment: THEAW THAI STORE #8      */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 28/10/2025                             */
/* Description:                                 */
/*  This class is responsible for managing hotel bookings.     */
/*  It provides methods to:                      */
/*    - Read and store bookings into an ArrayList*/
/*    - Update booking quantities with voucher   */
/*      validation to ensure users cannot exceed */
/*      their voucher limits                     */
/*    - Write all updated booking data back to   */
/*      the booking file when exiting the page   */
/*                                               */
/*  The system prevents overbooking if a user    */
/*  runs out of vouchers, but allows reducing or */
/*  deleting existing bookings.                  */
/************************************************/

package booking;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import user.User;

public class ManageBooking {
    // โหลดข้อมูลการจองทั้งหมดเป็น ArrayList<Booking> เพื่อใช้งานในระบบ
    public static ArrayList<Booking> readBookingsFormText() throws Exception {
        Path p1 = Paths.get(util.FilePath.BOOKING_FILE);
        ArrayList<Booking> bookings = new ArrayList<>();

        if (!Files.exists(p1)) {
            return bookings; // ถ้าไม่มีไฟล์ให้คืน list เปล่า
        }
        List<String> lines = Files.readAllLines(p1);
        for (String line : lines) {
            String[] cut = line.split("\t");
            String hotelId = cut[0];
            int bookingQty = Integer.parseInt(cut[1]);
            String userId = cut[2];

            bookings.add(new Booking(hotelId, bookingQty, userId)); // เพิ่มข้อมูลแต่ละรายการ
        }
        return bookings;
    }

    // อัปเดตจำนวนห้องที่จอง โดยตรวจสอบ voucher ของ user ด้วย
    public static void updateBooking(ArrayList<Booking> bookings, String hotelId, int qtyChange, User user) {
        String userId = user.getId();

        // === หา voucher ที่ user ใช้ไปแล้ว ===
        int usedVoucher = 0;
        // loop การจองทั้งหมด ถ้า่เป็นของ user คนนี้ ให้บวกจำนวนห้องที่จองไปแล้ว
        for (Booking b : bookings) {
            if (b.getUserId().equals(userId)) {
                usedVoucher += b.getBookingQuantity();
            }
        }

        int totalVoucher = Integer.parseInt(user.getVouncher()); // voucher ทั้งหมดของ user
        int remainVoucher = totalVoucher - usedVoucher; // voucher ที่เหลือ

        // === หา booking เดิมของโรงแรมนี้ (ถ้ามีอยู่แล้ว) ===
        Booking target = null;
        for (Booking b : bookings) {
            if (b.getHotelId().equals(hotelId) && b.getUserId().equals(userId)) {
                target = b;
                break;
            }
        }

        // ===ส่วนตรวจสอบการเพิ่มหรือลดการจอง ===
        if (qtyChange > 0) {
            // ถ้าเป็นการ "เพิ่ม" แต่ voucher หมดแล้ว → ห้ามเพิ่ม
            if (remainVoucher <= 0) {
                System.out.println("Vouncher Exceed!");
                return;
            }

            // ถ้ามี booking เดิม ให้ อัปเดตจำนวน
            if (target != null) {
                int newQty = target.getBookingQuantity() + qtyChange;

                // ตรวจสอบว่าจำนวนใหม่เกิน voucher ที่ user มีไหม
                if (newQty > totalVoucher) {
                    // System.out.println("เกิน");
                    return;
                }

                target.setBookingQuantity(newQty);
                // System.out.println("updated booking: " + newQty + " hotel " + hotelId);
            } else {// ถ้ายังไม่มี booking เดิม ให้ เพิ่มใหม่

                if (qtyChange > remainVoucher) { // ถ้าเพิ่มเกิน voucher
                    System.out.println("Vouncher Exceed!");
                    return;
                }

                bookings.add(new Booking(hotelId, qtyChange, userId)); // เพิ่ม booking ใหม่
                // System.out.println("created new booking: " + qtyChange + " hotel " +
                // hotelId);
            }

        } else if (qtyChange < 0) {// ถ้าเป็นการ "ลด"

            if (target == null) {
                // System.out.println("Not exist booking");
                return;
            }

            int newQty = target.getBookingQuantity() + qtyChange; // คำนวณจำนวนใหม่หลังลด

            // ถ้าลดจนเหลือ 0 หรือติดลบ → ลบออกจาก list
            if (newQty <= 0) {
                bookings.remove(target);
                // System.out.println("ลบ " + hotelId);
            } else {// ถ้ายังเหลือ ให้ อัปเดตจำนวนใหม่
                target.setBookingQuantity(newQty);
                // System.out.println("ลด" + newQty + " hotel : " + hotelId);
            }
        }
    }

    // เขียนข้อมูลทั้งหมดกลับลงไฟล์ Booking.txt
    static void writeBookingToFile(ArrayList<Booking> bookings) throws Exception {
        Path p1 = Paths.get(util.FilePath.BOOKING_FILE); // ระบุ path ของไฟล์
        if (!Files.exists(p1)) { // ถ้าไม่มีไฟล์ให้แจ้งเตือน
            System.out.println("File " + util.FilePath.BOOKING_FILE + " not found");
            return;
        }

        ArrayList<String> lines = new ArrayList<>(); // list สำหรับเก็บแต่ละบรรทัดของข้อมูล
        for (Booking b : bookings) {
            // สร้าง string แทนหนึ่งบรรทัด: hotelId, bookingQuantity, userId
            String line = b.getHotelId() + "\t" +
                    b.getBookingQuantity() + "\t" +
                    b.getUserId();
            lines.add(line); // เพิ่มบรรทัดลง list
        }

        Files.write(p1, lines); // เขียนข้อมูลทั้งหมดกลับลงไฟล์
    }
}