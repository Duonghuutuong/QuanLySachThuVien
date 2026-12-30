
package TUAN_12;

import java.util.Scanner;

public class TUAN_12 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DSSach dsSach = new DSSach();

        int chon;

        do {
            System.out.println("\n========== QUAN LY SACH - TUAN 12 ==========");
            System.out.println("1. Them sach");
            System.out.println("2. Sua sach");
            System.out.println("3. Xoa sach");
            System.out.println("4. Tim kiem sach");
            System.out.println("5. Hien thi danh sach sach");
            System.out.println("6. Thong ke tien sach");
            System.out.println("7. Xuat sach giao khoa theo nha xuat ban");
            System.out.println("0. Thoat");

            chon = nhapSoNguyen(sc, "Nhap lua chon: ");

            switch (chon) {

                // 1. THEM SACH
                case 1: {
                    try {
                        System.out.println("\n1. Sach giao khoa");
                        System.out.println("2. Sach tham khao");

                        int loai = nhapSoNguyen(sc, "Chon loai sach: ");

                        Sach sachMoi;

                        if (loai == 1) {
                            sachMoi = nhapSachGiaoKhoa(sc, null);
                        } else if (loai == 2) {
                            sachMoi = nhapSachThamKhao(sc, null);
                        } else {
                            System.out.println("Loai sach khong hop le!");
                            break;
                        }

                        dsSach.themSach(sachMoi);

                        System.out.println("Them sach thanh cong!");

                    } catch (IllegalArgumentException e) {
                        System.out.println("Du lieu khong hop le: "
                                + e.getMessage());

                    } finally {
                        System.out.println("Ket thuc thao tac them sach.");
                    }

                    break;
                }

                // 2. SUA SACH
                case 2: {
                    String maSach = nhapChuoi(sc,
                            "Nhap ma sach can sua: ");

                    try {
                        Sach sachCu = dsSach.timKiemSach(maSach);

                        Sach sachMoi;

                        System.out.println(
                                "Nhap thong tin moi (giu nguyen ma sach).");

                        if (sachCu instanceof SachGiaoKhoa) {
                            sachMoi = nhapSachGiaoKhoa(
                                    sc, sachCu.getMaSach());
                        } else {
                            sachMoi = nhapSachThamKhao(
                                    sc, sachCu.getMaSach());
                        }

                        dsSach.suaSach(maSach, sachMoi);

                        System.out.println("Sua sach thanh cong!");

                    } catch (BookNotFoundException e) {
                        System.out.println(e.getMessage());

                    } catch (IllegalArgumentException e) {
                        System.out.println("Du lieu khong hop le: "
                                + e.getMessage());
                    }

                    break;
                }

                // 3. XOA SACH
                case 3: {
                    String maSach = nhapChuoi(sc,
                            "Nhap ma sach can xoa: ");

                    try {
                        dsSach.xoaSach(maSach);

                        System.out.println("Xoa sach thanh cong!");

                    } catch (BookNotFoundException e) {
                        System.out.println(e.getMessage());
                    }

                    break;
                }

                // 4. TIM KIEM SACH
                case 4: {
                    String maSach = nhapChuoi(sc,
                            "Nhap ma sach can tim: ");

                    try {
                        Sach sach = dsSach.timKiemSach(maSach);

                        System.out.println("Thong tin sach tim thay:");
                        System.out.println(sach);

                    } catch (BookNotFoundException e) {
                        System.out.println(e.getMessage());

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }

                    break;
                }

                // 5. HIEN THI DANH SACH
                case 5: {
                    System.out.println("\nDANH SACH SACH TRONG THU VIEN");

                    dsSach.hienThiSach();

                    break;
                }

                // 6. THONG KE
                case 6: {
                    System.out.println("\nTHONG KE TIEN SACH");

                    System.out.println("Tong tien sach giao khoa: "
                            + dsSach.tongTienSachGiaoKhoa());

                    System.out.println("Tong tien sach tham khao: "
                            + dsSach.tongTienSachThamKhao());

                    System.out.println("Tong tien tat ca sach: "
                            + dsSach.tongTienTatCaSach());

                    System.out.println("Trung binh don gia sach tham khao: "
                            + dsSach.trungBinhDonGiaSachThamKhao());

                    break;
                }

                // 7. XUAT SACH GIAO KHOA THEO NXB
                case 7: {
                    String nhaXuatBan = nhapChuoi(sc,
                            "Nhap ten nha xuat ban: ");

                    System.out.println("\nSACH GIAO KHOA CUA "
                            + nhaXuatBan);

                    dsSach.xuatSachGiaoKhoaTheoNXB(nhaXuatBan);

                    break;
                }

                case 0:
                    System.out.println("Ket thuc chuong trinh TUAN 12!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
                    break;
            }

        } while (chon != 0);

        sc.close();
    }

    // HAM NHAP SACH GIAO KHOA
    public static SachGiaoKhoa nhapSachGiaoKhoa(
            Scanner sc, String maSachCu) {

        String maSach;

        if (maSachCu == null) {
            maSach = nhapChuoi(sc, "Nhap ma sach: ");
        } else {
            maSach = maSachCu;
            System.out.println("Ma sach: " + maSach);
        }

        String ngayNhap = nhapChuoi(sc, "Nhap ngay nhap: ");

        double donGia = nhapSoThuc(sc, "Nhap don gia: ");

        int soLuong = nhapSoNguyen(sc, "Nhap so luong: ");

        String nhaXuatBan = nhapChuoi(sc, "Nhap nha xuat ban: ");

        int namXuatBan = nhapSoNguyen(sc, "Nhap nam xuat ban: ");

        String tinhTrang;

        do {
            tinhTrang = nhapChuoi(sc, "Nhap tinh trang (Moi/Cu): ");

            if (!tinhTrang.equalsIgnoreCase("Moi")
                    && !tinhTrang.equalsIgnoreCase("Cu")) {
                System.out.println("Chi nhap Moi hoac Cu!");
            }

        } while (!tinhTrang.equalsIgnoreCase("Moi")
                && !tinhTrang.equalsIgnoreCase("Cu"));

        return new SachGiaoKhoa(
                maSach, ngayNhap, donGia, soLuong,
                nhaXuatBan, namXuatBan, tinhTrang);
    }

    // HAM NHAP SACH THAM KHAO
    public static SachThamKhao nhapSachThamKhao(
            Scanner sc, String maSachCu) {

        String maSach;

        if (maSachCu == null) {
            maSach = nhapChuoi(sc, "Nhap ma sach: ");
        } else {
            maSach = maSachCu;
            System.out.println("Ma sach: " + maSach);
        }

        String ngayNhap = nhapChuoi(sc, "Nhap ngay nhap: ");

        double donGia = nhapSoThuc(sc, "Nhap don gia: ");

        int soLuong = nhapSoNguyen(sc, "Nhap so luong: ");

        String nhaXuatBan = nhapChuoi(sc, "Nhap nha xuat ban: ");

        int namXuatBan = nhapSoNguyen(sc, "Nhap nam xuat ban: ");

        double thue = nhapSoThuc(sc, "Nhap thue: ");

        return new SachThamKhao(
                maSach, ngayNhap, donGia, soLuong,
                nhaXuatBan, namXuatBan, thue);
    }

    // HAM NHAP CHUOI
    public static String nhapChuoi(Scanner sc, String thongBao) {
        System.out.print(thongBao);
        return sc.nextLine();
    }

    // HAM NHAP SO NGUYEN
    public static int nhapSoNguyen(Scanner sc, String thongBao) {
        while (true) {
            try {
                System.out.print(thongBao);
                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap mot so nguyen!");
            }
        }
    }

    // HAM NHAP SO THUC
    public static double nhapSoThuc(Scanner sc, String thongBao) {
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
