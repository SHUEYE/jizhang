package com.cxincx.jz.account.adapter;

import android.content.Context;
import androidx.appcompat.app.f;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.account.vm.j;
import com.cxincx.jz.base.adapter.XxGroupAdapter;
import com.cxincx.jz.databinding.AccountListGroupBinding;
import com.cxincx.jz.widget.AmountTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccountListGroupBinding f1130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f1131b;
    public final boolean c;

    public a(Context context, AccountListGroupBinding accountListGroupBinding, boolean z4) {
        this.f1130a = accountListGroupBinding;
        this.f1131b = context;
        this.c = z4;
        if (z4) {
            return;
        }
        accountListGroupBinding.imgArrow.setVisibility(8);
        accountListGroupBinding.tvAmount.setTextColor(com.cxincx.jz.core.util.c.j(accountListGroupBinding.getRoot().getContext()));
        AmountTextView amountTextView = accountListGroupBinding.tvAmount;
        amountTextView.setPadding(amountTextView.getPaddingLeft(), amountTextView.getPaddingTop(), f1.b.j(BaseApplication.f1092a, 8.0f), amountTextView.getPaddingBottom());
        XxGroupAdapter.updateGroupCardWithLine(accountListGroupBinding.card, true);
    }

    public final void a(j jVar, int i10, boolean z4) {
        AccountListGroupBinding accountListGroupBinding = this.f1130a;
        accountListGroupBinding.tvName.setText(jVar.c);
        if (z4) {
            accountListGroupBinding.tvAmount.setText("");
        } else {
            accountListGroupBinding.tvAmount.setText(com.cxincx.jz.utils.b.e(jVar.f1227e));
        }
        if (this.c) {
            AmountTextView amountTextView = accountListGroupBinding.tvAmount;
            boolean z7 = jVar.f1094b;
            Context context = this.f1131b;
            amountTextView.setTextColor(z7 ? com.cxincx.jz.core.util.c.j(context) : com.cxincx.jz.core.util.c.i(context));
            accountListGroupBinding.tvCount.setText(jVar.f1094b ? "" : f.h(i10, "(", ")"));
            accountListGroupBinding.imgArrow.setImageResource(jVar.f1094b ? com.cxincx.jz.R.drawable.ic_group_arrow_bottom : com.cxincx.jz.R.drawable.ic_group_arrow_right);
            XxGroupAdapter.updateGroupCardWithLine(accountListGroupBinding.card, jVar.f1094b);
        }
    }
}
