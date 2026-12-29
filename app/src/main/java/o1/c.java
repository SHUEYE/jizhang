// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package o1;

import android.app.Activity;
import android.content.Context;
import android.os.ConditionVariable;
import android.os.StrictMode;
import android.text.TextUtils;
import androidx.core.provider.FontsContractCompat;

import com.cxincx.jz.detail.vm.DetailCreateActivityViewModel;
import com.cxincx.jz.detail.vm.DetailRefundModel;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.ImportBillEntity;
import com.hjq.toast.Toaster;
import com.umeng.analytics.pro.cl;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.z;
import kotlin.text.m;
import org.json.JSONObject;
import com.cxincx.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7879b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f7878a = i10;
        this.c = obj;
        this.f7879b = obj2;
    }

    public /* synthetic */ c(int i10, Object obj, Object obj2, boolean z4) {
        this.f7878a = i10;
        this.f7879b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7878a) {
            case 0:
            case 1:
            case 9:
            case 10:
                return;
            case 2:
                ((com.cxincx.jz.core.db.a) this.c).o((String) this.f7879b);
                return;
            case 3:
                ((com.cxincx.jz.core.db.a) ((c) this.c).c).m(this.f7879b);
                return;
            case 4:
                com.cxincx.jz.core.util.i.t(new c(3, this, ((com.cxincx.jz.core.db.a) this.c).d((Object[]) this.f7879b)));
                return;
            case 5:
                ((com.cxincx.jz.core.util.f) ((c) this.c).c).m(this.f7879b);
                return;
            case 6:
                com.cxincx.jz.core.util.i.t(new c(5, this, ((com.cxincx.jz.core.util.f) this.c).d((Object[]) this.f7879b)));
                return;
            case 7:
                HashSet hashSet = new HashSet();
                boolean zI = false;
                for (String[] strArr : (java.util.List<String[]>) s4.a.f8965f) {
                    s4.a aVar = (s4.a) this.c;
                    if (!zI) {
                        zI = aVar.i(strArr);
                        if (zI) {
                            aVar.p(strArr);
                        }
                    } else if (strArr.length >= aVar.g() && !aVar.p(strArr)) {
                        try {
                            int iM = aVar.m(strArr);
                            if (iM != -1) {
                                t4.b bVarJ = aVar.j(iM, strArr);
                                boolean zIsEmpty = TextUtils.isEmpty(bVarJ.c);
                                ArrayList arrayList = (ArrayList) this.f7879b;
                                if (!zIsEmpty && !hashSet.contains(bVarJ.c)) {
                                    hashSet.add(bVarJ.c);
                                    String str5 = bVarJ.c;
                                    boolean z4 = bVarJ.f9034a;
                                    arrayList.add(new t4.a(str5, z4, s4.a.z(str5, z4)));
                                }
                                if (!TextUtils.isEmpty(bVarJ.d) && !hashSet.contains(bVarJ.d)) {
                                    hashSet.add(bVarJ.d);
                                    String str6 = bVarJ.d;
                                    boolean z7 = bVarJ.f9035b;
                                    arrayList.add(new t4.a(str6, z7, s4.a.z(str6, z7)));
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                return;
            case 8:
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = ((HashSet) this.f7879b).iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    s4.b bVar2 = (s4.b) this.c;
                    if (!zHasNext) {
                        if (bVar2.f8968a > 0) {
                            ImportBillEntity importBillEntity = new ImportBillEntity();
                            importBillEntity.id = s4.a.c;
                            importBillEntity.type = s4.a.d;
                            com.cxincx.jz.core.db.h.n(ImportBillEntity.class).j(importBillEntity);
                            return;
                        }
                        return;
                    }
                    DetailEntity detailEntity = (DetailEntity) it.next();
                    detailEntity.id = 0L;
                    detailEntity.cycleId = s4.a.c;
                    if (detailEntity.members.isEmpty()) {
                        detailEntity.members.add(com.cxincx.jz.core.db.h.o(detailEntity.accountBook.getTarget().id));
                    }
                    String strVerifyDetailEntity = DetailCreateActivityViewModel.verifyDetailEntity(detailEntity);
                    if (strVerifyDetailEntity == null) {
                        detailEntity.A();
                        bVar2.f8968a++;
                        if (DetailEntity.y(detailEntity.detailType) && detailEntity.refundAmount > 0.0d && k0.a.C(detailEntity.refundList)) {
                            for (DetailRefundModel detailRefundModel : detailEntity.refundList) {
                                AccountEntity accountEntityD = s4.a.z(detailRefundModel.g, false);
                                if (accountEntityD == null) {
                                    accountEntityD = detailEntity.account.getTarget();
                                }
                                if (accountEntityD != null) {
                                    DetailEntity detailEntity2 = new DetailEntity();
                                    detailEntity2.account.setTargetId(accountEntityD.id);
                                    detailEntity2.detailType = 4;
                                    detailEntity2.from = 5;
                                    detailEntity2.cycleId = detailEntity.id;
                                    detailEntity2.accountBook.setTarget(detailEntity.accountBook.getTarget());
                                    int i10 = detailEntity.detailType;
                                    double d = detailRefundModel.f1567b;
                                    if (i10 != 0) {
                                        d = -d;
                                    }
                                    detailEntity2.C(d, detailEntity.currency);
                                    detailEntity2.itemType.setTarget(com.cxincx.jz.core.db.h.t(detailEntity.accountBook.getTarget().id, "退款"));
                                    detailEntity2.type.setTarget(com.cxincx.jz.core.db.h.u(detailEntity.accountBook.getTarget().id));
                                    if (detailRefundModel.c > 0) {
                                        detailEntity2.time = new Date(detailRefundModel.c);
                                    } else {
                                        detailEntity2.time = new Date(detailEntity.time.getTime() + 1);
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(h.w(detailEntity.time.getTime()));
                                    detailEntity2.remark = androidx.appcompat.app.f.q(sb, detailEntity.itemTypeName, "-退款");
                                    detailEntity2.A();
                                }
                            }
                        }
                    } else {
                        bVar2.f8969b++;
                        bVar2.c.add(strVerifyDetailEntity);
                        detailEntity.id = jCurrentTimeMillis;
                        bVar2.d.add(detailEntity);
                        jCurrentTimeMillis = 1 + jCurrentTimeMillis;
                    }
                }
            default:
                if (this.f7879b instanceof Runnable) {
                    try {
                        ((Runnable) this.f7879b).run();
                    } catch (Throwable unused2) {
                    }
                }
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0296 A[Catch: Exception -> 0x02cf, TryCatch #1 {Exception -> 0x02cf, blocks: (B:101:0x027d, B:103:0x0296, B:105:0x02a8), top: B:202:0x027d }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02a8 A[Catch: Exception -> 0x02cf, TRY_LEAVE, TryCatch #1 {Exception -> 0x02cf, blocks: (B:101:0x027d, B:103:0x0296, B:105:0x02a8), top: B:202:0x027d }] */
    /* JADX WARN: Code duplicated, block: B:202:0x027d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0227  */
    /* JADX WARN: Instruction removed from duplicated block: B:105:0x02a8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:99:0x0227, please report this as an issue */
}
