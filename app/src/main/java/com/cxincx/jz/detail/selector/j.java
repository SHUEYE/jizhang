package com.cxincx.jz.detail.selector;

import android.app.Dialog;
import android.text.TextUtils;
import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.setting.member.vm.MemberManageViewModel;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public MemberSelectDialog _outer() { return this.c._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MemberSelectDialog.ViewHolder f1496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MemberEntity f1497b;
    public final /* synthetic */ MemberSelectDialog.ItemAdapter c;

    public j(MemberSelectDialog.ItemAdapter itemAdapter, MemberSelectDialog.ViewHolder viewHolder, MemberEntity memberEntity) {
        this.c = itemAdapter;
        this.f1496a = viewHolder;
        this.f1497b = memberEntity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Dialog dialog, TextInputLayout textInputLayout, String str) {
        if (!o1.a.f7875i) {
            textInputLayout.setError(((BaseObjectRecyclerViewAdapter) this.c).mContext.getString(com.cxincx.jz.R.string.vip_text_member_error));
            return;
        }
        if (TextUtils.isEmpty(str)) {
            textInputLayout.setError(((BaseObjectRecyclerViewAdapter) this.c).mContext.getString(com.cxincx.jz.R.string.common_error_amount_invalid));
            return;
        }
        this.f1496a.binding.tvAmount.setText(str);
        MemberEntity memberEntity = this.f1497b;
        memberEntity.isCustomAmount = true;
        memberEntity.amount = com.cxincx.jz.core.util.d.B(str);
        ((MemberManageViewModel) this.c._outer().getViewModel()).updateMemberAmount();
        this.c._outer().updateOnAmountChanged();
        dialog.dismiss();
    }
}
