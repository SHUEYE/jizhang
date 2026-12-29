package com.cxincx.jz.setting.shop;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.cxincx.jz.databinding.ShopEditActivityBinding;
import com.cxincx.jz.entity.ShopGroupEntity;
import com.cxincx.jz.setting.base.BaseEditActivity;
import com.cxincx.jz.setting.export.p;
import com.cxincx.jz.setting.shop.vm.ShopEditViewModel;
import com.hjq.toast.Toaster;
import java.util.List;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public class ShopEditActivity extends BaseEditActivity<ShopEditViewModel> {
    public ShopEditActivityBinding mBinding;

    public static Intent getIntentForCreate(Context context, long j3, long j4, String str, int i10) {
        Intent intentA = com.cxincx.jz.account.vm.e.a(context, ShopEditActivity.class, "init2", j3);
        intentA.putExtra("init3", str);
        intentA.putExtra("init4", j4);
        intentA.putExtra("init5", i10);
        return intentA;
    }

    public static Intent getIntentForEdit(Context context, long j3, long j4) {
        Intent intentA = com.cxincx.jz.account.vm.e.a(context, ShopEditActivity.class, "init", j3);
        intentA.putExtra("init2", j4);
        return intentA;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void save(String str) {
        saveAndClose(new b(this, str, 1), !((ShopEditViewModel) getViewModel()).isNewCreate());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showGroupSelectDialog() {
        List<ShopGroupEntity> allGroup = ((ShopEditViewModel) getViewModel()).getAllGroup();
        String[] strArr = new String[allGroup.size()];
        int size = allGroup.size();
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = allGroup.get(i10).name;
        }
        com.cxincx.jz.widget.dialog.d.l(getActivity(), strArr, new com.cxincx.jz.setting.auto.accessibility.f(15, this, allGroup, false));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateIcon() {
        if (TextUtils.isEmpty(((ShopEditViewModel) getViewModel()).getEntity().icon)) {
            this.mBinding.tvIcon.setVisibility(0);
            this.mBinding.imgIcon.setVisibility(8);
        } else {
            this.mBinding.tvIcon.setVisibility(8);
            this.mBinding.imgIcon.setVisibility(0);
            com.cxincx.jz.utils.b.s(((ShopEditViewModel) getViewModel()).getEntity(), this.mBinding.imgIcon);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: getCreateTitle(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)Ljava/lang/String; */
    public String getCreateTitle(ShopEditViewModel shopEditViewModel) {
        return getString(com.cxincx.jz.R.string.detail_shop_add_item);
    }

    /* JADX DEBUG: Method merged with bridge method: getEditTitle(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)Ljava/lang/String; */
    public String getEditTitle(ShopEditViewModel shopEditViewModel) {
        return getString(com.cxincx.jz.R.string.detail_shop_edit_item);
    }
    public void initContentView() {
        ShopEditActivityBinding shopEditActivityBindingInflate = ShopEditActivityBinding.inflate(getLayoutInflater());
        this.mBinding = shopEditActivityBindingInflate;
        setContentView(shopEditActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)V */
    public void initView(ShopEditViewModel shopEditViewModel) {
        super.initView(shopEditViewModel);
        this.mBinding.edtName.setText(shopEditViewModel.getEntity().name);
        updateIcon();
        if (shopEditViewModel.isNewCreate()) {
            z.n(this.mBinding.edtName, this);
        }
        this.mBinding.iconLayout.setOnClickListener(new a(this, 0));
        this.mBinding.tvType.setText(shopEditViewModel.getEntity().group.getTarget().name);
        this.mBinding.tvType.setOnClickListener(new a(this, 1));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public ShopEditViewModel initViewModel(Bundle bundle) {
        return (ShopEditViewModel) new ViewModelProvider(this).get(ShopEditViewModel.class);
    }
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        h1.a.v(this, i10, i11, intent, new p(4, this), 200, 200, Bitmap.CompressFormat.PNG, false, 1, null);
    }

    /* JADX DEBUG: Method merged with bridge method: onClickSave(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)V */
    public void onClickSave(ShopEditViewModel shopEditViewModel) {
        String strK = androidx.appcompat.app.f.k(this.mBinding.edtName);
        if (TextUtils.isEmpty(strK)) {
            Toaster.show(com.cxincx.jz.R.string.detail_shop_add_hint);
            return;
        }
        if (getString(com.cxincx.jz.R.string.detail_shop_none).equals(strK)) {
            Toaster.show(com.cxincx.jz.R.string.detail_shop_add_error_name2);
            return;
        }
        String strVerify = shopEditViewModel.verify(strK);
        if (strVerify != null) {
            Toaster.show((CharSequence) strVerify);
        } else if (!shopEditViewModel.isNewCreate() || shopEditViewModel.canUseFree()) {
            save(strK);
        } else {
            o1.a.w(this, 26, new b(this, strK, 0), null, false);
        }
    }
}
