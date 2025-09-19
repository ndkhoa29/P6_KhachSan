package Test;

import java.util.Scanner;

import Class.KhachSan;

public class Main {

    public static void main(String[] args108) {
        Scanner sc108 = new Scanner(System.in);

        KhachSan ql108 = new KhachSan();

        ql108.nhapDanhSach(sc108);

        System.out.print("Nhap vao khach tro can tinh tien: ");
        int cmnd108 = sc108.nextInt();

        System.out.println("==> Tong tien la: " + ql108.tinhTien(cmnd108));

        sc108.close();
    }
}