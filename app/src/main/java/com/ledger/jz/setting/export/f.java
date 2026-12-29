package com.ledger.jz.setting.export;

import android.content.DialogInterface;
import com.ledger.jz.setting.export.vm.ExportConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements DialogInterface.OnMultiChoiceClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExportConfig f2248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f2249b;

    public f(g gVar, ExportConfig exportConfig) {
        this.f2249b = gVar;
        this.f2248a = exportConfig;
    }
    public final void onClick(DialogInterface dialogInterface, int i10, boolean z4) {
        ExportConfig exportConfig = this.f2248a;
        switch (i10) {
            case 0:
                exportConfig.book = z4;
                break;
            case 1:
                exportConfig.date = z4;
                break;
            case 2:
                exportConfig.type = z4;
                break;
            case 3:
                exportConfig.itemType = z4;
                break;
            case 4:
                exportConfig.amount = z4;
                break;
            case 5:
                exportConfig.account = z4;
                break;
            case 6:
                exportConfig.preferential = z4;
                break;
            case 7:
                exportConfig.refund = z4;
                break;
            case 8:
                exportConfig.currency = z4;
                break;
            case 9:
                exportConfig.shop = z4;
                break;
            case 10:
                exportConfig.member = z4;
                break;
            case 11:
                exportConfig.bx = z4;
                break;
            case 12:
                exportConfig.include = z4;
                break;
            case 13:
                exportConfig.budget = z4;
                break;
            case 14:
                exportConfig.tag = z4;
                break;
            case 15:
                exportConfig.remark = z4;
                break;
            case 16:
                exportConfig.picture = z4;
                break;
            case 17:
                exportConfig.link = z4;
                break;
        }
        ExportConfig.saveConfig(exportConfig);
        this.f2249b.f2250a.updateElement();
    }
}
