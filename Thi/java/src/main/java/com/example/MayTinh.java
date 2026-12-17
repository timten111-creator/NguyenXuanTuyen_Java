package com.example;

public class MayTinh {
    private int maMay;
    private String hangSanXuat;
    private int namSanXuat;
    private double giaBan;

    public MayTinh() {
        this.maMay = 0;
        this.hangSanXuat = "Chua ro";
        this.namSanXuat = 2024;
        this.giaBan = 0.0;
    }

    public MayTinh(int maMay, String hangSanXuat, int namSanXuat, double giaBan) {
        setMaMay(maMay);
        setHangSanXuat(hangSanXuat);
        setNamSanXuat(namSanXuat);
        setGiaBan(giaBan);
    }

    public int getMaMay() {
        return maMay;
    }

    public void setMaMay(int maMay) {
        if (maMay >= 0) {
            this.maMay = maMay;
        } else {
            System.out.println("khong duoc am");
        }
    }

    public String getHangSanXuat() {
        return hangSanXuat;
    }

    public void setHangSanXuat(String hangSanXuat) {
        if (hangSanXuat != null && !hangSanXuat.trim().isEmpty()) {
            this.hangSanXuat = hangSanXuat.trim();
        } else {
            System.out.println("khong duoc de trong");
        }
    }

    public int getNamSanXuat() {
        return namSanXuat;
    }

    public void setNamSanXuat(int namSanXuat) {
        if (namSanXuat >= 0) {
            this.namSanXuat = namSanXuat;
        } else {
            System.out.println("khong duoc am");
        }
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(double giaBan) {
        if (giaBan >= 0) {
            this.giaBan = giaBan;
        } else {
            System.out.println("khong duoc am");
        }
    }

    public void ThongTin() {
        System.out.println("Ma may: " + maMay
                + " / Hang: " + hangSanXuat
                + " / Nam SX: " + namSanXuat
                + " / Gia: " + giaBan);
    }
}
