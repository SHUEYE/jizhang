package com.cxincx.jz.setting.shop;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.cxincx.base.activity.BaseActivityResultCallback;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;
import com.cxincx.base.adapter.FootRecyclerViewAdapter;
import com.cxincx.jz.databinding.DetailShopActivityBinding;
import com.cxincx.jz.databinding.DetailShopListItemBinding;
import com.cxincx.jz.detail.DetailListActivity;
import com.cxincx.jz.detail.vm.DetailQueryModel;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.ShopEntity_;
import com.cxincx.jz.entity.ShopGroupEntity;
import com.cxincx.jz.setting.base.BaseManageActivity;
import com.cxincx.jz.setting.base.BaseManageChildAdapter;
import com.cxincx.jz.setting.base.BaseManageGroupAdapter;
import com.cxincx.jz.setting.shop.vm.ShopManageViewModel;
import com.cxincx.jz.setting.tag.TagManageActivity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.List;

/* loaded from: classes3.dex */
public class ShopManageActivity extends BaseManageActivity<ShopManageViewModel, ShopGroupEntity, ShopEntity> {
    public DetailShopActivityBinding mBinding;
    public ActivityResultLauncher<Intent> mEditChildLauncher;
    public ActivityResultLauncher<Intent> mEditGroupLauncher;

    public static class GroupAdapter extends BaseManageGroupAdapter<ShopGroupEntity, ShopEntity, TagManageActivity.ViewHolder> {
        public final int mSelectBgColor;

