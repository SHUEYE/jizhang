package com.cxincx.jz.setting.type;

import android.view.View;
import com.cxincx.base.adapter.GroupRecyclerAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TypeIconActivity f2374a;

    public f(TypeIconActivity typeIconActivity) {
        this.f2374a = typeIconActivity;
    }
    public final void e(int i10, View view) {
        TypeIconActivity typeIconActivity = this.f2374a;
        if (typeIconActivity.mAdapter.getItemType(i10) != GroupRecyclerAdapter.ItemType.GROUP_TITLE) {
            com.cxincx.base.adapter.j groupChildPosition = typeIconActivity.mAdapter.getGroupChildPosition(i10);
            typeIconActivity.save(((h) typeIconActivity.mAdapter.getGroup(groupChildPosition.f1106a).f2380b.get(groupChildPosition.f1107b)).f2377a);
        }
    }
}
