package com.ledger.jz.setting.recycle;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.base.adapter.XxObjectAdapter;
import com.ledger.jz.databinding.RecycleTypeActivityBinding;
import com.ledger.jz.setting.recycle.vm.RecycleTypeViewModel;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class RecycleTypeActivity extends XxSettingActivity<RecycleTypeViewModel> {
    public RecycleTypeActivityBinding mBinding;
    public void initContentView() {
        RecycleTypeActivityBinding recycleTypeActivityBindingInflate = RecycleTypeActivityBinding.inflate(getLayoutInflater());
        this.mBinding = recycleTypeActivityBindingInflate;
        setContentView(recycleTypeActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(RecycleTypeViewModel recycleTypeViewModel) {
        XxObjectAdapter.updateItemCard(this.mBinding.layoutBook, 3, 0);
        XxObjectAdapter.updateItemCard(this.mBinding.layoutAccount, 3, 1);
        XxObjectAdapter.updateItemCard(this.mBinding.layoutDetail, 3, 2);
        recycleTypeViewModel.getData().observe(this, new Observer<long[]>() { // from class: com.ledger.jz.setting.recycle.RecycleTypeActivity.1
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(long[] jArr) {
                RecycleTypeActivity.this.mBinding.tvCountAccount.setText(String.valueOf(jArr[0]));
                RecycleTypeActivity.this.mBinding.tvCountDetail.setText(String.valueOf(jArr[1]));
                RecycleTypeActivity.this.mBinding.tvCountBook.setText(String.valueOf(jArr[2]));
            }
        });
        this.mBinding.layoutAccount.setOnClickListener(new m(this, 0));
        this.mBinding.layoutDetail.setOnClickListener(new m(this, 1));
        this.mBinding.layoutBook.setOnClickListener(new m(this, 2));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public RecycleTypeViewModel initViewModel(Bundle bundle) {
        return (RecycleTypeViewModel) new ViewModelProvider(this).get(RecycleTypeViewModel.class);
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventAccountCountUpdateEvent(b5.a aVar) {
        ((RecycleTypeViewModel) getViewModel()).loadData();
    }
}
