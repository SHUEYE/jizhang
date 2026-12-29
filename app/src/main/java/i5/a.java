package i5;

import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.ledger.base.activity.BaseActivity;
import com.ledger.jz.setting.update.VersionModel;
import kotlin.collections.c0;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VersionModel f6497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f6498b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ AlertDialog d;

    public a(VersionModel versionModel, BaseActivity baseActivity, boolean z4, AlertDialog alertDialog) {
        this.f6497a = versionModel;
        this.f6498b = baseActivity;
        this.c = z4;
        this.d = alertDialog;
    }
    public final void onClick(View view) {
        VersionModel versionModel = this.f6497a;
        boolean zIsEmpty = TextUtils.isEmpty(versionModel.getUrl());
        BaseActivity baseActivity = this.f6498b;
        if (zIsEmpty) {
            com.ledger.jz.utils.a.d(baseActivity, true);
        } else {
            c0.j(baseActivity, versionModel.getUrl());
        }
        if (this.c) {
            return;
        }
        this.d.dismiss();
    }
}
