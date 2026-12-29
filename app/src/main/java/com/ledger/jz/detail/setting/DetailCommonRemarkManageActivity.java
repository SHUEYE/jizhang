package com.ledger.jz.detail.setting;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.databinding.DetailCommonRemarkItemBinding;
import com.ledger.jz.databinding.DetailCommonRemarkSettingActivityBinding;
import com.ledger.jz.detail.setting.vm.DetailCommonRemarkViewModel;
import com.ledger.jz.entity.CommonRemarkEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailCommonRemarkManageActivity extends XxActivity<DetailCommonRemarkViewModel> {
    public Adapter mAdapter;
    public DetailCommonRemarkSettingActivityBinding mBinding;

    public class Adapter extends BaseObjectRecyclerViewAdapter<CommonRemarkEntity, ViewHolder> {
        public Adapter(Context context, List<CommonRemarkEntity> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            CommonRemarkEntity item = getItem(i10);
            if (item != null) {
                viewHolder.binding.tvValue.setText(item.remark);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return DetailCommonRemarkManageActivity.this.new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detail_common_remark_item, viewGroup, false));
        }
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public DetailCommonRemarkManageActivity _outer() { return DetailCommonRemarkManageActivity.this; }
        DetailCommonRemarkItemBinding binding;

        public ViewHolder(View view) {
            super(view);
            DetailCommonRemarkItemBinding detailCommonRemarkItemBindingBind = DetailCommonRemarkItemBinding.bind(view);
            this.binding = detailCommonRemarkItemBindingBind;
            detailCommonRemarkItemBindingBind.btnDelete.setOnClickListener(new e(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRemark() {
        com.ledger.jz.widget.dialog.d.j(this, com.ledger.jz.R.string.action_add, "", com.ledger.jz.R.string.setting_remark_common_hint, 1000, new a2.a(14, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteRemark(int i10) {
        com.ledger.jz.widget.dialog.d.e(this, getString(com.ledger.jz.R.string.setting_remark_common_delete), new d(this, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void editRemark(CommonRemarkEntity commonRemarkEntity, int i10) {
        if (commonRemarkEntity == null) {
            return;
        }
        com.ledger.jz.widget.dialog.d.j(this, com.ledger.jz.R.string.action_edit, commonRemarkEntity.remark, com.ledger.jz.R.string.setting_remark_common_hint, 1000, new c(this, commonRemarkEntity, i10));
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public void initContentView() {
        DetailCommonRemarkSettingActivityBinding detailCommonRemarkSettingActivityBindingInflate = DetailCommonRemarkSettingActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailCommonRemarkSettingActivityBindingInflate;
        setContentView(detailCommonRemarkSettingActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(DetailCommonRemarkViewModel detailCommonRemarkViewModel) {
        this.mBinding.fab.setOnClickListener(new com.ledger.jz.book.a(10, this));
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        DetailCommonRemarkSettingActivityBinding detailCommonRemarkSettingActivityBinding = this.mBinding;
        detailCommonRemarkSettingActivityBinding.rvList.setEmptyView(detailCommonRemarkSettingActivityBinding.emptyView);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 8.0f));
        this.mBinding.rvList.setOnItemClickListener(new a(this));
        this.mBinding.rvList.setLongPressDragEnabled(true, new b(this));
        detailCommonRemarkViewModel.getLiveData().observe(this, new Observer<List<CommonRemarkEntity>>() { // from class: com.ledger.jz.detail.setting.DetailCommonRemarkManageActivity.4
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<CommonRemarkEntity> list) {
                if (DetailCommonRemarkManageActivity.this.mAdapter != null) {
                    DetailCommonRemarkManageActivity.this.mAdapter.updateData(list);
                    return;
                }
                DetailCommonRemarkManageActivity detailCommonRemarkManageActivity = DetailCommonRemarkManageActivity.this;
                detailCommonRemarkManageActivity.mAdapter = detailCommonRemarkManageActivity.new Adapter(detailCommonRemarkManageActivity.getActivity(), list, 0);
                DetailCommonRemarkManageActivity.this.mBinding.rvList.setAdapter(DetailCommonRemarkManageActivity.this.mAdapter);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public DetailCommonRemarkViewModel initViewModel(Bundle bundle) {
        return (DetailCommonRemarkViewModel) new ViewModelProvider(this).get(DetailCommonRemarkViewModel.class);
    }
}
