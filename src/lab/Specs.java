package lab;

/**
 * ==========================================================================
 *  ส่วน B — ฝึกเขียน Spec (JavaDoc) เอง
 * --------------------------------------------------------------------------
 *  โค้ดข้างล่างนี้ "ทำงานถูกต้องแล้ว" — ห้ามแก้ตัวโค้ด
 *  หน้าที่ของนิสิต: อ่านโค้ด แล้วเติม JavaDoc ให้แต่ละเมธอด
 *
 *  ต้องมีอย่างน้อย:
 *    - บรรทัดสรุปว่าเมธอด "ทำอะไร" (what, ไม่ใช่ how)
 *    - @param   ของทุกพารามิเตอร์ พร้อมข้อจำกัด (pre-condition)
 *    - @return  อธิบายค่าที่คืน (post-condition)
 *    - @throws  ทุก exception ที่โยน พร้อมเงื่อนไข
 * ==========================================================================
 */
public class Specs {
    // TODO ข้อ 4: เขียน JavaDoc ให้เมธอดนี้
    /**
     * ฟังชั่นนี้ทำการค้นหาตำเเหน่งเเรกที่เจอ key ที่กำหนดในอาเรย์ arr
     * @param arr อาเรย์ที่ค้นหา
     * @param key ค่าที่ค้นหา
     * @return ตำเเหน่งอาเรย์ ถ้าไม่เจอจะส่ง -1
     * @throws IllegalArgumentException ถ้า arr เป็น null
     */
    public static int firstIndexOf(int[] arr, int key) {
        if (arr == null) throw new IllegalArgumentException("arr must not be null");
        for (int i = 0; i < arr.length; i++)
            if (arr[i] == key) return i;
        return -1;
    }

    // TODO ข้อ 5: เขียน JavaDoc ให้เมธอดนี้
    /**
     * ฟังชั่นนี้ทำการคำนวณหาพื้นที่ของวงกลมจากรัศมีที่กำหนด
     * 
     * @param radius รัศมีของวงกลม ต้องมีค่า >= 0
     * @return พื้นที่ของวงกลมที่คำนวณได้
     * @throws IllegalArgumentException ถ้ารัศมี มีค่าน้อยกว่า 0
     */
    public static double circleArea(double radius) {
        if (radius < 0) throw new IllegalArgumentException("radius must be >= 0");
        return Math.PI * radius * radius;
    }

    // TODO ข้อ 6: เขียน JavaDoc ให้เมธอดนี้
    //   (เมธอดนี้ตัดช่องว่างหน้า-หลัง แล้วแปลงเป็นตัวพิมพ์เล็ก;
    //    input null ให้คืน string ว่าง)

    /**
     * ฟังชั่นนี้ทำการตัดช่องว่างทั้งหน้าและหลังข้อความ และแปลงตัวอักษรทั้งหมดให้เป็นตัวพิมพ์เล็ก
     * @param s ข้อความที่ต้องการจัดการ สามารถเป็น null ได้
     * @return ข้อความที่ถูกตัดช่องว่างหน้าหลังและเป็นตัวพิมพ์เล็กแล้ว หรือคืนค่า String ว่าง ("") ถ้า s เป็น null
     */
    public static String normalize(String s) {
        if (s == null) return "";
        return s.trim().toLowerCase();
    }
}
