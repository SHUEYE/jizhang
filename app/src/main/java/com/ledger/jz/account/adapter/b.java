package com.ledger.jz.account.adapter;

import android.content.Context;
import android.text.Html;
import androidx.appcompat.app.f;
import com.bumptech.glide.manager.t;
import com.ledger.jz.base.adapter.XxGroupAdapter;
import com.ledger.jz.databinding.AccountManageListItemBinding;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.setting.cycle.m;
import java.util.Calendar;
import java.util.Date;
import o1.h;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AccountManageListItemBinding f1133b;
    public final boolean c = false;

    public b(Context context, AccountManageListItemBinding accountManageListItemBinding) {
        this.f1132a = context;
        this.f1133b = accountManageListItemBinding;
    }

    public b(Context context, AccountManageListItemBinding accountManageListItemBinding, int i10) {
        this.f1132a = context;
        this.f1133b = accountManageListItemBinding;
        accountManageListItemBinding.tvSubName.setVisibility(0);
        accountManageListItemBinding.layoutAmount.setVisibility(8);
    }

    public final void a(AccountEntity accountEntity, boolean z4, boolean z7, long j3, int i10, int i11) {
        String str;
        String string;
        AccountManageListItemBinding accountManageListItemBinding = this.f1133b;
        XxGroupAdapter.updateItemCardWithLine(accountManageListItemBinding.card, i10, i11);
        accountManageListItemBinding.tvName.setText(accountEntity.name);
        accountManageListItemBinding.tvRemark.setText(accountEntity.remark);
        com.ledger.jz.core.db.a.l(accountEntity, accountManageListItemBinding.imgIcon);
        boolean z10 = this.c;
        Context context = this.f1132a;
        if (z4) {
            if (z10) {
                accountManageListItemBinding.tvSubName.setVisibility(8);
            } else {
                accountManageListItemBinding.tvAmount.setText("");
            }
        } else if (z10) {
            accountManageListItemBinding.tvSubName.setVisibility(0);
            accountManageListItemBinding.tvSubName.setText(com.ledger.jz.utils.b.f(accountEntity.balanceCurrency, accountEntity.currency));
        } else {
            accountManageListItemBinding.tvAmount.setText(com.ledger.jz.utils.b.f(accountEntity.balanceCurrency, accountEntity.currency));
            if (accountEntity.isRecordNetAssets) {
                accountManageListItemBinding.tvAmount.setTextColor(com.ledger.jz.core.util.c.i(context));
            } else {
                accountManageListItemBinding.tvAmount.setTextColor(com.ledger.jz.core.util.c.f(context));
            }
        }
        accountManageListItemBinding.tvPayMask.setVisibility(8);
        accountManageListItemBinding.tvCreditFee.setVisibility(8);
        if (z10) {
            return;
        }
        if (z7) {
            accountManageListItemBinding.tvSubName.setVisibility(8);
            accountManageListItemBinding.tvAccount.setVisibility(8);
            return;
        }
        String strN = accountEntity.n(context, true, false);
        int i12 = accountEntity.type;
        if (i12 != 2) {
            if (z4 || i12 != 7) {
                accountManageListItemBinding.tvAccount.setVisibility(8);
            } else {
                accountManageListItemBinding.tvAccount.setVisibility(0);
                double d = accountEntity.balanceCurrency;
                if (d > 0.0d) {
                    accountManageListItemBinding.tvAccount.setText(context.getString(com.ledger.jz.R.string.account_borrow_need_income, com.ledger.jz.utils.b.f(d, accountEntity.currency)));
                } else if (d < 0.0d) {
                    accountManageListItemBinding.tvAccount.setText(context.getString(com.ledger.jz.R.string.account_borrow_need_speeding, com.ledger.jz.utils.b.f(-d, accountEntity.currency)));
                } else {
                    accountManageListItemBinding.tvAccount.setText(context.getString(com.ledger.jz.R.string.account_borrow_none));
                }
            }
            if (strN == null) {
                accountManageListItemBinding.tvSubName.setVisibility(8);
                return;
            } else {
                accountManageListItemBinding.tvSubName.setText(Html.fromHtml(strN));
                accountManageListItemBinding.tvSubName.setVisibility(0);
                return;
            }
        }
        if (z4) {
            accountManageListItemBinding.tvAccount.setVisibility(8);
        } else {
            double d7 = accountEntity.maxLimit + accountEntity.balanceCurrency;
            if (d7 >= 0.0d) {
                str = "可用 " + com.ledger.jz.utils.b.f(d7, accountEntity.currency);
            } else {
                str = "透支 " + com.ledger.jz.utils.b.f(-d7, accountEntity.currency);
            }
            accountManageListItemBinding.tvAccount.setVisibility(0);
            accountManageListItemBinding.tvAccount.setText(str);
        }
        t tVarG = accountEntity.g();
        Date date = null;
        if (tVarG.c) {
            if (com.ledger.jz.core.util.d.z(0.0d, accountEntity.sumRepayCurrency)) {
                date = ((Calendar) tVarG.f1029b).getTime();
                string = context.getString(com.ledger.jz.R.string.account_item_credit_replay2, h.q((Calendar) tVarG.f1029b), com.ledger.jz.utils.b.f(accountEntity.sumRepayCurrency, accountEntity.currency));
            } else {
                string = context.getString(com.ledger.jz.R.string.account_item_credit_replay);
            }
        } else if (!com.ledger.jz.core.util.d.z(0.0d, accountEntity.sumRepayCurrency) || accountEntity.repayMark >= accountEntity.p((Calendar) tVarG.d).getTimeInMillis()) {
            string = context.getString(com.ledger.jz.R.string.account_item_credit_billing, h.q((Calendar) tVarG.d));
        } else {
            date = new Date();
            string = context.getString(com.ledger.jz.R.string.account_item_credit_replay3, com.ledger.jz.utils.b.f(accountEntity.sumRepayCurrency, accountEntity.currency));
        }
        accountManageListItemBinding.tvSubName.setVisibility(0);
        if (accountEntity.id == j3) {
            accountManageListItemBinding.tvPayMask.setVisibility(0);
        }
        if (accountEntity.showCreditFeeMark) {
            accountManageListItemBinding.tvCreditFee.setVisibility(0);
        }
        StringBuilder sb = new StringBuilder();
        if (date != null && m.j(date, new Date()) == 1) {
            sb.append("<font color='");
            sb.append(com.ledger.jz.core.util.c.b(context));
            sb.append("'><b>");
            sb.append(string);
            sb.append("</b></font>");
        } else {
            sb.append(string);
        }
        String string2 = sb.toString();
        if (strN != null) {
            string2 = f.n(string2, "<br>", strN);
        }
        accountManageListItemBinding.tvSubName.setText(Html.fromHtml(string2));
    }
}
