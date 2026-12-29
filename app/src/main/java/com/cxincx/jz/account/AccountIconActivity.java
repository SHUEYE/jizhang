package com.cxincx.jz.account;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.adapter.GroupRecyclerAdapter;
import com.cxincx.jz.account.vm.AccountIconViewModel;
import com.cxincx.jz.base.XxLoadingActivity;
import com.cxincx.jz.databinding.AccountIconListItemBinding;
import com.cxincx.jz.databinding.DetailTypeEditActivityBinding;
import com.cxincx.jz.setting.type.TypeIconActivity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AccountIconActivity extends XxLoadingActivity<AccountIconViewModel> {
    public IconAdapter mAdapter;
    public DetailTypeEditActivityBinding mBinding;

    public static class IconAdapter extends GroupRecyclerAdapter<com.cxincx.jz.setting.type.i, TypeIconActivity.GroupViewHolder, ViewHolder> {
        public IconAdapter(Context context, List<com.cxincx.jz.setting.type.i> list) {
            super(context, list);
        }

        /* JADX DEBUG: Method merged with bridge method: getChildCount(Ljava/lang/Object;)I */
        public int getChildCount(com.cxincx.jz.setting.type.i iVar) {
            List list = iVar.f2380b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* JADX DEBUG: Method merged with bridge method: onBindChildViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void onBindChildViewHolder(ViewHolder viewHolder, int i10, int i11) {
            com.cxincx.jz.setting.type.h hVar = (com.cxincx.jz.setting.type.h) getGroup(i10).f2380b.get(i11);
            boolean zEquals = AccountIconViewModel.BUTTON_MORE.equals(hVar.f2377a);
            int i12 = hVar.f2378b;
            if (zEquals) {
                com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(viewHolder.mBinding.imgIcon);
                viewHolder.mBinding.imgIcon.setImageResource(i12);
                viewHolder.mBinding.tvName.setVisibility(8);
                return;
            }
            String str = hVar.f2377a;
            if (str != null && (str.endsWith(".jpg") || str.endsWith(".png"))) {
                viewHolder.mBinding.tvName.setVisibility(8);
                com.cxincx.jz.utils.b.o(str, viewHolder.mBinding.imgIcon, com.cxincx.jz.core.state.d.f9448e0);
            } else {
                com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(viewHolder.mBinding.imgIcon);
                viewHolder.mBinding.imgIcon.setImageResource(i12);
                viewHolder.mBinding.tvName.setVisibility(0);
                viewHolder.mBinding.tvName.setText(str);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: onBindGroupViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
        public void onBindGroupViewHolder(TypeIconActivity.GroupViewHolder groupViewHolder, int i10) {
            groupViewHolder.mBinding.tvName.setText(getGroup(i10).f2379a);
        }

        /* JADX DEBUG: Method merged with bridge method: onCreateChildViewHolder(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        public ViewHolder onCreateChildViewHolder(ViewGroup viewGroup) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.account_icon_list_item, viewGroup, false));
        }

        /* JADX DEBUG: Method merged with bridge method: onCreateGroupViewHolder(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        public TypeIconActivity.GroupViewHolder onCreateGroupViewHolder(ViewGroup viewGroup) {
            return new TypeIconActivity.GroupViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_icon_list_group_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        AccountIconListItemBinding mBinding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = AccountIconListItemBinding.bind(view);
        }
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public void initContentView() {
        DetailTypeEditActivityBinding detailTypeEditActivityBindingInflate = DetailTypeEditActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailTypeEditActivityBindingInflate;
        setContentView(detailTypeEditActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.l(com.cxincx.jz.R.dimen.has_fab_list_bottom_margin), this.mBinding.rvList);
        u2.b.a(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.fab);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(AccountIconViewModel accountIconViewModel) {
        this.mBinding.layoutName.setVisibility(8);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 5);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.cxincx.jz.account.AccountIconActivity.1
            public int getSpanSize(int i10) {
                return AccountIconActivity.this.mAdapter.getItemType(i10) == GroupRecyclerAdapter.ItemType.GROUP_TITLE ? 5 : 1;
            }
        });
        this.mBinding.rvList.setLayoutManager(gridLayoutManager);
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.setOnItemClickListener(new j0(this));
        this.mBinding.fab.setOnClickListener(new u(2, this));
        accountIconViewModel.getLiveData().observe(this, new Observer<List<com.cxincx.jz.setting.type.i>>() { // from class: com.cxincx.jz.account.AccountIconActivity.4
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<com.cxincx.jz.setting.type.i> list) {
                AccountIconActivity.this.dismissContentLoading();
                if (AccountIconActivity.this.mAdapter != null) {
                    AccountIconActivity.this.mAdapter.updateData(list);
                    return;
                }
                AccountIconActivity accountIconActivity = AccountIconActivity.this;
                accountIconActivity.mAdapter = new IconAdapter(accountIconActivity.getActivity(), list);
                AccountIconActivity.this.mBinding.rvList.setAdapter(AccountIconActivity.this.mAdapter);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public AccountIconViewModel initViewModel(Bundle bundle) {
        return (AccountIconViewModel) new ViewModelProvider(this).get(AccountIconViewModel.class);
    }
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        h1.a.v(this, i10, i11, intent, new b(9, this), 72, 72, Bitmap.CompressFormat.PNG, false, 1, null);
    }
}
