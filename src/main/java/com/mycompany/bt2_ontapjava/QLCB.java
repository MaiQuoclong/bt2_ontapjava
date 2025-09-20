/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bt2_ontapjava;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
class QLCB {
    private List<CanBo> ds = new ArrayList<>();

    public void nhapDanhSach(Scanner sc) {
        System.out.print("Nhap so luong can bo: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("Chon loai can bo (1-Cong nhan, 2-Ky su, 3-Nhan vien): ");
            int chon = Integer.parseInt(sc.nextLine());
            CanBo cb;
            if (chon == 1) cb = new CongNhan();
            else if (chon == 2) cb = new Kysu();
            else cb = new NhanVien();
            cb.nhap(sc);
            ds.add(cb);
        }
    }

    public void hienThiTatCa() {
        for (CanBo cb : ds) {
            cb.hienThi();
            System.out.println("----------------");
        }
    }

    public void timKiemTheoHoTen(String ten) {
        for (CanBo cb : ds) {
            if (cb.getHoTen().equalsIgnoreCase(ten)) {
                cb.hienThi();
            }
        }
    }
}
