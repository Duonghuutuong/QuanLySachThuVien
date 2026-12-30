package TUAN_13;

import TUAN_12.DSSach;
import TUAN_12.Sach;
import TUAN_12.SachGiaoKhoa;
import TUAN_12.SachThamKhao;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class SachFile {
    private static final String TEN_FILE = "SACH.TXT";

    public static void ghiFile(DSSach dsSach) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TEN_FILE))) {
            for (Sach s : dsSach.getDanhSachSach()) {
                String dong;

                if (s instanceof SachGiaoKhoa) {
                    SachGiaoKhoa sgk = (SachGiaoKhoa) s;
                    dong = "SGK|" + s.getMaSach()
                            + "|" + s.getNgayNhap()
                            + "|" + s.getDonGia()
                            + "|" + s.getSoLuong()
                            + "|" + s.getNhaXuatBan()
                            + "|" + s.getNamXuatBan()
                            + "|" + sgk.getTinhTrang();
                } else {
                    SachThamKhao stk = (SachThamKhao) s;
                    dong = "STK|" + s.getMaSach()
                            + "|" + s.getNgayNhap()
                            + "|" + s.getDonGia()
                            + "|" + s.getSoLuong()
                            + "|" + s.getNhaXuatBan()
                            + "|" + s.getNamXuatBan()
                            + "|" + stk.getThue();
                }

                bw.write(dong);
                bw.newLine();
            }
        }
    }

    public static int docFile(DSSach dsSach) throws IOException {
        int soSachDocDuoc = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(TEN_FILE))) {
            dsSach.lamRongDanhSach();
            String dong;
            int soDong = 0;

            while ((dong = br.readLine()) != null) {
                soDong++;
                try {
                    String[] data = dong.split("\\|", -1);

                    if (data.length != 8) {
                        throw new IllegalArgumentException("Sai so luong du lieu tren dong " + soDong);
                    }

                    String loaiSach = data[0];
                    String maSach = data[1];
                    String ngayNhap = data[2];
                    double donGia = Double.parseDouble(data[3]);
                    int soLuong = Integer.parseInt(data[4]);
                    String nhaXuatBan = data[5];
                    int namXuatBan = Integer.parseInt(data[6]);

                    if (loaiSach.equalsIgnoreCase("SGK")) {
                        SachGiaoKhoa sgk = new SachGiaoKhoa(
                                maSach, ngayNhap, donGia, soLuong,
                                nhaXuatBan, namXuatBan, data[7]);
                        dsSach.themSach(sgk);
                    } else if (loaiSach.equalsIgnoreCase("STK")) {
                        double thue = Double.parseDouble(data[7]);
                        SachThamKhao stk = new SachThamKhao(
                                maSach, ngayNhap, donGia, soLuong,
                                nhaXuatBan, namXuatBan, thue);
                        dsSach.themSach(stk);
                    } else {
                        throw new IllegalArgumentException("Loai sach khong hop le tren dong " + soDong);
                    }

                    soSachDocDuoc++;
                } catch (IllegalArgumentException e) {
                    System.out.println("Bo qua dong " + soDong + ": " + e.getMessage());
                }
            }
        }

        return soSachDocDuoc;
    }
}
