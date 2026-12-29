package com.cxincx.jz.setting.base;

import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.jz.databinding.DetailTypeBatchEditLayoutBinding;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapActivity;
import com.cxincx.jz.detail.widget.r;
import com.cxincx.jz.setting.base.BaseManageViewModel;
import com.cxincx.jz.setting.base.h;
import com.cxincx.jz.setting.base.i;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.hjq.toast.Toaster;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseManageActivity<ViewModel extends BaseManageViewModel<GroupModel, ChildModel>, GroupModel extends i, ChildModel extends h> extends SelectDialogWrapActivity<ViewModel> {
    public static final String INIT_BOOK_ID = "init_book_id";
    public BaseManageChildAdapter<ChildModel, ?> mAdapter;
    public DetailTypeBatchEditLayoutBinding mEditLayoutBinding;
    public BaseManageGroupAdapter<GroupModel, ChildModel, ?> mGroupAdapter;
    public SearchView mSearchView;

    /* JADX INFO: Access modifiers changed from: private */
    public void handleQueryTextChange(String str) {
        if (TextUtils.isEmpty(str)) {
            if (getViewModel().hasGroup()) {
                getGroupView().setVisibility(0);
            }
            getViewModel().loadData();
            return;
        }
        String strTrim = str.trim();
        if (getViewModel().hasGroup()) {
            getGroupView().setVisibility(8);
        }
        List<ChildModel> listSearchKeyword = getViewModel().searchKeyword(strTrim);
        getViewModel().getChildLiveData().setValue(listSearchKeyword);
        if (getViewModel().getChildLiveData().hasObservers()) {
            return;
        }
        updateChildView(listSearchKeyword);
    }

    public abstract RecyclerView getChildView();

    public abstract RecyclerView getGroupView();

    public String getSearchText() {
        CharSequence query;
        SearchView searchView = this.mSearchView;
        return (searchView == null || searchView.isIconified() || (query = this.mSearchView.getQuery()) == null) ? "" : query.toString();
    }

    public void initBatchEditLayout(DetailTypeBatchEditLayoutBinding detailTypeBatchEditLayoutBinding, ViewModel viewmodel) {
        initBatchEditLayout(detailTypeBatchEditLayoutBinding, viewmodel, null);
    }

    public void initBatchEditLayout(DetailTypeBatchEditLayoutBinding detailTypeBatchEditLayoutBinding, ViewModel viewmodel, View.OnClickListener onClickListener) {
        this.mEditLayoutBinding = detailTypeBatchEditLayoutBinding;
        u2.b.b(0, detailTypeBatchEditLayoutBinding.bottomBar);
        if (onClickListener != null) {
            this.mEditLayoutBinding.tvGroup.setVisibility(0);
            this.mEditLayoutBinding.tvGroup.setOnClickListener(onClickListener);
        } else {
            this.mEditLayoutBinding.tvGroup.setVisibility(8);
        }
        this.mEditLayoutBinding.tvCopy.setOnClickListener(new f(this, 0));
        this.mEditLayoutBinding.tvDelete.setOnClickListener(new f(this, 1));
        this.mEditLayoutBinding.ckbAll.setOnCheckedChangeListener(new g(this, viewmodel));
        viewmodel.getSelectSet().observe(this, new Observer<HashSet<ChildModel>>() { // from class: com.cxincx.jz.setting.base.BaseManageActivity.7
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(HashSet<ChildModel> hashSet) {
                boolean z4 = hashSet != null && hashSet.size() > 0;
                BaseManageActivity.this.mEditLayoutBinding.tvDelete.setEnabled(z4);
                BaseManageActivity.this.mEditLayoutBinding.tvCopy.setEnabled(z4);
                BaseManageActivity.this.mEditLayoutBinding.tvGroup.setEnabled(z4);
                BaseManageActivity.this.mEditLayoutBinding.tvCount.setText(String.valueOf(hashSet != null ? hashSet.size() : 0));
            }
        });
        if (getViewModel().isBatchMode()) {
            showBatchEditLayout(false);
        }
    }

    public boolean isNotBatchClick(int i10, int i11, ChildModel childmodel) {
        if (!getViewModel().isBatchMode()) {
            return true;
        }
        if (i11 != 0) {
            Toaster.show(com.cxincx.jz.R.string.detail_type_manage_batch_group);
            return false;
        }
        if (childmodel == null) {
            return false;
        }
        getViewModel().selectItem(childmodel);
        this.mAdapter.notifyItemChanged(i10);
        BaseManageGroupAdapter<GroupModel, ChildModel, ?> baseManageGroupAdapter = this.mGroupAdapter;
        if (baseManageGroupAdapter == null) {
            return false;
        }
        baseManageGroupAdapter.notifyDataSetChanged();
        return false;
    }

    public boolean isNotBatchClickGroup(int i10, int i11, GroupModel groupmodel) {
        if (!getViewModel().isBatchMode()) {
            return true;
        }
        if (i11 != 0) {
            Toaster.show(com.cxincx.jz.R.string.detail_type_manage_batch_group);
            return false;
        }
        if (i10 != this.mGroupAdapter.getSelectPosition()) {
            return true;
        }
        if (groupmodel == null) {
            return false;
        }
        getViewModel().selectGroup(groupmodel, this.mGroupAdapter);
        this.mAdapter.notifyDataSetChanged();
        this.mGroupAdapter.notifyItemChanged(i10);
        return false;
    }

    public void loadData() {
        SearchView searchView = this.mSearchView;
        if (searchView == null || searchView.isIconified()) {
            getViewModel().loadData();
        } else {
            handleQueryTextChange(this.mSearchView.getQuery().toString());
        }
    }

    public void moveChildItemDetail(ChildModel childmodel, ChildModel childmodel2, boolean z4, boolean z7) {
        boolean[] zArr;
        if (childmodel == null || childmodel2 == null || childmodel.a() == childmodel2.a()) {
            Toaster.show(com.cxincx.jz.R.string.detail_type_manage_move_detail_error);
            return;
        }
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this);
        materialAlertDialogBuilder.setCancelable(true);
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setTitle((CharSequence) getString(com.cxincx.jz.R.string.detail_type_manage_move_detail_msg, childmodel.b(), childmodel2.b()));
        if (z4) {
            zArr = new boolean[]{z7};
            materialAlertDialogBuilder.setMultiChoiceItems((CharSequence[]) new String[]{getString(com.cxincx.jz.R.string.detail_type_manage_move_detail_del, childmodel.b())}, zArr, (DialogInterface.OnMultiChoiceClickListener) new b(zArr, 0));
        } else {
            zArr = new boolean[]{false};
        }
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.action_confirm, (DialogInterface.OnClickListener) new r(this, childmodel, childmodel2, zArr));
        materialAlertDialogBuilder.show();
    }
    public boolean onBackPressedCompat() {
        if (getViewModel().isBatchMode()) {
            toggleBatch(null);
            return true;
        }
        if (!getViewModel().isMoveMode()) {
            return false;
        }
        setMoveMode(0, null);
        return true;
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.activity_menu_base_manage, menu);
        SearchView searchView = (SearchView) menu.findItem(com.cxincx.jz.R.id.action_search).getActionView();
        this.mSearchView = searchView;
        searchView.setMaxWidth(f1.b.m());
        this.mSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.cxincx.jz.setting.base.BaseManageActivity.1
            public boolean onQueryTextChange(String str) {
                BaseManageActivity.this.handleQueryTextChange(str);
                return true;
            }
            public boolean onQueryTextSubmit(String str) {
                return false;
            }
        });
        return true;
    }

    public void setMoveMode(int i10, ChildModel childmodel) {
        getViewModel().setMoveMode(i10);
        getViewModel().setMoveEntity(childmodel);
        if (getViewModel().isMoveMode()) {
            getSupportActionBar().setSubtitle(getString(com.cxincx.jz.R.string.detail_type_manage_move_detail_tip2, childmodel.b()));
        } else {
            getSupportActionBar().setSubtitle((CharSequence) null);
        }
        BaseManageChildAdapter<ChildModel, ?> baseManageChildAdapter = this.mAdapter;
        if (baseManageChildAdapter != null) {
            baseManageChildAdapter.setMoveMode(getViewModel().isMoveMode());
            this.mAdapter.notifyDataSetChanged();
        }
    }

    public void showBatchEditLayout(boolean z4) {
        this.mEditLayoutBinding.getRoot().setVisibility(0);
        if (z4) {
            this.mEditLayoutBinding.getRoot().startAnimation(AnimationUtils.loadAnimation(this, n2.a.slide_in_from_bottom));
        }
    }

    public void showChildItemActionDialog(ChildModel childmodel) {
        if (!getViewModel().isMoveMode()) {
            com.cxincx.jz.widget.dialog.d.n(this, childmodel.b(), com.cxincx.jz.R.array.type_manage_item_action, new e(this, childmodel, 0));
        } else {
            moveChildItemDetail(getViewModel().mMoveEntity, childmodel, true, getViewModel().mMoveMode == 2);
            setMoveMode(0, null);
        }
    }

    public abstract void showChildItemDetailActivity(ChildModel childmodel);

    public abstract void showChildItemEditActivity(ChildModel childmodel);

    public void showCommonDeleteChildDialog(ChildModel childmodel, String str, DialogInterface.OnClickListener onClickListener) {
        MaterialAlertDialogBuilder materialAlertDialogBuilderA = com.cxincx.jz.widget.dialog.d.a(this);
        materialAlertDialogBuilderA.setTitle(com.cxincx.jz.R.string.action_delete);
        materialAlertDialogBuilderA.setMessage((CharSequence) getString(com.cxincx.jz.R.string.detail_select_type_delete_child_msg, childmodel.b(), str));
        materialAlertDialogBuilderA.setPositiveButton(com.cxincx.jz.R.string.action_delete, onClickListener);
        materialAlertDialogBuilderA.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilderA.setNeutralButton(com.cxincx.jz.R.string.detail_type_manage_move_detail, (DialogInterface.OnClickListener) new e(this, childmodel, 1));
        materialAlertDialogBuilderA.show();
    }

    public void showCommonDeleteGroupDialog(GroupModel groupmodel, String str, DialogInterface.OnClickListener onClickListener) {
        MaterialAlertDialogBuilder materialAlertDialogBuilderA = com.cxincx.jz.widget.dialog.d.a(this);
        materialAlertDialogBuilderA.setTitle(com.cxincx.jz.R.string.action_delete);
        materialAlertDialogBuilderA.setMessage((CharSequence) getString(com.cxincx.jz.R.string.detail_select_type_delete_group_msg, groupmodel.b(), str));
        materialAlertDialogBuilderA.setPositiveButton(com.cxincx.jz.R.string.action_delete, onClickListener);
        materialAlertDialogBuilderA.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilderA.setNeutralButton(com.cxincx.jz.R.string.detail_type_manage_show_detail, (DialogInterface.OnClickListener) new d(this, groupmodel, 1));
        materialAlertDialogBuilderA.show();
    }

    public abstract void showDeleteChildDialog(ChildModel childmodel);

    public abstract void showDeleteGroupDialog(GroupModel groupmodel);

    public void showGroupItemActionDialog(GroupModel groupmodel) {
        if (getViewModel().isMoveMode()) {
            Toaster.show(com.cxincx.jz.R.string.detail_type_manage_move_detail_tip);
        } else {
            com.cxincx.jz.widget.dialog.d.n(this, groupmodel.b(), com.cxincx.jz.R.array.type_manage_group_action, new d(this, groupmodel, 0));
        }
    }

    public abstract void showGroupItemDetailActivity(GroupModel groupmodel);

    public abstract void showGroupItemEditActivity(GroupModel groupmodel);

    public void toggleBatch(ChildModel childmodel) {
        getViewModel().setBatchMode(!getViewModel().isBatchMode());
        if (getViewModel().isBatchMode()) {
            getViewModel().getSelectSet().getValue().clear();
            getViewModel().selectItem(childmodel);
            showBatchEditLayout(true);
        } else {
            this.mEditLayoutBinding.ckbAll.setChecked(false);
            this.mEditLayoutBinding.getRoot().setVisibility(8);
            this.mEditLayoutBinding.getRoot().startAnimation(AnimationUtils.loadAnimation(this, n2.a.slide_out_to_bottom));
        }
        BaseManageChildAdapter<ChildModel, ?> baseManageChildAdapter = this.mAdapter;
        if (baseManageChildAdapter != null) {
            baseManageChildAdapter.setSelectMode(getViewModel().isBatchMode());
            this.mAdapter.notifyDataSetChanged();
        }
        BaseManageGroupAdapter<GroupModel, ChildModel, ?> baseManageGroupAdapter = this.mGroupAdapter;
        if (baseManageGroupAdapter != null) {
            baseManageGroupAdapter.setSelectMode(getViewModel().isBatchMode());
            this.mGroupAdapter.notifyDataSetChanged();
        }
    }

    public abstract void updateChildView(List<ChildModel> list);

    public abstract void updateGroupView(List<GroupModel> list);
}
