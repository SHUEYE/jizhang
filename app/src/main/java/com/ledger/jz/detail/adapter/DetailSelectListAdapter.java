package com.ledger.jz.detail.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.base.adapter.XxObjectAdapter;
import com.ledger.jz.base.adapter.XxViewHolder;
import com.ledger.jz.databinding.DetailListItemBinding;
import com.ledger.jz.entity.DetailEntity;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailSelectListAdapter extends XxObjectAdapter<DetailEntity, DetailSelectListAdapter.ViewHolder> {
    public com.ledger.base.adapter.e mCheckBoxClickListener;
    public boolean mImportMode;
    public final HashSet<DetailEntity> mSelectMap;
    public boolean mShowBookName;

    public class ViewHolder extends XxViewHolder {
        public DetailSelectListAdapter _outer() { return DetailSelectListAdapter.this; }
        public DetailListItemBinding mBinding;
        public b mHelper;

        public ViewHolder(View view) {
            super(view);
            this.mBinding = DetailListItemBinding.bind(view);
            b bVar = new b(((BaseObjectRecyclerViewAdapter) DetailSelectListAdapter.this).mContext, this.mBinding, false);
            this.mHelper = bVar;
            bVar.c = true;
            bVar.f1299e = DetailSelectListAdapter.this.mSelectMap;
            if (DetailSelectListAdapter.this.mCheckBoxClickListener != null) {
                this.mBinding.ckb.setOnClickListener(new d(this));
            }
        }
    }

    public DetailSelectListAdapter(Context context, List<DetailEntity> list, @NonNull HashSet<DetailEntity> hashSet) {
        super(context, list, 0);
        this.mImportMode = false;
        this.mShowBookName = false;
        this.mSelectMap = hashSet;
    }

    /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
    /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/ledger/jz/base/adapter/XxViewHolder;II)V */
    public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
        super.doBindViewHolder(viewHolder, i10, i11);
        DetailEntity item = getItem(i10);
        viewHolder.mHelper.c(item, true, false, false);
        viewHolder.mHelper.d(item, true, true);
        if (!this.mImportMode || !item.sameImport) {
            viewHolder.mBinding.tvAccount.setTextColor(com.ledger.jz.core.util.c.j(this.mContext));
            return;
        }
        viewHolder.mHelper.b(true);
        viewHolder.mBinding.tvAccount.setText(com.ledger.jz.R.string.auto_widget_already_add);
        viewHolder.mBinding.tvAccount.setTextColor(com.ledger.jz.core.util.c.b(this.mContext));
    }

    /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @NonNull
    public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detail_list_item, viewGroup, false));
    }

    public void setImportMode(boolean z4) {
        this.mImportMode = z4;
    }

    public void setOnCheckBoxClickListener(com.ledger.base.adapter.e eVar) {
        this.mCheckBoxClickListener = eVar;
    }

    public void setShowBookName(boolean z4) {
        this.mShowBookName = z4;
    }
}
