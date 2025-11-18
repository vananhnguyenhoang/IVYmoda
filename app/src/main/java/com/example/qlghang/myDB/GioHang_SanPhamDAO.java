package com.example.qlghang.myDB;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import java.util.List;

@Dao
public interface GioHang_SanPhamDAO {

    @Insert
    long insert(GioHang_SanPham ghsp);

    @Delete
    void delete(GioHang_SanPham ghsp);

    @Update
    void update(GioHang_SanPham ghsp);

    // Lấy 1 sản phẩm trong giỏ hàng theo maGioHang và maSanPham
    @Query("SELECT * FROM tbl_giohang_sanpham WHERE maGioHang = :maGioHang AND maSanPham = :maSanPham LIMIT 1")
    GioHang_SanPham getByGioHangAndSanPham(int maGioHang, int maSanPham);

    // Lấy tất cả sản phẩm kèm thông tin chi tiết
    @Transaction
    @Query("SELECT * FROM tbl_giohang_sanpham WHERE maGioHang = :maGioHang")
    List<CartWithProduct> getCartWithProducts(int maGioHang);
}
