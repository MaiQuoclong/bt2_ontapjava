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
public class main {
    public static void main(String[] args) {
        Scanner sc227 = new Scanner(System.in);
        QLCB qlcb227 = new QLCB();

        qlcb227.nhapDanhSach(sc227);
        qlcb227.hienThiTatCa();

        System.out.print("Nhap ten can tim: ");
        String ten227 = sc227.nextLine();
        qlcb227.timKiemTheoHoTen(ten227);
    }
}

