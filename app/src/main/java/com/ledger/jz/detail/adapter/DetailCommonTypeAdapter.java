package com.ledger.jz.detail.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.entity.ItemTypeEntity;
import com.google.android.material.button.MaterialButton;
import java.util.List;
import com.ledger.jz.core.util.j;

/* JADX INFO: loaded from: classes3.dex */
public class DetailCommonTypeAdapter extends BaseObjectRecyclerViewAdapter<ItemTypeEntity, DetailCommonTypeAdapter.ViewHolder> {
    public long mSelectId;

    public static class ViewHolder extends RecyclerView.ViewHolder {
        MaterialButton chip;

        public ViewHolder(@NonNull View view) {
            super(view);
            MaterialButton materialButton = (MaterialButton) view.findViewById(com.ledger.jz.R.id.tv_name);
            this.chip = materialButton;
            j.k(f1.b.j(BaseApplication.f1092a, 8.0f), materialButton);
            MaterialButton materialButton2 = this.chip;
            int iJ = f1.b.j(BaseApplication.f1092a, 8.0f);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) materialButton2.getLayoutParams();
            if (marginLayoutParams.topMargin != iJ) {
                marginLayoutParams.topMargin = iJ;
                materialButton2.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public DetailCommonTypeAdapter(Context context, List<ItemTypeEntity> list) {
        super(context, list, 0);
    }

    /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
    public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
        ItemTypeEntity item = getItem(i10);
        if (item != null) {
            viewHolder.chip.setText(item.name);
            com.ledger.jz.ui.UiLayouts.quickCategory(viewHolder.chip,item);
            viewHolder.chip.setChecked(this.mSelectId == item.id);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @NonNull
    public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detial_type_grid_item, viewGroup, false));
    }

    public void setSelectId(ItemTypeEntity itemTypeEntity) {
        this.mSelectId = itemTypeEntity == null ? 0L : itemTypeEntity.id;
    }
}
