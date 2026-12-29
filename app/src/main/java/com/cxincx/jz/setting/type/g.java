// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.cxincx.jz.setting.type;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.view.View;
import androidx.appcompat.view.menu.MenuItemImpl;
import com.cxincx.jz.detail.location.LocationEditActivity;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.main.praise.PraiseSurpriseDialog;
import com.cxincx.jz.setting.HelpActivity;
import com.cxincx.jz.setting.auto.service.AutoService;
import com.cxincx.jz.setting.type.vm.TypeManageViewModel;
import com.cxincx.jz.widget.CommonWebViewActivity;


import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;


import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2376b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f2375a = i10;
        this.f2376b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f2375a) {
            case 0:
                h1.a.w(((TypeIconActivity) this.f2376b).getActivity(), false);
                return;
            case 1:
                TypeManageActivity typeManageActivity = (TypeManageActivity) this.f2376b;
                typeManageActivity.startActivityForResult(CommonlyTypeActivity.create(typeManageActivity.getActivity(), ((TypeManageViewModel) typeManageActivity.getViewModel()).getDetailType(), ((TypeManageViewModel) typeManageActivity.getViewModel()).getBookId()), 4);
                return;
            case 2:
                com.cxincx.jz.widget.datepicker.j jVar = (com.cxincx.jz.widget.datepicker.j) this.f2376b;
                jVar.f2472a.dismiss();
                jVar.f2474e.set(1, Calendar.getInstance().get(1));
                da.e.b().e(new com.cxincx.jz.widget.datepicker.h(jVar.f2474e, true));
                return;
            case 3:
                Calendar calendar = Calendar.getInstance();
                ((TimePickerDialog.OnTimeSetListener) this.f2376b).onTimeSet(null, calendar.get(11), calendar.get(12));
                return;
            case 4:
                Calendar calendar2 = Calendar.getInstance();
                ((DatePickerDialog.OnDateSetListener) this.f2376b).onDateSet(null, calendar2.get(1), calendar2.get(2), calendar2.get(5));
                return;
            
            case 6:
            case 7:
                return;
            
            case 9:
                ((LocationEditActivity) this.f2376b).showLoadingDialog(com.cxincx.jz.R.string.doing);
                new com.cxincx.jz.book.d(8, this).f(new Void[0]);
                return;
            
            default:
                d3.b.b("praise2", "value", "彩蛋");
                PraiseSurpriseDialog praiseSurpriseDialog = (PraiseSurpriseDialog) this.f2376b;
                com.cxincx.jz.utils.a.d(praiseSurpriseDialog.getContext(), false);
                praiseSurpriseDialog.dismiss();
                com.cxincx.jz.core.state.d.A = true;
                AppConfigEntity.d(Boolean.TRUE, "surprise");
                AutoService.f2064r = true;
                return;
        }
    }
}
