package TUAN_11;

public class SachGiaoKhoa extends Sach{
    private String tinhTrang;

    public SachGiaoKhoa(){

    }
    public SachGiaoKhoa(String maSach,String ngayNhap,double donGia,int soLuong,String nhaXuatBan,String tinhTrang){
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }
    public String getTinhTrang(){
        return tinhTrang;
    }
    public void setTinhTrang(String tinhTrang){
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        double thanhTien;

        if (tinhTrang.equals("Moi")) {
            thanhTien = getSoLuong() * getDonGia();
        } else {
            thanhTien = getSoLuong() * getDonGia() * 0.5;
        }

        return thanhTien;
    }
    @Override
    public String toString(){
        return super.toString()
                +",tinh trang" +tinhTrang
                +",thanh tien" +tinhThanhTien();
    }

}