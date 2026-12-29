package com.cxincx.jz.account.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.base.adapter.GroupRecyclerAdapter;
import com.cxincx.jz.account.vm.j;
import com.cxincx.jz.databinding.AccountListGroupBinding;
import com.cxincx.jz.databinding.AccountManageListItemBinding;
import com.cxincx.jz.entity.AccountEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AccountListAdapter extends GroupRecyclerAdapter<j, AccountListAdapter.GroupViewHolder, AccountListAdapter.ItemViewHolder> {
    public boolean isHideAmount;
    public boolean isShowGroupAmount;
    public boolean isShowSortButton;
    public long mMaskId;
    public d mSortTouchListener;

    public static class GroupViewHolder extends RecyclerView.ViewHolder {
        public AccountListGroupBinding mBinding;
        public a mHelper;

        public GroupViewHolder(@NonNull View view, boolean z4) {
            super(view);
            AccountListGroupBinding accountListGroupBindingBind = AccountListGroupBinding.bind(view);
            this.mBinding = accountListGroupBindingBind;
            accountListGroupBindingBind.tvAmount.setVisibility(z4 ? 0 : 8);
            this.mHelper = new a(view.getContext(), this.mBinding, false);
        }
    }

    public static class ItemViewHolder extends RecyclerView.ViewHolder {
        public AccountManageListItemBinding mBinding;
        public b mHelper;

        public ItemViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = AccountManageListItemBinding.bind(view);
            this.mHelper = new b(view.getContext(), this.mBinding);
        }
    }

    public AccountListAdapter(Context context, List<j> list) {
        super(context, list);
        this.isHideAmount = false;
        this.isShowGroupAmount = false;
        this.isShowSortButton = false;
        this.mMaskId = -1L;
    }

    /* JADX DEBUG: Method merged with bridge method: getChildCount(Ljava/lang/Object;)I */
    public int getChildCount(j jVar) {
        List list = jVar.f1093a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX DEBUG: Method merged with bridge method: onBindChildViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
    public void onBindChildViewHolder(ItemViewHolder itemViewHolder, int i10, int i11) {
        List list = getGroup(i10).f1093a;
        itemViewHolder.mHelper.a((AccountEntity) list.get(i11), this.isHideAmount, this.isShowSortButton, this.mMaskId, list.size(), i11);
    }

    /* JADX DEBUG: Method merged with bridge method: onBindGroupViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public void onBindGroupViewHolder(GroupViewHolder groupViewHolder, int i10) {
        j group = getGroup(i10);
        groupViewHolder.mHelper.a(group, getChildCount(group), this.isHideAmount);
    }

    /* JADX DEBUG: Method merged with bridge method: onCreateChildViewHolder(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @SuppressLint({"ClickableViewAccessibility"})
    public ItemViewHolder onCreateChildViewHolder(ViewGroup viewGroup) {
        ItemViewHolder itemViewHolder = new ItemViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.account_manage_list_item, viewGroup, false));
        if (this.isShowSortButton) {
            itemViewHolder.mBinding.tvSubName.setVisibility(8);
            itemViewHolder.mBinding.imgSort.setVisibility(0);
            itemViewHolder.mBinding.imgSort.setOnTouchListener(new c(this, itemViewHolder));
        }
        return itemViewHolder;
    }

    /* JADX DEBUG: Method merged with bridge method: onCreateGroupViewHolder(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public GroupViewHolder onCreateGroupViewHolder(ViewGroup viewGroup) {
        return new GroupViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.account_list_group, viewGroup, false), this.isShowGroupAmount);
    }

    public void setHideAmount(boolean z4) {
        this.isHideAmount = z4;
    }

    public void setMaskId(long j3) {
        this.mMaskId = j3;
    }

    public void setShowGroupAmount(boolean z4) {
        this.isShowGroupAmount = z4;
    }

    public void setShowSortButton(boolean z4, d dVar) {
        this.isShowSortButton = z4;
        this.mSortTouchListener = dVar;
    }
}
