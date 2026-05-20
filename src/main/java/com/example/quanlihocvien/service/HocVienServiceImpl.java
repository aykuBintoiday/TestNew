package com.example.quanlihocvien.service;

import com.example.quanlihocvien.repository.HocvienRepository;
import com.example.quanlihocvien.model.HocVien;
import com.example.quanlihocvien.model.HoanThanhKhoaHoc;
import com.example.quanlihocvien.repository.HoanthanhkhoahocRepository;
import com.example.quanlihocvien.dto.HocVienForm;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class HocVienServiceImpl implements HocVienService {
    
    private final HocvienRepository hocVienRepository;
    private final HoanthanhkhoahocRepository hoanThanhKhoaHocRepository;

    public HocVienServiceImpl(HocvienRepository hocVienRepository,
            HoanthanhkhoahocRepository hoanThanhKhoaHocRepository) {
        this.hocVienRepository = hocVienRepository;
        this.hoanThanhKhoaHocRepository = hoanThanhKhoaHocRepository;
    }

    @Override
    public List<HocVien> findAll() {
        return hocVienRepository.findAll();
    }

    @Override
    public Optional<HocVien> findById(String soCCCD) {
        return hocVienRepository.findById(soCCCD);
    }

    @Override
    @Transactional
    public void save(HocVienForm form) {
        HocVien hocVien = new HocVien(
                form.getSoCCCD(),
                form.getHoTen(),
                form.getEmail(),
                form.getSoDT(),
                form.getDiaChi()
        );

        hocVienRepository.save(hocVien);

        HoanThanhKhoaHoc hoanThanhKhoaHoc = new HoanThanhKhoaHoc(
                form.getSoCCCD(),
                form.getMaKhoaHoc(),
                form.getNgayHoanThanh(),
                form.getKetQua(),
                form.getChungChi()
        );

        hoanThanhKhoaHocRepository.save(hoanThanhKhoaHoc);
    }

    @Override
    @Transactional
    public void update(String soCCCD, HocVien hocVien) {
        hocVien.setSoCCCD(soCCCD);
        hocVienRepository.save(hocVien);
    }

    @Override
    @Transactional
    public void delete(String soCCCD) {
        hoanThanhKhoaHocRepository.deleteBySoCCCD(soCCCD);
        hocVienRepository.deleteById(soCCCD);
    }
}