        public GroupAdapter(Context context, List<ShopGroupEntity> list) {
            super(context, list, 0);
            this.mSelectBgColor = com.cxincx.jz.core.util.c.h(context);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void doBindViewHolder(@NonNull TagManageActivity.ViewHolder viewHolder, int i10, int i11) {
            if (i11 == 0) {
                if (this.mSelectPosition == i10) {
                    viewHolder.tvName.setTextColor(com.cxincx.jz.core.util.c.g(this.mContext));
                    viewHolder.imgIcon.setVisibility(0);
                    viewHolder.itemView.setBackgroundColor(this.mSelectBgColor);
                } else {
                    viewHolder.tvName.setTextColor(com.cxincx.jz.core.util.c.i(this.mContext));
                    viewHolder.imgIcon.setVisibility(4);
                    viewHolder.itemView.setBackgroundColor(0);
                }
                ShopGroupEntity shopGroupEntity = (ShopGroupEntity) getItem(i10);
                viewHolder.tvName.setText(shopGroupEntity.name);
                updateGroupCheckBox(viewHolder.ckb, shopGroupEntity);
            }
        }
        @NonNull
        public TagManageActivity.ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return i10 == 1 ? new TagManageActivity.ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_type_manage_list_add_item2, viewGroup, false), i10, true) : new TagManageActivity.ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_type_manage_type_list_item, viewGroup, false), i10, true);
        }
    }

    public static class ItemAdapter extends BaseManageChildAdapter<ShopEntity, ViewHolder> {
        public ItemAdapter(Context context, List<ShopEntity> list, int i10) {
            super(context, list, i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            if (i11 == 0) {
                ShopEntity shopEntity = (ShopEntity) getItem(i10);
                viewHolder.mBinding.tvName.setText(shopEntity.name);
                com.cxincx.jz.utils.b.s(shopEntity, viewHolder.mBinding.img);
                updateCheckBox(viewHolder.mBinding.ckb, shopEntity);
                updateMoveIcon(viewHolder.mBinding.imgMove);
            }
        }
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return i10 == 1 ? new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_type_manage_list_add_item, viewGroup, false), i10) : new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_shop_list_item, viewGroup, false), i10);
        }
    }

    public static class ViewHolder extends FootRecyclerViewAdapter.FootViewHolder {
        DetailShopListItemBinding mBinding;

        public ViewHolder(@NonNull View view, int i10) {
            super(view, i10);
            if (i10 == 0) {
                this.mBinding = DetailShopListItemBinding.bind(view);
            } else {
                ((TextView) view.findViewById(com.cxincx.jz.R.id.tv_name)).setText(com.cxincx.jz.R.string.detail_shop_add_item);
            }
        }
    }

    public static Intent create(Context context, long j3, long j4) {
        Intent intentA = com.cxincx.jz.account.vm.e.a(context, ShopManageActivity.class, BaseManageActivity.INIT_BOOK_ID, j3);
        intentA.putExtra("init4", j4);
        return intentA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showBatchGroupDialog() {
        List data = this.mGroupAdapter.getData();
        if (k0.a.C(data)) {
            String[] strArr = new String[data.size()];
            int size = data.size();
            for (int i10 = 0; i10 < size; i10++) {
                strArr[i10] = ((ShopGroupEntity) data.get(i10)).name;
            }
            com.cxincx.jz.widget.dialog.d.m(this, com.cxincx.jz.R.string.detail_tag_group_select, strArr, true, new com.cxincx.jz.setting.auto.accessibility.f(17, this, data, false));
        }
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvItem;
    }
    public RecyclerView getChildView() {
        return this.mBinding.rvItem;
    }
    public RecyclerView getGroupView() {
        return this.mBinding.rvGroup;
    }
    public void initActivityResultCallback() {
        super.initActivityResultCallback();
        this.mEditGroupLauncher = registerForActivityResult(new BaseActivityResultCallback() { // from class: com.cxincx.jz.setting.shop.ShopManageActivity.5
            /* JADX WARN: Multi-variable type inference failed */
            public void onActivityResult(int i10, Intent intent) {
                if (i10 != -1 || intent == null) {
                    return;
                }
                ((ShopManageViewModel) ShopManageActivity.this.getViewModel()).setInitTypeId(intent.getLongExtra("result", -1L));
                ShopManageActivity.this.loadData();
            }
        });
        this.mEditChildLauncher = registerForActivityResult(new BaseActivityResultCallback() { // from class: com.cxincx.jz.setting.shop.ShopManageActivity.6
            public void onActivityResult(int i10, Intent intent) {
                if (i10 == -1) {
                    ShopManageActivity.this.loadData();
                }
            }
        });
    }
    public void initContentView() {
        DetailShopActivityBinding detailShopActivityBindingInflate = DetailShopActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailShopActivityBindingInflate;
        setContentView(detailShopActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.rvGroup);
        u2.b.b(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.rvItem);
    }
    public void initView(ShopManageViewModel shopManageViewModel) {
        this.mBinding.tvEditTip.autoVisibility("show_shop_manage_tip");
        this.mBinding.rvGroup.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvGroup.setHasFixedSize(true);
        ((SimpleItemAnimator) this.mBinding.rvGroup.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvGroup.setLongPressDragEnabled(true, new d(this, 0));
        this.mBinding.rvItem.setLayoutManager(new LinearLayoutManager(this));
        ((SimpleItemAnimator) this.mBinding.rvItem.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvItem.setHasFixedSize(true);
        this.mBinding.rvItem.setLongPressDragEnabled(true, new d(this, 1));
        initBatchEditLayout(this.mBinding.layoutEdit, shopManageViewModel, new com.cxincx.jz.book.a(27, this));
        shopManageViewModel.getGroupLiveData().observe(this, new Observer<List<ShopGroupEntity>>() { // from class: com.cxincx.jz.setting.shop.ShopManageActivity.4
            public void onChanged(List<ShopGroupEntity> list) {
                ShopManageActivity.this.updateGroupView(list);
            }
        });
    }
    public ShopManageViewModel initViewModel(Bundle bundle) {
        return (ShopManageViewModel) new ViewModelProvider(this).get(ShopManageViewModel.class);
    }
    public void showChildItemDetailActivity(ShopEntity shopEntity) {
        DetailQueryModel detailQueryModel = new DetailQueryModel();
        detailQueryModel.f1544a = shopEntity.name;
        detailQueryModel.c = false;
        detailQueryModel.f1545b = com.cxincx.jz.R.string.chart_detail_empty_tip_shop;
        detailQueryModel.f1558r = shopEntity.id;
        detailQueryModel.F = true;
        DetailListActivity.start(getActivity(), detailQueryModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showChildItemEditActivity(ShopEntity shopEntity) {
        Intent intentForEdit;
        if (shopEntity == null) {
            ShopGroupEntity shopGroupEntity = (ShopGroupEntity) this.mGroupAdapter.getCurrent();
            intentForEdit = ShopEditActivity.getIntentForCreate(getActivity(), ((ShopManageViewModel) getViewModel()).getBookId(), shopGroupEntity == null ? 0L : shopGroupEntity.id, getSearchText(), 0);
        } else {
            intentForEdit = ShopEditActivity.getIntentForEdit(getActivity(), shopEntity.id, shopEntity.bookId);
        }
        this.mEditChildLauncher.launch(intentForEdit);
    }
    public void showDeleteChildDialog(ShopEntity shopEntity) {
        showCommonDeleteChildDialog(shopEntity, getString(com.cxincx.jz.R.string.detail_shop_title), new com.cxincx.jz.setting.auto.accessibility.f(16, this, shopEntity, false));
    }
    public void showDeleteGroupDialog(ShopGroupEntity shopGroupEntity) {
        MaterialAlertDialogBuilder materialAlertDialogBuilderA = com.cxincx.jz.widget.dialog.d.a(this);
        materialAlertDialogBuilderA.setTitle(com.cxincx.jz.R.string.action_delete);
        materialAlertDialogBuilderA.setMessage((CharSequence) getString(com.cxincx.jz.R.string.detail_shop_group_delete, shopGroupEntity.name));
        materialAlertDialogBuilderA.setPositiveButton(com.cxincx.jz.R.string.action_delete, (DialogInterface.OnClickListener) new f(this, shopGroupEntity));
        materialAlertDialogBuilderA.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilderA.show();
    }
    public void showGroupItemDetailActivity(ShopGroupEntity shopGroupEntity) {
        DetailQueryModel detailQueryModel = new DetailQueryModel();
        detailQueryModel.f1544a = shopGroupEntity.name;
        detailQueryModel.c = false;
        detailQueryModel.f1545b = com.cxincx.jz.R.string.chart_detail_empty_tip_group;
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(ShopEntity.class).l();
        queryBuilderL.equal(ShopEntity_.isDelete, false);
        queryBuilderL.equal(ShopEntity_.bookId, shopGroupEntity.bookId);
        queryBuilderL.equal(ShopEntity_.groupId, shopGroupEntity.id);
        Query queryD = queryBuilderL.build();
        long[] jArrU = queryD.findIds(0L, 0L);
        queryD.close();
        detailQueryModel.f1559s = jArrU;
        detailQueryModel.F = true;
        DetailListActivity.start(getActivity(), detailQueryModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showGroupItemEditActivity(ShopGroupEntity shopGroupEntity) {
        if (shopGroupEntity == null) {
            this.mEditGroupLauncher.launch(ShopGroupEditActivity.getIntentForCreate(getActivity(), ((ShopManageViewModel) getViewModel()).getBookId()));
        } else {
            this.mEditGroupLauncher.launch(ShopGroupEditActivity.getIntentForEdit(getActivity(), shopGroupEntity.id, shopGroupEntity.bookId));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateChildView(List<ShopEntity> list) {
        BaseObjectRecyclerViewAdapter baseObjectRecyclerViewAdapter = this.mAdapter;
        if (baseObjectRecyclerViewAdapter != null) {
            baseObjectRecyclerViewAdapter.updateData(list);
            return;
        }
        ItemAdapter itemAdapter = new ItemAdapter(this, list, 0);
        this.mAdapter = itemAdapter;
        itemAdapter.setSelectSet(((ShopManageViewModel) getViewModel()).getSelectSet().getValue());
        this.mAdapter.setSelectMode(((ShopManageViewModel) getViewModel()).isBatchMode());
        this.mAdapter.setOnItemClickListener(new e(this, 1));
        this.mBinding.rvItem.setAdapter(this.mAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateGroupView(List<ShopGroupEntity> list) {
        int currentGroupPosition = ((ShopManageViewModel) getViewModel()).getCurrentGroupPosition();
        if (currentGroupPosition < 0 || currentGroupPosition >= list.size()) {
            currentGroupPosition = 0;
        }
        BaseManageGroupAdapter<ShopGroupEntity, ShopEntity, ?> baseManageGroupAdapter = this.mGroupAdapter;
        if (baseManageGroupAdapter == null) {
            GroupAdapter groupAdapter = new GroupAdapter(this, list);
            this.mGroupAdapter = groupAdapter;
            groupAdapter.setSelectSet(((ShopManageViewModel) getViewModel()).getSelectSet().getValue());
            this.mGroupAdapter.setSelectMode(((ShopManageViewModel) getViewModel()).isBatchMode());
            this.mGroupAdapter.setOnItemClickListener(new e(this, 0));
            this.mGroupAdapter.setSelectPosition(currentGroupPosition);
            this.mBinding.rvGroup.setAdapter(this.mGroupAdapter);
        } else {
            baseManageGroupAdapter.setSelectPosition(currentGroupPosition);
            this.mGroupAdapter.updateData(list);
        }
        if (list.size() <= 0) {
            updateChildView(null);
        } else {
            updateChildView(((ShopManageViewModel) getViewModel()).getItemData(list.get(currentGroupPosition)));
        }
    }
}
