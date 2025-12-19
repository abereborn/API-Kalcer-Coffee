package com.kalcer.api.repository;

import com.kalcer.api.entity.Pegawai;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PegawaiRepository extends JpaRepository<Pegawai, Long> {
    List<Pegawai> findByStatus(Pegawai.Status status);
}
