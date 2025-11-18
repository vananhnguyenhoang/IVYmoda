package com.example.quanlytaikhoan.myDB;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface TaiKhoanDAO {

    // JOIN để lấy danh sách tài khoản + vai trò
    @Query("SELECT t.maTaiKhoan, t.tenDangNhap, t.hoTen, t.email, v.tenVaiTro " +
            "FROM tbl_taikhoan t " +
            "LEFT JOIN tbl_vaitro v ON t.maVaiTro = v.maVaiTro " +
            "ORDER BY t.maTaiKhoan ASC")
    List<TaiKhoanWithRole> getAllWithRole();

    // Các hàm cơ bản
    @Query("SELECT * FROM tbl_taikhoan")
    List<TaiKhoan> getAllTaiKhoan();

    @Insert
    void insert(TaiKhoan taiKhoan);

    @Update
    void update(TaiKhoan taiKhoan);

    @Delete
    void delete(TaiKhoan taiKhoan);

    @Query("SELECT * FROM tbl_taikhoan WHERE maTaiKhoan = :id LIMIT 1")
    TaiKhoan getById(int id);

    @Query("SELECT * FROM tbl_taikhoan WHERE tenDangNhap LIKE :usn LIMIT 1")
    TaiKhoan findByUsername(String usn);
    @Query("SELECT * FROM tbl_taikhoan WHERE tenDangNhap = :username LIMIT 1")
    TaiKhoan getByUsername(String username);

    @Query("SELECT * FROM tbl_taikhoan WHERE email = :email LIMIT 1")
    TaiKhoan getByEmail(String email);

}
