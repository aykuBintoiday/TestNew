package com.example.quanlihocvien.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "LINHVUC")
public class LinhVuc {
    @Id
    @Column(name = "MaLinhVuc")
    private String maLinhVuc;

    @Column(name = "TenLinhVuc")
    private String tenLinhVuc;

    @Column(name = "MoTa")
    private String moTa;

    public LinhVuc() {}

    public LinhVuc(String maLinhVuc, String tenLinhVuc, String moTa) {
        this.maLinhVuc = maLinhVuc;
        this.tenLinhVuc = tenLinhVuc;
        this.moTa = moTa;
    }

    public String getMaLinhVuc() {
        return maLinhVuc;
    }

    public void setMaLinhVuc(String maLinhVuc) {
        this.maLinhVuc = maLinhVuc;
    }

    public String getTenLinhVuc() {
        return tenLinhVuc;
    }

    public void setTenLinhVuc(String tenLinhVuc) {
        this.tenLinhVuc = tenLinhVuc;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }
}
