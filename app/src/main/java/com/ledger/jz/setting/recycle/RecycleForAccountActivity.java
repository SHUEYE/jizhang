package com.ledger.jz.setting.recycle;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.base.XxLoadingActivity;
import com.ledger.jz.base.adapter.XxObjectAdapter;
import com.ledger.jz.base.adapter.XxViewHolder;
import com.ledger.jz.databinding.RecycleListActivityBinding;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.setting.export.p;
import com.ledger.jz.setting.recycle.vm.RecycleForAccountViewModel;
import com.ledger.jz.widget.CommonLinearLayoutManager;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RecycleForAccountActivity extends XxLoadingActivity<RecycleForAccountViewModel> {
    public ListAdapter mAdapter;
    public RecycleListActivityBinding mBinding;

    public class ListAdapter extends XxObjectAdapter<AccountEntity, ListAdapter.ViewHolder> {

        public class ViewHolder extends XxViewHolder {
            CheckBox ckbItem;
            TextView tvName;
            TextView tvRemark;
            TextView tvType;

            public ViewHolder(View view) {
                super(view);
                this.ckbItem = (CheckBox) view.findViewById(com.ledger.jz.R.id.checkbox);
                this.tvName = (TextView) view.findViewById(com.ledger.jz.R.id.tv_name);
                this.tvRemark = (TextView) view.findViewById(com.ledger.jz.R.id.tv_remark);
                this.tvType = (TextView) view.findViewById(com.ledger.jz.R.id.tv_type);
            }
        }

        public ListAdapter(Context context, List<AccountEntity> list) {
            super(context, list, 0);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/ledger/jz/base/adapter/XxViewHolder;II)V */
        /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: ViewModel */
        /* JADX WARN: Multi-variable type inference failed */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            super.doBindViewHolder(viewHolder, i10, i11);
            AccountEntity item = getItem(i10);
            viewHolder.tvRemark.setText(item.remark);
            viewHolder.tvName.setText(item.name);
            viewHolder.tvType.setText(item.r());
            viewHolder.ckbItem.setChecked(((RecycleForAccountViewModel) RecycleForAccountActivity.this.getViewModel()).getSelectSet().getValue().contains(item));
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.recycle_account_list_item, viewGroup, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog() {
        com.ledger.jz.widget.dialog.d.e(this, getString(com.ledger.jz.R.string.recycle_delete_msg), new d(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRollbackDialog() {
        com.ledger.jz.widget.dialog.d.g(this, com.ledger.jz.R.string.recycle_rollback, com.ledger.jz.R.string.recycle_rollback_msg, com.ledger.jz.R.string.action_confirm, new d(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateListView(List<AccountEntity> list) {
        ListAdapter listAdapter = this.mAdapter;
        if (listAdapter != null) {
            listAdapter.updateData(list);
            return;
        }
        ListAdapter listAdapter2 = new ListAdapter(this, list);
        this.mAdapter = listAdapter2;
        listAdapter2.setOnItemClickListener(new c(this));
        this.mBinding.rvList.setAdapter(this.mAdapter);
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public void initContentView() {
        RecycleListActivityBinding recycleListActivityBindingInflate = RecycleListActivityBinding.inflate(getLayoutInflater());
        this.mBinding = recycleListActivityBindingInflate;
        setContentView(recycleListActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(0, this.mBinding.layoutButton);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(RecycleForAccountViewModel recycleForAccountViewModel) {
        CommonLinearLayoutManager commonLinearLayoutManager = new CommonLinearLayoutManager(this);
        RecycleListActivityBinding recycleListActivityBinding = this.mBinding;
        recycleListActivityBinding.rvList.setEmptyView(recycleListActivityBinding.emptyView);
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.setLayoutManager(commonLinearLayoutManager);
        this.mBinding.rvList.setItemAnimator(null);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        this.mBinding.rvList.setEmptyListener(new p(2, this));
        this.mBinding.btnRollback.setOnClickListener(new a(this, 0));
        this.mBinding.btnDelete.setOnClickListener(new a(this, 1));
        recycleForAccountViewModel.getSelectSet().observe(this, new Observer<HashSet<AccountEntity>>() { // from class: com.ledger.jz.setting.recycle.RecycleForAccountActivity.4
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(HashSet<AccountEntity> hashSet) {
                if (RecycleForAccountActivity.this.mAdapter == null) {
                    return;
                }
                if (hashSet.size() > 0) {
                    RecycleForAccountActivity.this.mBinding.btnDelete.setEnabled(true);
                    RecycleForAccountActivity.this.mBinding.btnRollback.setEnabled(true);
                } else {
                    RecycleForAccountActivity.this.mBinding.btnDelete.setEnabled(false);
                    RecycleForAccountActivity.this.mBinding.btnRollback.setEnabled(false);
                }
            }
        });
        this.mBinding.ckbAll.setOnCheckedChangeListener(new b(this));
        recycleForAccountViewModel.getAccountList().observe(this, new Observer<List<AccountEntity>>() { // from class: com.ledger.jz.setting.recycle.RecycleForAccountActivity.6
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<AccountEntity> list) {
                RecycleForAccountActivity.this.dismissContentLoading();
                RecycleForAccountActivity.this.updateListView(list);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public RecycleForAccountViewModel initViewModel(Bundle bundle) {
        return (RecycleForAccountViewModel) new ViewModelProvider(this).get(RecycleForAccountViewModel.class);
    }
}
