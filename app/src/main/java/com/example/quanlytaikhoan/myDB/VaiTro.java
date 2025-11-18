package com.example.quanlytaikhoan.myDB;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tbl_vaitro")
public class VaiTro {

    @PrimaryKey(autoGenerate = true)
    private int maVaiTro;

    private String tenVaiTro;

    public VaiTro(String tenVaiTro) {
        this.tenVaiTro = tenVaiTro;
    }

    // ⚡ Thêm getter/setter
    public int getMaVaiTro() {
        return maVaiTro;
    }

    public void setMaVaiTro(int maVaiTro) {
        this.maVaiTro = maVaiTro;
    }

    public String getTenVaiTro() {
        return tenVaiTro;
    }

    public void setTenVaiTro(String tenVaiTro) {
        this.tenVaiTro = tenVaiTro;
    }
}
