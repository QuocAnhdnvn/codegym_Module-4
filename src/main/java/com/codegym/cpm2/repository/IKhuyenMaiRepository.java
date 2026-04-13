package com.codegym.cpm2.repository;

import com.codegym.cpm2.model.KhuyenMai;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IKhuyenMaiRepository extends JpaRepository<KhuyenMai, Long> {
    @Query("SELECT k FROM KhuyenMai k WHERE " +
            "(:mucGiamGia IS NULL OR k.mucGiamGia = :mucGiamGia) AND " +
            "(:batDau IS NULL OR k.thoiGianBatDau >= :batDau) AND " +
            "(:ketThuc IS NULL OR k.thoiGianKetThuc <= :ketThuc)")
    List<KhuyenMai> search(@Param("mucGiamGia") Double mucGiamGia,
                           @Param("batDau") LocalDate batDau,
                           @Param("ketThuc") LocalDate ketThuc);
}
