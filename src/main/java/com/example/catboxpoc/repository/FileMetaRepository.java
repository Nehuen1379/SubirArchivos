package com.example.catboxpoc.repository;


import com.example.catboxpoc.model.FileMeta;
import org.springframework.data.jpa.repository.JpaRepository;


public interface FileMetaRepository extends JpaRepository<FileMeta, Long> {
}