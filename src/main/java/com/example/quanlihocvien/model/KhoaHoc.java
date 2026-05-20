package com.example.quanlihocvien.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "KHOAHOC")
public class KhoaHoc {
    @Id
    @Column(name = "MaKhoaHoc")
    private String maKhoaHoc;

    @Column(name = "MaLinhVuc")
    private String maLinhVuc;

    @Column(name = "TenKhoaHoc")
    private String tenKhoaHoc;

    @Column(name = "ThoiLuong")
    private String thoiLuong;

    public KhoaHoc() {}

    public KhoaHoc(String maKhoaHoc, String maLinhVuc, String tenKhoaHoc, String thoiLuong) {
        this.maKhoaHoc = maKhoaHoc;
        this.maLinhVuc = maLinhVuc;
        this.tenKhoaHoc = tenKhoaHoc;
        this.thoiLuong = thoiLuong;
    }

    public String getMaKhoaHoc() {
        return maKhoaHoc;
    }

    public void setMaKhoaHoc(String maKhoaHoc) {
        this.maKhoaHoc = maKhoaHoc;
    }

    public String getMaLinhVuc() {
        return maLinhVuc;
    }

    public void setMaLinhVuc(String maLinhVuc) {
        this.maLinhVuc = maLinhVuc;
    }

    public String getTenKhoaHoc() {
        return tenKhoaHoc;
    }

    public void setTenKhoaHoc(String tenKhoaHoc) {
        this.tenKhoaHoc = tenKhoaHoc;
    }

    public String getThoiLuong() {
        return thoiLuong;
    }

    public void setThoiLuong(String thoiLuong) {
        this.thoiLuong = thoiLuong;
    }
}
