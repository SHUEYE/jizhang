package com.ledger.jz.setting;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.base.adapter.GroupRecyclerAdapter;
import com.ledger.jz.account.adapter.AccountListAdapter;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.base.adapter.XxGroupAdapter;
import com.ledger.jz.databinding.DetailActionOrderItemBinding;
import com.ledger.jz.databinding.DetailActionSettingActivityBinding;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.entity.DetailActionConfig;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailActionSettingActivity extends XxActivity<BaseViewModel> {
    public Adapter mAdapter;
    public DetailActionSettingActivityBinding mBinding;

    public class Adapter extends GroupRecyclerAdapter<DetailActionConfig.Group, AccountListAdapter.GroupViewHolder, ViewHolder> {
        public Adapter(Context context, List<DetailActionConfig.Group> list) {
            super(context, list);
        }

        /* JADX DEBUG: Method merged with bridge method: getChildCount(Ljava/lang/Object;)I */
        public int getChildCount(DetailActionConfig.Group group) {
            List<DetailActionConfig.Item> list;
            if (group == null || (list = group.items) == null) {
                return 0;
            }
            return list.size();
        }

        /* JADX DEBUG: Method merged with bridge method: onBindChildViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void onBindChildViewHolder(ViewHolder viewHolder, int i10, int i11) {
            DetailActionConfig.Item item = getGroup(i10).items.get(i11);
            viewHolder.binding.tvName.setText(item.getName());
            viewHolder.binding.ckb.setChecked(!item.hide);
            XxGroupAdapter.updateItemCardWithLine(viewHolder.binding.root, getGroup(i10).items.size(), i11);
        }

        /* JADX DEBUG: Method merged with bridge method: onBindGroupViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
        public void onBindGroupViewHolder(AccountListAdapter.GroupViewHolder groupViewHolder, int i10) {
            groupViewHolder.mBinding.tvName.setText(DetailActionSettingActivity.this.getString(com.ledger.jz.R.string.detail_action_group, Integer.valueOf(i10 + 1)));
        }

        /* JADX DEBUG: Method merged with bridge method: onCreateChildViewHolder(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        public ViewHolder onCreateChildViewHolder(ViewGroup viewGroup) {
            return DetailActionSettingActivity.this.new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detail_action_order_item, viewGroup, false));
        }

        /* JADX DEBUG: Method merged with bridge method: onCreateGroupViewHolder(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        public AccountListAdapter.GroupViewHolder onCreateGroupViewHolder(ViewGroup viewGroup) {
            return new AccountListAdapter.GroupViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.account_list_group, viewGroup, false), false);
        }
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public DetailActionSettingActivity _outer() { return DetailActionSettingActivity.this; }
        DetailActionOrderItemBinding binding;

        public ViewHolder(View view) {
            super(view);
            DetailActionOrderItemBinding detailActionOrderItemBindingBind = DetailActionOrderItemBinding.bind(view);
            this.binding = detailActionOrderItemBindingBind;
            detailActionOrderItemBindingBind.imgSort.setOnTouchListener(new b0(this));
        }
    }
    public void initContentView() {
        DetailActionSettingActivityBinding detailActionSettingActivityBindingInflate = DetailActionSettingActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailActionSettingActivityBindingInflate;
        setContentView(detailActionSettingActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        this.mBinding.rvList.addFooterView(LayoutInflater.from(this).inflate(com.ledger.jz.R.layout.account_sort_tip, (ViewGroup) this.mBinding.rvList, false));
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        ConfigEntity configEntityS = com.ledger.jz.core.state.d.s();
        DetailActionConfig detailActionConfig = configEntityS.detailAction;
        if (detailActionConfig == null || k0.a.B(detailActionConfig.list)) {
            configEntityS.detailAction = DetailActionConfig.a();
        }
        Adapter adapter = new Adapter(this, configEntityS.detailAction.list);
        this.mAdapter = adapter;
        adapter.setOnChildClickListener(new x(this));
        this.mBinding.rvList.setOnItemMoveListener(new y(this));
        this.mBinding.rvList.setOnItemStateChangedListener(new z());
        this.mBinding.rvList.setAdapter(this.mAdapter);
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
