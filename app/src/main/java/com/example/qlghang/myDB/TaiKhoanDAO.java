package com.example.qlghang.myDB;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface TaiKhoanDAO {
    @Insert
    long insert(TaiKhoan tk);

    @Query("SELECT * FROM tbl_taikhoan WHERE maTaiKhoan = :id")
    TaiKhoan getById(int id);

    @Query("SELECT * FROM tbl_taikhoan")
    List<TaiKhoan> getAll();
}
