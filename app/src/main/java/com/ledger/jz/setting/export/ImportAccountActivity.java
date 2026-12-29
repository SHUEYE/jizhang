package com.ledger.jz.setting.export;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.ledger.jz.base.adapter.XxObjectAdapter;
import com.ledger.jz.base.adapter.XxViewHolder;
import com.ledger.jz.databinding.ImportBillAccountFragmentBinding;
import com.ledger.jz.databinding.ImportBillMapListItemBinding;
import com.ledger.jz.detail.selector.base.SelectDialogWrapLoadingActivity;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.setting.export.vm.ImportAccountViewModel;
import com.hjq.toast.Toaster;
import java.util.List;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public class ImportAccountActivity extends SelectDialogWrapLoadingActivity<ImportAccountViewModel> {
    public Adapter mAdapter;
    public ImportBillAccountFragmentBinding mBinding;

    public static class Adapter extends XxObjectAdapter<t4.a, ViewHolder> {
        public Adapter(Context context, List<t4.a> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/ledger/jz/base/adapter/XxViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            super.doBindViewHolder(viewHolder, i10, i11);
            t4.a item = getItem(i10);
            viewHolder.mBinding.tvLeft.setText(item.f9032a);
            AccountEntity accountEntity = item.c;
            if (accountEntity == null) {
                viewHolder.mBinding.tvRight.setText(com.ledger.jz.R.string.import_tip_account);
                viewHolder.mBinding.tvRight.setTextColor(com.ledger.jz.core.util.c.g(this.mContext));
            } else {
                viewHolder.mBinding.tvRight.setText(accountEntity.name);
                viewHolder.mBinding.tvRight.setTextColor(com.ledger.jz.core.util.c.i(this.mContext));
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.import_bill_map_list_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends XxViewHolder {
        ImportBillMapListItemBinding mBinding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = ImportBillMapListItemBinding.bind(view);
        }
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public void initContentView() {
        ImportBillAccountFragmentBinding importBillAccountFragmentBindingInflate = ImportBillAccountFragmentBinding.inflate(getLayoutInflater());
        this.mBinding = importBillAccountFragmentBindingInflate;
        setContentView(importBillAccountFragmentBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(0, this.mBinding.layoutButton);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(ImportAccountViewModel importAccountViewModel) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.setLayoutManager(linearLayoutManager);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        this.mBinding.rvList.setOnItemClickListener(new i(this));
        this.mBinding.rvList.addHeaderView(LayoutInflater.from(this).inflate(com.ledger.jz.R.layout.import_bill_account_header, (ViewGroup) this.mBinding.rvList, false));
        this.mBinding.btnSave.setOnClickListener(new j(this));
        importAccountViewModel.getLiveData().observe(this, new Observer<List<t4.a>>() { // from class: com.ledger.jz.setting.export.ImportAccountActivity.3
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<t4.a> list) {
                ImportAccountActivity.this.dismissContentLoading();
                if (list == null) {
                    Toaster.show(com.ledger.jz.R.string.auto_no_account);
                    ImportAccountActivity.this.performBackPressed();
                } else {
                    ImportAccountActivity.this.mBinding.tvTitle.setText(ImportAccountActivity.this.getString(com.ledger.jz.R.string.import_account_title, Integer.valueOf(list.size())));
                    ImportAccountActivity importAccountActivity = ImportAccountActivity.this;
                    importAccountActivity.mAdapter = new Adapter(importAccountActivity.getActivity(), list, 0);
                    ImportAccountActivity.this.mBinding.rvList.setAdapter(ImportAccountActivity.this.mAdapter);
                }
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public ImportAccountViewModel initViewModel(Bundle bundle) {
        return (ImportAccountViewModel) new ViewModelProvider(this).get(ImportAccountViewModel.class);
    }
    public boolean onBackPressedCompat() {
        s4.a.f8965f = null;
        w.E("release import data");
        return false;
    }
}
