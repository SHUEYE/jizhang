package com.ledger.jz.setting.member;

import android.content.Context;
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
import com.ledger.base.activity.BaseActivityResultCallback;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.base.adapter.FootRecyclerViewAdapter;
import com.ledger.jz.account.vm.e;
import com.ledger.jz.databinding.DetailMemberActivityBinding;
import com.ledger.jz.databinding.DetailMemberListItemEditBinding;
import com.ledger.jz.detail.DetailListActivity;
import com.ledger.jz.detail.selector.g;
import com.ledger.jz.detail.vm.DetailQueryModel;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.setting.base.BaseManageActivity;
import com.ledger.jz.setting.base.BaseManageChildAdapter;
import com.ledger.jz.setting.base.i;
import com.ledger.jz.setting.export.p;
import com.ledger.jz.setting.member.vm.MemberManageViewModel;
import com.ledger.jz.widget.dialog.d;
import com.hjq.toast.Toaster;
import java.util.List;

/* loaded from: classes3.dex */
public class MemberManageActivity extends BaseManageActivity<MemberManageViewModel, i, MemberEntity> {
    public DetailMemberActivityBinding mBinding;
    public ActivityResultLauncher<Intent> mEditLauncher;

    public static class ItemAdapter extends BaseManageChildAdapter<MemberEntity, ViewHolder> {
        public ItemAdapter(Context context, List<MemberEntity> list) {
            super(context, list, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            if (i11 == 0) {
                MemberEntity memberEntity = (MemberEntity) getItem(i10);
                viewHolder.binding.tvName.setText(memberEntity.name);
                viewHolder.binding.tvDefault.setVisibility(memberEntity.isDefault ? 0 : 8);
                com.ledger.jz.utils.b.p(viewHolder.binding.img, memberEntity.icon);
                updateCheckBox(viewHolder.binding.ckb, memberEntity);
                updateMoveIcon(viewHolder.binding.imgMove);
            }
        }
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return i10 == 1 ? new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detail_type_manage_list_add_item, viewGroup, false), i10) : new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detail_member_list_item_edit, viewGroup, false), i10);
        }
    }

    public static class ViewHolder extends FootRecyclerViewAdapter.FootViewHolder {
        public DetailMemberListItemEditBinding binding;

        public ViewHolder(@NonNull View view, int i10) {
            super(view, i10);
            if (i10 != 0) {
                ((TextView) view.findViewById(com.ledger.jz.R.id.tv_name)).setText(com.ledger.jz.R.string.detail_member_add_item);
                return;
            }
            DetailMemberListItemEditBinding detailMemberListItemEditBindingBind = DetailMemberListItemEditBinding.bind(view);
            this.binding = detailMemberListItemEditBindingBind;
            detailMemberListItemEditBindingBind.ckb.setVisibility(8);
        }
    }

    public static Intent create(Context context, long j3) {
        return e.a(context, MemberManageActivity.class, BaseManageActivity.INIT_BOOK_ID, j3);
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public RecyclerView getChildView() {
        return this.mBinding.rvList;
    }
    public RecyclerView getGroupView() {
        return null;
    }
    public void initActivityResultCallback() {
        super.initActivityResultCallback();
        this.mEditLauncher = registerForActivityResult(new BaseActivityResultCallback() { // from class: com.ledger.jz.setting.member.MemberManageActivity.3
            public void onActivityResult(int i10, Intent intent) {
                if (i10 == -1) {
                    MemberManageActivity.this.loadData();
                }
            }
        });
    }
    public void initContentView() {
        DetailMemberActivityBinding detailMemberActivityBindingInflate = DetailMemberActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailMemberActivityBindingInflate;
        setContentView(detailMemberActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(0, this.mBinding.rvList);
    }
    public void initView(MemberManageViewModel memberManageViewModel) {
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.setLongPressDragEnabled(true, new g(3, this));
        initBatchEditLayout(this.mBinding.layoutEdit, memberManageViewModel);
        memberManageViewModel.getChildLiveData().observe(this, new Observer<List<MemberEntity>>() { // from class: com.ledger.jz.setting.member.MemberManageActivity.2
            public void onChanged(List<MemberEntity> list) {
                MemberManageActivity.this.updateChildView(list);
            }
        });
    }
    public MemberManageViewModel initViewModel(Bundle bundle) {
        return (MemberManageViewModel) new ViewModelProvider(this).get(MemberManageViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showChildItemActionDialog(MemberEntity memberEntity) {
        if (((MemberManageViewModel) getViewModel()).isMoveMode()) {
            super.showChildItemActionDialog(memberEntity);
        } else {
            d.n(this, memberEntity.name, com.ledger.jz.R.array.detail_member_action, new b(this, memberEntity, 0));
        }
    }
    public void showChildItemDetailActivity(MemberEntity memberEntity) {
        DetailQueryModel detailQueryModel = new DetailQueryModel();
        detailQueryModel.f1544a = memberEntity.name;
        detailQueryModel.c = false;
        detailQueryModel.f1545b = com.ledger.jz.R.string.chart_detail_empty_tip_member;
        detailQueryModel.f1556p = memberEntity.id;
        detailQueryModel.f1555o = new int[]{0, 1};
        detailQueryModel.F = true;
        DetailListActivity.start(getActivity(), detailQueryModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showChildItemEditActivity(MemberEntity memberEntity) {
        this.mEditLauncher.launch(memberEntity == null ? MemberEditActivity.getIntentForCreate(getActivity(), ((MemberManageViewModel) getViewModel()).getBookId(), getSearchText(), 0) : MemberEditActivity.getIntentForEdit(getActivity(), memberEntity.id, memberEntity.bookId));
    }
    public void showDeleteChildDialog(MemberEntity memberEntity) {
        if (memberEntity.isDefault) {
            Toaster.show(com.ledger.jz.R.string.detail_member_delete_not_allow);
        } else {
            showCommonDeleteChildDialog(memberEntity, getString(com.ledger.jz.R.string.detail_filter_member), new b(this, memberEntity, 1));
        }
    }
    public void showDeleteGroupDialog(i iVar) {
    }
    public void showGroupItemDetailActivity(i iVar) {
    }
    public void showGroupItemEditActivity(i iVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateChildView(List<MemberEntity> list) {
        BaseObjectRecyclerViewAdapter baseObjectRecyclerViewAdapter = this.mAdapter;
        if (baseObjectRecyclerViewAdapter != null) {
            baseObjectRecyclerViewAdapter.updateData(list);
            return;
        }
        ItemAdapter itemAdapter = new ItemAdapter(this, list);
        this.mAdapter = itemAdapter;
        itemAdapter.setSelectSet(((MemberManageViewModel) getViewModel()).getSelectSet().getValue());
        this.mAdapter.setSelectMode(((MemberManageViewModel) getViewModel()).isBatchMode());
        this.mAdapter.setOnItemClickListener(new p(1, this));
        this.mBinding.rvList.setAdapter(this.mAdapter);
    }
    public void updateGroupView(List<i> list) {
    }
}
