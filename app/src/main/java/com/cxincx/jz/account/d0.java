package com.cxincx.jz.account;

import android.view.View;
import com.cxincx.jz.account.vm.AccountExpireNotifyViewModel;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountExpireNotifyActivity f1146b;

    public /* synthetic */ d0(AccountExpireNotifyActivity accountExpireNotifyActivity, int i10) {
        this.f1145a = i10;
        this.f1146b = accountExpireNotifyActivity;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.account.AccountExpireNotifyActivity.i(com.cxincx.jz.account.AccountExpireNotifyActivity):void */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v17, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v20, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v24, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v29, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v32, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v36, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v41, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v44, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1145a) {
            case 0:
                Calendar calendar = Calendar.getInstance();
                AccountExpireNotifyActivity accountExpireNotifyActivity = this.f1146b;
                if (((AccountExpireNotifyViewModel) accountExpireNotifyActivity.getViewModel()).getEntity().expireDate != null) {
                    calendar.setTime(((AccountExpireNotifyViewModel) accountExpireNotifyActivity.getViewModel()).getEntity().expireDate);
                }
                calendar.add(2, 1);
                ((AccountExpireNotifyViewModel) accountExpireNotifyActivity.getViewModel()).getEntity().expireDate = calendar.getTime();
                accountExpireNotifyActivity.updateTime();
                break;
            case 1:
                Calendar calendar2 = Calendar.getInstance();
                AccountExpireNotifyActivity accountExpireNotifyActivity2 = this.f1146b;
                if (((AccountExpireNotifyViewModel) accountExpireNotifyActivity2.getViewModel()).getEntity().expireDate != null) {
                    calendar2.setTime(((AccountExpireNotifyViewModel) accountExpireNotifyActivity2.getViewModel()).getEntity().expireDate);
                }
                calendar2.add(2, -1);
                ((AccountExpireNotifyViewModel) accountExpireNotifyActivity2.getViewModel()).getEntity().expireDate = calendar2.getTime();
                accountExpireNotifyActivity2.updateTime();
                break;
            case 2:
                Calendar calendar3 = Calendar.getInstance();
                AccountExpireNotifyActivity accountExpireNotifyActivity3 = this.f1146b;
                if (((AccountExpireNotifyViewModel) accountExpireNotifyActivity3.getViewModel()).getEntity().expireDate != null) {
                    calendar3.setTime(((AccountExpireNotifyViewModel) accountExpireNotifyActivity3.getViewModel()).getEntity().expireDate);
                }
                calendar3.add(1, 1);
                ((AccountExpireNotifyViewModel) accountExpireNotifyActivity3.getViewModel()).getEntity().expireDate = calendar3.getTime();
                accountExpireNotifyActivity3.updateTime();
                break;
            default:
                Calendar calendar4 = Calendar.getInstance();
                AccountExpireNotifyActivity accountExpireNotifyActivity4 = this.f1146b;
                if (((AccountExpireNotifyViewModel) accountExpireNotifyActivity4.getViewModel()).getEntity().expireDate != null) {
                    calendar4.setTime(((AccountExpireNotifyViewModel) accountExpireNotifyActivity4.getViewModel()).getEntity().expireDate);
                }
                calendar4.add(1, -1);
                ((AccountExpireNotifyViewModel) accountExpireNotifyActivity4.getViewModel()).getEntity().expireDate = calendar4.getTime();
                accountExpireNotifyActivity4.updateTime();
                break;
        }
    }
}
