package TUAN_12;

import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> dsSach;

    public DSSach() {
        dsSach = new ArrayList<>();
    }

    public ArrayList<Sach> getDanhSachSach() {
        return new ArrayList<>(dsSach);
    }

    public void themSach(Sach sach) {
        if (sach == null) {
            throw new IllegalArgumentException("Sach khong duoc rong!");
        }

        for (Sach s : dsSach) {
            if (s.getMaSach().equalsIgnoreCase(sach.getMaSach())) {
                throw new IllegalArgumentException("Ma sach da ton tai!");
            }
        }

        dsSach.add(sach);
    }

    public Sach timKiemSach(String maSach) throws BookNotFoundException {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach khong duoc rong!");
        }

        for (Sach s : dsSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }

        throw new BookNotFoundException("Khong tim thay sach co ma: " + maSach);
    }

    public void suaSach(String maSach, Sach sachMoi) throws BookNotFoundException {
        if (sachMoi == null) {
            throw new IllegalArgumentException("Thong tin sach moi khong duoc rong!");
        }

        for (int i = 0; i < dsSach.size(); i++) {
            if (dsSach.get(i).getMaSach().equalsIgnoreCase(maSach)) {
                if (!sachMoi.getMaSach().equalsIgnoreCase(maSach)) {
                    throw new IllegalArgumentException("Khong duoc thay doi ma sach khi cap nhat!");
                }
                dsSach.set(i, sachMoi);
                return;
            }
        }

        throw new BookNotFoundException("Khong tim thay sach de sua: " + maSach);
    }

    public void xoaSach(String maSach) throws BookNotFoundException {
        Sach sach = timKiemSach(maSach);
        dsSach.remove(sach);
    }

    public void hienThiSach() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sach sach dang rong!");
            return;
        }

        for (Sach s : dsSach) {
            System.out.println(s);
        }
    }

    public double tongTienSachGiaoKhoa() {
        double tongTien = 0;

        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                tongTien = tongTien + s.tinhThanhTien();
            }
        }

        return tongTien;
    }

    public double tongTienSachThamKhao() {
        double tongTien = 0;

        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                tongTien = tongTien + s.tinhThanhTien();
            }
        }

        return tongTien;
    }

    public double tongTienTatCaSach() {
        double tongTien = 0;

        for (Sach s : dsSach) {
            tongTien = tongTien + s.tinhThanhTien();
        }

        return tongTien;
    }

    public double trungBinhDonGiaSachThamKhao() {
        double tongDonGia = 0;
        int dem = 0;

        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia = tongDonGia + s.getDonGia();
                dem++;
            }
        }

        if (dem == 0) {
            return 0;
        }

        return tongDonGia / dem;
    }

    public void xuatSachGiaoKhoaTheoNXB(String nhaXuatBan) {
        boolean timThay = false;

        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa
                    && s.getNhaXuatBan().equalsIgnoreCase(nhaXuatBan)) {
                System.out.println(s);
                timThay = true;
            }
        }

        if (!timThay) {
            System.out.println("Khong co sach giao khoa cua nha xuat ban nay!");
        }
    }

    public void lamRongDanhSach() {
        dsSach.clear();
    }
}
