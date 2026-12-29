package com.cxincx.jz.detail.base;

import com.cxincx.jz.core.db.m;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.entity.DetailEntity;
import com.google.android.material.button.MaterialButton;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1319b;

    public /* synthetic */ c(int i10, Object obj) {
        this.f1318a = i10;
        this.f1319b = obj;
    }
    public final void run() {
        int i10 = 1;
        int i11 = 0;
        Object obj = this.f1319b;
        switch (this.f1318a) {
            case 0:
                for (DetailEntity detailEntity : (HashSet<DetailEntity>) ((d) obj).f1321f) {
                    if (detailEntity != null) {
                        m.g(detailEntity, false);
                    }
                }
                break;
            case 1:
                f fVar = (f) obj;
                if (fVar.c.c.isBatchMode()) {
                    fVar.c.d(null);
                }
                break;
            case 2:
                f fVar2 = (f) obj;
                if (fVar2.c.c.isBatchMode()) {
                    fVar2.c.d(null);
                }
                break;
            case 3:
                l lVar = ((i) obj).f1328b;
                HashSet<DetailEntity> value = lVar.c.getSelectSet().getValue();
                int size = value.size();
                XxActivity xxActivity = lVar.f1330a;
                if (size > 50) {
                    Toaster.show((CharSequence) xxActivity.getString(com.cxincx.jz.R.string.detail_link_error, 50));
                } else if (value.size() < 2) {
                    Toaster.show(com.cxincx.jz.R.string.detail_link_error2);
                } else {
                    com.cxincx.jz.widget.dialog.d.f(xxActivity, xxActivity.getString(com.cxincx.jz.R.string.detail_link), xxActivity.getString(com.cxincx.jz.R.string.batch_link, Integer.valueOf(value.size())), xxActivity.getString(com.cxincx.jz.R.string.action_confirm), new f(lVar, value, i10));
                }
                break;
            case 4:
                l lVar2 = ((i) obj).f1328b;
                HashSet<DetailEntity> value2 = lVar2.c.getSelectSet().getValue();
                MaterialButton materialButton = lVar2.f1331b.tvLink;
                com.cxincx.jz.widget.dialog.d.q(materialButton, materialButton.getContext().getResources().getStringArray(com.cxincx.jz.R.array.detail_check), 48, new f(lVar2, value2, i11));
                break;
            default:
                String[] strArr = {Permission.MANAGE_EXTERNAL_STORAGE};
                l lVar3 = ((i) obj).f1328b;
                XxActivity xxActivity2 = lVar3.f1330a;
                if (XXPermissions.isGranted(xxActivity2, strArr)) {
                    lVar3.b();
                } else {
                    com.cxincx.jz.widget.dialog.d.g(xxActivity2, com.cxincx.jz.R.string.permission_tip_title, com.cxincx.jz.R.string.setting_export_permission_tip, com.cxincx.jz.R.string.tip_confirm, new g(lVar3));
                }
                break;
        }
    }
}
