package com.cxincx.jz.main.budget;

import android.widget.CompoundButton;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.main.budget.vm.BudgetEditViewModel;
import com.cxincx.jz.setting.SettingNotifyActivity;
import com.cxincx.jz.setting.currency.CurrencyEditActivity;
import com.cxincx.jz.setting.currency.vm.CurrencyEditViewModel;
import com.cxincx.jz.setting.e1;
import com.cxincx.jz.setting.push.worker.CreateWorker;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1980b;
    public final /* synthetic */ XxSettingActivity c;

    public /* synthetic */ g(XxSettingActivity xxSettingActivity, Object obj, int i10) {
        this.f1979a = i10;
        this.c = xxSettingActivity;
        this.f1980b = obj;
    }
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        switch (this.f1979a) {
            case 0:
                ((BudgetEditViewModel) this.f1980b).getEntity().isCarryOver = z4;
                ((BudgetEditActivity) this.c).updateCarryOver();
                break;
            case 1:
                if (!z4) {
                    AppConfigEntity.d(Boolean.FALSE, "notify_create");
                    CreateWorker.cancelRequest();
                } else {
                    o1.a.w(((SettingNotifyActivity) this.c).getActivity(), 18, new e1(this, 0), new e1(this, 1), true);
                }
                break;
            default:
                CurrencyEditViewModel currencyEditViewModel = (CurrencyEditViewModel) this.f1980b;
                currencyEditViewModel.getEntity().auto = z4;
                CurrencyEditActivity currencyEditActivity = (CurrencyEditActivity) this.c;
                currencyEditActivity.mBinding.edtRateLayout.setEnabled(!z4);
                if (z4) {
                    currencyEditActivity.mBinding.edtRate.setText(String.valueOf(currencyEditViewModel.getNetRate()));
                }
                break;
        }
    }
}
