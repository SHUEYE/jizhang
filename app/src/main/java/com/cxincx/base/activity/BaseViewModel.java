package com.cxincx.base.activity;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseViewModel extends ViewModel {
    public String getString(int i10) {
        return BaseApplication.f1092a.getString(i10);
    }

    public String getString(int i10, Object... objArr) {
        return BaseApplication.f1092a.getString(i10, objArr);
    }

    public String[] getStringArray(int i10) {
        return BaseApplication.f1092a.getResources().getStringArray(i10);
    }

    public abstract void loadData();

    public void onNoArguments() {
    }

    public void onRestoreInstanceState(@NonNull Bundle bundle) {
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
    }

    public void setArguments(@NonNull Bundle bundle) {
    }
}
