package com.example.qlghang.myDB;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface VaiTroDAO {
    @Insert
    long insert(VaiTro vaiTro);

    @Query("SELECT * FROM tbl_vaitro WHERE maVaiTro = :id")
    VaiTro getById(int id);

    @Query("SELECT * FROM tbl_vaitro")
    List<VaiTro> getAll();
}
