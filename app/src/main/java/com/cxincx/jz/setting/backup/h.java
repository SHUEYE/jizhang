package com.cxincx.jz.setting.backup;

import android.view.View;
import kotlin.collections.c0;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebDavSettingActivity f2115b;

    public /* synthetic */ h(WebDavSettingActivity webDavSettingActivity, int i10) {
        this.f2114a = i10;
        this.f2115b = webDavSettingActivity;
    }
    public final void onClick(View view) {
        switch (this.f2114a) {
            case 0:
                c0.j(this.f2115b.getActivity(), d3.b.c("wd_download"));
                break;
            default:
                c0.j(this.f2115b.getActivity(), d3.b.c("wd_wiki"));
                break;
        }
    }
}
