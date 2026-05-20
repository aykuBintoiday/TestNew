package com.example.quanlihocvien.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@Table(name = "HOANTHANH_KHOAHOC")
@IdClass(HoanThanhKhoaHocID.class)
public class HoanThanhKhoaHoc {
    @Id
    @Column(name = "SoCCCD")
    private String soCCCD;

    @Id
    @Column(name = "MaKhoaHoc")
    private String maKhoaHoc;

    @Column(name = "NgayHoanThanh")
    private String ngayHoanThanh;

    @Column(name = "KetQua")
    private String ketQua;

    @Column(name = "ChungChi")
    private String chungChi;

    public HoanThanhKhoaHoc(){}

    public HoanThanhKhoaHoc(String soCCCD, String maKhoaHoc, String ngayHoanThanh, String ketQua, String chungChi) {
        this.soCCCD = soCCCD;
        this.maKhoaHoc = maKhoaHoc;
        this.ngayHoanThanh = ngayHoanThanh;
        this.ketQua = ketQua;
        this.chungChi = chungChi;
    }

    public String getSoCCCD() {
        return soCCCD;
    }

    public void setSoCCCD(String soCCCD) {
        this.soCCCD = soCCCD;
    }

    public String getMaKhoaHoc() {
        return maKhoaHoc;
    }

    public void setMaKhoaHoc(String maKhoaHoc) {
        this.maKhoaHoc = maKhoaHoc;
    }

    public String getNgayHoanThanh() {
        return ngayHoanThanh;
    }

    public void setNgayHoanThanh(String ngayHoanThanh) {
        this.ngayHoanThanh = ngayHoanThanh;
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
