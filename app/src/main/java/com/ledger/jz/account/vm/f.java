package com.ledger.jz.account.vm;

import android.content.Context;
import android.text.Editable;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.entity.DetailEntity;
import com.hjq.toast.Toaster;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1212b;
    public final Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f(int i10, Object obj, Object obj2, boolean z4) {
        this.f1211a = i10;
        this.d = obj;
        this.c = obj2;
        this.f1212b = z4;
    }

    public f(Context context, EditText editText, boolean z4) {
        this.f1211a = 2;
        this.c = context;
        this.d = editText;
        this.f1212b = z4;
    }
    public final void run() {
        boolean z4 = this.f1212b;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (this.f1211a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                List<DetailEntity> list = (List) obj;
                for (DetailEntity detailEntity : list) {
                    if ((z4 && !detailEntity.v()) || (!z4 && detailEntity.v())) {
                        detailEntity.getClass();
                        detailEntity.refundAccountId = z4 ? -100L : 0L;
                        arrayList.add(detailEntity);
                    }
                }
                if (k0.a.C(arrayList)) {
                    AccountDetailCheckViewModel accountDetailCheckViewModel = (AccountDetailCheckViewModel) obj2;
                    accountDetailCheckViewModel.mUse = true;
                    com.ledger.jz.core.db.h.n(DetailEntity.class).k(arrayList);
                    accountDetailCheckViewModel.mDetailList.postValue(list);
                    if (z4) {
                        Toaster.show((CharSequence) BaseApplication.f1092a.getString(com.ledger.jz.R.string.account_reconciliation_confirm_tip, Integer.valueOf(arrayList.size())));
                    } else {
                        Toaster.show((CharSequence) BaseApplication.f1092a.getString(com.ledger.jz.R.string.account_reconciliation_no_confirm_tip, Integer.valueOf(arrayList.size())));
                    }
                } else {
                    Toaster.show(com.ledger.jz.R.string.account_reconciliation_no_tip);
                }
                break;
            case 1:
                break;
            default:
                EditText editText = (EditText) obj2;
                try {
                    InputMethodManager inputMethodManager = (InputMethodManager) ((Context) obj).getSystemService("input_method");
                    if (inputMethodManager != null) {
                        inputMethodManager.showSoftInput(editText, 1);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                Editable text = editText.getText();
                if (text != null) {
                    try {
                        if (z4) {
                            editText.selectAll();
                        } else {
                            editText.setSelection(text.length());
                        }
                    } catch (Exception e5) {
                        e5.printStackTrace();
                        return;
                    }
                }
                break;
        }
    }
}
