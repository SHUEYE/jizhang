package com.cxincx.jz.account.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.cxincx.jz.entity.AppConfigEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AccountSelectViewModel extends AccountManageViewModel {
    public static final String KEY_SHOW_AMOUNT = "account_select_show_amount";
    public int mCurrentGroupPosition = 0;
    public boolean mShowAmount;

    public int getAccountStyle() {
        int i10 = this.mShowType;
        if (i10 == 1 || i10 == 4) {
            return 0;
        }
        return com.cxincx.jz.core.state.d.s().accountStyle;
    }

    public int getCurrentGroupPosition() {
        return this.mCurrentGroupPosition;
    }

    public void initCurrentGroupPosition(List<j> list) {
        if (k0.a.C(list)) {
            long jO = com.cxincx.jz.core.state.d.o("last_account_group", -100L);
            if (jO != -100) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (list.get(i10).a() == jO) {
                        this.mCurrentGroupPosition = i10;
                        return;
                    }
                }
            }
        }
    }

    public boolean isShowAmount() {
        return this.mShowAmount;
    }
    public void setArguments(@NonNull Bundle bundle) {
        super.setArguments(bundle);
        this.mShowAmount = AppConfigEntity.a(KEY_SHOW_AMOUNT, true);
    }

    public void setCurrentGroupPosition(int i10, j jVar) {
        this.mCurrentGroupPosition = i10;
        com.cxincx.jz.core.state.d.A(Long.valueOf(jVar.a()), "last_account_group");
    }
    public void setShowAmount(boolean z4) {
        this.mShowAmount = z4;
        AppConfigEntity.d(Boolean.valueOf(z4), KEY_SHOW_AMOUNT);
    }
}
