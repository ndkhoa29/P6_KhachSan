package Class;

import java.util.Scanner;

public class KhachTro extends Nguoi {
    private int soNgayTro108;
    private String loaiPhong108;
    private double giaPhong108;

    public KhachTro() {

    }

    public KhachTro(String hoTen108, int CMND108, int soNgayTro108, String loaiPhong108, double giaPhong108) {
        this.hoTen108 = hoTen108;
        this.CMND108 = CMND108;
        this.soNgayTro108 = soNgayTro108;
        this.loaiPhong108 = loaiPhong108;
        this.giaPhong108 = giaPhong108;
    }

    public void nhapThongTin(Scanner sc108) {
        super.nhapThongTin(sc108);

        System.out.print("\tNhap so ngay tro: ");
        soNgayTro108 = sc108.nextInt();
        sc108.nextLine();
        System.out.print("\tNhap loai phong: ");
        loaiPhong108 = sc108.nextLine();
        System.out.print("\tNhap gia phong: ");
        giaPhong108 = sc108.nextDouble();
        sc108.nextLine();
    }

    public void hienThiThongTin() {
        super.hienThiThongTin();

        System.out.println("\tSo ngay tro: " + soNgayTro108);
        System.out.println("\tLoai phong: " + loaiPhong108);
        System.out.println("\tGia phong: " + giaPhong108);
    }

    public int getSoNgayTro() {
        return soNgayTro108;
    }

    public double getGiaPhong() {
        return giaPhong108;
    }
}