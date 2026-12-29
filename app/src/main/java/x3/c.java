package x3;

import android.content.Context;
import android.content.DialogInterface;
import com.ledger.jz.detail.DetailCreateStarter;
import com.ledger.jz.entity.AppConfigEntity;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f9423b;

    public /* synthetic */ c(d dVar, int i10) {
        this.f9422a = i10;
        this.f9423b = dVar;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f9422a) {
            case 0:
                com.ledger.jz.core.state.d.R = 0;
                AppConfigEntity.d(0, "long_click_action");
                this.f9423b.b(true);
                break;
            case 1:
                com.ledger.jz.core.state.d.R = 1;
                AppConfigEntity.d(1, "long_click_action");
                d dVar = this.f9423b;
                DetailCreateStarter.startToCreateNew((Context) dVar.d, dVar.f9426a, true);
                break;
            default:
                XXPermissions.with(this.f9423b.d).permission(Permission.RECORD_AUDIO).request(new l5.a(24, this));
                break;
        }
    }
}
