package com.ledger.jz.book;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.book.vm.BookEditViewModel;
import com.ledger.jz.databinding.BookCreateActivityBinding;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.setting.base.BaseEditActivity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.hjq.toast.Toaster;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public class BookEditActivity extends BaseEditActivity<BookEditViewModel> {
    public static final String INIT_TEMPLATE = "INIT_TEMPLATE";
    public BookCreateActivityBinding mBinding;

    public static Intent getIntentForCreate(Context context, String str, int i10) {
        Intent intent = new Intent(context, (Class<?>) BookEditActivity.class);
        intent.putExtra("init3", str);
        intent.putExtra("INIT_TEMPLATE", i10);
        return intent;
    }

    public static Intent getIntentForEdit(Context context, AccountBookEntity accountBookEntity) {
        Intent intent = new Intent(context, (Class<?>) BookEditActivity.class);
        if (accountBookEntity != null) {
            intent.putExtra("init", accountBookEntity.id);
        }
        return intent;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showDeleteAccountDialog() {
        if (((BookEditViewModel) getViewModel()).getEditEntity().id == com.ledger.jz.core.state.d.s().a().id) {
            com.ledger.jz.widget.dialog.d.u(this, com.ledger.jz.R.string.book_delete_not_allow_msg2);
        } else {
            com.ledger.jz.widget.dialog.d.e(this, getString(com.ledger.jz.R.string.book_delete_msg), new e(this, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDetail() {
        MaterialAlertDialogBuilder materialAlertDialogBuilderA = com.ledger.jz.widget.dialog.d.a(this);
        materialAlertDialogBuilderA.setTitle(com.ledger.jz.R.string.tip);
        materialAlertDialogBuilderA.setMessage(com.ledger.jz.R.string.book_delete_not_allow_msg);
        materialAlertDialogBuilderA.setPositiveButton(com.ledger.jz.R.string.action_close, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilderA.setNeutralButton(com.ledger.jz.R.string.book_clear_detail, (DialogInterface.OnClickListener) new e(this, 1));
        materialAlertDialogBuilderA.show();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTextColor() {
        this.mBinding.tvCoverTextColor.setText(getResources().getStringArray(com.ledger.jz.R.array.book_cover_text)[((BookEditViewModel) getViewModel()).getCoverTextColor()]);
    }

    /* JADX DEBUG: Method merged with bridge method: getCreateTitle(Lcom/ledger/jz/setting/base/BaseEditViewModel;)Ljava/lang/String; */
    public String getCreateTitle(BookEditViewModel bookEditViewModel) {
        return getString(com.ledger.jz.R.string.book_add);
    }

    /* JADX DEBUG: Method merged with bridge method: getEditTitle(Lcom/ledger/jz/setting/base/BaseEditViewModel;)Ljava/lang/String; */
    public String getEditTitle(BookEditViewModel bookEditViewModel) {
        return getString(com.ledger.jz.R.string.book_add2);
    }
    public void initContentView() {
        BookCreateActivityBinding bookCreateActivityBindingInflate = BookCreateActivityBinding.inflate(getLayoutInflater());
        this.mBinding = bookCreateActivityBindingInflate;
        setContentView(bookCreateActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/jz/setting/base/BaseEditViewModel;)V */
    public void initView(BookEditViewModel bookEditViewModel) {
        super.initView(bookEditViewModel);
        this.mBinding.layoutCover.setOnClickListener(new a(1, this));
        this.mBinding.edtName.setText(bookEditViewModel.getEditEntity().name);
        this.mBinding.tvCurrency.setText(com.ledger.jz.setting.currency.c.d(bookEditViewModel.getEntity().currency).name);
        this.mBinding.tvCurrency.setOnClickListener(new b(this, bookEditViewModel, 0));
        if (bookEditViewModel.isNewCreate()) {
            z.n(this.mBinding.edtName, this);
        } else {
            this.mBinding.switchHide.setChecked(bookEditViewModel.getEditEntity().isHide);
            this.mRootBinding.btnCancel.setVisibility(0);
            this.mRootBinding.btnCancel.setText(com.ledger.jz.R.string.action_delete);
            this.mRootBinding.btnCancel.setTextColor(com.ledger.jz.core.util.c.b(this));
            this.mRootBinding.btnCancel.setOnClickListener(new b(this, bookEditViewModel, 1));
        }
        com.ledger.jz.utils.b.m(this, bookEditViewModel.getEditEntity().icon, this.mBinding.imgCover);
        updateTextColor();
        this.mBinding.tvCoverTextColor.setOnClickListener(new b(this, bookEditViewModel, 2));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public BookEditViewModel initViewModel(Bundle bundle) {
        return (BookEditViewModel) new ViewModelProvider(this).get(BookEditViewModel.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 0 && i11 == -1 && intent != null) {
            ((BookEditViewModel) getViewModel()).setCover(intent.getStringExtra("result"));
            com.ledger.jz.utils.b.m(this, ((BookEditViewModel) getViewModel()).getCover(), this.mBinding.imgCover);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: onClickSave(Lcom/ledger/jz/setting/base/BaseEditViewModel;)V */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onClickSave(BookEditViewModel bookEditViewModel) {
        String strK = androidx.appcompat.app.f.k(this.mBinding.edtName);
        if (TextUtils.isEmpty(strK)) {
            Toaster.show(com.ledger.jz.R.string.book_create_tip);
            return;
        }
        if (!((BookEditViewModel) getViewModel()).verifyName(strK)) {
            Toaster.show(com.ledger.jz.R.string.book_create_tip_some);
            return;
        }
        boolean zIsChecked = this.mBinding.switchHide.c.isChecked();
        if (bookEditViewModel.isNewCreate() || bookEditViewModel.getEditEntity().id != 1) {
            o1.a.w(this, 10, new c(this, strK, zIsChecked, 1), null, true);
        } else {
            saveAndClose(new c(this, strK, zIsChecked, 0), true);
        }
    }
    public boolean useBottomBar() {
        return true;
    }
}
