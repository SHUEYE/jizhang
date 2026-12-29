package com.cxincx.jz.setting.member;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.f;
import androidx.lifecycle.ViewModelProvider;
import com.cxincx.base.activity.BaseActivityResultCallback;
import com.cxincx.jz.account.vm.e;
import com.cxincx.jz.databinding.MemberEditActivityBinding;
import com.cxincx.jz.setting.base.BaseEditActivity;
import com.cxincx.jz.setting.member.vm.MemberEditViewModel;
import com.hjq.toast.Toaster;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public class MemberEditActivity extends BaseEditActivity<MemberEditViewModel> {
    public MemberEditActivityBinding mBinding;
    public ActivityResultLauncher<Intent> mImageLauncher;

    public static Intent getIntentForCreate(Context context, long j3, String str, int i10) {
        Intent intentA = e.a(context, MemberEditActivity.class, "init2", j3);
        intentA.putExtra("init3", str);
        intentA.putExtra("init5", i10);
        return intentA;
    }

    public static Intent getIntentForEdit(Context context, long j3, long j4) {
        Intent intentA = e.a(context, MemberEditActivity.class, "init", j3);
        intentA.putExtra("init2", j4);
        return intentA;
    }

    /* JADX DEBUG: Method merged with bridge method: getCreateTitle(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)Ljava/lang/String; */
    public String getCreateTitle(MemberEditViewModel memberEditViewModel) {
        return getString(com.cxincx.jz.R.string.detail_member_add_item);
    }

    /* JADX DEBUG: Method merged with bridge method: getEditTitle(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)Ljava/lang/String; */
    public String getEditTitle(MemberEditViewModel memberEditViewModel) {
        return getString(com.cxincx.jz.R.string.detail_member_edit);
    }
    public void initActivityResultCallback() {
        this.mImageLauncher = registerForActivityResult(new BaseActivityResultCallback() { // from class: com.cxincx.jz.setting.member.MemberEditActivity.1
            /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public void onActivityResult(int i10, Intent intent) {
                if (i10 != -1 || intent == null) {
                    return;
                }
                ((MemberEditViewModel) MemberEditActivity.this.getViewModel()).getEntity().icon = intent.getStringExtra("result");
                com.cxincx.jz.utils.b.p(MemberEditActivity.this.mBinding.imgIcon, ((MemberEditViewModel) MemberEditActivity.this.getViewModel()).getEntity().icon);
            }
        });
    }
    public void initContentView() {
        MemberEditActivityBinding memberEditActivityBindingInflate = MemberEditActivityBinding.inflate(getLayoutInflater());
        this.mBinding = memberEditActivityBindingInflate;
        setContentView(memberEditActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)V */
    public void initView(MemberEditViewModel memberEditViewModel) {
        super.initView(memberEditViewModel);
        this.mBinding.edtName.setText(memberEditViewModel.getEntity().name);
        com.cxincx.jz.utils.b.p(this.mBinding.imgIcon, memberEditViewModel.getEntity().icon);
        if (memberEditViewModel.isNewCreate()) {
            z.n(this.mBinding.edtName, this);
        }
        this.mBinding.iconLayout.setOnClickListener(new com.cxincx.jz.book.a(25, this));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public MemberEditViewModel initViewModel(Bundle bundle) {
        return (MemberEditViewModel) new ViewModelProvider(this).get(MemberEditViewModel.class);
    }

    /* JADX DEBUG: Method merged with bridge method: onClickSave(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)V */
    public void onClickSave(MemberEditViewModel memberEditViewModel) {
        String strK = f.k(this.mBinding.edtName);
        if (TextUtils.isEmpty(strK)) {
            Toaster.show(com.cxincx.jz.R.string.detail_member_add_hint);
            return;
        }
        String strVerify = memberEditViewModel.verify(strK);
        if (strVerify != null) {
            Toaster.show((CharSequence) strVerify);
        } else {
            saveAndClose(new a8.e(13, memberEditViewModel, strK), false);
        }
    }
}
