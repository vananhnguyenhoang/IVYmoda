package com.example.qlghang.myDB;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import java.io.Serializable;

@Entity(
        tableName = "tbl_giohang_sanpham",
        foreignKeys = {
                @ForeignKey(
                        entity = GioHang.class,
                        parentColumns = "maGioHang",
                        childColumns = "maGioHang",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = SanPham.class,
                        parentColumns = "maSanPham",
                        childColumns = "maSanPham",
                        onDelete = ForeignKey.CASCADE
                )
        },
        indices = {@Index("maGioHang"), @Index("maSanPham")}
)
public class GioHang_SanPham implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int maGH_SP;

    private int maGioHang;
    private int maSanPham;
    private int soLuong;

    public GioHang_SanPham() {}

    public GioHang_SanPham(int maGH_SP, int maGioHang, int maSanPham, int soLuong) {
        this.maGH_SP = maGH_SP;
        this.maGioHang = maGioHang;
        this.maSanPham = maSanPham;
        this.soLuong = soLuong;
    }

    public int getMaGH_SP() { return maGH_SP; }
    public void setMaGH_SP(int maGH_SP) { this.maGH_SP = maGH_SP; }

    public int getMaGioHang() { return maGioHang; }
    public void setMaGioHang(int maGioHang) { this.maGioHang = maGioHang; }

    public int getMaSanPham() { return maSanPham; }
    public void setMaSanPham(int maSanPham) { this.maSanPham = maSanPham; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
}
