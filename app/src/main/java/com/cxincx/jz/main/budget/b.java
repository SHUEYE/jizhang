package com.cxincx.jz.main.budget;

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import com.cxincx.jz.detail.DetailCreateActivity;
import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.setting.auto.f0;
import com.cxincx.jz.setting.auto.s;
import com.cxincx.jz.setting.auto.service.AutoService;
import com.cxincx.jz.setting.export.o;
import com.cxincx.jz.widget.BudgetProgressBar;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.navigation.NavigationBarItemView;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1970b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(int i10, int i11, Object obj) {
        this.f1969a = i11;
        this.c = obj;
        this.f1970b = i10;
    }

    public b(int i10, LinkedBlockingQueue linkedBlockingQueue) {
        this.f1969a = 7;
        this.f1970b = i10;
        this.c = linkedBlockingQueue;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.auto.SmsActivity.i(com.cxincx.jz.setting.auto.SmsActivity, int):void */
    public final void run() {
        Runnable runnable;
        switch (this.f1969a) {
            case 0:
                int i10 = this.f1970b;
                BudgetActivity budgetActivity = (BudgetActivity) this.c;
                budgetActivity.startActivity(BudgetEditActivity.create(budgetActivity, -1L, i10));
                break;
            case 1:
                AutoWidget autoWidget = (AutoWidget) ((s) this.c).f2063b;
                autoWidget.preSave();
                com.cxincx.jz.detail.vm.e eVarCreateDetailCreateParams = autoWidget.createDetailCreateParams();
                com.cxincx.jz.detail.vm.e.f1586h = eVarCreateDetailCreateParams;
                eVarCreateDetailCreateParams.g = this.f1970b == 0 ? 1 : 2;
                Intent intent = new Intent(autoWidget.mContext, (Class<?>) DetailCreateActivity.class);
                intent.putExtra(AutoWidget.INIT_AUTO, true);
                intent.addFlags(268435456);
                intent.addFlags(8388608);
                autoWidget.mContext.startActivity(intent);
                autoWidget.hide();
                AutoService.l();
                break;
            case 2:
                ((f0) this.c).f2030a.clickItem(this.f1970b);
                break;
            case 3:
                ((o) this.c).f2263b.doImport(this.f1970b);
                break;
            case 4:
                BudgetProgressBar budgetProgressBar = (BudgetProgressBar) this.c;
                Context context = budgetProgressBar.getContext();
                int iJ = f1.b.j(context, 0.8f);
                int width = budgetProgressBar.getWidth();
                int iJ2 = width - f1.b.j(context, 1.6f);
                int max = (int) (((((float) this.f1970b) / ((float) budgetProgressBar.f2415a.getMax())) * width) - iJ);
                if (max < 0) {
                    iJ2 = 0;
                } else if (max <= iJ2) {
                    iJ2 = max;
                }
                com.cxincx.jz.core.util.j.i(iJ2, budgetProgressBar.c);
                TextView textView = budgetProgressBar.f2416b;
                if (textView != null) {
                    int width2 = (int) (textView.getWidth() / 2.0f);
                    int width3 = budgetProgressBar.getWidth() - budgetProgressBar.f2416b.getWidth();
                    int i11 = (iJ2 + iJ) - width2;
                    com.cxincx.jz.core.util.j.i(i11 >= 0 ? i11 > width3 ? width3 : i11 : 0, budgetProgressBar.f2416b);
                    break;
                }
                break;
            case 5:
                /* MaterialCalendar.recyclerView is private */
                break;
            case 6:
                ((NavigationBarItemView) this.c).updateActiveIndicatorLayoutParams(this.f1970b);
                break;
            default:
                for (int i12 = 0; i12 < this.f1970b && (runnable = (Runnable) ((LinkedBlockingQueue) this.c).poll()) != null; i12++) {
                    runnable.run();
                }
                break;
        }
    }
}
