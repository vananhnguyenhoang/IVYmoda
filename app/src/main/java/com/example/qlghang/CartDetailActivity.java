package com.example.qlghang;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qlghang.myDB.GioHang_SanPham;
import com.example.qlghang.myDB.MyDatabase;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class CartDetailActivity extends AppCompatActivity {

    private RecyclerView rvCartDetail;
    private TextView tvCartTotal, tvCartCount;
    private Button btnOrder, btnContinueShopping;
    private ImageButton btnClose;
    private List<CartItem> cartItems;
    private CartDetailAdapter adapter;
    private MyDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart_detail);

        rvCartDetail = findViewById(R.id.rvCartDetail);
        tvCartTotal = findViewById(R.id.tvCartTotal);
        tvCartCount = findViewById(R.id.tvCartCount); // thêm TextView
        btnOrder = findViewById(R.id.btnOrder);
        btnContinueShopping = findViewById(R.id.btnContinueShopping);
        btnClose = findViewById(R.id.btnClose);

        db = MyDatabase.getInstance(this);
        cartItems = (List<CartItem>) getIntent().getSerializableExtra("cartItems");

        adapter = new CartDetailAdapter(cartItems,
                this::updateCartDisplay, // cập nhật tổng tiền + số lượng
                position -> {
                    AlertDialog dialog = new AlertDialog.Builder(CartDetailActivity.this)
                            .setTitle("Xác nhận xóa")
                            .setMessage("Bạn có chắc chắn muốn xóa sản phẩm này khỏi giỏ hàng không?")
                            .setPositiveButton("Xóa", (d, which) -> {
                                CartItem item = cartItems.get(position);

                                // Xóa khỏi DB
                                Executors.newSingleThreadExecutor().execute(() -> {
                                    GioHang_SanPham ghsp = db.gioHangSanPhamDAO()
                                            .getByGioHangAndSanPham(item.getMaGioHang(), item.getMaSanPham());
                                    if (ghsp != null) {
                                        db.gioHangSanPhamDAO().delete(ghsp);
                                    }
                                });

                                // Xóa khỏi danh sách và cập nhật hiển thị
                                cartItems.remove(position);
                                adapter.notifyItemRemoved(position);
                                updateCartDisplay();
                            })
                            .setNegativeButton("Hủy", null)
                            .create();

                    dialog.show();

                    // Căn giữa tiêu đề
                    TextView titleView = dialog.findViewById(dialog.getContext().getResources()
                            .getIdentifier("alertTitle", "id", "android"));
                    if (titleView != null) {
                        titleView.setTextAlignment(TextView.TEXT_ALIGNMENT_CENTER);
                    }

                    // Căn giữa nội dung
                    TextView messageView = dialog.findViewById(android.R.id.message);
                    if (messageView != null) {
                        messageView.setTextAlignment(TextView.TEXT_ALIGNMENT_CENTER);
                    }

                    // Căn giữa các nút
                    Button positive = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
                    Button negative = dialog.getButton(AlertDialog.BUTTON_NEGATIVE);
                    if (positive != null) positive.setAllCaps(false);
                    if (negative != null) negative.setAllCaps(false);
                });

        rvCartDetail.setLayoutManager(new LinearLayoutManager(this));
        rvCartDetail.setAdapter(adapter);

        // Cập nhật lần đầu
        updateCartDisplay();

        btnOrder.setOnClickListener(v ->
                Toast.makeText(this, "Đặt hàng thành công!", Toast.LENGTH_SHORT).show());

        btnClose.setOnClickListener(v -> {
            returnResult();
            finish();
        });

        btnContinueShopping.setOnClickListener(v -> {
            returnResult();
            finish();
        });
    }

    // Hàm cập nhật tổng tiền và số loại sản phẩm
    private void updateCartDisplay() {
        double total = 0;
        for (CartItem i : cartItems)
            total += i.getGiaBan() * i.getSoLuong();

        tvCartTotal.setText("Tổng cộng: " + String.format("%,.0fđ", total));
        tvCartCount.setText("(" + cartItems.size() + ")"); // số loại sản phẩm
        returnResult();
    }

    private void returnResult() {
        Intent resultIntent = new Intent();
        resultIntent.putExtra("cartItems", new ArrayList<>(cartItems));
        setResult(RESULT_OK, resultIntent);
    }
}
