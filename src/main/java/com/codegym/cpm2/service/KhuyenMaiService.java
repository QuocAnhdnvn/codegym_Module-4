package com.codegym.cpm2.service;

import com.codegym.cpm2.model.KhuyenMai;
import com.codegym.cpm2.repository.IKhuyenMaiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class KhuyenMaiService implements IKhuyenMaiService {
    @Autowired
    private IKhuyenMaiRepository khuyenMaiRepository;

    @Override
    public List<KhuyenMai> findAll() {
        return khuyenMaiRepository.findAll();
    }

    @Override
    public Optional<KhuyenMai> findById(Long id) {
        return khuyenMaiRepository.findById(id);
    }

    @Override
    public void save(KhuyenMai khuyenMai) {
        khuyenMaiRepository.save(khuyenMai);
    }

    @Override
    public void remove(Long id) {
        khuyenMaiRepository.deleteById(id);
    }

    @Override
    public List<KhuyenMai> search(Double mucGiamGia, LocalDate batDau, LocalDate ketThuc) {
        return khuyenMaiRepository.search(mucGiamGia, batDau, ketThuc);
    }
}
