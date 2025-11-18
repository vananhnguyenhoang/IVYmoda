package com.example.qlghang.myDB;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tbl_sanpham")
public class SanPham {
    @PrimaryKey(autoGenerate = true)
    private int maSanPham;
    private int hinhAnh; // drawable
    private String tenSanPham;
    private String moTa;
    private double giaBan;
    private String mauSac;
    private String size;
    private int soLuong;
    private int maDanhMuc;
    private String ngayTao;

    public SanPham(int maSanPham, int hinhAnh, String tenSanPham, String moTa, double giaBan, String mauSac, String size, int soLuong, int maDanhMuc, String ngayTao) {
        this.maSanPham = maSanPham;
        this.hinhAnh = hinhAnh;
        this.tenSanPham = tenSanPham;
        this.moTa = moTa;
        this.giaBan = giaBan;
        this.mauSac = mauSac;
        this.size = size;
        this.soLuong = soLuong;
        this.maDanhMuc = maDanhMuc;
        this.ngayTao = ngayTao;
    }

    public int getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(int maSanPham) {
        this.maSanPham = maSanPham;
    }

    public int getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(int hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(double giaBan) {
        this.giaBan = giaBan;
    }

    public String getMauSac() {
        return mauSac;
    }

    public void setMauSac(String mauSac) {
        this.mauSac = mauSac;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public int getMaDanhMuc() {
        return maDanhMuc;
    }

    public void setMaDanhMuc(int maDanhMuc) {
        this.maDanhMuc = maDanhMuc;
    }

    public String getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(String ngayTao) {
        this.ngayTao = ngayTao;
    }
}
