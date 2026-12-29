package com.cxincx.jz.setting.type;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;
import com.cxincx.base.adapter.FootRecyclerViewAdapter;
import com.cxincx.jz.databinding.DetailTypeManageActivityBinding;
import com.cxincx.jz.detail.DetailListActivity;
import com.cxincx.jz.detail.vm.DetailQueryModel;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.TypeEntity;
import com.cxincx.jz.setting.FeatureSettingActivity;
import com.cxincx.jz.setting.auto.s;
import com.cxincx.jz.setting.base.BaseManageActivity;
import com.cxincx.jz.setting.base.BaseManageChildAdapter;
import com.cxincx.jz.setting.base.BaseManageGroupAdapter;
import com.cxincx.jz.setting.type.vm.TypeManageViewModel;
import com.hjq.toast.Toaster;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes3.dex */
public class TypeManageActivity extends BaseManageActivity<TypeManageViewModel, TypeEntity, ItemTypeEntity> {
    public static final int REQUEST_COMMONLY = 4;
    public static final int REQUEST_CREATE_ITEM_TYPE = 0;
    public static final int REQUEST_CREATE_TYPE = 2;
    public static final int REQUEST_EDIT_ITEM_TYPE = 1;
    public static final int REQUEST_EDIT_TYPE = 3;
    public DetailTypeManageActivityBinding mBinding;

    public static class GroupAdapter extends BaseManageGroupAdapter<TypeEntity, ItemTypeEntity, ViewHolder> {
        public final int detailType;
        public final int mNormalBgColor;
        public final int mSelectBgColor;

