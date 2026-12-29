package com.cxincx.jz.setting.tag;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.ViewModelProvider;
import com.cxincx.jz.databinding.TagGroupEditActivityBinding;
import com.cxincx.jz.setting.base.BaseEditActivity;
import com.cxincx.jz.setting.tag.vm.TagGroupEditViewModel;
import com.hjq.toast.Toaster;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public class TagGroupEditActivity extends BaseEditActivity<TagGroupEditViewModel> {
    public TagGroupEditActivityBinding mBinding;

    public static Intent getIntentForCreate(Context context, long j3) {
        return com.cxincx.jz.account.vm.e.a(context, TagGroupEditActivity.class, "init2", j3);
    }

    public static Intent getIntentForEdit(Context context, long j3, long j4) {
        Intent intentA = com.cxincx.jz.account.vm.e.a(context, TagGroupEditActivity.class, "init", j3);
        intentA.putExtra("init2", j4);
        return intentA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void save(String str) {
        saveAndClose(new f(this, str, 1), false);
    }

    /* JADX DEBUG: Method merged with bridge method: getCreateTitle(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)Ljava/lang/String; */
    public String getCreateTitle(TagGroupEditViewModel tagGroupEditViewModel) {
        return getString(com.cxincx.jz.R.string.detail_tag_group_add);
    }

    /* JADX DEBUG: Method merged with bridge method: getEditTitle(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)Ljava/lang/String; */
    public String getEditTitle(TagGroupEditViewModel tagGroupEditViewModel) {
        return getString(com.cxincx.jz.R.string.detail_tag_group_edit);
    }
    public void initContentView() {
        TagGroupEditActivityBinding tagGroupEditActivityBindingInflate = TagGroupEditActivityBinding.inflate(getLayoutInflater());
        this.mBinding = tagGroupEditActivityBindingInflate;
        setContentView(tagGroupEditActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)V */
    public void initView(TagGroupEditViewModel tagGroupEditViewModel) {
        super.initView(tagGroupEditViewModel);
        this.mBinding.edtName.setText(tagGroupEditViewModel.getEntity().name);
        z.n(this.mBinding.edtName, this);
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public TagGroupEditViewModel initViewModel(Bundle bundle) {
        return (TagGroupEditViewModel) new ViewModelProvider(this).get(TagGroupEditViewModel.class);
    }

    /* JADX DEBUG: Method merged with bridge method: onClickSave(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)V */
    public void onClickSave(TagGroupEditViewModel tagGroupEditViewModel) {
        String strK = androidx.appcompat.app.f.k(this.mBinding.edtName);
        if (TextUtils.isEmpty(strK)) {
            Toaster.show(com.cxincx.jz.R.string.detail_tag_group_add_msg);
            return;
        }
        String strVerify = tagGroupEditViewModel.verify(strK);
        if (strVerify != null) {
            Toaster.show((CharSequence) strVerify);
        } else if (tagGroupEditViewModel.isNewCreate()) {
            o1.a.w(this, 35, new f(this, strK, 0), null, false);
        } else {
            save(strK);
        }
    }
}
