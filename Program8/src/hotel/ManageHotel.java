/************************************************/
/* Program Assignment: THEAW THAI STORE #4.1    */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 21/9/2025                              */
/* Description:                                 */
/* This class manages hotel data. It reads      */
/* hotel information from HOTEL.txt, creates    */
/* Hotel objects, and provides methods to       */
/* retrieve all hotels or filter them by        */
/* company ID.                                  */
/************************************************/

package hotel;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ManageHotel {

    // อ่านข้อมูลโรงแรมจากไฟล์ HOTEL.txt แล้วแปลงเป็นอาร์เรย์ของ Hotel
    public static Hotel[] readHotelsFormText() throws Exception {
        Path p1 = Paths.get(util.FilePath.HOTEL_FILE); // ระบุ path ของไฟล์
        if (!Files.exists(p1)) { // เช็คว่าไฟล์มีอยู่หรือไม่
            System.out.println("File " + util.FilePath.HOTEL_FILE + " not found");
            return null; // ถ้าไม่มีไฟล์ ให้ return null
        }
        List<String> lines = Files.readAllLines(p1); // อ่านทุกบรรทัดในไฟล์
        Hotel[] hotels = new Hotel[lines.size()]; // สร้าง array ขนาดเท่าจำนวนบรรทัด

        // วนลูปเพื่อสร้าง object Hotel จากข้อมูลแต่ละบรรทัด
        for (int i = 0; i < lines.size(); i++) {
            String[] cut = lines.get(i).split("\t"); // แยกข้อมูลด้วย tab
            String id = (cut[0]); // index 0 → id
            String name = cut[1]; // index 1 → ชื่อโรงแรม
            int companyID = Integer.parseInt(cut[2]); // index 2 → companyID
            double price = Double.parseDouble(cut[3].replace("฿", "")); // index 3 → ราคา (ตัดสัญลักษณ์ ฿ ออกก่อน)
            String facilities = cut[4]; // index 4 → สิ่งอำนวยความสะดวก
            double rating = Double.parseDouble(cut[5]); // index 5 → คะแนนรีวิว
            Hotel hotel = new Hotel(id, name, companyID, price, facilities, rating); // สร้าง object
            hotels[i] = hotel; // ใส่ลง array
        }
        return hotels;
    }

    // ดึง list โรงแรมทั้งหมด (อ่านตรงจากไฟล์)
    public static Hotel[] getHotelsList() throws Exception {
        Hotel[] hotelList = readHotelsFormText();
        return hotelList;
    }

    // ดึง list โรงแรมที่กรองด้วย companyID
    public static Hotel[] getHotelsListByComID(int companyID) throws Exception {
        Hotel[] hotelList = readHotelsFormText();
        if (hotelList == null) {
            return null; // ถ้าไม่มีโรงแรม ให้ return null
        }

        ArrayList<Hotel> filteredHotels = new ArrayList<>();
        // วนลูปหาโรงแรมที่ companyID ตรงกับที่ส่งเข้ามา
        for (int i = 0; i < hotelList.length; i++) {
            if (hotelList[i].getCompanyID() == companyID) {
                filteredHotels.add(hotelList[i]);
            }
        }

        // แปลงจาก ArrayList → Array
        Hotel[] result = new Hotel[filteredHotels.size()];
        for (int i = 0; i < filteredHotels.size(); i++) {
            result[i] = filteredHotels.get(i);
        }
        return result;
    }

    // เรียงลำดับโรงแรมตาม id จากน้อยไปมาก (ใช้ Insertion Sort)
    public static Hotel[] sortByIndexASC(Hotel[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Hotel key = arr[i];
            int j = i - 1;

            // ถ้า id ของ arr[j] > key.id → เลื่อนค่าไปข้างหน้า
            while (j >= 0 && Integer.parseInt(arr[j].getId()) > Integer.parseInt(key.getId())) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key; // แทรกค่าในตำแหน่งที่ถูกต้อง
        }
        return arr;
    }

    // เรียงลำดับโรงแรมตามราคา จากมากไปน้อย (ใช้ Insertion Sort)
    public static Hotel[] sortByPriceDESC(Hotel[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Hotel key = arr[i];
            int j = i - 1;

            // ถ้า price ของ arr[j] < key.price → เลื่อนค่าไปข้างหน้า
            while (j >= 0 && arr[j].getPrice() < key.getPrice()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key; // แทรกค่าในตำแหน่งที่ถูกต้อง
        }
        return arr;
    }

    // เรียงลำดับโรงแรมตาม rating จากน้อยไปมาก (ใช้ Insertion Sort)
    public static Hotel[] sortByRatingASC(Hotel[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Hotel key = arr[i];
            int j = i - 1;

            // ถ้า rating ของ arr[j] > key.rating → เลื่อนค่าไปข้างหน้า
            while (j >= 0 && arr[j].getRating() > key.getRating()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key; // แทรกค่าในตำแหน่งที่ถูกต้อง
        }
        return arr;
    }
}