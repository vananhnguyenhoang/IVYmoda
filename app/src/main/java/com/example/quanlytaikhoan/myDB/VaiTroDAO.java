package com.example.quanlytaikhoan.myDB;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface VaiTroDAO {

    // Lấy tất cả vai trò
    @Query("SELECT * FROM tbl_vaitro")
    List<VaiTro> getAll();

    // Lấy vai trò theo ID
    @Query("SELECT * FROM tbl_vaitro WHERE maVaiTro = :id LIMIT 1")
    VaiTro getById(int id);

    // Thêm vai trò mới
    @Insert
    void insert(VaiTro vaiTro);
}
