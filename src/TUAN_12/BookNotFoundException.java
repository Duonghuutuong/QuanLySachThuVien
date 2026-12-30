package TUAN_12;

public class BookNotFoundException extends Exception {
    public BookNotFoundException(String thongBao) {
        super(thongBao);
    }
}
