package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class KhachSan {
    private ArrayList<KhachTro> ds108;

    public KhachSan() {
        ds108 = new ArrayList<KhachTro>(10);
    }

    public void themKhachTro(KhachTro kt108) {
        ds108.add(kt108);
    }

    public void nhapDanhSach(Scanner sc108) {
        KhachTro khach108;

        System.out.print("Nhap vao so luong khach: ");
        int n108 = sc108.nextInt();
        sc108.nextLine();

        System.out.println("Nhap vao thong tin khach tro:");
        for (int i108 = 0; i108 < n108; i108++) {
            System.out.println("Khach tro thu " + (i108 + 1) + " la:");
            khach108 = new KhachTro();
            khach108.nhapThongTin(sc108);
            themKhachTro(khach108);
        }
    }

    public void hienThiDanhSach() {
        for (KhachTro khach108 : ds108) {
            khach108.hienThiThongTin();
        }
    }

    public double tinhTien(int CMND108) {
        double tien108 = 0;

        for (KhachTro khach108 : ds108) {
            if (khach108.getCMND() == CMND108) {
                tien108 = khach108.getSoNgayTro() * khach108.getGiaPhong();
            }
        }

        return tien108;
    }
}