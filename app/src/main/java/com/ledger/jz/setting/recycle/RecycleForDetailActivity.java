package com.ledger.jz.setting.recycle;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.base.XxLoadingActivity;
import com.ledger.jz.databinding.RecycleListActivityBinding;
import com.ledger.jz.detail.adapter.DetailSelectListAdapter;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.recycle.vm.RecycleForDetailViewModel;
import com.ledger.jz.widget.CommonLinearLayoutManager;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RecycleForDetailActivity extends XxLoadingActivity<RecycleForDetailViewModel> {
    public DetailSelectListAdapter mAdapter;
    public RecycleListActivityBinding mBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog() {
        com.ledger.jz.widget.dialog.d.e(this, getString(com.ledger.jz.R.string.recycle_delete_msg), new l(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRollbackDialog() {
        com.ledger.jz.widget.dialog.d.g(this, com.ledger.jz.R.string.recycle_rollback, com.ledger.jz.R.string.recycle_rollback_msg, com.ledger.jz.R.string.action_confirm, new l(this, 1));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateListView(List<DetailEntity> list) {
        DetailSelectListAdapter detailSelectListAdapter = this.mAdapter;
        if (detailSelectListAdapter != null) {
            detailSelectListAdapter.updateData(list);
            return;
        }
        DetailSelectListAdapter detailSelectListAdapter2 = new DetailSelectListAdapter(this, list, ((RecycleForDetailViewModel) getViewModel()).getSelectSet().getValue());
        this.mAdapter = detailSelectListAdapter2;
        detailSelectListAdapter2.setShowBookName(true);
        this.mAdapter.setOnItemClickListener(new i(this));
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
    public void initView(RecycleForDetailViewModel recycleForDetailViewModel) {
        CommonLinearLayoutManager commonLinearLayoutManager = new CommonLinearLayoutManager(this);
        RecycleListActivityBinding recycleListActivityBinding = this.mBinding;
        recycleListActivityBinding.rvList.setEmptyView(recycleListActivityBinding.emptyView);
        this.mBinding.rvList.setLayoutManager(commonLinearLayoutManager);
        this.mBinding.rvList.setItemAnimator(null);
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        this.mBinding.rvList.setEmptyListener(new i(this));
        this.mBinding.btnRollback.setOnClickListener(new k(this, 0));
        this.mBinding.btnDelete.setOnClickListener(new k(this, 1));
        recycleForDetailViewModel.getSelectSet().observe(this, new Observer<HashSet<DetailEntity>>() { // from class: com.ledger.jz.setting.recycle.RecycleForDetailActivity.4
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(HashSet<DetailEntity> hashSet) {
                if (RecycleForDetailActivity.this.mAdapter == null) {
                    return;
                }
                if (hashSet.size() > 0) {
                    RecycleForDetailActivity.this.mBinding.btnDelete.setEnabled(true);
                    RecycleForDetailActivity.this.mBinding.btnRollback.setEnabled(true);
                } else {
                    RecycleForDetailActivity.this.mBinding.btnDelete.setEnabled(false);
                    RecycleForDetailActivity.this.mBinding.btnRollback.setEnabled(false);
                }
            }
        });
        this.mBinding.ckbAll.setOnCheckedChangeListener(new com.ledger.jz.detail.selector.h(9, this));
        recycleForDetailViewModel.getDetailList().observe(this, new Observer<List<DetailEntity>>() { // from class: com.ledger.jz.setting.recycle.RecycleForDetailActivity.6
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<DetailEntity> list) {
                RecycleForDetailActivity.this.dismissContentLoading();
                RecycleForDetailActivity.this.updateListView(list);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public RecycleForDetailViewModel initViewModel(Bundle bundle) {
        return (RecycleForDetailViewModel) new ViewModelProvider(this).get(RecycleForDetailViewModel.class);
    }
}
