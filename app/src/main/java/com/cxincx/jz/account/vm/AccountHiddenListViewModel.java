package com.cxincx.jz.account.vm;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AccountHiddenListViewModel extends AccountManageViewModel {
    public boolean isOnlyHidden = true;

    public String getSum(Context context, List<j> list) {
        int size;
        double d = 0.0d;
        if (k0.a.C(list)) {
            size = 0;
            for (j jVar : list) {
                d += jVar.f1227e;
                List list2 = jVar.f1093a;
                size += list2 != null ? list2.size() : 0;
            }
        } else {
            size = 0;
        }
        return context.getString(com.cxincx.jz.R.string.account_list_info, Integer.valueOf(size), com.cxincx.jz.utils.b.e(d));
    }

    public boolean isOnlyHidden() {
        return this.isOnlyHidden;
    }
    public void onNoArguments() {
        super.onNoArguments();
        this.mShowType = 3;
    }
    public void setArguments(@NonNull Bundle bundle) {
        super.setArguments(bundle);
        boolean z4 = bundle.getBoolean("init", true);
        this.isOnlyHidden = z4;
        if (z4) {
            this.mShowType = 3;
        }
    }
}
