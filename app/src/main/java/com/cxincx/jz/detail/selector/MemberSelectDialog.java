package com.cxincx.jz.detail.selector;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;
import com.cxincx.base.adapter.FootRecyclerViewAdapter;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.databinding.DetailMemberListItemBinding;
import com.cxincx.jz.databinding.DetailMemberSelectDialogBinding;
import com.cxincx.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.cxincx.jz.detail.selector.base.BaseSelectDialog;
import com.cxincx.jz.entity.MemberAmountEntity$Item;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.setting.base.BaseManageActivity;
import com.cxincx.jz.setting.base.BaseManageChildAdapter;
import com.cxincx.jz.setting.member.MemberEditActivity;
import com.cxincx.jz.setting.member.MemberManageActivity;
import com.cxincx.jz.setting.member.vm.MemberManageViewModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public class MemberSelectDialog extends BaseManageEntitySelectDialog<MemberManageViewModel, com.cxincx.jz.setting.base.i, MemberEntity> {
    public DetailMemberSelectDialogBinding mBinding;
    public com.cxincx.jz.detail.selector.base.a mCallback;

    public class ItemAdapter extends BaseManageChildAdapter<MemberEntity, ViewHolder> {
        public MemberSelectDialog _outer() { return MemberSelectDialog.this; }
        public ItemAdapter(Context context, List<MemberEntity> list) {
            super(context, list, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void editAmountInApp(ViewHolder viewHolder, MemberEntity memberEntity) {
            o1.a.w((XXBaseActivity) MemberSelectDialog.this.getRealContext(), 33, new m(this, viewHolder, memberEntity), null, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void editAmountInAuto(ViewHolder viewHolder, MemberEntity memberEntity) {
            Context context = this.mContext;
            int i10 = com.cxincx.jz.R.string.vip_text_member_title;
            double dB = com.cxincx.jz.core.util.d.B(viewHolder.binding.tvAmount.getText().toString());
            int i11 = com.cxincx.jz.R.string.common_error_amount_invalid;
            j jVar = new j(this, viewHolder, memberEntity);
            View viewInflate = LayoutInflater.from(context).inflate(com.cxincx.jz.R.layout.widget_edit_amount_dialog, (ViewGroup) null);
            TextInputEditText textInputEditText = (TextInputEditText) viewInflate.findViewById(com.cxincx.jz.R.id.edt);
            TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(com.cxincx.jz.R.id.layout);
            if (dB != 0.0d) {
                textInputEditText.setText(com.cxincx.jz.utils.b.i(dB));
                textInputEditText.setSelection(textInputEditText.getText().length());
            }
            textInputEditText.setHint(i11);
            textInputEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
            textInputEditText.setSelectAllOnFocus(true);
            z.p(textInputEditText, context, 200, false);
            MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
            materialAlertDialogBuilder.setTitle(i10);
            materialAlertDialogBuilder.setView(viewInflate);
            materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.action_confirm, (DialogInterface.OnClickListener) null);
            materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
            materialAlertDialogBuilder.setCancelable(true);
            AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
            k0.a.F(alertDialogCreate);
            alertDialogCreate.getButton(-1).setOnClickListener(new com.cxincx.jz.setting.auto.b(jVar, alertDialogCreate, textInputEditText, textInputLayout));
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Multi-variable search result rejected for r0v9, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: Type */
        /* JADX DEBUG: Multi-variable search result rejected for r7v13, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r7v19, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r7v7, resolved type: ViewModel */
        /* JADX WARN: Multi-variable type inference failed */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            if (i11 == 0) {
                MemberEntity memberEntity = (MemberEntity) getItem(i10);
                viewHolder.binding.tvName.setText(memberEntity.name);
                viewHolder.binding.tvDefault.setVisibility((memberEntity.isDefault && ((MemberManageViewModel) MemberSelectDialog.this.getViewModel()).isSingleMode()) ? 0 : 8);
                com.cxincx.jz.utils.b.p(viewHolder.binding.img, memberEntity.icon);
                if (((MemberManageViewModel) MemberSelectDialog.this.getViewModel()).isSingleMode()) {
                    viewHolder.binding.ckb.setVisibility(8);
                    viewHolder.binding.layoutAmount.setOnClickListener(null);
                    viewHolder.binding.layoutAmount.setVisibility(8);
                    return;
                }
                viewHolder.binding.ckb.setVisibility(0);
                if (!((MemberManageViewModel) MemberSelectDialog.this.getViewModel()).isSelectedForAmount(memberEntity)) {
                    viewHolder.binding.ckb.setChecked(false);
                    viewHolder.binding.layoutAmount.setVisibility(8);
                    viewHolder.binding.layoutAmount.setOnClickListener(null);
                    return;
                }
                viewHolder.binding.ckb.setChecked(true);
                if (!((MemberManageViewModel) MemberSelectDialog.this.getViewModel()).isFromApp() && ((BaseSelectDialog) MemberSelectDialog.this).mAutoWidgetCallback == null) {
                    viewHolder.binding.layoutAmount.setVisibility(8);
                    viewHolder.binding.layoutAmount.setOnClickListener(null);
                } else {
                    viewHolder.binding.layoutAmount.setVisibility(0);
                    viewHolder.binding.layoutAmount.setOnClickListener(new i(this, viewHolder, memberEntity));
                    viewHolder.binding.tvAmount.setText(com.cxincx.jz.utils.b.a(memberEntity.amount));
                }
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return i10 == 1 ? new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_type_manage_list_add_item, viewGroup, false), i10) : new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_member_list_item, viewGroup, false), i10);
        }
    }

    public static class ViewHolder extends FootRecyclerViewAdapter.FootViewHolder {
        public DetailMemberListItemBinding binding;

        public ViewHolder(@NonNull View view, int i10) {
            super(view, i10);
            if (i10 == 0) {
                this.binding = DetailMemberListItemBinding.bind(view);
            } else {
                ((TextView) view.findViewById(com.cxincx.jz.R.id.tv_name)).setText(com.cxincx.jz.R.string.detail_member_add_item);
            }
        }
    }

    public MemberSelectDialog(@NonNull Context context, Bundle bundle, com.cxincx.jz.detail.selector.base.e eVar) {
        super(context, bundle, eVar);
    }

    public static MemberSelectDialog showDialog(Context context, long j3, double d, List<MemberEntity> list, com.cxincx.jz.detail.selector.base.a aVar, com.cxincx.jz.detail.selector.base.e eVar) {
        Bundle bundle = new Bundle();
        bundle.putLong(BaseManageActivity.INIT_BOOK_ID, j3);
        bundle.putBoolean("init", false);
        if (list != null) {
            ArrayList<MemberAmountEntity$Item> arrayList = new ArrayList<>(list.size());
            for (MemberEntity memberEntity : list) {
                MemberAmountEntity$Item memberAmountEntity$Item = new MemberAmountEntity$Item();
                memberAmountEntity$Item.memberId = memberEntity.id;
                memberAmountEntity$Item.amount = memberEntity.amount;
                memberAmountEntity$Item.custom = memberEntity.isCustomAmount;
                arrayList.add(memberAmountEntity$Item);
            }
            bundle.putParcelableArrayList("init2", arrayList);
        }
        bundle.putBoolean("init3", false);
        bundle.putDouble("init4", d);
        MemberSelectDialog memberSelectDialog = new MemberSelectDialog(context, bundle, eVar);
        memberSelectDialog.setCallback(aVar);
        memberSelectDialog.show();
        return memberSelectDialog;
    }

    public static MemberSelectDialog showDialog(Context context, long j3, List<MemberEntity> list, com.cxincx.jz.detail.selector.base.a aVar) {
        return showDialog(context, j3, 0.0d, list, aVar, null);
    }

    public static MemberSelectDialog showDialog(XXBaseActivity<?> xXBaseActivity, ArrayList<MemberAmountEntity$Item> arrayList, double d, long j3, com.cxincx.jz.detail.selector.base.a aVar) {
        Bundle bundle = new Bundle();
        bundle.putLong(BaseManageActivity.INIT_BOOK_ID, j3);
        bundle.putBoolean("init", false);
        bundle.putParcelableArrayList("init2", arrayList);
        bundle.putBoolean("init3", true);
        bundle.putDouble("init4", d);
        MemberSelectDialog memberSelectDialog = new MemberSelectDialog(xXBaseActivity, bundle, null);
        memberSelectDialog.setCallback(aVar);
        memberSelectDialog.show();
        return memberSelectDialog;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateOnAmountChanged() {
        this.mBinding.tvAmount.setText(com.cxincx.jz.utils.b.e(((MemberManageViewModel) getViewModel()).getDisplaySumAmount()));
        BaseObjectRecyclerViewAdapter baseObjectRecyclerViewAdapter = this.mAdapter;
        if (baseObjectRecyclerViewAdapter != null) {
            baseObjectRecyclerViewAdapter.notifyDataSetChanged();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void dismiss() {
        if (((MemberManageViewModel) getViewModel()).isSingleMode()) {
            super.dismiss();
            return;
        }
        ArrayList<MemberAmountEntity$Item> selectedItems = ((MemberManageViewModel) getViewModel()).getSelectedItems();
        if (!k0.a.B(selectedItems)) {
            this.mCallback.d(selectedItems);
        }
        super.dismiss();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public Intent getAddChildIntent() {
        return MemberEditActivity.getIntentForCreate(getContext(), ((MemberManageViewModel) getViewModel()).getBookId(), getSearchText(), ((MemberManageViewModel) getViewModel()).isSingleMode() ? 1 : 2);
    }
    public Intent getAddGroupIntent() {
        return null;
    }
    public RecyclerView getChildView() {
        return this.mBinding.rvList;
    }
    public int getDialogTitle() {
        return com.cxincx.jz.R.string.detail_filter_member;
    }
    public RecyclerView getGroupView() {
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public Intent getManageActivityIntent() {
        return MemberManageActivity.create(getContext(), ((MemberManageViewModel) getViewModel()).getBookId());
    }

    /* JADX DEBUG: Method merged with bridge method: initDialogContentView(Lcom/cxincx/base/activity/BaseViewModel;)Landroid/view/View; */
    public View initDialogContentView(MemberManageViewModel memberManageViewModel) {
        this.mBinding = DetailMemberSelectDialogBinding.inflate(getLayoutInflater());
        if (memberManageViewModel.isFromApp() || this.mAutoWidgetCallback != null) {
            this.mBinding.tvAmount.setText(com.cxincx.jz.utils.b.e(memberManageViewModel.getDisplaySumAmount()));
        } else {
            this.mBinding.tvAmount.setVisibility(8);
            this.mBinding.tvAmountTitle.setVisibility(8);
        }
        this.mBinding.rgType.addOnButtonCheckedListener(new com.cxincx.jz.chart.l(2, this));
        this.mBinding.rgType.check(memberManageViewModel.isSingleMode() ? com.cxincx.jz.R.id.rb_single : com.cxincx.jz.R.id.rb_many);
        this.mBinding.ckbAll.setOnCheckedChangeListener(new h(0, this));
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(getContext()));
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.setLongPressDragEnabled(true, new g(1, this));
        memberManageViewModel.getChildLiveData().observe(this, new Observer<List<MemberEntity>>() { // from class: com.cxincx.jz.detail.selector.MemberSelectDialog.4
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<MemberEntity> list) {
                MemberSelectDialog.this.updateChildView(list);
            }
        });
        return this.mBinding.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/cxincx/base/activity/BaseViewModel; */
    public MemberManageViewModel initViewModel() {
        return new MemberManageViewModel();
    }

    public void setCallback(com.cxincx.jz.detail.selector.base.a aVar) {
        this.mCallback = aVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void updateChildView(List<MemberEntity> list) {
        BaseManageChildAdapter<MemberEntity, ?> baseManageChildAdapter = this.mAdapter;
        if (baseManageChildAdapter != null) {
            baseManageChildAdapter.updateData(list);
            return;
        }
        ItemAdapter itemAdapter = new ItemAdapter(getContext(), list);
        this.mAdapter = itemAdapter;
        itemAdapter.setOnItemClickListener(new a2.a(13, this));
        this.mBinding.rvList.setAdapter(this.mAdapter);
    }
    public void updateGroupView(List<com.cxincx.jz.setting.base.i> list) {
    }
}
