package com.example.qlghang;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qlghang.myDB.CartWithProduct;
import com.example.qlghang.myDB.GioHang;
import com.example.qlghang.myDB.GioHang_SanPham;
import com.example.qlghang.myDB.MyDatabase;
import com.example.qlghang.myDB.SanPham;
import com.example.qlghang.myDB.SanPhamAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private ImageButton btnCart;
    private TextView tvCartCount;
    private List<CartItem> cartItems = new ArrayList<>();
    private MyDatabase db;
    private CartPopupAdapter popupAdapter;
    private static final int REQUEST_CART_DETAIL = 100;
    private RecyclerView recyclerProducts;
    private SanPhamAdapter sanPhamAdapter;
    private List<SanPham> sanPhamList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCart = findViewById(R.id.btnCart);
        tvCartCount = findViewById(R.id.cartCount);
        recyclerProducts = findViewById(R.id.recyclerProducts);
        db = MyDatabase.getInstance(this);

        // Setup RecyclerView dạng lưới 2 cột
        recyclerProducts.setLayoutManager(new GridLayoutManager(this, 2));
        sanPhamAdapter = new SanPhamAdapter(this, sanPhamList) {
            @Override
            protected void addToCart(SanPham sp, String mau, String size) {
                Executors.newSingleThreadExecutor().execute(() -> {
                    int adminId = 1;
                    List<GioHang> gioHangList = db.gioHangDAO().getByTaiKhoan(adminId);
                    GioHang gioHang;
                    if (gioHangList.isEmpty()) {
                        gioHang = new GioHang();
                        gioHang.setMaTaiKhoan(adminId);
                        long id = db.gioHangDAO().insert(gioHang);
                        gioHang.setMaGioHang((int) id);
                    } else {
                        gioHang = gioHangList.get(0);
                    }

                    // Kiểm tra sản phẩm trùng
                    CartItem existingItem = null;
                    for (CartItem item : cartItems) {
                        if (item.getMaSanPham() == sp.getMaSanPham() &&
                                item.getMauSac().equals(mau) &&
                                item.getSize().equals(size)) {
                            existingItem = item;
                            break;
                        }
                    }

                    if (existingItem != null) {
                        existingItem.setSoLuong(existingItem.getSoLuong() + 1);
                        GioHang_SanPham ghsp = db.gioHangSanPhamDAO()
                                .getByGioHangAndSanPham(gioHang.getMaGioHang(), sp.getMaSanPham());
                        if (ghsp != null) {
                            ghsp.setSoLuong(ghsp.getSoLuong() + 1);
                            db.gioHangSanPhamDAO().update(ghsp);
                        }
                    } else {
                        CartItem newItem = new CartItem(
                                sp.getMaSanPham(),
                                gioHang.getMaGioHang(),
                                sp.getHinhAnh(),
                                sp.getTenSanPham(),
                                mau,
                                size,
                                sp.getGiaBan(),
                                1
                        );
                        cartItems.add(newItem);

                        GioHang_SanPham ghsp = new GioHang_SanPham();
                        ghsp.setMaGioHang(gioHang.getMaGioHang());
                        ghsp.setMaSanPham(sp.getMaSanPham());
                        ghsp.setSoLuong(1);
                        db.gioHangSanPhamDAO().insert(ghsp);
                    }

                    runOnUiThread(() -> {
                        updateCartCount(); // Số loại sản phẩm
                        Toast.makeText(MainActivity.this,
                                "Đã thêm: " + sp.getTenSanPham() + " | " + mau + " | size " + size,
                                Toast.LENGTH_SHORT).show();
                    });
                });
            }
        };
        recyclerProducts.setAdapter(sanPhamAdapter);

        loadSanPhamFromDB();
        btnCart.setEnabled(false);
        loadCartFromDB();

        btnCart.setOnClickListener(this::showCartPopup);
    }

    private void loadSanPhamFromDB() {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<SanPham> listFromDB = db.sanPhamDAO().getAll();
            sanPhamList.clear();
            sanPhamList.addAll(listFromDB);

            runOnUiThread(() -> sanPhamAdapter.notifyDataSetChanged());
        });
    }

    private void loadCartFromDB() {
        Executors.newSingleThreadExecutor().execute(() -> {
            int adminId = 1;
            List<GioHang> gioHangs = db.gioHangDAO().getByTaiKhoan(adminId);
            cartItems.clear();

            for (GioHang gh : gioHangs) {
                List<CartWithProduct> items = db.gioHangSanPhamDAO().getCartWithProducts(gh.getMaGioHang());
                for (CartWithProduct cwp : items) {
                    SanPham sp = cwp.sanPham;
                    GioHang_SanPham ghsp = cwp.gioHangSanPham;
                    cartItems.add(new CartItem(
                            sp.getMaSanPham(),
                            gh.getMaGioHang(),
                            sp.getHinhAnh(),
                            sp.getTenSanPham(),
                            sp.getMauSac(),
                            sp.getSize(),
                            sp.getGiaBan(),
                            ghsp.getSoLuong()
                    ));
                }
            }

            runOnUiThread(() -> {
                btnCart.setEnabled(true);
                updateCartCount();
            });
        });
    }

    private void showCartPopup(View anchorView) {
        View popupView = LayoutInflater.from(this).inflate(R.layout.popup_cart, null);
        RecyclerView rvCart = popupView.findViewById(R.id.rvCartPreview);
        TextView tvTotal = popupView.findViewById(R.id.tvCartTotal);
        TextView tvPopupCartCount = popupView.findViewById(R.id.tvCartCount);
        Button btnViewCart = popupView.findViewById(R.id.btnViewCart);

        popupAdapter = new CartPopupAdapter(cartItems, () -> {
            updateTotal(tvTotal);
            tvPopupCartCount.setText(" (" + cartItems.size() + ")");
        });

        rvCart.setLayoutManager(new LinearLayoutManager(this));
        rvCart.setAdapter(popupAdapter);

        // Init
        updateTotal(tvTotal);
        tvPopupCartCount.setText(" (" + cartItems.size() + ")");

        PopupWindow popupWindow = new PopupWindow(
                popupView,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true
        );
        popupWindow.setElevation(15);
        popupWindow.setOutsideTouchable(true);
        popupWindow.showAsDropDown(anchorView, -200, 10);

        btnViewCart.setOnClickListener(v -> {
            popupWindow.dismiss();
            Intent intent = new Intent(MainActivity.this, CartDetailActivity.class);
            intent.putExtra("cartItems", new ArrayList<>(cartItems));
            startActivityForResult(intent, REQUEST_CART_DETAIL);
        });
    }

    private void updateTotal(TextView tvTotal) {
        double total = 0;
        for (CartItem i : cartItems) total += i.getGiaBan() * i.getSoLuong();
        tvTotal.setText("Tổng cộng: " + String.format("%,.0fđ", total));
    }

    private void updateCartCount() {
        tvCartCount.setText(String.valueOf(cartItems.size()));
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CART_DETAIL && resultCode == RESULT_OK && data != null) {
            List<CartItem> updatedCart = (List<CartItem>) data.getSerializableExtra("cartItems");
            if (updatedCart != null) {
                cartItems.clear();
                cartItems.addAll(updatedCart);
                if (popupAdapter != null) popupAdapter.notifyDataSetChanged();
                updateCartCount();
            }
        }
    }
}
