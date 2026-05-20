package com.example.quanlihocvien.repository;

import com.example.quanlihocvien.model.HocVien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface HocvienRepository extends JpaRepository<HocVien, String> {

    @Query("SELECT h FROM HocVien h WHERE " +
           "h.soCCCD LIKE %:keyword% OR " +
           "h.hoTen LIKE %:keyword% OR " +
           "h.email LIKE %:keyword% OR " +
           "h.soDT LIKE %:keyword% OR " +
           "h.diaChi LIKE %:keyword%")
    List<HocVien> searchBasic(@Param("keyword") String keyword);
}