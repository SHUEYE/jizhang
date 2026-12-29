package com.cxincx.jz.detail.selector;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;
import com.cxincx.jz.databinding.DetailTagSelectDialogBinding;
import com.cxincx.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.entity.TagGroupEntity;
import com.cxincx.jz.setting.base.BaseManageActivity;
import com.cxincx.jz.setting.base.BaseManageGroupAdapter;
import com.cxincx.jz.setting.tag.TagEditActivity;
import com.cxincx.jz.setting.tag.TagGroupEditActivity;
import com.cxincx.jz.setting.tag.TagManageActivity;
import com.cxincx.jz.setting.tag.vm.TagManageViewModel;
import com.google.android.material.chip.Chip;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class TagSelectDialog extends BaseManageEntitySelectDialog<TagManageViewModel, TagGroupEntity, TagEntity> {
    public DetailTagSelectDialogBinding mBinding;
    public List<TagEntity> mInitTags;

    public TagSelectDialog(@NonNull Context context, Bundle bundle, com.cxincx.jz.detail.selector.base.e eVar) {
        super(context, bundle, eVar);
    }

    public void addChipView(TagEntity tagEntity) {
        Chip chip = (Chip) LayoutInflater.from(getContext()).inflate(com.cxincx.jz.R.layout.detail_tag_chip, (ViewGroup) this.mBinding.rvTag, false);
        chip.setText(tagEntity.name);
        chip.setTextColor(TagEntity.g(getContext(), tagEntity.color));
        chip.setOnClickListener(new c4.a(7, this, tagEntity));
        this.mBinding.rvTag.addView(chip);
    }

    public static TagSelectDialog showDialog(Context context, long j3, List<TagEntity> list, com.cxincx.jz.detail.selector.base.a aVar) {
        return showDialog(context, j3, list, aVar, null);
    }

    public static TagSelectDialog showDialog(Context context, long j3, List<TagEntity> list, com.cxincx.jz.detail.selector.base.a aVar, com.cxincx.jz.detail.selector.base.e eVar) {
        Bundle bundle = new Bundle();
        bundle.putLong(BaseManageActivity.INIT_BOOK_ID, j3);
        TagSelectDialog tagSelectDialog = new TagSelectDialog(context, bundle, eVar);
        tagSelectDialog.setListener2(aVar);
        if (list instanceof ToMany) {
            tagSelectDialog.setTags(new ArrayList(list));
        } else {
            tagSelectDialog.setTags(list);
        }
        tagSelectDialog.show();
        return tagSelectDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTagView(List<TagEntity> list) {
        this.mBinding.rvTag.removeAllViews();
        if (k0.a.B(list)) {
            this.mBinding.rvTag.setVisibility(8);
            this.mBinding.tvEmpty.setVisibility(0);
        } else {
            this.mBinding.tvEmpty.setVisibility(8);
            this.mBinding.rvTag.setVisibility(0);
            Iterator<TagEntity> it = list.iterator();
            while (it.hasNext()) {
                addChipView(it.next());
            }
        }
        this.mBinding.rvGroup.updateInterceptCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void dismiss() {
        super.dismiss();
        List<TagEntity> value = ((TagManageViewModel) getViewModel()).getTagList().getValue();
        if (k0.a.C(value)) {
            Collections.sort(value, new com.airbnb.lottie.parser.moshi.c(6));
        }
        this.mListener2.d(value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Intent getAddChildIntent() {
        TagGroupEntity tagGroupEntity = (TagGroupEntity) this.mGroupAdapter.getCurrent();
        return TagEditActivity.getIntentForCreate(getContext(), ((TagManageViewModel) getViewModel()).getBookId(), tagGroupEntity == null ? 0L : tagGroupEntity.id, getSearchText(), ((TagManageViewModel) getViewModel()).isSingleMode() ? 1 : 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Intent getAddGroupIntent() {
        return TagGroupEditActivity.getIntentForCreate(getContext(), ((TagManageViewModel) getViewModel()).getBookId());
    }
    public RecyclerView getChildView() {
        return this.mBinding.rvItem;
    }
    public int getDialogTitle() {
        return com.cxincx.jz.R.string.detail_filter_tag;
    }
    public RecyclerView getGroupView() {
        return this.mBinding.rvGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Intent getManageActivityIntent() {
        TagGroupEntity tagGroupEntity = (TagGroupEntity) this.mGroupAdapter.getCurrent();
        return TagManageActivity.create(getContext(), ((TagManageViewModel) getViewModel()).getBookId(), tagGroupEntity == null ? -1L : tagGroupEntity.id);
    }
    public View initDialogContentView(TagManageViewModel tagManageViewModel) {
        DetailTagSelectDialogBinding detailTagSelectDialogBindingInflate = DetailTagSelectDialogBinding.inflate(getLayoutInflater());
        this.mBinding = detailTagSelectDialogBindingInflate;
        detailTagSelectDialogBindingInflate.rvGroup.setLayoutManager(this, new LinearLayoutManager(getContext()), 56, isFromActivity());
        this.mBinding.rvGroup.setHasFixedSize(true);
        boolean z4 = false;
        ((SimpleItemAnimator) this.mBinding.rvGroup.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvGroup.setLongPressDragEnabled(true, new p(this, 0));
        this.mBinding.rvItem.setLayoutManager(new LinearLayoutManager(getContext()));
        ((SimpleItemAnimator) this.mBinding.rvItem.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvItem.setHasFixedSize(true);
        this.mBinding.rvItem.setLongPressDragEnabled(true, new p(this, 1));
        this.mBinding.rgType.addOnButtonCheckedListener(new com.cxincx.jz.chart.l(3, this));
        List<TagEntity> list = this.mInitTags;
        if ((list == null || list.size() < 2) && !AppConfigEntity.a("tag_multi", false)) {
            z4 = true;
        }
        tagManageViewModel.setSingleMode(z4);
        this.mBinding.rgType.check(tagManageViewModel.isSingleMode() ? com.cxincx.jz.R.id.rb_single : com.cxincx.jz.R.id.rb_many);
        tagManageViewModel.getGroupLiveData().observe(this, new Observer<List<TagGroupEntity>>() { // from class: com.cxincx.jz.detail.selector.TagSelectDialog.4
            public void onChanged(List<TagGroupEntity> list2) {
                TagSelectDialog.this.updateGroupView(list2);
            }
        });
        tagManageViewModel.getTagList().observe(this, new Observer<List<TagEntity>>() { // from class: com.cxincx.jz.detail.selector.TagSelectDialog.5
            public void onChanged(List<TagEntity> list2) {
                TagSelectDialog.this.updateTagView(list2);
            }
        });
        tagManageViewModel.getTagList().setValue(this.mInitTags);
        return this.mBinding.getRoot();
    }
    public TagManageViewModel initViewModel() {
        return new TagManageViewModel();
    }

    public void setTags(List<TagEntity> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.mInitTags = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateChildView(List<TagEntity> list) {
        BaseObjectRecyclerViewAdapter baseObjectRecyclerViewAdapter = this.mAdapter;
        if (baseObjectRecyclerViewAdapter != null) {
            baseObjectRecyclerViewAdapter.updateData(list);
            return;
        }
        TagManageActivity.ItemAdapter itemAdapter = new TagManageActivity.ItemAdapter(getContext(), list);
        this.mAdapter = itemAdapter;
        itemAdapter.setSelectSet(((TagManageViewModel) getViewModel()).getSelectSet().getValue());
        this.mAdapter.setSelectMode(((TagManageViewModel) getViewModel()).isBatchMode());
        this.mAdapter.setOnItemClickListener(new q(this, 1));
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
            TagManageActivity.GroupAdapter groupAdapter = new TagManageActivity.GroupAdapter(getContext(), list);
            this.mGroupAdapter = groupAdapter;
            groupAdapter.setSelectSet(((TagManageViewModel) getViewModel()).getSelectSet().getValue());
            this.mGroupAdapter.setSelectMode(((TagManageViewModel) getViewModel()).isBatchMode());
            this.mGroupAdapter.setOnItemClickListener(new q(this, 0));
            this.mGroupAdapter.setSelectPosition(currentGroupPosition);
            this.mBinding.rvGroup.setCurrentCount(list.size() + 1);
            this.mBinding.rvGroup.setAdapter(this.mGroupAdapter);
        } else {
            baseManageGroupAdapter.setSelectPosition(currentGroupPosition);
            this.mBinding.rvGroup.setCurrentCount(list.size() + 1);
            this.mGroupAdapter.updateData(list);
        }
        if (list.size() <= 0) {
            updateChildView(null);
        } else {
            updateChildView(((TagManageViewModel) getViewModel()).getItemData(list.get(currentGroupPosition)));
        }
    }
}
