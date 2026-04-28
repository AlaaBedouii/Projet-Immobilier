package com.fst.immobilier.repository;



import com.fst.immobilier.entity.PhotoBien;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhotoRepository extends JpaRepository<PhotoBien, Long> {
}