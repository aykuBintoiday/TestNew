package com.example.quanlihocvien.repository;

import com.example.quanlihocvien.model.HoanThanhKhoaHoc;
import com.example.quanlihocvien.model.HoanThanhKhoaHocID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface HoanthanhkhoahocRepository extends JpaRepository<HoanThanhKhoaHoc, HoanThanhKhoaHocID> {

    void deleteBySoCCCD(String soCCCD);

    @Query(value =
            "SELECT " +
            "hv.SoCCCD, " +
            "hv.HoTen, " +
            "ht.MaKhoaHoc, " +
            "kh.TenKhoaHoc, " +
            "kh.MaLinhVuc AS MaLinhVucHoc, " +
            "vl.MaLinhVuc AS MaLinhVucCongViec, " +
            "vl.TenCongTy, " +
            "vl.ThoiGianLamViec " +
            "FROM HOCVIEN hv " +
            "JOIN HOANTHANH_KHOAHOC ht ON hv.SoCCCD = ht.SoCCCD " +
            "JOIN KHOAHOC kh ON ht.MaKhoaHoc = kh.MaKhoaHoc " +
            "LEFT JOIN VIEC_LAM vl ON hv.SoCCCD = vl.SoCCCD " +
            "WHERE hv.SoCCCD LIKE %:keyword% " +
            "OR hv.HoTen LIKE %:keyword% " +
            "OR ht.MaKhoaHoc LIKE %:keyword% " +
            "OR kh.TenKhoaHoc LIKE %:keyword% " +
            "OR kh.MaLinhVuc LIKE %:keyword% " +
            "OR vl.MaLinhVuc LIKE %:keyword% " +
            "OR vl.TenCongTy LIKE %:keyword%",
            nativeQuery = true)
    List<Object[]> searchGraduationAndJob(@Param("keyword") String keyword);
}