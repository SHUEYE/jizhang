package com.ledger.jz.setting.type;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.databinding.DetailTypeCommonlyActivityBinding;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.setting.type.vm.CommonlyTypeViewModel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CommonlyTypeActivity extends XxActivity<CommonlyTypeViewModel> {
    public TypeManageActivity.ItemAdapter mAdapter;
    public DetailTypeCommonlyActivityBinding mBinding;

    public static Intent create(Context context, int i10, long j3) {
        Intent intent = new Intent(context, (Class<?>) CommonlyTypeActivity.class);
        intent.putExtra("init", i10);
        intent.putExtra("init2", j3);
        return intent;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTitle() {
        if (!k0.a.C(((CommonlyTypeViewModel) getViewModel()).getLiveData().getValue())) {
            getSupportActionBar().setSubtitle("");
            return;
        }
        getSupportActionBar().setSubtitle(((CommonlyTypeViewModel) getViewModel()).getLiveData().getValue().size() + "个");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateView(List<ItemTypeEntity> list) {
        updateTitle();
        TypeManageActivity.ItemAdapter itemAdapter = this.mAdapter;
        if (itemAdapter != null) {
            itemAdapter.updateData(list);
            return;
        }
        TypeManageActivity.ItemAdapter itemAdapter2 = new TypeManageActivity.ItemAdapter(this, list, ((CommonlyTypeViewModel) getViewModel()).getDetailType(), true) { // from class: com.ledger.jz.setting.type.CommonlyTypeActivity.3
            /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
            @NonNull
            public TypeManageActivity.ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
                TypeManageActivity.ViewHolder viewHolderDoCreateViewHolder = super.doCreateViewHolder(viewGroup, i10);
                if (i10 == 1) {
                    viewHolderDoCreateViewHolder.itemView.setVisibility(8);
                }
                return viewHolderDoCreateViewHolder;
            }
        };
        this.mAdapter = itemAdapter2;
        itemAdapter2.setCommonlyListener(new b(this));
        this.mBinding.rvItem.setAdapter(this.mAdapter);
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvItem;
    }
    public void initContentView() {
        DetailTypeCommonlyActivityBinding detailTypeCommonlyActivityBindingInflate = DetailTypeCommonlyActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailTypeCommonlyActivityBindingInflate;
        setContentView(detailTypeCommonlyActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.rvItem);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(CommonlyTypeViewModel commonlyTypeViewModel) {
        this.mBinding.tvTip.autoVisibility("commonly_type_tip");
        this.mBinding.rvItem.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvItem.setHasFixedSize(true);
        DetailTypeCommonlyActivityBinding detailTypeCommonlyActivityBinding = this.mBinding;
        detailTypeCommonlyActivityBinding.rvItem.setEmptyView(detailTypeCommonlyActivityBinding.emptyView, 1);
        this.mBinding.rvItem.setLongPressDragEnabled(true, new a(this));
        commonlyTypeViewModel.getLiveData().observe(this, new Observer<List<ItemTypeEntity>>() { // from class: com.ledger.jz.setting.type.CommonlyTypeActivity.2
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<ItemTypeEntity> list) {
                CommonlyTypeActivity.this.updateView(list);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public CommonlyTypeViewModel initViewModel(Bundle bundle) {
        return (CommonlyTypeViewModel) new ViewModelProvider(this).get(CommonlyTypeViewModel.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onBackPressedCompat() {
        if (!((CommonlyTypeViewModel) getViewModel()).isEditChanged()) {
            return false;
        }
        setResult(-1);
        return false;
    }
}
