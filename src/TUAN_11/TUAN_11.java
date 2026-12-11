package TUAN_11;

import java.util.ArrayList;

public class TUAN_11 {
    public static void main(String[] args) {

        ArrayList<Sach> dsSach = new ArrayList<>();

        SachGiaoKhoa sgk1 = new SachGiaoKhoa(
                "SGK01", "10/12/2026",
                20000, 10, "NXB Giao Duc", "Moi");

        SachGiaoKhoa sgk2 = new SachGiaoKhoa(
                "SGK02", "10/12/2026",
                30000, 5, "NXB Giao Duc", "Cu");

        SachThamKhao stk1 = new SachThamKhao(
                "STK01", "10/12/2026",
                50000, 4, "NXB Tre", 10000);

        SachThamKhao stk2 = new SachThamKhao(
                "STK02", "10/12/2026",
                60000, 3, "NXB Tre", 15000);

        dsSach.add(sgk1);
        dsSach.add(sgk2);
        dsSach.add(stk1);
        dsSach.add(stk2);

        double tongTien = 0;

        System.out.println("DANH SACH SACH TRONG THU VIEN");

        for (Sach s : dsSach) {
            System.out.println(s);
            tongTien = tongTien + s.tinhThanhTien();
        }

        System.out.println("--------------------------------");
        System.out.println("Tong tien tat ca sach: " + tongTien);
    }
}