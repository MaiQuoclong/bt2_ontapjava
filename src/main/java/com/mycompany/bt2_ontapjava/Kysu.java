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
public class Kysu extends CanBo {
    private String nganhDaoTao;

    public Kysu() {}

    public Kysu(String hoTen, String ngaySinh, String gioiTinh, String diaChi, String nganhDaoTao) {
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.nganhDaoTao = nganhDaoTao;
    }

    public String getNganhDaoTao() { return nganhDaoTao; }
    public void setNganhDaoTao(String nganhDaoTao) { this.nganhDaoTao = nganhDaoTao; }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap nganh dao tao: ");
        nganhDaoTao = sc.nextLine();
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Nganh dao tao: " + nganhDaoTao);
    }
}
