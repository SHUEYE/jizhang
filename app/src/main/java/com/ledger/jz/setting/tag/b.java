package com.ledger.jz.setting.tag;

import android.view.View;
import com.ledger.jz.setting.tag.vm.TagEditViewModel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements com.ledger.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TagEditActivity.ListAdapter f2351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2352b;
    public final /* synthetic */ TagEditActivity c;

    public b(TagEditActivity tagEditActivity, TagEditActivity.ListAdapter listAdapter, ArrayList arrayList) {
        this.c = tagEditActivity;
        this.f2351a = listAdapter;
        this.f2352b = arrayList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k(View view, int i10, Object obj, int i11) {
        this.f2351a.notifyUpdate(i10);
        TagEditActivity tagEditActivity = this.c;
        ((TagEditViewModel) tagEditActivity.getViewModel()).getEntity().color = ((Integer) this.f2352b.get(i10)).intValue();
        tagEditActivity.updateCustomTextColor();
        view.performHapticFeedback(3);
    }
}
