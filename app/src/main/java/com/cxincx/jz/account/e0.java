package com.cxincx.jz.account;

import android.content.Intent;
import android.view.View;
import com.cxincx.jz.book.BookManageActivity;
import com.cxincx.jz.main.MainActivity;
import com.cxincx.jz.setting.bx.BxActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountFragment f1149b;

    public /* synthetic */ e0(AccountFragment accountFragment, int i10) {
        this.f1148a = i10;
        this.f1149b = accountFragment;
    }
    public final void onClick(View view) {
        switch (this.f1148a) {
            case 0:
                AccountFragment accountFragment = this.f1149b;
                accountFragment.startActivity(BookManageActivity.create(accountFragment.getActivity(), false, false));
                break;
            case 1:
                ((MainActivity) this.f1149b.getActivity()).openDrawer();
                break;
            default:
                AccountFragment accountFragment2 = this.f1149b;
                Intent intent = new Intent(accountFragment2.getActivity(), (Class<?>) BxActivity.class);
                intent.putExtra("init", true);
                accountFragment2.startActivity(intent);
                break;
        }
    }
}
