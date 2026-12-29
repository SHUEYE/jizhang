package com.cxincx.jz.main.entry;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.base.adapter.GroupRecyclerAdapter;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.CommonGroupItemBinding;
import com.cxincx.jz.databinding.QuickEntryActivityBinding;
import f6.e;
import java.util.ArrayList;
import java.util.List;
import com.cxincx.jz.core.event.q;
import t3.k;

/* JADX INFO: loaded from: classes3.dex */
public class QuickEntryActivity extends XxActivity<BaseViewModel> {
    public Adapter mAdapter;
    public QuickEntryActivityBinding mBinding;
    public boolean mEditMode = false;
    public QuickEntryAdapter mQuickEntryAdapter;

    public class Adapter extends GroupRecyclerAdapter<k, GroupViewHolder, QuickEntryAdapter.ViewHolder> {
        public Adapter(Context context, List<k> list) {
            super(context, list);
        }

        /* JADX DEBUG: Method merged with bridge method: getChildCount(Ljava/lang/Object;)I */
        public int getChildCount(k kVar) {
            if (k0.a.B(kVar.f9031b)) {
                return 0;
            }
            return kVar.f9031b.size();
        }

        /* JADX DEBUG: Method merged with bridge method: onBindChildViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void onBindChildViewHolder(QuickEntryAdapter.ViewHolder viewHolder, int i10, int i11) {
            t3.c cVar = (t3.c) getGroup(i10).f9031b.get(i11);
            if (cVar != null) {
                viewHolder.binding.tvName.setText(cVar.e());
                viewHolder.binding.imgIcon.setImageResource(cVar.c());
                viewHolder.binding.imgIcon.setImageTintList(ColorStateList.valueOf(cVar.b()));
                viewHolder.binding.imgIcon.setBackgroundTintList(ColorStateList.valueOf(cVar.a()));
                if (QuickEntryActivity.this.mEditMode) {
                    viewHolder.binding.imgMask.setVisibility(QuickEntryActivity.this.isAdded(cVar) ? 8 : 0);
                } else {
                    viewHolder.binding.imgMask.setVisibility(8);
                }
            }
        }

        /* JADX DEBUG: Method merged with bridge method: onBindGroupViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
        public void onBindGroupViewHolder(GroupViewHolder groupViewHolder, int i10) {
            k group = getGroup(i10);
            if (group != null) {
                groupViewHolder.binding.tvName.setText(group.f9030a);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: onCreateChildViewHolder(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        public QuickEntryAdapter.ViewHolder onCreateChildViewHolder(ViewGroup viewGroup) {
            QuickEntryAdapter.ViewHolder viewHolder = new QuickEntryAdapter.ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.main_home_quick_entry_item, viewGroup, false));
            viewHolder.binding.imgMask.setImageResource(com.cxincx.jz.R.drawable.ic_action_add);
            viewHolder.binding.imgMask.setImageTintList(ColorStateList.valueOf(e.b(this.mContext, a6.c.colorOnPrimary, ViewCompat.MEASURED_STATE_MASK)));
            viewHolder.binding.imgMask.setBackgroundTintList(ColorStateList.valueOf(com.cxincx.jz.core.util.c.g(this.mContext)));
            viewHolder.binding.imgMask.setVisibility(0);
            return viewHolder;
        }

        /* JADX DEBUG: Method merged with bridge method: onCreateGroupViewHolder(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        public GroupViewHolder onCreateGroupViewHolder(ViewGroup viewGroup) {
            return new GroupViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.common_group_item, viewGroup, false));
        }
    }

    public static class GroupViewHolder extends RecyclerView.ViewHolder {
        CommonGroupItemBinding binding;

        public GroupViewHolder(@NonNull View view) {
            super(view);
            this.binding = CommonGroupItemBinding.bind(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAdded(t3.c cVar) {
        QuickEntryAdapter quickEntryAdapter = this.mQuickEntryAdapter;
        return (quickEntryAdapter == null || quickEntryAdapter.getData() == null || !this.mQuickEntryAdapter.getData().contains(cVar)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateOnEditModeChanged() {
        Adapter adapter = this.mAdapter;
        if (adapter == null || this.mQuickEntryAdapter == null) {
            return;
        }
        adapter.notifyDataSetChanged();
        this.mQuickEntryAdapter.setEditMode(this.mEditMode);
        this.mQuickEntryAdapter.notifyDataSetChanged();
    }

    public void updateView() {
        ArrayList arrayListB = d.b(this, false);
        QuickEntryAdapter quickEntryAdapter = this.mQuickEntryAdapter;
        if (quickEntryAdapter == null) {
            QuickEntryAdapter quickEntryAdapter2 = new QuickEntryAdapter(this, arrayListB, this.mEditMode);
            this.mQuickEntryAdapter = quickEntryAdapter2;
            this.mBinding.layoutTop.rvList.setAdapter(quickEntryAdapter2);
        } else {
            quickEntryAdapter.updateData(arrayListB);
        }
        Adapter adapter = this.mAdapter;
        if (adapter != null) {
            adapter.notifyDataSetChanged();
            return;
        }
        k kVar = new k(getString(com.cxincx.jz.R.string.quick_entry_title1));
        for (int i10 = 0; i10 <= 11; i10++) {
            if (i10 != 8) {
                kVar.f9031b.add(d.a(this, i10));
            }
        }
        k kVar2 = new k(getString(com.cxincx.jz.R.string.vip_text_1));
        for (int i11 = 101; i11 <= 103; i11++) {
            kVar2.f9031b.add(d.a(this, i11));
        }
        k kVar3 = new k(getString(com.cxincx.jz.R.string.menu_chart));
        kVar3.f9031b.add(d.a(this, 300));
        kVar3.f9031b.add(d.a(this, 301));
        kVar3.f9031b.add(d.a(this, 303));
        kVar3.f9031b.add(d.a(this, 305));
        kVar3.f9031b.add(d.a(this, 307));
        kVar3.f9031b.add(d.a(this, 309));
        kVar3.f9031b.add(d.a(this, 311));
        kVar3.f9031b.add(d.a(this, 316));
        kVar3.f9031b.add(d.a(this, 302));
        kVar3.f9031b.add(d.a(this, 304));
        kVar3.f9031b.add(d.a(this, 306));
        kVar3.f9031b.add(d.a(this, 308));
        kVar3.f9031b.add(d.a(this, 310));
        kVar3.f9031b.add(d.a(this, 312));
        kVar3.f9031b.add(d.a(this, 317));
        kVar3.f9031b.add(d.a(this, 313));
        kVar3.f9031b.add(d.a(this, 314));
        kVar3.f9031b.add(d.a(this, 315));
        k kVar4 = new k(getString(com.cxincx.jz.R.string.menu_setting));
        for (int i12 = 200; i12 <= 206; i12++) {
            kVar4.f9031b.add(d.a(this, i12));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(kVar);
        arrayList.add(kVar2);
        arrayList.add(kVar4);
        arrayList.add(kVar3);
        Adapter adapter2 = new Adapter(this, arrayList);
        this.mAdapter = adapter2;
        this.mBinding.rvEntry.setAdapter(adapter2);
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public void initContentView() {
        QuickEntryActivityBinding quickEntryActivityBindingInflate = QuickEntryActivityBinding.inflate(getLayoutInflater());
        this.mBinding = quickEntryActivityBindingInflate;
        setContentView(quickEntryActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(0, this.mBinding.rvEntry);
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.btnEdit.setOnClickListener(new com.cxincx.jz.book.a(15, this));
        final int iC = d.c();
        this.mBinding.layoutTop.rvList.setLayoutManager(new GridLayoutManager(this, iC));
        this.mBinding.layoutTop.rvList.setOnItemClickListener(new a(this));
        this.mBinding.layoutTop.rvList.setLongPressDragEnabled(true, new b(this));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, iC);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.cxincx.jz.main.entry.QuickEntryActivity.4
            public int getSpanSize(int i10) {
                if (QuickEntryActivity.this.mAdapter.getItemType(i10) == GroupRecyclerAdapter.ItemType.GROUP_TITLE) {
                    return iC;
                }
                return 1;
            }
        });
        this.mBinding.rvEntry.setLayoutManager(gridLayoutManager);
        this.mBinding.rvEntry.setOnItemClickListener(new c(this));
        updateView();
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public boolean onBackPressedCompat() {
        QuickEntryAdapter quickEntryAdapter = this.mQuickEntryAdapter;
        if (quickEntryAdapter != null) {
            d.e(quickEntryAdapter.getData());
            da.e.b().e(new q());
        }
        return super.onBackPressedCompat();
    }
}
