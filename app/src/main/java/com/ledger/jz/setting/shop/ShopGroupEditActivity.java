package com.ledger.jz.setting.shop;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.databinding.TagGroupEditActivityBinding;
import com.ledger.jz.setting.base.BaseEditActivity;
import com.ledger.jz.setting.shop.vm.ShopGroupEditViewModel;
import com.hjq.toast.Toaster;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public class ShopGroupEditActivity extends BaseEditActivity<ShopGroupEditViewModel> {
    public TagGroupEditActivityBinding mBinding;

    public static Intent getIntentForCreate(Context context, long j3) {
        return com.ledger.jz.account.vm.e.a(context, ShopGroupEditActivity.class, "init2", j3);
    }

    public static Intent getIntentForEdit(Context context, long j3, long j4) {
        Intent intentA = com.ledger.jz.account.vm.e.a(context, ShopGroupEditActivity.class, "init", j3);
        intentA.putExtra("init2", j4);
        return intentA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void save(String str) {
        saveAndClose(new c(this, str, 1), false);
    }

    /* JADX DEBUG: Method merged with bridge method: getCreateTitle(Lcom/ledger/jz/setting/base/BaseEditViewModel;)Ljava/lang/String; */
    public String getCreateTitle(ShopGroupEditViewModel shopGroupEditViewModel) {
        return getString(com.ledger.jz.R.string.detail_tag_group_add);
    }

    /* JADX DEBUG: Method merged with bridge method: getEditTitle(Lcom/ledger/jz/setting/base/BaseEditViewModel;)Ljava/lang/String; */
    public String getEditTitle(ShopGroupEditViewModel shopGroupEditViewModel) {
        return getString(com.ledger.jz.R.string.detail_tag_group_edit);
    }
    public void initContentView() {
        TagGroupEditActivityBinding tagGroupEditActivityBindingInflate = TagGroupEditActivityBinding.inflate(getLayoutInflater());
        this.mBinding = tagGroupEditActivityBindingInflate;
        setContentView(tagGroupEditActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/jz/setting/base/BaseEditViewModel;)V */
    public void initView(ShopGroupEditViewModel shopGroupEditViewModel) {
        super.initView(shopGroupEditViewModel);
        this.mBinding.edtName.setText(shopGroupEditViewModel.getEntity().name);
        z.n(this.mBinding.edtName, this);
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public ShopGroupEditViewModel initViewModel(Bundle bundle) {
        return (ShopGroupEditViewModel) new ViewModelProvider(this).get(ShopGroupEditViewModel.class);
    }

    /* JADX DEBUG: Method merged with bridge method: onClickSave(Lcom/ledger/jz/setting/base/BaseEditViewModel;)V */
    public void onClickSave(ShopGroupEditViewModel shopGroupEditViewModel) {
        String strK = androidx.appcompat.app.f.k(this.mBinding.edtName);
        if (TextUtils.isEmpty(strK)) {
            Toaster.show(com.ledger.jz.R.string.detail_tag_group_add_msg);
            return;
        }
        String strVerify = shopGroupEditViewModel.verify(strK);
        if (strVerify != null) {
            Toaster.show((CharSequence) strVerify);
        } else if (shopGroupEditViewModel.isNewCreate()) {
            o1.a.w(this, 38, new c(this, strK, 0), null, false);
        } else {
            save(strK);
        }
    }
}
