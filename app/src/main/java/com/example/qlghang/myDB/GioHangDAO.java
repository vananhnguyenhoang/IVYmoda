package com.example.qlghang.myDB;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface GioHangDAO {
    @Insert
    long insert(GioHang gh);

    @Query("SELECT * FROM tbl_giohang WHERE maGioHang = :id")
    GioHang getById(int id);

    @Query("SELECT * FROM tbl_giohang WHERE maTaiKhoan = :maTK")
    List<GioHang> getByTaiKhoan(int maTK);
}
