package TUAN_12;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {

    }

    public SachThamKhao(String maSach, String ngayNhap, double donGia,
                        int soLuong, String nhaXuatBan, int namXuatBan,
                        double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, namXuatBan);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toString() {
        return "Sach tham khao: [" + super.toString()
                + ", thue=" + thue
                + ", thanhTien=" + tinhThanhTien() + "]";
    }
}
