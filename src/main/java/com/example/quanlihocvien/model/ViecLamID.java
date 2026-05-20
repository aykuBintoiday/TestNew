package com.example.quanlihocvien.model;

import java.io.Serializable;
import java.util.Objects;

public class ViecLamID implements Serializable {
    private String soCCCD;
    private String ngayVaoCongTy;

    public ViecLamID() {}

    public ViecLamID(String soCCCD, String ngayVaoCongTy) {
        this.soCCCD = soCCCD;
        this.ngayVaoCongTy = ngayVaoCongTy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ViecLamID)) return false;
        ViecLamID that = (ViecLamID) o;
        return Objects.equals(soCCCD, that.soCCCD)
                && Objects.equals(ngayVaoCongTy, that.ngayVaoCongTy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(soCCCD, ngayVaoCongTy);
    }
}
