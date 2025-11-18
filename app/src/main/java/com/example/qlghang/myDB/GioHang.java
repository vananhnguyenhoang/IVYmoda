package com.example.qlghang.myDB;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import java.io.Serializable;

@Entity(
        tableName = "tbl_giohang",
        foreignKeys = @ForeignKey(
                entity = TaiKhoan.class,                // liên kết với bảng tài khoản
                parentColumns = "maTaiKhoan",           // cột khóa chính bên TaiKhoan
                childColumns = "maTaiKhoan",            // cột khóa ngoại bên GioHang
                onDelete = ForeignKey.CASCADE           // nếu xóa tài khoản -> xóa luôn giỏ hàng
        ),
        indices = {@Index("maTaiKhoan")}                 // tạo index giúp truy vấn nhanh
)
public class GioHang implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int maGioHang;

    private int maTaiKhoan;
    private String ngayTao;

    public GioHang() {}

    public GioHang(int maGioHang, int maTaiKhoan, String ngayTao) {
        this.maGioHang = maGioHang;
        this.maTaiKhoan = maTaiKhoan;
        this.ngayTao = ngayTao;
    }

    public int getMaGioHang() { return maGioHang; }
    public void setMaGioHang(int maGioHang) { this.maGioHang = maGioHang; }

    public int getMaTaiKhoan() { return maTaiKhoan; }
    public void setMaTaiKhoan(int maTaiKhoan) { this.maTaiKhoan = maTaiKhoan; }

    public String getNgayTao() { return ngayTao; }
    public void setNgayTao(String ngayTao) { this.ngayTao = ngayTao; }
}
