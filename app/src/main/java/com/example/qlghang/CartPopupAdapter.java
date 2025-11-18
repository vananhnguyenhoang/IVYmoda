package com.example.qlghang;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qlghang.myDB.GioHang_SanPham;
import com.example.qlghang.myDB.MyDatabase;

import java.util.List;
import java.util.concurrent.Executors;

public class CartPopupAdapter extends RecyclerView.Adapter<CartPopupAdapter.ViewHolder> {

    private List<CartItem> cartItems;
    private OnCartChangeListener listener;

    // Interface để thông báo khi số lượng hoặc sản phẩm thay đổi
    public interface OnCartChangeListener {
        void onCartChanged();
    }

    public CartPopupAdapter(List<CartItem> cartItems, OnCartChangeListener listener) {
        this.cartItems = cartItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.popup_item_cart, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        CartItem item = cartItems.get(pos);

        h.imgProduct.setImageResource(item.getHinhAnhResId());
        h.tvProductName.setText(item.getTenSanPham());
        h.tvProductDetail.setText("Màu sắc: " + item.getMauSac() + " - Size: " + item.getSize());
        h.tvQuantity.setText(String.valueOf(item.getSoLuong()));
        h.tvProductPrice.setText(String.format("%,.0fđ", (float)item.getGiaBan()));

        h.btnPlus.setOnClickListener(v -> {
            item.setSoLuong(item.getSoLuong() + 1);

            // Cập nhật DB
            Executors.newSingleThreadExecutor().execute(() -> {
                MyDatabase db = MyDatabase.getInstance(h.itemView.getContext());
                GioHang_SanPham ghsp = db.gioHangSanPhamDAO()
                        .getByGioHangAndSanPham(item.getMaGioHang(), item.getMaSanPham());
                if (ghsp != null) {
                    ghsp.setSoLuong(item.getSoLuong());
                    db.gioHangSanPhamDAO().update(ghsp);
                }
            });

            notifyItemChanged(pos);

            if (listener != null) listener.onCartChanged();
        });

        h.btnMinus.setOnClickListener(v -> {
            item.setSoLuong(item.getSoLuong() - 1);

            if (item.getSoLuong() < 1) {
                int positionToRemove = h.getAdapterPosition();
                CartItem removedItem = cartItems.remove(positionToRemove);
                notifyItemRemoved(positionToRemove);

                Executors.newSingleThreadExecutor().execute(() -> {
                    MyDatabase db = MyDatabase.getInstance(h.itemView.getContext());
                    GioHang_SanPham ghsp = db.gioHangSanPhamDAO()
                            .getByGioHangAndSanPham(removedItem.getMaGioHang(), removedItem.getMaSanPham());
                    if (ghsp != null) db.gioHangSanPhamDAO().delete(ghsp);
                });

            } else {
                // Cập nhật DB
                Executors.newSingleThreadExecutor().execute(() -> {
                    MyDatabase db = MyDatabase.getInstance(h.itemView.getContext());
                    GioHang_SanPham ghsp = db.gioHangSanPhamDAO()
                            .getByGioHangAndSanPham(item.getMaGioHang(), item.getMaSanPham());
                    if (ghsp != null) {
                        ghsp.setSoLuong(item.getSoLuong());
                        db.gioHangSanPhamDAO().update(ghsp);
                    }
                });

                notifyItemChanged(pos);
            }

            if (listener != null) listener.onCartChanged();
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProduct;
        TextView tvProductName, tvProductDetail, tvQuantity, tvProductPrice;
        ImageButton btnPlus, btnMinus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduct = itemView.findViewById(R.id.imgProduct);
            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvProductDetail = itemView.findViewById(R.id.tvProductDetail);
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
            tvProductPrice = itemView.findViewById(R.id.tvProductPrice);
            btnPlus = itemView.findViewById(R.id.btnPlus);
            btnMinus = itemView.findViewById(R.id.btnMinus);
        }
    }
}
