package TUAN_13;

import TUAN_12.BookNotFoundException;
import TUAN_12.DSSach;
import TUAN_12.Sach;
import TUAN_12.SachGiaoKhoa;
import TUAN_12.SachThamKhao;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class TUAN_13 {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        DSSach dsSach = new DSSach();

        try {
            int soSach = SachFile.docFile(dsSach);
            System.out.println("Da doc " + soSach + " sach tu file SACH.TXT");
        } catch (FileNotFoundException e) {
            System.out.println("Chua co file SACH.TXT. Ban hay them sach moi!");
        } catch (IOException e) {
            System.out.println("Loi doc file: " + e.getMessage());
        }

        int chon;
        do {
            hienThiMenu();
            chon = nhapSoNguyen("Nhap lua chon: ");

            try {
                switch (chon) {
                    case 1:
                        themSach(dsSach);
                        break;
                    case 2:
                        suaSach(dsSach);
                        break;
                    case 3:
                        xoaSach(dsSach);
                        break;
                    case 4:
                        timSach(dsSach);
                        break;
                    case 5:
                        dsSach.hienThiSach();
                        break;
                    case 6:
                        thongKe(dsSach);
                        break;
                    case 7:
                        xuatSachTheoNXB(dsSach);
                        break;
                    case 8:
                        SachFile.ghiFile(dsSach);
                        System.out.println("Da ghi du lieu vao file SACH.TXT");
                        break;
                    case 9:
                        int soSach = SachFile.docFile(dsSach);
                        System.out.println("Da doc " + soSach + " sach tu file SACH.TXT");
                        break;
                    case 0:
                        SachFile.ghiFile(dsSach);
                        System.out.println("Da luu du lieu. Ket thuc chuong trinh!");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le!");
                }
            } catch (BookNotFoundException e) {
                System.out.println("Loi: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Du lieu khong hop le: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi doc/ghi file: " + e.getMessage());
            }

        } while (chon != 0);
    }

    public static void hienThiMenu() {
        System.out.println("\n========== QUAN LY SACH THU VIEN ==========");
        System.out.println("1. Them sach");
        System.out.println("2. Sua sach");
        System.out.println("3. Xoa sach");
        System.out.println("4. Tim kiem sach");
        System.out.println("5. Hien thi danh sach sach");
        System.out.println("6. Thong ke tien sach");
        System.out.println("7. Xuat sach giao khoa theo nha xuat ban");
        System.out.println("8. Ghi file SACH.TXT");
        System.out.println("9. Doc file SACH.TXT");
        System.out.println("0. Luu file va thoat");
    }

    public static void themSach(DSSach dsSach) {
        Sach sach = nhapThongTinSach(null);
        dsSach.themSach(sach);
        System.out.println("Them sach thanh cong!");
    }

    public static void suaSach(DSSach dsSach) throws BookNotFoundException {
        String maSach = nhapChuoi("Nhap ma sach can sua: ");
        Sach sachCu = dsSach.timKiemSach(maSach);
        Sach sachMoi = nhapThongTinSach(sachCu);
        dsSach.suaSach(maSach, sachMoi);
        System.out.println("Cap nhat sach thanh cong!");
    }

    public static void xoaSach(DSSach dsSach) throws BookNotFoundException {
        String maSach = nhapChuoi("Nhap ma sach can xoa: ");
        dsSach.xoaSach(maSach);
        System.out.println("Xoa sach thanh cong!");
    }

    public static void timSach(DSSach dsSach) throws BookNotFoundException {
        String maSach = nhapChuoi("Nhap ma sach can tim: ");
        Sach sach = dsSach.timKiemSach(maSach);
        System.out.println(sach);
    }

    public static void thongKe(DSSach dsSach) {
        System.out.println("Tong tien sach giao khoa: " + dsSach.tongTienSachGiaoKhoa());
        System.out.println("Tong tien sach tham khao: " + dsSach.tongTienSachThamKhao());
        System.out.println("Tong tien tat ca sach: " + dsSach.tongTienTatCaSach());
        System.out.println("Trung binh don gia sach tham khao: "
                + dsSach.trungBinhDonGiaSachThamKhao());
    }

    public static void xuatSachTheoNXB(DSSach dsSach) {
        String nhaXuatBan = nhapChuoi("Nhap ten nha xuat ban: ");
        dsSach.xuatSachGiaoKhoaTheoNXB(nhaXuatBan);
    }

    public static Sach nhapThongTinSach(Sach sachCu) {
        String loaiSach;
        String maSach;

        if (sachCu == null) {
            loaiSach = nhapChuoi("Nhap loai sach (1-SGK, 2-STK): ");
            maSach = nhapChuoi("Nhap ma sach: ");
        } else {
            maSach = sachCu.getMaSach();
            if (sachCu instanceof SachGiaoKhoa) {
                loaiSach = "1";
            } else {
                loaiSach = "2";
            }
            System.out.println("Dang cap nhat sach co ma: " + maSach);
        }

        String ngayNhap = nhapChuoi("Nhap ngay nhap: ");
        double donGia = nhapSoThuc("Nhap don gia: ");
        int soLuong = nhapSoNguyen("Nhap so luong: ");
        String nhaXuatBan = nhapChuoi("Nhap nha xuat ban: ");
        int namXuatBan = nhapSoNguyen("Nhap nam xuat ban: ");

        if (loaiSach.equals("1")) {
            String tinhTrang = nhapChuoi("Nhap tinh trang (Moi/Cu): ");
            return new SachGiaoKhoa(maSach, ngayNhap, donGia,
                    soLuong, nhaXuatBan, namXuatBan, tinhTrang);
        } else if (loaiSach.equals("2")) {
            double thue = nhapSoThuc("Nhap thue: ");
            return new SachThamKhao(maSach, ngayNhap, donGia,
                    soLuong, nhaXuatBan, namXuatBan, thue);
        } else {
            throw new IllegalArgumentException("Loai sach phai la 1 hoac 2!");
        }
    }

    public static String nhapChuoi(String thongBao) {
        System.out.print(thongBao);
        return sc.nextLine();
    }

    public static int nhapSoNguyen(String thongBao) {
        while (true) {
            try {
                System.out.print(thongBao);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap mot so nguyen!");
            }
        }
    }

    public static double nhapSoThuc(String thongBao) {
        while (true) {
            try {
                System.out.print(thongBao);
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap mot so!");
            }
        }
    }
}
