package com.example.qlghang;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CartDetailAdapter extends RecyclerView.Adapter<CartDetailAdapter.ViewHolder> {

    private List<CartItem> cartItems;
    private OnCartChangeListener listener;
    private OnDeleteClickListener deleteClickListener;

    public interface OnCartChangeListener {
        void onCartChanged();
    }

    public interface OnDeleteClickListener {
        void onDeleteClick(int position);
    }

    public CartDetailAdapter(List<CartItem> cartItems,
                             OnCartChangeListener listener,
                             OnDeleteClickListener deleteClickListener) {
        this.cartItems = cartItems;
        this.listener = listener;
        this.deleteClickListener = deleteClickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.popup_item_cart_detail, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        CartItem item = cartItems.get(pos);

        h.imgProduct.setImageResource(item.getHinhAnhResId());
        h.tvProductName.setText(item.getTenSanPham());
        h.tvProductDetail.setText("Màu sắc: " + item.getMauSac() + " - Size: " + item.getSize());
        h.tvQuantity.setText(String.valueOf(item.getSoLuong()));

        h.btnPlus.setOnClickListener(v -> {
            item.setSoLuong(item.getSoLuong() + 1);
            notifyItemChanged(pos);
            if (listener != null) listener.onCartChanged();
        });

        h.btnMinus.setOnClickListener(v -> {
            if (item.getSoLuong() > 1) {
                item.setSoLuong(item.getSoLuong() - 1);
                notifyItemChanged(pos);
                if (listener != null) listener.onCartChanged();
            }
        });

        h.btnDelete.setOnClickListener(v -> {
            if (deleteClickListener != null) {
                deleteClickListener.onDeleteClick(pos);
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProduct;
        TextView tvProductName, tvProductDetail, tvQuantity;
        ImageButton btnPlus, btnMinus, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduct = itemView.findViewById(R.id.imgProduct);
            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvProductDetail = itemView.findViewById(R.id.tvProductDetail);
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
            btnPlus = itemView.findViewById(R.id.btnPlus);
            btnMinus = itemView.findViewById(R.id.btnMinus);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
