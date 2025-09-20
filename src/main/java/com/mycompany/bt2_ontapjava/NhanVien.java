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
class NhanVien extends CanBo {
    private String congViec;

    public NhanVien() {}

    public NhanVien(String hoTen, String ngaySinh, String gioiTinh, String diaChi, String congViec) {
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.congViec = congViec;
    }

    public String getCongViec() { return congViec; }
    public void setCongViec(String congViec) { this.congViec = congViec; }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap cong viec: ");
        congViec = sc.nextLine();
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Cong viec: " + congViec);
    }
}
