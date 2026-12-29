package com.airbnb.lottie.parser.moshi;

import android.view.View;
import com.ledger.jz.detail.vm.DetailRefundModel;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.CycleEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TagGroupEntity;
import java.io.File;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f446a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.<clinit>():void, com.ledger.jz.account.vm.AccountManageViewModel.loadList():java.util.List<com.ledger.jz.account.vm.j>, com.ledger.jz.detail.vm.DetailRefundListViewModel.updateData():void, com.ledger.jz.entity.DetailEntity.<init>():void, com.ledger.jz.setting.cycle.m.y():void, com.ledger.jz.setting.export.vm.ExportViewModel.exportBatch(java.util.HashSet<com.ledger.jz.entity.DetailEntity>):java.lang.String, com.google.android.material.internal.d0.<clinit>():void, com.google.gson.internal.LinkedTreeMap.<clinit>():void, com.ledger.jz.setting.backup.backend.c.i():java.util.List, jxl.write.biff.r2.d(int, java.lang.String):jxl.write.biff.q2, okio.internal.d.b(java.util.ArrayList):java.util.LinkedHashMap] */
    public /* synthetic */ c(int i10) {
        this.f446a = i10;
    }
    public final int compare(Object obj, Object obj2) {
        switch (this.f446a) {
            case 0:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 1:
                AccountEntity accountEntity = (AccountEntity) obj;
                AccountEntity accountEntity2 = (AccountEntity) obj2;
                long jQ = accountEntity2.q();
                long jQ2 = accountEntity.q();
                if (jQ2 != jQ) {
                    return Long.compare(jQ, jQ2);
                }
                if (accountEntity.isNotRanking) {
                    return 1;
                }
                if (accountEntity2.isNotRanking) {
                    return -1;
                }
                return Long.compare(accountEntity.order, accountEntity2.order);
            case 2:
                AccountEntity accountEntity3 = (AccountEntity) obj;
                AccountEntity accountEntity4 = (AccountEntity) obj2;
                return Double.compare(com.ledger.jz.setting.currency.c.a(accountEntity4.maxLimit + accountEntity4.balanceCurrency, accountEntity4.currency), com.ledger.jz.setting.currency.c.a(accountEntity3.maxLimit + accountEntity3.balanceCurrency, accountEntity3.currency));
            case 3:
                return Double.compare(((AccountEntity) obj).balance, ((AccountEntity) obj2).balance);
            case 4:
                return Double.compare(((AccountEntity) obj2).balance, ((AccountEntity) obj).balance);
            case 5:
                return Long.compare(((DetailRefundModel) obj2).c, ((DetailRefundModel) obj).c);
            case 6:
                TagEntity tagEntity = (TagEntity) obj;
                TagEntity tagEntity2 = (TagEntity) obj2;
                TagGroupEntity target = tagEntity.group.getTarget();
                TagGroupEntity target2 = tagEntity2.group.getTarget();
                if (target == null || target2 == null) {
                    return Long.compare(tagEntity.c(), tagEntity2.c());
                }
                int iCompare = Long.compare(target.c(), target2.c());
                return iCompare == 0 ? Long.compare(tagEntity.c(), tagEntity2.c()) : iCompare;
            case 7:
                CycleEntity cycleEntity = (CycleEntity) obj;
                CycleEntity cycleEntity2 = (CycleEntity) obj2;
                int i10 = cycleEntity.cycleType;
                if (i10 == 3 && cycleEntity2.cycleType == 3) {
                    return Long.compare(cycleEntity2.order, cycleEntity.order);
                }
                if (i10 == 3) {
                    return 1;
                }
                if (cycleEntity2.cycleType == 3) {
                    return -1;
                }
                return Long.compare(cycleEntity2.order, cycleEntity.order);
            case 8:
                return ((View) obj).getTop() - ((View) obj2).getTop();
            case 9:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 10:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            case 11:
                i4.a aVar = (i4.a) obj;
                i4.a aVar2 = (i4.a) obj2;
                if ("我的密钥".equals(aVar.d)) {
                    return -1;
                }
                if ("我的密钥".equals(aVar2.d)) {
                    return 1;
                }
                return Long.compare(aVar2.f6490b, aVar.f6490b);
            case 12:
                return 0;
            case 13:
                return 0;
            case 14:
                o9.e eVar = (o9.e) obj;
                o9.e eVar2 = (o9.e) obj2;
                if (eVar.f7975l.equals(eVar2.f7975l)) {
                    return 0;
                }
                return eVar.f7991x < eVar2.f7991x ? -1 : 1;
            case 15:
                return ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
            default:
                DetailEntity detailEntity = (DetailEntity) obj;
                DetailEntity detailEntity2 = (DetailEntity) obj2;
                return detailEntity2.time.getTime() == detailEntity.time.getTime() ? Long.compare(detailEntity2.id, detailEntity.id) : Long.compare(detailEntity2.time.getTime(), detailEntity.time.getTime());
        }
    }
    public boolean equals(Object obj) {
        switch (this.f446a) {
            case 12:
                return obj == this;
            default:
                return super.equals(obj);
        }
    }
}
