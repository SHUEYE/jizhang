package com.cxincx.jz.detail.widget;

import android.content.DialogInterface;
import com.cxincx.jz.entity.DetailRestartConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements DialogInterface.OnMultiChoiceClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1660b;

    public /* synthetic */ l(int i10, Object obj) {
        this.f1659a = i10;
        this.f1660b = obj;
    }
    public final void onClick(DialogInterface dialogInterface, int i10, boolean z4) {
        switch (this.f1659a) {
            case 0:
                m mVar = (m) this.f1660b;
                if (i10 != 0) {
                    mVar.b(z4);
                } else {
                    mVar.h(z4);
                }
                break;
            default:
                DetailRestartConfig detailRestartConfig = (DetailRestartConfig) this.f1660b;
                switch (i10) {
                    case 0:
                        detailRestartConfig.clearAmount = z4;
                        break;
                    case 1:
                        detailRestartConfig.clearRemark = z4;
                        break;
                    case 2:
                        detailRestartConfig.clearImage = z4;
                        break;
                    case 3:
                        detailRestartConfig.clearDate = z4;
                        break;
                    case 4:
                        detailRestartConfig.clearTag = z4;
                        break;
                    case 5:
                        detailRestartConfig.clearMember = z4;
                        break;
                    case 6:
                        detailRestartConfig.clearShop = z4;
                        break;
                }
                com.cxincx.jz.core.db.h.n(DetailRestartConfig.class).j(detailRestartConfig);
                break;
        }
    }
}
