package com.ledger.jz.setting.type;

import android.content.Intent;
import com.ledger.jz.setting.type.vm.TypeEditViewModel;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends com.ledger.jz.core.db.a {
    public final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f2372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TypeEditActivity f2373f;

    public e(TypeEditActivity typeEditActivity, String str, boolean z4) {
        this.f2373f = typeEditActivity;
        this.d = str;
        this.f2372e = z4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(Object[] objArr) {
        return Long.valueOf(((TypeEditViewModel) this.f2373f.getViewModel()).save(this.d, this.f2372e));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void m(Object obj) {
        Long l7 = (Long) obj;
        TypeEditActivity typeEditActivity = this.f2373f;
        if (((TypeEditViewModel) typeEditActivity.getViewModel()).isEditMode()) {
            typeEditActivity.dismissLoadingDialog();
        }
        Intent intent = new Intent();
        intent.putExtra("result", l7);
        typeEditActivity.setResult(-1, intent);
        z.i(typeEditActivity.mBinding.edtName, typeEditActivity.getActivity());
        typeEditActivity.performBackPressed();
        da.e.b().e(new k3.e(((TypeEditViewModel) typeEditActivity.getViewModel()).getDetailType()));
    }
}
