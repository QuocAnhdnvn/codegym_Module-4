package com.codegym.cpm2.service;

import com.codegym.cpm2.model.KhuyenMai;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IKhuyenMaiService {
    List<KhuyenMai> findAll();
    Optional<KhuyenMai> findById(Long id);
    void save(KhuyenMai khuyenMai);
    void remove(Long id);
    List<KhuyenMai> search(Double mucGiamGia, LocalDate batDau, LocalDate ketThuc);
}
