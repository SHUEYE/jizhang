package com.cxincx.jz.detail.setting;

import android.os.Bundle;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.DetailRemarkSettingActivityBinding;
import com.cxincx.jz.detail.setting.vm.DetailCommonRemarkViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class DetailRemarkSettingActivity extends XxSettingActivity<BaseViewModel> {
    public DetailRemarkSettingActivityBinding mBinding;
    public void initContentView() {
        DetailRemarkSettingActivityBinding detailRemarkSettingActivityBindingInflate = DetailRemarkSettingActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailRemarkSettingActivityBindingInflate;
        setContentView(detailRemarkSettingActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.layoutRemarkLink.setChecked(com.cxincx.jz.core.state.d.X);
        this.mBinding.layoutRemarkLink.setOnCheckedChangeListener(new f(0));
        this.mBinding.layoutRemarkLinkEmpty.setChecked(com.cxincx.jz.core.state.d.Y);
        this.mBinding.layoutRemarkLinkEmpty.setOnCheckedChangeListener(new f(1));
        this.mBinding.layoutRemarkCommon.setChecked(com.cxincx.jz.core.state.d.Z);
        this.mBinding.layoutRemarkCommon.setOnCheckedChangeListener(new f(2));
        this.mBinding.tvManage.setOnClickListener(new com.cxincx.jz.book.a(11, this));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public DetailCommonRemarkViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
