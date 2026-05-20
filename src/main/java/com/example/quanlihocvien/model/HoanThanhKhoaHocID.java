package com.example.quanlihocvien.model;

import java.io.Serializable;
import java.util.Objects;

public class HoanThanhKhoaHocID implements Serializable {
    private String soCCCD;
    private String maKhoaHoc;

    public HoanThanhKhoaHocID() {}

    public HoanThanhKhoaHocID(String soCCCD, String maKhoaHoc) {
        this.soCCCD = soCCCD;
        this.maKhoaHoc = maKhoaHoc;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof HoanThanhKhoaHocID)) return false;
        HoanThanhKhoaHocID that = (HoanThanhKhoaHocID) o;
        return Objects.equals(soCCCD, that.soCCCD)
                && Objects.equals(maKhoaHoc, that.maKhoaHoc);
    }

    @Override
    public int hashCode() {
        return Objects.hash(soCCCD, maKhoaHoc);
    }
}
