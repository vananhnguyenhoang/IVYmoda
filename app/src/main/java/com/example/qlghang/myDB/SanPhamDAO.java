package com.example.qlghang.myDB;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface SanPhamDAO {
    @Insert
    long insert(SanPham sp);

    @Query("SELECT * FROM tbl_sanpham WHERE maSanPham = :id")
    SanPham getById(int id);

    @Query("SELECT * FROM tbl_sanpham")
    List<SanPham> getAll();
}
