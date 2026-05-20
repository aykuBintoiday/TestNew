package com.example.quanlihocvien.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@Table(name = "VIEC_LAM")
@IdClass(ViecLamID.class)
public class ViecLam {
    @Id
    @Column(name = "SoCCCD")
    private String soCCCD;

    @Id
    @Column(name = "NgayVaoCongTy")
    private String ngayVaoCongTy;

    @Column(name = "MaLinhVuc")
    private String maLinhVuc;

    @Column(name = "TenCongViec")
    private String tenCongViec;

    @Column(name = "TenCongTy")
    private String tenCongTy;

    @Column(name = "DiaChiCongTy")
    private String diaChiCongTy;

    @Column(name = "ThoiGianLamViec")
    private String thoiGianLamViec;

    public ViecLam() {}

    public ViecLam(String soCCCD, String ngayVaoCongTy, String maLinhVuc, String tenCongViec, String tenCongTy,
            String diaChiCongTy, String thoiGianLamViec) {
        this.soCCCD = soCCCD;
        this.ngayVaoCongTy = ngayVaoCongTy;
        this.maLinhVuc = maLinhVuc;
        this.tenCongViec = tenCongViec;
        this.tenCongTy = tenCongTy;
        this.diaChiCongTy = diaChiCongTy;
        this.thoiGianLamViec = thoiGianLamViec;
    }

    public String getSoCCCD() {
        return soCCCD;
    }

    public void setSoCCCD(String soCCCD) {
        this.soCCCD = soCCCD;
    }

    public String getNgayVaoCongTy() {
        return ngayVaoCongTy;
    }

    public void setNgayVaoCongTy(String ngayVaoCongTy) {
        this.ngayVaoCongTy = ngayVaoCongTy;
    }

    public String getMaLinhVuc() {
        return maLinhVuc;
    }

    public void setMaLinhVuc(String maLinhVuc) {
        this.maLinhVuc = maLinhVuc;
    }

    public String getTenCongViec() {
        return tenCongViec;
    }

    public void setTenCongViec(String tenCongViec) {
        this.tenCongViec = tenCongViec;
    }

    public String getTenCongTy() {
        return tenCongTy;
    }

    public void setTenCongTy(String tenCongTy) {
        this.tenCongTy = tenCongTy;
    }

    public String getDiaChiCongTy() {
        return diaChiCongTy;
    }

    public void setDiaChiCongTy(String diaChiCongTy) {
        this.diaChiCongTy = diaChiCongTy;
    }

    public String getThoiGianLamViec() {
        return thoiGianLamViec;
    }

    public void setThoiGianLamViec(String thoiGianLamViec) {
        this.thoiGianLamViec = thoiGianLamViec;
    }
}
