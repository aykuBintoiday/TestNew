package com.example.quanlihocvien.dto;

import javax.validation.constraints.NotBlank;

public class HocVienForm {

    @NotBlank(message = "Số CCCD không được để trống")
    private String soCCCD;

    private String hoTen;
    private String email;
    private String soDT;
    private String diaChi;

    @NotBlank(message = "Mã khóa học không được để trống")
    private String maKhoaHoc;

    @NotBlank(message = "Ngày không được để trống")
    private String ngay;

    @NotBlank(message = "Tháng không được để trống")
    private String thang;

    @NotBlank(message = "Năm không được để trống")
    private String nam;

    private String ketQua;
    private String chungChi;

    public String getNgayHoanThanh() {

    if (nam == null || thang == null || ngay == null ||
        nam.trim().isEmpty() ||
        thang.trim().isEmpty() ||
        ngay.trim().isEmpty()) {

        return null;
    }

    return nam + "-" + thang + "-" + ngay;
}

    public String getSoCCCD() {
        return soCCCD;
    }

    public void setSoCCCD(String soCCCD) {
        this.soCCCD = soCCCD;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSoDT() {
        return soDT;
    }

    public void setSoDT(String soDT) {
        this.soDT = soDT;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getMaKhoaHoc() {
        return maKhoaHoc;
    }

    public void setMaKhoaHoc(String maKhoaHoc) {
        this.maKhoaHoc = maKhoaHoc;
    }

    public String getNgay() {
        return ngay;
    }

    public void setNgay(String ngay) {
        this.ngay = ngay;
    }

    public String getThang() {
        return thang;
    }

    public void setThang(String thang) {
        this.thang = thang;
    }

    public String getNam() {
        return nam;
    }

    public void setNam(String nam) {
        this.nam = nam;
    }

    public String getKetQua() {
        return ketQua;
    }

    public void setKetQua(String ketQua) {
        this.ketQua = ketQua;
    }

    public String getChungChi() {
        return chungChi;
    }

    public void setChungChi(String chungChi) {
        this.chungChi = chungChi;
    }
}