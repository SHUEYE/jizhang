package com.ledger.jz.detail.selector.base;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import com.ledger.base.activity.BaseBottomSheetDialog;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.databinding.DetailSelectDialogBinding;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseSelectDialog<ViewModel extends BaseViewModel> extends BaseBottomSheetDialog<ViewModel> {
    public e mAutoWidgetCallback;
    public DetailSelectDialogBinding mBinding;
    public SearchView mSearchView;

    public BaseSelectDialog(@NonNull Context context, Bundle bundle, e eVar) {
        super(context, bundle);
        this.mAutoWidgetCallback = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAuto(Intent intent) {
        showStartActivityTip(getRealContext(), new c(this, intent));
    }

    public static void showStartActivityTip(Context context, Runnable runnable) {
        if ((context instanceof Activity) || com.ledger.jz.core.state.d.b("ignore_auto_dialog_tip", false)) {
            runnable.run();
            return;
        }
        MaterialAlertDialogBuilder materialAlertDialogBuilderA = com.ledger.jz.widget.dialog.d.a(context);
        materialAlertDialogBuilderA.setTitle(com.ledger.jz.R.string.auto_open_app_tip_title);
        materialAlertDialogBuilderA.setMessage(com.ledger.jz.R.string.auto_open_app_tip_msg);
        materialAlertDialogBuilderA.setPositiveButton(com.ledger.jz.R.string.auto_open_app_tip_btn, (DialogInterface.OnClickListener) new d(runnable, 0));
        materialAlertDialogBuilderA.setNegativeButton(com.ledger.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        k0.a.F(materialAlertDialogBuilderA.create());
    }

    public abstract Intent getAddChildIntent();

    public abstract Intent getAddGroupIntent();

    public abstract int getDialogTitle();

    public abstract Intent getManageActivityIntent();

    public Menu getMenu() {
        return this.mBinding.toolbar.getMenu();
    }

    public String getSearchText() {
        CharSequence query;
        SearchView searchView = this.mSearchView;
        return (searchView == null || searchView.isIconified() || (query = this.mSearchView.getQuery()) == null) ? "" : query.toString();
    }

    public abstract void handleQueryTextChange(String str);
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
        DetailSelectDialogBinding detailSelectDialogBindingInflate = DetailSelectDialogBinding.inflate(layoutInflater);
        this.mBinding = detailSelectDialogBindingInflate;
        return detailSelectDialogBindingInflate.getRoot();
    }

    public abstract View initDialogContentView(ViewModel viewmodel);
    public void initView(View view, ViewModel viewmodel) {
        this.mBinding.toolbar.setTitle(getDialogTitle());
        e eVar = this.mAutoWidgetCallback;
        String str = eVar != null ? (String) ((j7.d) eVar).f6679b : null;
        if (!TextUtils.isEmpty(str)) {
            this.mBinding.toolbar.setSubtitle(str);
        }
        this.mBinding.toolbar.setNavigationOnClickListener(new com.ledger.jz.book.a(9, this));
        this.mBinding.toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.ledger.jz.detail.selector.base.BaseSelectDialog.2
            public boolean onMenuItemClick(MenuItem menuItem) {
                if (menuItem.getItemId() == com.ledger.jz.R.id.action_add) {
                    BaseSelectDialog.this.showChildItemEditActivity();
                    return true;
                }
                if (menuItem.getItemId() != com.ledger.jz.R.id.action_manage) {
                    if (menuItem.getItemId() != com.ledger.jz.R.id.action_style) {
                        return BaseSelectDialog.this.onToolbarMenuItemClick(menuItem);
                    }
                    BaseSelectDialog.this.onChangeListStyle(menuItem);
                    return true;
                }
                if (BaseSelectDialog.this.isHideManageMenu()) {
                    return false;
                }
                if (BaseSelectDialog.this.isFromActivity()) {
                    BaseSelectDialog baseSelectDialog = BaseSelectDialog.this;
                    if (baseSelectDialog.mAutoWidgetCallback == null) {
                        baseSelectDialog.getContext().startActivity(BaseSelectDialog.this.getManageActivityIntent());
                        return true;
                    }
                }
                BaseSelectDialog baseSelectDialog2 = BaseSelectDialog.this;
                baseSelectDialog2.handleAuto(baseSelectDialog2.getManageActivityIntent());
                return true;
            }
        });
        if (isHideManageMenu()) {
            this.mBinding.toolbar.getMenu().findItem(com.ledger.jz.R.id.action_manage).setVisible(false);
        }
        if (!isHideListStyleMenu()) {
            this.mBinding.toolbar.getMenu().findItem(com.ledger.jz.R.id.action_style).setVisible(true);
        }
        SearchView searchView = (SearchView) this.mBinding.toolbar.getMenu().findItem(com.ledger.jz.R.id.action_search).getActionView();
        this.mSearchView = searchView;
        searchView.setMaxWidth(f1.b.m());
        this.mSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.ledger.jz.detail.selector.base.BaseSelectDialog.3
            public boolean onQueryTextChange(String str2) {
                BaseSelectDialog.this.handleQueryTextChange(str2);
                return true;
            }
            public boolean onQueryTextSubmit(String str2) {
                return false;
            }
        });
        this.mBinding.contentView.addView(initDialogContentView(viewmodel));
    }
    public boolean isDefaultMatchParentHeight() {
        return true;
    }

    public boolean isHideListStyleMenu() {
        return true;
    }

    public boolean isHideManageMenu() {
        return false;
    }

    public void onChangeListStyle(MenuItem menuItem) {
    }
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setSoftInputAdjustNothing();
    }

    public boolean onToolbarMenuItemClick(MenuItem menuItem) {
        return false;
    }

    public void refreshData() {
        SearchView searchView = this.mSearchView;
        if (searchView == null || searchView.isIconified()) {
            getViewModel().loadData();
        } else {
            handleQueryTextChange(this.mSearchView.getQuery().toString());
        }
    }

    public void showChildItemEditActivity() {
        Intent addChildIntent = getAddChildIntent();
        if (addChildIntent == null) {
            return;
        }
        if (isFromActivity() && this.mAutoWidgetCallback == null) {
            getContext().startActivity(addChildIntent);
        } else {
            handleAuto(addChildIntent);
        }
    }

    public void showGroupItemEditActivity() {
        Intent addGroupIntent = getAddGroupIntent();
        if (addGroupIntent == null) {
            return;
        }
        if (isFromActivity() && this.mAutoWidgetCallback == null) {
            getContext().startActivity(addGroupIntent);
        } else {
            handleAuto(addGroupIntent);
        }
    }
}
