package com.ledger.jz.account.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.ledger.base.adapter.BaseExpandableAdapter;
import com.ledger.base.adapter.SortExpandableAdapter;
import com.ledger.base.adapter.n;
import com.ledger.jz.account.vm.j;
import com.ledger.jz.databinding.AccountListGroupBinding;
import com.ledger.jz.databinding.AccountManageListItemBinding;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AppConfigEntity;
import com.hjq.toast.Toaster;
import com.yanzhenjie.recyclerview.ExpandableAdapter;
import f6.e;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AccountExpandListAdapter extends SortExpandableAdapter<j, AccountEntity> {
    public boolean inDialog;
    public boolean isHideAmount;
    public boolean isShowGroupAmount;
    public long mMaskId;

    public static class GroupViewHolder extends ExpandableAdapter.ExpandableViewHolder {
        public AccountListGroupBinding mBinding;
        public a mHelper;

        public GroupViewHolder(@NonNull View view, ExpandableAdapter<?> expandableAdapter, boolean z4, boolean z7) {
            super(view, expandableAdapter);
            AccountListGroupBinding accountListGroupBindingBind = AccountListGroupBinding.bind(view);
            this.mBinding = accountListGroupBindingBind;
            accountListGroupBindingBind.tvAmount.setVisibility(z4 ? 0 : 8);
            this.mHelper = new a(view.getContext(), this.mBinding, true);
            if (z7) {
                this.mBinding.card.setCardBackgroundColor(e.b(view.getContext(), a6.c.colorSurfaceContainer, ViewCompat.MEASURED_STATE_MASK));
            }
        }
    }

    public class ItemViewHolder extends ExpandableAdapter.ExpandableViewHolder {
        AccountManageListItemBinding mBinding;
        b mHelper;

        public ItemViewHolder(View view, ExpandableAdapter<?> expandableAdapter) {
            super(view, expandableAdapter);
            this.mBinding = AccountManageListItemBinding.bind(view);
            this.mHelper = new b(((BaseExpandableAdapter) AccountExpandListAdapter.this).mContext, this.mBinding);
            if (AccountExpandListAdapter.this.inDialog) {
                this.mBinding.card.setCardBackgroundColor(e.b(view.getContext(), a6.c.colorSurfaceContainer, ViewCompat.MEASURED_STATE_MASK));
            }
        }
    }

    public AccountExpandListAdapter(Context context, List<j> list, n nVar) {
        super(context, list, nVar);
        this.isHideAmount = false;
        this.isShowGroupAmount = false;
        this.mMaskId = -1L;
        this.inDialog = false;
    }
    public void bindChildHolder(@NonNull ExpandableAdapter.ExpandableViewHolder viewHolder, int i10, int i11) {
        List list = ((j) this.mGroupList.get(i10)).f1093a;
        ((ItemViewHolder) viewHolder).mHelper.a((AccountEntity) list.get(i11), this.isHideAmount, false, this.mMaskId, list.size(), i11);
    }
    public void bindParentHolder(@NonNull ExpandableAdapter.ExpandableViewHolder viewHolder, int i10) {
        ((GroupViewHolder) viewHolder).mHelper.a((j) this.mGroupList.get(i10), childItemCount(i10), this.isHideAmount);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: GroupModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean canDragSort(int i10) {
        int parentItemPosition;
        j jVar;
        if (com.ledger.jz.core.state.d.s().accountSort != 0) {
            Toaster.show(com.ledger.jz.R.string.account_sort_manage_tip);
            return false;
        }
        if (getGroupList() == null || (parentItemPosition = getParentItemPosition(i10)) < 0 || parentItemPosition >= getGroupList().size() || (jVar = (j) getGroup(parentItemPosition)) == null || !"信用账户".equals(jVar.c)) {
            return true;
        }
        if (o1.a.f7875i && AppConfigEntity.a("credit_sort_auto", false)) {
            Toaster.show(com.ledger.jz.R.string.account_sort_manage_tip_credit);
            return false;
        }
        if (!AppConfigEntity.a("credit_sort_auto_amount", false)) {
            return true;
        }
        Toaster.show(com.ledger.jz.R.string.account_sort_manage_tip_credit2);
        return false;
    }
    @SuppressLint({"ClickableViewAccessibility"})
    public ExpandableAdapter.ExpandableViewHolder createChildHolder2(@NonNull ViewGroup viewGroup, int i10) {
        return new ItemViewHolder(this.mInflater.inflate(com.ledger.jz.R.layout.account_manage_list_item, viewGroup, false), this);
    }
    public ExpandableAdapter.ExpandableViewHolder createParentHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new GroupViewHolder(this.mInflater.inflate(com.ledger.jz.R.layout.account_list_group, viewGroup, false), this, this.isShowGroupAmount, this.inDialog);
    }

    public void setHideAmount(boolean z4) {
        this.isHideAmount = z4;
    }

    public void setInDialog(boolean z4) {
        this.inDialog = z4;
    }

    public void setMaskId(long j3) {
        this.mMaskId = j3;
    }

    public void setShowGroupAmount(boolean z4) {
        this.isShowGroupAmount = z4;
    }
}
