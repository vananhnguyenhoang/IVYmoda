package com.example.qlghang.myDB;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface DanhMucDAO {
    @Insert
    long insert(DanhMuc dm);

    @Query("SELECT * FROM tbl_danhmuc WHERE maDanhMuc = :id")
    DanhMuc getById(int id);

    @Query("SELECT * FROM tbl_danhmuc")
    List<DanhMuc> getAll();
}
