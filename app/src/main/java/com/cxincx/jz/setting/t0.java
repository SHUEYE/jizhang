package com.cxincx.jz.setting;

import android.content.Intent;
import android.view.View;
import com.cxincx.jz.setting.member.MemberManageActivity;
import com.cxincx.jz.setting.shop.ShopManageActivity;
import com.cxincx.jz.setting.tag.TagManageActivity;
import com.cxincx.jz.setting.type.TypeManageActivity;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SettingBookActivity f2348b;

    public /* synthetic */ t0(SettingBookActivity settingBookActivity, int i10) {
        this.f2347a = i10;
        this.f2348b = settingBookActivity;
    }
    public final void onClick(View view) {
        switch (this.f2347a) {
            case 0:
                if (!com.cxincx.jz.core.state.d.O) {
                    o1.a.w(this.f2348b.getActivity(), 23, new com.cxincx.jz.chart.g(7, this), null, true);
                } else {
                    Toaster.show(com.cxincx.jz.R.string.home_currency_no_open_tip);
                }
                break;
            case 1:
                SettingBookActivity settingBookActivity = this.f2348b;
                settingBookActivity.startActivity(TypeManageActivity.create(settingBookActivity.getActivity(), 0, true, com.cxincx.jz.core.state.d.s().a().id));
                break;
            case 2:
                SettingBookActivity settingBookActivity2 = this.f2348b;
                settingBookActivity2.startActivity(TypeManageActivity.create(settingBookActivity2.getActivity(), 1, true, com.cxincx.jz.core.state.d.s().a().id));
                break;
            case 3:
                SettingBookActivity settingBookActivity3 = this.f2348b;
                settingBookActivity3.startActivity(TypeManageActivity.create(settingBookActivity3.getActivity(), 2, true, com.cxincx.jz.core.state.d.s().a().id));
                break;
            case 4:
                SettingBookActivity settingBookActivity4 = this.f2348b;
                settingBookActivity4.startActivity(TypeManageActivity.create(settingBookActivity4.getActivity(), 3, true, com.cxincx.jz.core.state.d.s().a().id));
                break;
            case 5:
                SettingBookActivity settingBookActivity5 = this.f2348b;
                settingBookActivity5.startActivity(TypeManageActivity.create(settingBookActivity5.getActivity(), 4, true, com.cxincx.jz.core.state.d.s().a().id));
                break;
            case 6:
                SettingBookActivity settingBookActivity6 = this.f2348b;
                settingBookActivity6.startActivity(MemberManageActivity.create(settingBookActivity6.getActivity(), com.cxincx.jz.core.state.d.c()));
                break;
            case 7:
                SettingBookActivity settingBookActivity7 = this.f2348b;
                settingBookActivity7.startActivity(new Intent(settingBookActivity7.getActivity(), (Class<?>) TagManageActivity.class));
                break;
            default:
                SettingBookActivity settingBookActivity8 = this.f2348b;
                settingBookActivity8.startActivity(new Intent(settingBookActivity8.getActivity(), (Class<?>) ShopManageActivity.class));
                break;
        }
    }
}
