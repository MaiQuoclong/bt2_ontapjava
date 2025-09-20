/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bt2_ontapjava;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
class CongNhan extends CanBo {
    private int bac;

    public CongNhan() {}

    public CongNhan(String hoTen, String ngaySinh, String gioiTinh, String diaChi, int bac) {
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.bac = bac;
    }

    public int getBac() { return bac; }
    public void setBac(int bac) { this.bac = bac; }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap bac cong nhan: ");
        bac = Integer.parseInt(sc.nextLine());
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Bac: " + bac);
    }
}
