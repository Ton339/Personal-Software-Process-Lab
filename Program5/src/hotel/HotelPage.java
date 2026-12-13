/************************************************/
/* Program Assignment: THEAW THAI STORE #4.1    */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 21/9/2025                              */
/* Description:                                 */
/* This class represents the Hotel Page for a   */
/* selected company. It displays a list of      */
/* hotels with details such as name, price,     */
/* facilities, and rating. Users can toggle     */
/* currency between Baht and Dollar, or return  */
/* to the Home Page.                            */
/************************************************/

package hotel;

import java.util.Scanner;
import company.Companies;
import page.Page;

public class HotelPage {

    /**
     * ฟังก์ชันแสดงรายการโรงแรมของบริษัทที่เลือก
     * 
     * @param company  บริษัทเจ้าของโรงแรม
     * @param hotels   รายการโรงแรมที่ต้องการแสดง
     * @param isDollar true = แสดงราคาเป็นดอลลาร์, false = แสดงราคาเป็นบาท
     */
    private static void printHotels(Companies company, Hotel[] hotels, boolean isDollar) {
        // กำหนดสกุลเงิน (฿ หรือ $)
        String currency = isDollar ? "$" : "฿";
        // อัตราแลกเปลี่ยน: 1 ดอลลาร์ = 33 บาท
        double rate = isDollar ? 1.0 / 33.0 : 1.0;

        // พิมพ์หัวตาราง
        System.out.println("========== " + company.getName() + " ==========");
        System.out.printf("%-5s %-25s %-15s %-35s %-6s%n",
                "#", "Name", "Price/Day(" + currency + ")", "Facilities", "Rating");

        // วนลูปแสดงแต่ละโรงแรม
        if (hotels != null) {
            for (int i = 0; i < hotels.length; i++) {
                System.out.printf("%-5d %-25s %-15.2f %-35s %-6.2f%n",
                        i + 1, // ลำดับที่
                        hotels[i].getName(), // ชื่อโรงแรม
                        hotels[i].getPrice() * rate, // ราคาต่อวัน (คูณอัตราแลกเปลี่ยน)
                        hotels[i].getFacilities(), // สิ่งอำนวยความสะดวก
                        hotels[i].getRating()); // คะแนนรีวิว
            }
        }
        System.out.println("===============================");
    }

    /**
     * ฟังก์ชันหลักสำหรับหน้า HotelPage
     * แสดงโรงแรมของบริษัท และให้ผู้ใช้เลือกการจัดเรียงหรือกลับไปหน้า Home
     */
    public static Page render(Companies company) throws Exception {
        Scanner input = new Scanner(System.in);

        // โหลดโรงแรมตาม companyID ที่เลือกมา
        Hotel[] hotels = ManageHotel.getHotelsListByComID(company.getId());
        // เรียงโรงแรมตาม id เริ่มต้น (น้อยไปมาก)
        hotels = ManageHotel.sortByIndexASC(hotels);
        boolean isDollar = false; // ค่าเริ่มต้นใช้เงินบาท

        // วนลูปจนกว่าผู้ใช้จะเลือกกลับ (Q)
        while (true) {
            // แสดงโรงแรมทั้งหมดในตาราง
            printHotels(company, hotels, isDollar);

            // แสดงเมนูให้ผู้ใช้เลือก
            System.out.print("1.Show By Price DESC\r\n" + //
                    "2.Show By Rating ASC\r\n" + //
                    "Enter Q to Return :");

            // รับค่าจากผู้ใช้
            String control = input.nextLine();

            // จัดการตามตัวเลือก
            if (control.equals("1")) {
                hotels = ManageHotel.sortByPriceDESC(hotels); // เรียงตามราคา (มาก → น้อย)
            } else if (control.equals("2")) {
                hotels = ManageHotel.sortByRatingASC(hotels); // เรียงตามคะแนน (น้อย → มาก)
            } else if (control.equalsIgnoreCase("Q")) {
                return Page.HOME; // กลับไปหน้า Home
            } else {
                // ถ้าผู้ใช้ใส่ค่าที่ไม่ถูกต้อง
                System.out.println("Error: " + control + " is not a valid input.");
            }
        }
    }
}
