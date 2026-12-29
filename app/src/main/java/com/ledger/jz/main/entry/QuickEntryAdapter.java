package com.ledger.jz.main.entry;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.databinding.MainHomeQuickEntryItemBinding;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class QuickEntryAdapter extends BaseObjectRecyclerViewAdapter<t3.c, QuickEntryAdapter.ViewHolder> {
    public boolean mEditMode;

    public static class ViewHolder extends RecyclerView.ViewHolder {
        MainHomeQuickEntryItemBinding binding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.binding = MainHomeQuickEntryItemBinding.bind(view);
        }
    }

    public QuickEntryAdapter(Context context, List<t3.c> list, boolean z4) {
        super(context, list, 0);
        this.mEditMode = z4;
    }

    /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
    public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
        t3.c item = getItem(i10);
        if (item != null) {
            viewHolder.binding.tvName.setText(item.e());
            viewHolder.binding.imgIcon.setImageResource(item.c());
            viewHolder.binding.imgIcon.setImageTintList(ColorStateList.valueOf(item.b()));
            viewHolder.binding.imgIcon.setBackgroundTintList(ColorStateList.valueOf(item.a()));
            if (this.mEditMode) {
                viewHolder.binding.imgMask.setVisibility(0);
            } else {
                viewHolder.binding.imgMask.setVisibility(8);
            }
        }
    }

    /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @NonNull
    public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.main_home_quick_entry_item, viewGroup, false));
    }

    public void setEditMode(boolean z4) {
        this.mEditMode = z4;
    }
}
