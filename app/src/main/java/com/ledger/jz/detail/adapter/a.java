package com.ledger.jz.detail.adapter;

import android.view.View;
import com.ledger.jz.detail.DetailPhotoActivity;
import com.ledger.jz.entity.DetailEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailEntity f1296b;
    public final /* synthetic */ b c;

    public /* synthetic */ a(b bVar, DetailEntity detailEntity, int i10) {
        this.f1295a = i10;
        this.c = bVar;
        this.f1296b = detailEntity;
    }
    public final void onClick(View view) {
        switch (this.f1295a) {
            case 0:
                b bVar = this.c;
                DetailPhotoActivity.start(bVar.f1297a, this.f1296b, 0, !bVar.c, view);
                break;
            case 1:
                b bVar2 = this.c;
                DetailPhotoActivity.start(bVar2.f1297a, this.f1296b, 1, !bVar2.c, view);
                break;
            case 2:
                b bVar3 = this.c;
                DetailPhotoActivity.start(bVar3.f1297a, this.f1296b, 1, !bVar3.c, view);
                break;
            case 3:
                b bVar4 = this.c;
                DetailPhotoActivity.start(bVar4.f1297a, this.f1296b, 2, !bVar4.c, view);
                break;
            case 4:
                b bVar5 = this.c;
                DetailPhotoActivity.start(bVar5.f1297a, this.f1296b, 1, !bVar5.c, view);
                break;
            case 5:
                b bVar6 = this.c;
                DetailPhotoActivity.start(bVar6.f1297a, this.f1296b, 2, !bVar6.c, view);
                break;
            default:
                b bVar7 = this.c;
                DetailPhotoActivity.start(bVar7.f1297a, this.f1296b, 3, !bVar7.c, view);
                break;
        }
    }
}
