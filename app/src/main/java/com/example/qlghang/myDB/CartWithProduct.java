package com.example.qlghang.myDB;


import androidx.room.Embedded;
import androidx.room.Relation;

public class CartWithProduct {
    @Embedded
    public GioHang_SanPham gioHangSanPham;

    @Relation(
            parentColumn = "maSanPham",
            entityColumn = "maSanPham"
    )
    public SanPham sanPham;
}