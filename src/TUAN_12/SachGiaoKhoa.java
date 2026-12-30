package TUAN_12;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {

    }

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia,
                        int soLuong, String nhaXuatBan, int namXuatBan,
                        String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, namXuatBan);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        double thanhTien;

        if ("Moi".equalsIgnoreCase(tinhTrang)) {
            thanhTien = getSoLuong() * getDonGia();
        } else {
            thanhTien = getSoLuong() * getDonGia() * 0.5;
        }

        return thanhTien;
    }

    @Override
    public String toString() {
        return "Sach giao khoa: [" + super.toString()
                + ", tinhTrang=" + tinhTrang
                + ", thanhTien=" + tinhThanhTien() + "]";
    }
}