        public GroupAdapter(Context context, List<TypeEntity> list, int i10) {
            super(context, list, 0);
            this.detailType = i10;
            this.mSelectBgColor = com.cxincx.jz.core.util.c.h(context);
            this.mNormalBgColor = 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            if (i11 == 0) {
                if (this.mSelectPosition == i10) {
                    viewHolder.tvName.setTextColor(com.cxincx.jz.core.util.c.g(this.mContext));
                    viewHolder.imgIcon.setVisibility(0);
                    viewHolder.itemView.setBackgroundColor(this.mSelectBgColor);
                } else {
                    viewHolder.tvName.setTextColor(com.cxincx.jz.core.util.c.i(this.mContext));
                    viewHolder.imgIcon.setVisibility(4);
                    viewHolder.itemView.setBackgroundColor(this.mNormalBgColor);
                }
                TypeEntity typeEntity = (TypeEntity) getItem(i10);
                viewHolder.tvName.setText(typeEntity.name);
                updateGroupCheckBox(viewHolder.ckb, typeEntity);
            }
        }
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return i10 == 1 ? new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_type_manage_list_add_item2, viewGroup, false), i10, true, this.detailType, false, null) : new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_type_manage_type_list_item, viewGroup, false), i10, true, this.detailType, false, null);
        }
    }

    public static class ItemAdapter extends BaseManageChildAdapter<ItemTypeEntity, ViewHolder> {
        public final int detailType;
        public v2.a mCommonlyListener;
        public final boolean mEdit;

        public ItemAdapter(Context context, List<ItemTypeEntity> list, int i10, boolean z4) {
            super(context, list, 0);
            this.detailType = i10;
            this.mEdit = z4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            if (i11 == 0) {
                ItemTypeEntity itemTypeEntity = (ItemTypeEntity) getItem(i10);
                viewHolder.tvName.setText(itemTypeEntity.name);
                l3.b.i(itemTypeEntity, viewHolder.imgIcon, 0, false);
                updateCheckBox(viewHolder.ckb, itemTypeEntity);
                updateMoveIcon(viewHolder.imgMove);
                if (itemTypeEntity.commonlyOrder > 0) {
                    viewHolder.imgCommonly.setImageResource(com.cxincx.jz.R.drawable.ic_star);
                } else {
                    viewHolder.imgCommonly.setImageResource(com.cxincx.jz.R.drawable.ic_star_outline);
                }
            }
        }
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return i10 == 1 ? new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_type_manage_list_add_item2, viewGroup, false), i10, false, this.detailType, false, null) : new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_type_manage_list_item, viewGroup, false), i10, false, this.detailType, this.mEdit, this.mCommonlyListener);
        }

        public void setCommonlyListener(v2.a aVar) {
            this.mCommonlyListener = aVar;
        }
    }

    public static class ViewHolder extends FootRecyclerViewAdapter.FootViewHolder {
        CheckBox ckb;
        ImageView imgCommonly;
        ImageView imgIcon;
        ImageView imgMove;
        boolean isGroup;
        TextView tvName;

        public ViewHolder(@NonNull View view, int i10, boolean z4, int i11, boolean z7, v2.a aVar) {
            super(view, i10);
            this.isGroup = z4;
            this.tvName = (TextView) view.findViewById(com.cxincx.jz.R.id.tv_name);
            this.imgIcon = (ImageView) view.findViewById(com.cxincx.jz.R.id.img_icon);
            this.ckb = (CheckBox) view.findViewById(com.cxincx.jz.R.id.ckb);
            this.imgMove = (ImageView) view.findViewById(com.cxincx.jz.R.id.img_move);
            this.imgCommonly = (ImageView) view.findViewById(com.cxincx.jz.R.id.img_commonly);
            if (i10 != 1) {
                if (z4 || aVar == null || !z7 || TypeManageViewModel.isOnlyEditIcon(i11)) {
                    return;
                }
                this.imgCommonly.setVisibility(0);
                this.imgCommonly.setOnClickListener(new m(this, aVar));
                return;
            }
            if (z4) {
                this.tvName.setText(com.cxincx.jz.R.string.detail_select_type);
                com.cxincx.jz.core.util.j.k(f1.b.j(BaseApplication.f1092a, 4.0f), this.imgIcon);
            } else {
                if (i11 == 0) {
                    this.tvName.setText(com.cxincx.jz.R.string.detail_select_type_add_item);
                    return;
                }
                if (i11 == 1) {
                    if (com.cxincx.jz.core.state.d.Q) {
                        this.tvName.setText(com.cxincx.jz.R.string.detail_select_type_add_item);
                        return;
                    } else {
                        this.tvName.setText(com.cxincx.jz.R.string.detail_select_type_add_item2);
                        return;
                    }
                }
                if (i11 == 2) {
                    this.tvName.setText(com.cxincx.jz.R.string.detail_select_type_add_item2);
                } else {
                    view.setVisibility(8);
                }
            }
        }
    }

    public static Intent create(Context context, int i10, boolean z4, long j3) {
        return create(context, i10, z4, j3, -1L);
    }

    public static Intent create(Context context, int i10, boolean z4, long j3, long j4) {
        Intent intent = new Intent(context, (Class<?>) TypeManageActivity.class);
        intent.putExtra("init", i10);
        intent.putExtra("init2", z4);
        intent.putExtra(BaseManageActivity.INIT_BOOK_ID, j3);
        intent.putExtra("init4", j4);
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void resetType() {
        String string;
        if (((TypeManageViewModel) getViewModel()).getDetailType() == 0) {
            string = getString(com.cxincx.jz.R.string.speeding);
        } else if (((TypeManageViewModel) getViewModel()).getDetailType() != 1) {
            return;
        } else {
            string = getString(com.cxincx.jz.R.string.income);
        }
        com.cxincx.jz.widget.dialog.d.f(this, getString(com.cxincx.jz.R.string.detail_type_manage_reset), getString(com.cxincx.jz.R.string.detail_type_manage_reset_msg, string), getString(com.cxincx.jz.R.string.action_confirm), new s(22, this));
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public RecyclerView getChildView() {
        return this.mBinding.rvItem;
    }
    public RecyclerView getGroupView() {
        return this.mBinding.rvGroup;
    }
    public void initContentView() {
        DetailTypeManageActivityBinding detailTypeManageActivityBindingInflate = DetailTypeManageActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailTypeManageActivityBindingInflate;
        setContentView(detailTypeManageActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.rvGroup);
        u2.b.b(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.rvItem);
    }
    public void initView(TypeManageViewModel typeManageViewModel) {
        if (typeManageViewModel.isOnlyEditIcon()) {
            this.mBinding.tvCommonly.setVisibility(8);
        } else {
            this.mBinding.tvCommonly.setVisibility(0);
            this.mBinding.tvCommonly.setOnClickListener(new g(1, this));
            if (typeManageViewModel.getDetailType() == 0) {
                this.mBinding.tvEditTip.autoVisibility("show_speeding_manage_tip");
                this.mBinding.tvEditTip.setText(com.cxincx.jz.R.string.setting_speeding_manage_tip);
            } else if (typeManageViewModel.getDetailType() == 1) {
                this.mBinding.tvEditTip.autoVisibility("show_income_manage_tip");
                this.mBinding.tvEditTip.setText(com.cxincx.jz.R.string.setting_speeding_manage_tip);
                if (com.cxincx.jz.core.state.d.Q) {
                    this.mBinding.tvEditTip.setText(com.cxincx.jz.R.string.setting_speeding_manage_tip);
                } else {
                    this.mBinding.tvEditTip.setText(com.cxincx.jz.R.string.setting_income_manage_tip);
                }
            } else {
                this.mBinding.tvEditTip.setVisibility(8);
            }
        }
        if (typeManageViewModel.getDetailType() == 0) {
            getSupportActionBar().setTitle(com.cxincx.jz.R.string.setting_speeding_manage);
        } else if (typeManageViewModel.getDetailType() == 1) {
            getSupportActionBar().setTitle(com.cxincx.jz.R.string.setting_income_manage);
        } else if (typeManageViewModel.getDetailType() == 2) {
            getSupportActionBar().setTitle(com.cxincx.jz.R.string.setting_transfer_manage);
        } else if (typeManageViewModel.getDetailType() == 3) {
            getSupportActionBar().setTitle(com.cxincx.jz.R.string.setting_borrow_manage);
        } else if (typeManageViewModel.getDetailType() == 4) {
            getSupportActionBar().setTitle(com.cxincx.jz.R.string.setting_system_manage);
        }
        if (typeManageViewModel.hasGroup()) {
            this.mBinding.rvGroup.setVisibility(0);
            this.mBinding.rvGroup.setLayoutManager(new LinearLayoutManager(this));
            this.mBinding.rvGroup.setHasFixedSize(true);
            ((SimpleItemAnimator) this.mBinding.rvGroup.getItemAnimator()).setSupportsChangeAnimations(false);
            this.mBinding.rvGroup.setLongPressDragEnabled(true, new j(this, 0));
        } else {
            this.mBinding.rvGroup.setVisibility(8);
        }
        this.mBinding.rvItem.setLayoutManager(new LinearLayoutManager(this));
        ((SimpleItemAnimator) this.mBinding.rvItem.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvItem.setHasFixedSize(true);
        if (!typeManageViewModel.isOnlyEditIcon()) {
            this.mBinding.rvItem.setLongPressDragEnabled(true, new j(this, 1));
        }
        initBatchEditLayout(this.mBinding.layoutEdit, typeManageViewModel);
        typeManageViewModel.getGroupLiveData().observe(this, new Observer<List<TypeEntity>>() { // from class: com.cxincx.jz.setting.type.TypeManageActivity.4
            /* JADX WARN: Multi-variable type inference failed */
            public void onChanged(List<TypeEntity> list) {
                TypeManageActivity.this.updateGroupView(list);
                TypeManageActivity.this.mBinding.tvCommonly.setText(String.valueOf(((TypeManageViewModel) TypeManageActivity.this.getViewModel()).getCommonlyCount()));
            }
        });
    }
    public TypeManageViewModel initViewModel(Bundle bundle) {
        return (TypeManageViewModel) new ViewModelProvider(this).get(TypeManageViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        ItemTypeEntity itemTypeEntity;
        TypeEntity current;
        TypeEntity typeEntity;
        super.onActivityResult(i10, i11, intent);
        if (i10 == 4) {
            if (i11 == -1) {
                ((TypeManageViewModel) getViewModel()).setEditChanged(true);
                ((TypeManageViewModel) getViewModel()).loadData();
                return;
            }
            return;
        }
        if (i11 != -1 || intent == null) {
            return;
        }
        int i12 = 0;
        if (i10 != 1 && i10 != 0) {
            if (i10 == 3 || i10 == 2) {
                long longExtra = intent.getLongExtra("result", -1L);
                if (longExtra == -1 || (typeEntity = (TypeEntity) com.cxincx.jz.core.db.h.n(TypeEntity.class).d(longExtra)) == null) {
                    return;
                }
                if (i10 == 2) {
                    this.mGroupAdapter.getData().add(typeEntity);
                    BaseManageGroupAdapter<TypeEntity, ItemTypeEntity, ?> baseManageGroupAdapter = this.mGroupAdapter;
                    baseManageGroupAdapter.setSelectPosition(baseManageGroupAdapter.getData().size() - 1);
                    this.mGroupAdapter.notifyDataSetChanged();
                    updateChildView(((TypeManageViewModel) getViewModel()).getItemData(((GroupAdapter) this.mGroupAdapter).getCurrent()));
                    return;
                }
                List data = this.mGroupAdapter.getData();
                while (i12 < data.size()) {
                    TypeEntity typeEntity2 = (TypeEntity) data.get(i12);
                    if (typeEntity2.id == longExtra) {
                        typeEntity2.name = typeEntity.name;
                        typeEntity2.icon = typeEntity.icon;
                        typeEntity2.tint = typeEntity.tint;
                        this.mGroupAdapter.notifyItemChanged(i12);
                        updateChildView(((TypeManageViewModel) getViewModel()).getItemData(typeEntity2));
                        return;
                    }
                    i12++;
                }
                return;
            }
            return;
        }
        long longExtra2 = intent.getLongExtra("result", -1L);
        if (longExtra2 == -1 || (itemTypeEntity = (ItemTypeEntity) com.cxincx.jz.core.db.h.n(ItemTypeEntity.class).d(longExtra2)) == null) {
            return;
        }
        if (((TypeManageViewModel) getViewModel()).hasGroup() && (current = ((GroupAdapter) this.mGroupAdapter).getCurrent()) != null && current.id != itemTypeEntity.type.getTargetId()) {
            ((TypeManageViewModel) getViewModel()).setInitTypeId(itemTypeEntity.type.getTargetId());
            ((TypeManageViewModel) getViewModel()).loadData();
            return;
        }
        if (i10 == 0) {
            this.mAdapter.getData().add(itemTypeEntity);
            this.mAdapter.notifyDataSetChanged();
            this.mBinding.rvItem.scrollToPosition(this.mAdapter.getItemCount() - 1);
            return;
        }
        List data2 = this.mAdapter.getData();
        while (i12 < data2.size()) {
            ItemTypeEntity itemTypeEntity2 = (ItemTypeEntity) data2.get(i12);
            if (itemTypeEntity2.id == longExtra2) {
                if (itemTypeEntity2.type.getTargetId() != itemTypeEntity.type.getTargetId()) {
                    data2.remove(i12);
                    this.mAdapter.notifyItemRemoved(i12);
                    return;
                } else {
                    itemTypeEntity2.name = itemTypeEntity.name;
                    itemTypeEntity2.icon = itemTypeEntity.icon;
                    itemTypeEntity2.tint = itemTypeEntity.tint;
                    this.mAdapter.notifyItemChanged(i12);
                    return;
                }
            }
            i12++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onBackPressedCompat() {
        if (((TypeManageViewModel) getViewModel()).isEditChanged()) {
            da.e.b().e(new k3.e(((TypeManageViewModel) getViewModel()).getDetailType()));
        }
        return super.onBackPressedCompat();
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        if (DetailEntity.y(((TypeManageViewModel) getViewModel()).getDetailType())) {
            menu.add(0, com.cxincx.jz.R.id.tv_reset, 0, com.cxincx.jz.R.string.detail_type_manage_reset);
            if (((TypeManageViewModel) getViewModel()).getDetailType() == 1) {
                menu.add(0, com.cxincx.jz.R.id.switch_income_big, 0, "收入大类开关");
            }
        }
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventHideIncomeBigTypeChanged(com.cxincx.jz.core.event.l lVar) {
        recreate();
    }
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == com.cxincx.jz.R.id.tv_reset) {
            resetType();
            return true;
        }
        if (menuItem.getItemId() != com.cxincx.jz.R.id.switch_income_big) {
            return super.onOptionsItemSelected(menuItem);
        }
        startActivity(new Intent(this, (Class<?>) FeatureSettingActivity.class));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showChildItemActionDialog(ItemTypeEntity itemTypeEntity) {
        if (((TypeManageViewModel) getViewModel()).isOnlyEditIcon()) {
            showChildItemEditActivity(itemTypeEntity);
        } else {
            super.showChildItemActionDialog(itemTypeEntity);
        }
    }
    public void showChildItemDetailActivity(ItemTypeEntity itemTypeEntity) {
        DetailQueryModel detailQueryModel = new DetailQueryModel();
        detailQueryModel.f1544a = itemTypeEntity.name;
        detailQueryModel.c = false;
        detailQueryModel.f1545b = com.cxincx.jz.R.string.chart_detail_empty_tip;
        detailQueryModel.f1551k = itemTypeEntity.id;
        detailQueryModel.F = true;
        DetailListActivity.start(getActivity(), detailQueryModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showChildItemEditActivity(ItemTypeEntity itemTypeEntity) {
        if (itemTypeEntity != null) {
            TypeEntity typeEntity = (TypeEntity) this.mGroupAdapter.getCurrent();
            if (typeEntity == null) {
                Toaster.show(com.cxincx.jz.R.string.error_context_null);
                return;
            } else {
                startActivityForResult(TypeEditActivity.create(getActivity(), typeEntity, itemTypeEntity), 1);
                return;
            }
        }
        TypeEntity defaultIncomeType = (TypeEntity) this.mGroupAdapter.getCurrent();
        if (defaultIncomeType == null) {
            if (((TypeManageViewModel) getViewModel()).hasGroup()) {
                Toaster.show(com.cxincx.jz.R.string.detail_select_type_add_error);
                return;
            }
            defaultIncomeType = ((TypeManageViewModel) getViewModel()).getDefaultIncomeType();
        }
        startActivityForResult(TypeEditActivity.create(this, defaultIncomeType, getSearchText(), false), 0);
    }
    public void showDeleteChildDialog(ItemTypeEntity itemTypeEntity) {
        if (TypeManageViewModel.isOnlyEditIcon(itemTypeEntity)) {
            Toaster.show(com.cxincx.jz.R.string.detail_select_type_delete_no_allow);
        } else {
            showCommonDeleteChildDialog(itemTypeEntity, getString(com.cxincx.jz.R.string.detail_filter_type), new com.cxincx.jz.setting.auto.accessibility.f(21, this, itemTypeEntity, false));
        }
    }
    public void showDeleteGroupDialog(TypeEntity typeEntity) {
        showCommonDeleteGroupDialog(typeEntity, getString(com.cxincx.jz.R.string.detail_filter_type), new l(this, typeEntity));
    }
    public void showGroupItemDetailActivity(TypeEntity typeEntity) {
        DetailQueryModel detailQueryModel = new DetailQueryModel();
        detailQueryModel.f1544a = typeEntity.name;
        detailQueryModel.c = false;
        detailQueryModel.f1545b = com.cxincx.jz.R.string.chart_detail_empty_tip;
        detailQueryModel.f1553m = typeEntity.id;
        detailQueryModel.F = true;
        DetailListActivity.start(getActivity(), detailQueryModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showGroupItemEditActivity(TypeEntity typeEntity) {
        if (typeEntity == null) {
            startActivityForResult(TypeEditActivity.createAddType(this, ((TypeManageViewModel) getViewModel()).getBookId(), ((TypeManageViewModel) getViewModel()).getDetailType()), 2);
        } else {
            startActivityForResult(TypeEditActivity.create(getActivity(), typeEntity), 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateChildView(List<ItemTypeEntity> list) {
        BaseObjectRecyclerViewAdapter baseObjectRecyclerViewAdapter = this.mAdapter;
        if (baseObjectRecyclerViewAdapter != null) {
            baseObjectRecyclerViewAdapter.updateData(list);
            return;
        }
        ItemAdapter itemAdapter = new ItemAdapter(this, list, ((TypeManageViewModel) getViewModel()).getDetailType(), true);
        this.mAdapter = itemAdapter;
        itemAdapter.setSelectSet(((TypeManageViewModel) getViewModel()).getSelectSet().getValue());
        this.mAdapter.setSelectMode(((TypeManageViewModel) getViewModel()).isBatchMode());
        ((ItemAdapter) this.mAdapter).mCommonlyListener = new k(this, 1);
        this.mAdapter.setOnItemClickListener(new k(this, 2));
        this.mBinding.rvItem.setAdapter(this.mAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateGroupView(List<TypeEntity> list) {
        GroupAdapter groupAdapter = new GroupAdapter(this, list, ((TypeManageViewModel) getViewModel()).getDetailType());
        this.mGroupAdapter = groupAdapter;
        groupAdapter.setSelectSet(((TypeManageViewModel) getViewModel()).getSelectSet().getValue());
        this.mGroupAdapter.setSelectMode(((TypeManageViewModel) getViewModel()).isBatchMode());
        this.mGroupAdapter.setOnItemClickListener(new k(this, 0));
        int currentGroupPosition = ((TypeManageViewModel) getViewModel()).getCurrentGroupPosition();
        if (currentGroupPosition < 0 || currentGroupPosition >= list.size()) {
            currentGroupPosition = 0;
        }
        this.mGroupAdapter.setSelectPosition(currentGroupPosition);
        this.mBinding.rvGroup.setAdapter(this.mGroupAdapter);
        if (list.size() <= 0) {
            updateChildView(null);
        } else {
            updateChildView(((TypeManageViewModel) getViewModel()).getItemData(list.get(currentGroupPosition)));
        }
    }
}
