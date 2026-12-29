package com.cxincx.jz.setting.tag;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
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
import com.cxincx.jz.databinding.DetailTagManageActivityBinding;
import com.cxincx.jz.detail.DetailListActivity;
import com.cxincx.jz.detail.vm.DetailQueryModel;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.entity.TagEntity_;
import com.cxincx.jz.entity.TagGroupEntity;
import com.cxincx.jz.setting.base.BaseManageActivity;
import com.cxincx.jz.setting.base.BaseManageChildAdapter;
import com.cxincx.jz.setting.base.BaseManageGroupAdapter;
import com.cxincx.jz.setting.tag.vm.TagManageViewModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.List;
import com.cxincx.jz.core.util.j;

/* loaded from: classes3.dex */
public class TagManageActivity extends BaseManageActivity<TagManageViewModel, TagGroupEntity, TagEntity> {
    public DetailTagManageActivityBinding mBinding;
    public ActivityResultLauncher<Intent> mEditChildLauncher;
    public ActivityResultLauncher<Intent> mEditGroupLauncher;

    public static class GroupAdapter extends BaseManageGroupAdapter<TagGroupEntity, TagEntity, ViewHolder> {
        public final int mSelectBgColor;

        public GroupAdapter(Context context, List<TagGroupEntity> list) {
            super(context, list, 0);
            this.mSelectBgColor = com.cxincx.jz.core.util.c.h(context);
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
                    viewHolder.itemView.setBackgroundColor(0);
                }
                TagGroupEntity tagGroupEntity = (TagGroupEntity) getItem(i10);
                viewHolder.tvName.setText(tagGroupEntity.name);
                updateGroupCheckBox(viewHolder.ckb, tagGroupEntity);
            }
        }
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return i10 == 1 ? new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_type_manage_list_add_item2, viewGroup, false), i10, true) : new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_type_manage_type_list_item, viewGroup, false), i10, true);
        }
    }

    public static class ItemAdapter extends BaseManageChildAdapter<TagEntity, ViewHolder> {
        public ItemAdapter(Context context, List<TagEntity> list) {
            super(context, list, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            if (i11 == 0) {
                TagEntity tagEntity = (TagEntity) getItem(i10);
                viewHolder.tvName.setText(tagEntity.name);
                j.d(viewHolder.tvName, com.cxincx.jz.R.drawable.ic_sy_yyf, TagEntity.g(this.mContext, tagEntity.color));
                updateCheckBox(viewHolder.ckb, tagEntity);
                updateMoveIcon(viewHolder.imgMove);
            }
        }
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return i10 == 1 ? new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_type_manage_list_add_item2, viewGroup, false), i10, false) : new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_tag_list_item, viewGroup, false), i10, false);
        }
    }

    public static class ViewHolder extends FootRecyclerViewAdapter.FootViewHolder {
        public CheckBox ckb;
        public ImageView imgBg;
        public ImageView imgIcon;
        public ImageView imgMove;
        public boolean isGroup;
        public TextView tvName;

        public ViewHolder(@NonNull View view, int i10, boolean z4) {
            super(view, i10);
            this.isGroup = z4;
            this.tvName = (TextView) view.findViewById(com.cxincx.jz.R.id.tv_name);
            this.imgIcon = (ImageView) view.findViewById(com.cxincx.jz.R.id.img_icon);
            this.imgBg = (ImageView) view.findViewById(com.cxincx.jz.R.id.img_bg);
            this.ckb = (CheckBox) view.findViewById(com.cxincx.jz.R.id.ckb);
            this.imgMove = (ImageView) view.findViewById(com.cxincx.jz.R.id.img_move);
            if (i10 == 1) {
                if (!z4) {
                    this.tvName.setText(com.cxincx.jz.R.string.detail_tag_add);
                    return;
                }
                this.tvName.setText(com.cxincx.jz.R.string.detail_tag_group);
                j.k(f1.b.j(BaseApplication.f1092a, 4.0f), this.imgIcon);
            }
        }
    }

    public static Intent create(Context context, long j3, long j4) {
        Intent intentA = com.cxincx.jz.account.vm.e.a(context, TagManageActivity.class, BaseManageActivity.INIT_BOOK_ID, j3);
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
                strArr[i10] = ((TagGroupEntity) data.get(i10)).name;
            }
            com.cxincx.jz.widget.dialog.d.m(this, com.cxincx.jz.R.string.detail_tag_group_select, strArr, true, new com.cxincx.jz.setting.auto.accessibility.f(20, this, data, false));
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
        this.mEditGroupLauncher = registerForActivityResult(new BaseActivityResultCallback() { // from class: com.cxincx.jz.setting.tag.TagManageActivity.5
            /* JADX WARN: Multi-variable type inference failed */
            public void onActivityResult(int i10, Intent intent) {
                if (i10 != -1 || intent == null) {
                    return;
                }
                ((TagManageViewModel) TagManageActivity.this.getViewModel()).setInitTypeId(intent.getLongExtra("result", -1L));
                TagManageActivity.this.loadData();
            }
        });
        this.mEditChildLauncher = registerForActivityResult(new BaseActivityResultCallback() { // from class: com.cxincx.jz.setting.tag.TagManageActivity.6
            public void onActivityResult(int i10, Intent intent) {
                if (i10 == -1) {
                    TagManageActivity.this.loadData();
                }
            }
        });
    }
    public void initContentView() {
        DetailTagManageActivityBinding detailTagManageActivityBindingInflate = DetailTagManageActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailTagManageActivityBindingInflate;
        setContentView(detailTagManageActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.rvGroup);
        u2.b.b(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.rvItem);
    }
    public void initView(TagManageViewModel tagManageViewModel) {
        this.mBinding.tvEditTip.autoVisibility("show_tag_manage_tip");
        this.mBinding.rvGroup.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvGroup.setHasFixedSize(true);
        ((SimpleItemAnimator) this.mBinding.rvGroup.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvGroup.setLongPressDragEnabled(true, new h(this, 0));
        this.mBinding.rvItem.setLayoutManager(new LinearLayoutManager(this));
        ((SimpleItemAnimator) this.mBinding.rvItem.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvItem.setHasFixedSize(true);
        this.mBinding.rvItem.setLongPressDragEnabled(true, new h(this, 1));
        initBatchEditLayout(this.mBinding.layoutEdit, tagManageViewModel, new com.cxincx.jz.book.a(28, this));
        tagManageViewModel.getGroupLiveData().observe(this, new Observer<List<TagGroupEntity>>() { // from class: com.cxincx.jz.setting.tag.TagManageActivity.4
            public void onChanged(List<TagGroupEntity> list) {
                TagManageActivity.this.updateGroupView(list);
            }
        });
    }
    public TagManageViewModel initViewModel(Bundle bundle) {
        return (TagManageViewModel) new ViewModelProvider(this).get(TagManageViewModel.class);
    }
    public void showChildItemDetailActivity(TagEntity tagEntity) {
        DetailQueryModel detailQueryModel = new DetailQueryModel();
        detailQueryModel.f1544a = tagEntity.name;
        detailQueryModel.c = false;
        detailQueryModel.f1545b = com.cxincx.jz.R.string.chart_detail_empty_tip_tag;
        detailQueryModel.f1560t = tagEntity.id;
        detailQueryModel.F = true;
        DetailListActivity.start(getActivity(), detailQueryModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showChildItemEditActivity(TagEntity tagEntity) {
        Intent intentForEdit;
        if (tagEntity == null) {
            TagGroupEntity tagGroupEntity = (TagGroupEntity) this.mGroupAdapter.getCurrent();
            intentForEdit = TagEditActivity.getIntentForCreate(getActivity(), ((TagManageViewModel) getViewModel()).getBookId(), tagGroupEntity == null ? 0L : tagGroupEntity.id, getSearchText(), 0);
        } else {
            intentForEdit = TagEditActivity.getIntentForEdit(getActivity(), tagEntity.id, tagEntity.bookId);
        }
        this.mEditChildLauncher.launch(intentForEdit);
    }
    public void showDeleteChildDialog(TagEntity tagEntity) {
        showCommonDeleteChildDialog(tagEntity, getString(com.cxincx.jz.R.string.detail_tag), new com.cxincx.jz.setting.auto.accessibility.f(19, this, tagEntity, false));
    }
    public void showDeleteGroupDialog(TagGroupEntity tagGroupEntity) {
        MaterialAlertDialogBuilder materialAlertDialogBuilderA = com.cxincx.jz.widget.dialog.d.a(this);
        materialAlertDialogBuilderA.setTitle(com.cxincx.jz.R.string.action_delete);
        materialAlertDialogBuilderA.setMessage((CharSequence) getString(com.cxincx.jz.R.string.detail_tag_group_delete, tagGroupEntity.name));
        materialAlertDialogBuilderA.setPositiveButton(com.cxincx.jz.R.string.action_delete, (DialogInterface.OnClickListener) new g(this, tagGroupEntity));
        materialAlertDialogBuilderA.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilderA.show();
    }
    public void showGroupItemDetailActivity(TagGroupEntity tagGroupEntity) {
        DetailQueryModel detailQueryModel = new DetailQueryModel();
        detailQueryModel.f1544a = tagGroupEntity.name;
        detailQueryModel.c = false;
        detailQueryModel.f1545b = com.cxincx.jz.R.string.chart_detail_empty_tip_group;
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(TagEntity.class).l();
        queryBuilderL.equal(TagEntity_.isDelete, false);
        queryBuilderL.equal(TagEntity_.bookId, tagGroupEntity.bookId);
        queryBuilderL.equal(TagEntity_.groupId, tagGroupEntity.id);
        Query queryD = queryBuilderL.build();
        long[] jArrU = queryD.findIds(0L, 0L);
        queryD.close();
        detailQueryModel.f1561u = jArrU;
        detailQueryModel.F = true;
        DetailListActivity.start(getActivity(), detailQueryModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showGroupItemEditActivity(TagGroupEntity tagGroupEntity) {
        if (tagGroupEntity == null) {
            this.mEditGroupLauncher.launch(TagGroupEditActivity.getIntentForCreate(getActivity(), ((TagManageViewModel) getViewModel()).getBookId()));
        } else {
            this.mEditGroupLauncher.launch(TagGroupEditActivity.getIntentForEdit(getActivity(), tagGroupEntity.id, tagGroupEntity.bookId));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateChildView(List<TagEntity> list) {
        BaseObjectRecyclerViewAdapter baseObjectRecyclerViewAdapter = this.mAdapter;
        if (baseObjectRecyclerViewAdapter != null) {
            baseObjectRecyclerViewAdapter.updateData(list);
            return;
        }
        ItemAdapter itemAdapter = new ItemAdapter(this, list);
        this.mAdapter = itemAdapter;
        itemAdapter.setSelectSet(((TagManageViewModel) getViewModel()).getSelectSet().getValue());
        this.mAdapter.setSelectMode(((TagManageViewModel) getViewModel()).isBatchMode());
        this.mAdapter.setOnItemClickListener(new i(this, 1));
        this.mBinding.rvItem.setAdapter(this.mAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateGroupView(List<TagGroupEntity> list) {
        int currentGroupPosition = ((TagManageViewModel) getViewModel()).getCurrentGroupPosition();
        if (currentGroupPosition < 0 || currentGroupPosition >= list.size()) {
            currentGroupPosition = 0;
        }
        BaseManageGroupAdapter<TagGroupEntity, TagEntity, ?> baseManageGroupAdapter = this.mGroupAdapter;
        if (baseManageGroupAdapter == null) {
            GroupAdapter groupAdapter = new GroupAdapter(this, list);
            this.mGroupAdapter = groupAdapter;
            groupAdapter.setSelectSet(((TagManageViewModel) getViewModel()).getSelectSet().getValue());
            this.mGroupAdapter.setSelectMode(((TagManageViewModel) getViewModel()).isBatchMode());
            this.mGroupAdapter.setOnItemClickListener(new i(this, 0));
            this.mGroupAdapter.setSelectPosition(currentGroupPosition);
            this.mBinding.rvGroup.setAdapter(this.mGroupAdapter);
        } else {
            baseManageGroupAdapter.setSelectPosition(currentGroupPosition);
            this.mGroupAdapter.updateData(list);
        }
        if (list.size() <= 0) {
            updateChildView(null);
        } else {
            updateChildView(((TagManageViewModel) getViewModel()).getItemData(list.get(currentGroupPosition)));
        }
    }
}
