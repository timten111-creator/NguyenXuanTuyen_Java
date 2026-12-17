package com.example;
import java.util.Scanner;
import com.example.MayTinh;
public class Main {
    public static void main(String[] args) {
        Scanner nhap = new Scanner(System.in);

        MayTinh mt = new MayTinh();

        System.out.print("Nhap ma may: ");
        mt.setMaMay(nhap.nextInt());
        nhap.nextLine();

        System.out.print("Nhap hang san xuat: ");
        mt.setHangSanXuat(nhap.nextLine());

        System.out.print("Nhap nam san xuat: ");
        mt.setNamSanXuat(nhap.nextInt());

        System.out.print("Nhap gia ban: ");
        mt.setGiaBan(nhap.nextDouble());

        System.out.println("\nThong tin may tinh vua nhap:");
        mt.ThongTin();

        System.out.print("\nNhap so luong may tinh: ");
        int n = nhap.nextInt();

        MayTinh[] ds = new MayTinh[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap may tinh thu " + (i + 1) + ":");
            ds[i] = new MayTinh();

            System.out.print("Ma may: ");
            ds[i].setMaMay(nhap.nextInt());
            nhap.nextLine();

            System.out.print("Hang san xuat: ");
            ds[i].setHangSanXuat(nhap.nextLine());

            System.out.print("Nam san xuat: ");
            ds[i].setNamSanXuat(nhap.nextInt());

            System.out.print("Gia ban: ");
            ds[i].setGiaBan(nhap.nextDouble());
        }

        System.out.println("\nDanh sach may tinh:");
        for (int i = 0; i < n; i++) {
            ds[i].ThongTin();
        }

        nhap.close();
    }
}