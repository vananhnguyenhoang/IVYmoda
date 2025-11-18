package com.example.qlghang.myDB;



import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qlghang.MainActivity;
import com.example.qlghang.R;
import com.example.qlghang.myDB.SanPham;

import java.util.ArrayList;
import java.util.List;

public class SanPhamAdapter extends RecyclerView.Adapter<SanPhamAdapter.ViewHolder> {
    private Context context;
    private List<SanPham> list;

    public SanPhamAdapter(Context context, List<SanPham> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SanPham sp = list.get(position);

        holder.imgProduct.setImageResource(sp.getHinhAnh());
        holder.tvProductName.setText(sp.getTenSanPham());
        holder.tvProductPrice.setText(String.format("%,.0fđ", sp.getGiaBan()));

        // Hiển thị màu động: giả sử sp.getMauSac() trả chuỗi "Đen,Nâu,Trắng"
        holder.colorContainer.removeAllViews();
        String mauStr = sp.getMauSac();
        if (mauStr != null && !mauStr.trim().isEmpty()) {
            String[] arr = mauStr.split("\\s*,\\s*");
            for (String m : arr) {
                View dot = new View(context);
                LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                        dpToPx(16), dpToPx(16));
                p.setMargins(0, 0, dpToPx(6), 0);
                dot.setLayoutParams(p);
                dot.setBackgroundResource(R.drawable.circle); // dùng drawable circle.xml (shape oval)
                // cố gắng map tên màu thành color code, fallback nếu không map được
                Integer colorInt = parseColorFromName(m);
                if (colorInt != null) dot.setBackgroundTintList(android.content.res.ColorStateList.valueOf(colorInt));
                holder.colorContainer.addView(dot);
            }
        } else {
            // nếu không có màu, hiển thị 1 dot xám
            View dot = new View(context);
            LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(dpToPx(16), dpToPx(16));
            dot.setLayoutParams(p);
            dot.setBackgroundResource(R.drawable.circle);
            dot.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.LTGRAY));
            holder.colorContainer.addView(dot);
        }

        // khi bấm icon giỏ hàng -> bước 1: chọn màu (nếu có), sau đó chọn size
        holder.btnAddToCart.setOnClickListener(v -> {
            showColorThenSizeDialog(sp);
        });
    }

    // Hiển thị dialog chọn màu (nếu nhiều) rồi chọn size
    private void showColorThenSizeDialog(SanPham sp) {
        String mauStr = sp.getMauSac();
        String[] colors;
        if (mauStr != null && !mauStr.trim().isEmpty()) {
            colors = mauStr.split("\\s*,\\s*");
        } else {
            colors = new String[] {"Mặc định"};
        }

        // nếu chỉ 1 màu -> chuyển thẳng tới chọn size
        if (colors.length == 1) {
            showSizeDialog(sp, colors[0]);
            return;
        }

        AlertDialog.Builder b = new AlertDialog.Builder(context);
        b.setTitle("Chọn màu cho "+  sp.getTenSanPham());
        b.setItems(colors, (dialog, which) -> {
            String colorChosen = colors[which];
            showSizeDialog(sp, colorChosen);
        });
        b.setNegativeButton("Hủy", null);
        b.show();
    }

    // Chọn size
    private void showSizeDialog(SanPham sp, String colorChosen) {
        String[] sizes = {"S", "M", "L", "XL"};
        new AlertDialog.Builder(context)
                .setTitle("Chọn size cho " + sp.getTenSanPham())
                .setItems(sizes, (dialog, which) -> {
                    String sizeChon = sizes[which];
                    addToCart(sp, colorChosen, sizeChon);
                })
                .show();
    }

    // Thêm vào giỏ hàng (hiện Toast + cập nhật count)
    protected void addToCart(SanPham sp, String mau, String size) {
        // TODO: Lưu vào bảng GioHang nếu muốn persistent
        Toast.makeText(context, "Đã thêm: " + sp.getTenSanPham() + " _ " + mau + " _size " + size, Toast.LENGTH_SHORT).show();


    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProduct, btnAddToCart;
        TextView tvProductName, tvProductPrice;
        LinearLayout colorContainer;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduct = itemView.findViewById(R.id.imgProduct);
            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvProductPrice = itemView.findViewById(R.id.tvProductPrice);
            btnAddToCart = itemView.findViewById(R.id.btnAddToCart);
            colorContainer = itemView.findViewById(R.id.colorContainer);
        }
    }

    // Helper: dp -> px
    private int dpToPx(int dp) {
        float density = context.getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }

    // Helper: thử map tên màu tiếng Việt/Anh sang mã màu; trả null nếu không map được
    // Helper: thử map tên màu tiếng Việt/Anh sang mã màu; trả null nếu không map được
    private Integer parseColorFromName(String name) {
        String s = name.trim().toLowerCase();
        switch (s) {
            case "đen":
            case "den":
            case "black":
                return Color.parseColor("#000000");

            case "trắng":
            case "trang":
            case "white":
                return Color.parseColor("#FFFFFF");

            case "nâu":
            case "brown":
                return Color.parseColor("#8B4513");

            case "xanh":
            case "xanh dương":
            case "blue":
                return Color.parseColor("#1E88E5");

            case "đỏ":
            case "do":
            case "red":
                return Color.parseColor("#D32F2F");

            case "xám":
            case "xam":
            case "gray":
                return Color.parseColor("#9E9E9E");

            case "be":
            case "be/trắng":
                return Color.parseColor("#FFF8E1");

            // ⭐⭐⭐ THÊM MÀU HỒNG ⭐⭐⭐
            case "hồng":
            case "hong":
            case "pink":
                return Color.parseColor("#FF69B4");  // hot pink

            case "hồng nhạt":
            case "hong nhat":
            case "light pink":
                return Color.parseColor("#FFB6C1");

            case "hồng đậm":
            case "hong dam":
            case "deep pink":
                return Color.parseColor("#FF1493");

            default:
                try {
                    // Nếu người dùng nhập mã #RRGGBB
                    return Color.parseColor(name);
                } catch (Exception e) {
                    return null;
                }
        }
    }

}
