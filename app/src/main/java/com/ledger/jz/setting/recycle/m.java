package com.ledger.jz.setting.recycle;

import android.content.Intent;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecycleTypeActivity f2329b;

    public /* synthetic */ m(RecycleTypeActivity recycleTypeActivity, int i10) {
        this.f2328a = i10;
        this.f2329b = recycleTypeActivity;
    }
    public final void onClick(View view) {
        switch (this.f2328a) {
            case 0:
                RecycleTypeActivity recycleTypeActivity = this.f2329b;
                recycleTypeActivity.startActivity(new Intent(recycleTypeActivity.getActivity(), (Class<?>) RecycleForAccountActivity.class));
                break;
            case 1:
                RecycleTypeActivity recycleTypeActivity2 = this.f2329b;
                recycleTypeActivity2.startActivity(new Intent(recycleTypeActivity2.getActivity(), (Class<?>) RecycleForDetailActivity.class));
                break;
            default:
                RecycleTypeActivity recycleTypeActivity3 = this.f2329b;
                recycleTypeActivity3.startActivity(new Intent(recycleTypeActivity3.getActivity(), (Class<?>) RecycleForBookActivity.class));
                break;
        }
    }
}
