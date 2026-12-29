package com.cxincx.jz.setting.export;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.cxincx.jz.base.XxLoadingActivity;
import com.cxincx.jz.databinding.RecycleListActivityBinding;
import com.cxincx.jz.detail.adapter.DetailSelectListAdapter;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.export.vm.ImportDetailViewModel;
import com.hjq.toast.Toaster;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public class ImportDetailActivity extends XxLoadingActivity<ImportDetailViewModel> {
    public DetailSelectListAdapter mAdapter;
    public RecycleListActivityBinding mBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAccount(DetailEntity detailEntity) {
        showLoadingDialog(com.cxincx.jz.R.string.doing);
        new m(this, detailEntity, 1).f(new Void[0]);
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
        DetailSelectListAdapter detailSelectListAdapter2 = new DetailSelectListAdapter(this, list, ((ImportDetailViewModel) getViewModel()).getSelectSet().getValue());
        this.mAdapter = detailSelectListAdapter2;
        detailSelectListAdapter2.setImportMode(true);
        this.mAdapter.setOnItemClickListener(new n(this, 0));
        this.mAdapter.setOnCheckBoxClickListener(new n(this, 1));
        this.mBinding.rvList.setAdapter(this.mAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateType(DetailEntity detailEntity) {
        showLoadingDialog(com.cxincx.jz.R.string.doing);
        new m(this, detailEntity, 0).f(new Void[0]);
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

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(ImportDetailViewModel importDetailViewModel) {
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.setItemAnimator(null);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        this.mBinding.btnRollback.setText(com.cxincx.jz.R.string.import_detail);
        this.mBinding.btnDelete.setText(com.cxincx.jz.R.string.action_cancel);
        this.mBinding.ckbAll.setOnCheckedChangeListener(new com.cxincx.jz.detail.selector.h(8, this));
        this.mBinding.btnDelete.setEnabled(true);
        this.mBinding.btnDelete.setOnClickListener(new k(this, 0));
        this.mBinding.btnRollback.setOnClickListener(new k(this, 1));
        importDetailViewModel.getLiveData().observe(this, new Observer<List<DetailEntity>>() { // from class: com.cxincx.jz.setting.export.ImportDetailActivity.4
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<DetailEntity> list) {
                ImportDetailActivity.this.dismissContentLoading();
                if (list != null) {
                    ImportDetailActivity.this.getSupportActionBar().setTitle(ImportDetailActivity.this.getString(com.cxincx.jz.R.string.import_detail_title, Integer.valueOf(list.size())));
                    ImportDetailActivity.this.updateListView(list);
                } else {
                    Toaster.show(com.cxincx.jz.R.string.import_detail_empty);
                    s4.a.f8965f = null;
                    w.E("release import data");
                    ImportDetailActivity.this.finish();
                }
            }
        });
        importDetailViewModel.getSelectSet().observe(this, new Observer<LinkedHashSet<DetailEntity>>() { // from class: com.cxincx.jz.setting.export.ImportDetailActivity.5
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(LinkedHashSet<DetailEntity> linkedHashSet) {
                if (ImportDetailActivity.this.mAdapter == null) {
                    return;
                }
                ImportDetailActivity.this.mBinding.btnRollback.setEnabled(linkedHashSet.size() > 0);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public ImportDetailViewModel initViewModel(Bundle bundle) {
        return (ImportDetailViewModel) new ViewModelProvider(this).get(ImportDetailViewModel.class);
    }
    public boolean onBackPressedCompat() {
        s4.a.f8965f = null;
        w.E("release import data");
        return false;
    }
}
