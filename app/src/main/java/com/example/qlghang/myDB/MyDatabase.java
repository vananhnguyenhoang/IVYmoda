package com.example.qlghang.myDB;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.qlghang.R;

import java.util.concurrent.Executors;

@Database(
        entities = {DanhMuc.class, SanPham.class, VaiTro.class, TaiKhoan.class, GioHang.class, GioHang_SanPham.class},
        version = 1
)
public abstract class MyDatabase extends RoomDatabase {

    private static final String DB_NAME = "QLyGhang.db";
    private static MyDatabase instance;

    public abstract GioHang_SanPhamDAO gioHangSanPhamDAO();
    public abstract SanPhamDAO sanPhamDAO();
    public abstract GioHangDAO gioHangDAO();
    public abstract DanhMucDAO danhMucDAO();
    public abstract TaiKhoanDAO taiKhoanDAO();
    public abstract VaiTroDAO vaiTroDAO();

    public static synchronized MyDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(), MyDatabase.class, DB_NAME)
                    .addCallback(new Callback() {
                        @Override
                        public void onCreate(SupportSQLiteDatabase db) {
                            super.onCreate(db);
                            Executors.newSingleThreadExecutor().execute(() -> prepopulate(instance, context));
                        }
                    })
                    .build();
        }
        return instance;
    }

    private static void prepopulate(MyDatabase db, Context context) {
        // 1. Vai trò
        VaiTro adminRole = new VaiTro("Admin");
        VaiTro staffRole = new VaiTro("Staff");
        int adminRoleId = (int) db.vaiTroDAO().insert(adminRole);
        int staffRoleId = (int) db.vaiTroDAO().insert(staffRole);

        // 2. Tài khoản
        TaiKhoan admin = new TaiKhoan(0, "admin", "123456", "Nguyễn Văn A",
                "admin@gmail.com", "0123456789", "Hà Nội", "01/01/1990", "Nam", "12/11/2025", adminRoleId);
        TaiKhoan staff = new TaiKhoan(0, "staff", "123456", "Trần Thị B",
                "staff@gmail.com", "0987654321", "Đà Nẵng", "05/05/1995", "Nữ", "12/11/2025", staffRoleId);
        int adminId = (int) db.taiKhoanDAO().insert(admin);
        int staffId = (int) db.taiKhoanDAO().insert(staff);

        // 3. Danh mục
        DanhMuc dm1 = new DanhMuc("Áo");
        DanhMuc dm2 = new DanhMuc("Quần");
        DanhMuc dm3 = new DanhMuc("Giày");
        DanhMuc dm4 = new DanhMuc("Phụ kiện");
        int maDM1 = (int) db.danhMucDAO().insert(dm1);
        int maDM2 = (int) db.danhMucDAO().insert(dm2);
        int maDM3 = (int) db.danhMucDAO().insert(dm3);
        int maDM4 = (int) db.danhMucDAO().insert(dm4);

        // 4. SẢN PHẨM MẶC ĐỊNH (có sẵn)
        SanPham sp1 = new SanPham(0, R.drawable.aothun, "Áo Thun", "Áo thun cotton", 150000, "Xanh,Đỏ,Nâu", "M", 10, maDM1, "12/11/2025");
        SanPham sp2 = new SanPham(0, R.drawable.anh2, "Quần Jean", "Quần jean nam", 300000, "Đen,Xanh", "L", 5, maDM2, "12/11/2025");
        SanPham sp3 = new SanPham(0, R.drawable.giaytt, "Giày Thể Thao", "Giày sneaker nam", 500000, "Trắng", "42", 8, maDM3, "12/11/2025");
        SanPham sp4 = new SanPham(0, R.drawable.mu, "Nón Lưỡi Trai", "Nón thời trang", 120000, "Đen", "Free Size", 15, maDM4, "12/11/2025");

        int sp1Id = (int) db.sanPhamDAO().insert(sp1);
        int sp2Id = (int) db.sanPhamDAO().insert(sp2);
        int sp3Id = (int) db.sanPhamDAO().insert(sp3);
        int sp4Id = (int) db.sanPhamDAO().insert(sp4);

        // 5. THÊM 20 SẢN PHẨM (váy, áo, quần)
        SanPham[] sanPhams = new SanPham[] {
                new SanPham(0, R.drawable.aokieu, "Áo Kiểu Tay Dài", "Áo vải voan nữ", 220000, "Trắng,Be", "M,L", 12, maDM1, "12/11/2025"),
                new SanPham(0, R.drawable.aocrop, "Áo Croptop", "Áo croptop năng động", 180000, "Đen,Trắng", "S,M", 20, maDM1, "12/11/2025"),
                new SanPham(0, R.drawable.hoodie, "Áo Hoodie Nữ", "Hoodie nỉ ấm", 320000, "Hồng,Xám", "M,L", 8, maDM1, "12/11/2025"),
                new SanPham(0, R.drawable.blazer, "Áo Blazer", "Blazer oversize", 450000, "Đen,Nâu", "M,L", 6, maDM1, "12/11/2025"),
                new SanPham(0, R.drawable.vayhoa, "Váy Xòe Hoa", "Váy hoa vintage", 350000, "Hồng,Vàng", "S,M,L", 15, maDM1, "12/11/2025"),
                new SanPham(0, R.drawable.vaybody, "Váy Body", "Váy body gợi cảm", 380000, "Đỏ,Đen", "S,M", 10, maDM1, "12/11/2025"),
                new SanPham(0, R.drawable.maxi, "Váy Maxi", "Váy maxi đi biển", 420000, "Xanh,Trắng,Vàng", "M,L", 9, maDM1, "12/11/2025"),
                new SanPham(0, R.drawable.quankaki, "Quần Kaki Nữ", "Quần kaki suông", 280000, "Be,Đen", "M,L", 12, maDM2, "12/11/2025"),
                new SanPham(0, R.drawable.anh2, "Quần Jean", "Quần jean cá tính", 200000, "Xanh,Đen", "S,M,L", 25, maDM2, "12/11/2025"),
                new SanPham(0, R.drawable.anh2, "Quần Ống Rộng", "Quần nữ ống rộng", 320000, "Nâu,Đen", "M,L", 14, maDM2, "12/11/2025"),
                new SanPham(0, R.drawable.quanlegging, "Quần Legging", "Legging co giãn", 150000, "Đen,Xám", "S,M,L", 30, maDM2, "12/11/2025"),


                new SanPham(0, R.drawable.vaycongso, "Váy Công Sở", "Váy công sở thanh lịch", 390000, "Đen,Be", "S,M,L", 10, maDM1, "12/11/2025"),
                new SanPham(0, R.drawable.vaydahoi, "Váy Dạ Hội", "Váy dạ hội sang trọng", 550000, "Đỏ,Đen,Be", "S,M", 7, maDM1, "12/11/2025"),


                new SanPham(0, R.drawable.aoda, "Áo Khoác Dạ", "Áo khoác mùa đông", 620000, "Nâu,Xám", "M,L", 5, maDM1, "12/11/2025"),
                new SanPham(0, R.drawable.aosomi, "Áo Sơ Mi ", "Sơ mi nam trẻ trung", 250000, "Đỏ,Xanh", "S,M,L", 18, maDM1, "12/11/2025"),
                new SanPham(0, R.drawable.aothun, "Áo Thun Form Rộng", "Áo thun oversize", 190000, "Trắng,Đen", "S,M,L", 22, maDM1, "12/11/2025"),


                new SanPham(0, R.drawable.anh2, "Quần Jean Rách", "Jean rách cá tính", 340000, "Xanh,Đen", "M,L", 11, maDM2, "12/11/2025"),
                new SanPham(0, R.drawable.quanc, "Quần Công Sở", "Quần tây nữ", 310000, "Đen,Be", "S,M,L", 9, maDM2, "12/11/2025"),
                new SanPham(0, R.drawable.quanthun, "Quần Thun Nữ", "Quần thun mặc nhà", 120000, "Xám,Hồng", "S,M,L", 18, maDM2, "12/11/2025")
        };

        for (SanPham sp : sanPhams) {
            db.sanPhamDAO().insert(sp);
        }

        // 6. Giỏ hàng mẫu
        GioHang gh1 = new GioHang(0, adminId, "12/11/2025");
        GioHang gh2 = new GioHang(0, staffId, "12/11/2025");
        int maGH1 = (int) db.gioHangDAO().insert(gh1);
        int maGH2 = (int) db.gioHangDAO().insert(gh2);

        // 7. Sản phẩm trong giỏ
        db.gioHangSanPhamDAO().insert(new GioHang_SanPham(0, maGH1, sp1Id, 2));
        db.gioHangSanPhamDAO().insert(new GioHang_SanPham(0, maGH1, sp2Id, 1));
        db.gioHangSanPhamDAO().insert(new GioHang_SanPham(0, maGH2, sp3Id, 1));
        db.gioHangSanPhamDAO().insert(new GioHang_SanPham(0, maGH2, sp4Id, 3));
    }

}
