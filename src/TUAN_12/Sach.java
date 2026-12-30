package TUAN_12;

import java.util.Calendar;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String ngayNhap;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;
    private int namXuatBan;

    public Sach() {

    }

    public Sach(String maSach, String ngayNhap, double donGia,
                int soLuong, String nhaXuatBan, int namXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.setSoLuong(soLuong);
        this.nhaXuatBan = nhaXuatBan;
        this.setNamXuatBan(namXuatBan);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    // Tuan 12: so luong khong duoc la so am.
    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("So luong khong duoc la so am!");
        }
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    // Tuan 12: nam xuat ban phai tu 1500 den nam hien tai.
    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Calendar.getInstance().get(Calendar.YEAR);

        if (namXuatBan < 1500 || namXuatBan > namHienTai) {
            throw new IllegalArgumentException(
                    "Nam xuat ban phai tu 1500 den " + namHienTai + "!");
        }
        this.namXuatBan = namXuatBan;
    }

    public abstract double tinhThanhTien();

    @Override
    public String toString() {
        return "maSach=" + maSach
                + ", ngayNhap=" + ngayNhap
                + ", donGia=" + donGia
                + ", soLuong=" + soLuong
                + ", nhaXuatBan=" + nhaXuatBan
                + ", namXuatBan=" + namXuatBan;
    }
}
