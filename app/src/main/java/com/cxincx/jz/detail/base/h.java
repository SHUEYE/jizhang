package com.cxincx.jz.detail.base;

import android.app.Activity;
import com.cxincx.jz.account.p;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements OnPermissionCallback, com.cxincx.jz.detail.selector.base.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f1326a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.detail.base.i.onClick(android.view.View):void] */
    public /* synthetic */ h(Object obj) {
        this.f1326a = obj;
    }
    public void j(long j3, Object obj) {
        int i10 = 2;
        AccountBookEntity accountBookEntity = (AccountBookEntity) obj;
        if (j3 == -1 || accountBookEntity == null) {
            return;
        }
        l lVar = ((i) this.f1326a).f1328b;
        HashSet<DetailEntity> value = lVar.c.getSelectSet().getValue();
        long j4 = accountBookEntity.id;
        long j9 = com.cxincx.jz.core.state.d.s().a().id;
        XxActivity xxActivity = lVar.f1330a;
        if (j4 == j9) {
            Toaster.show((CharSequence) xxActivity.getString(com.cxincx.jz.R.string.batch_migrate_tip_some_book, accountBookEntity.name));
        } else {
            com.cxincx.jz.widget.dialog.d.e(xxActivity, xxActivity.getString(com.cxincx.jz.R.string.batch_migrate, Integer.valueOf(value.size()), accountBookEntity.name), new p(lVar, value, accountBookEntity, i10));
        }
    }
    public void onDenied(List list, boolean z4) {
        if (!z4) {
            Toaster.show(com.cxincx.jz.R.string.permission_sd_request_failure);
        } else {
            Toaster.show(com.cxincx.jz.R.string.permission_sd_denied_never);
            XXPermissions.startPermissionActivity((Activity) ((l) this.f1326a).f1330a, (List<String>) list);
        }
    }
    public void onGranted(List list, boolean z4) {
        if (z4) {
            ((l) this.f1326a).b();
        }
    }
}
