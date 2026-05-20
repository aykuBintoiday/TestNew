package com.example.quanlihocvien.service;

import com.example.quanlihocvien.dto.HocVienForm;
import com.example.quanlihocvien.model.HocVien;

import java.util.List;
import java.util.Optional;

public interface HocVienService {
    List<HocVien> findAll();

    Optional<HocVien> findById(String soCCCD);

    void save(HocVienForm form);

    void update(String soCCCD, HocVien hocVien);

    void delete(String soCCCD);
}
