package com.example.quanlihocvien.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.quanlihocvien.model.ViecLam;
import com.example.quanlihocvien.model.ViecLamID;

public interface VieclamRepository extends JpaRepository<ViecLam, ViecLamID> {
    
}
