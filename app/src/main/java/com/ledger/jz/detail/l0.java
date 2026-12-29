// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.ledger.jz.detail;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.provider.FontsContractCompat;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.detail.vm.DetailPhotoModel;
import com.ledger.jz.entity.AutoDraftEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.setting.auto.AutoWidget;
import com.ledger.jz.setting.auto.parser.ParserModel;
import com.ledger.jz.widget.appwidget.AppWidget;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.hjq.toast.Toaster;
import com.umeng.analytics.pro.cl;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1391b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public l0(Context context, AutoDraftEntity autoDraftEntity, int i10) {
        this.f1390a = 1;
        this.c = autoDraftEntity;
        this.d = context;
        this.f1391b = i10;
    }

    public l0(XXBaseActivity xXBaseActivity, int i10, List list) {
        this.f1390a = 0;
        this.c = list;
        this.f1391b = i10;
        this.d = xXBaseActivity;
    }

    public l0(BottomSheetBehavior bottomSheetBehavior, View view, int i10) {
        this.f1390a = 2;
        this.d = bottomSheetBehavior;
        this.c = view;
        this.f1391b = i10;
    }

    
    public final void run() {
        try {
        long jM;
        long jM2;
        switch (this.f1390a) {
            case 0:
                Class<DetailEntity> cls = DetailEntity.class;
                QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(cls).l();
                queryBuilderL.in(DetailEntity_.id, k0.a.H((List) this.c));
                queryBuilderL.order(DetailEntity_.time, 1);
                Query queryD = queryBuilderL.build();
                List<DetailEntity> listR = queryD.find();
                queryD.close();
                if (listR.size() >= 2) {
                    DetailEntity detailEntity = (DetailEntity) listR.get(0);
                    XXBaseActivity xXBaseActivity = (XXBaseActivity) this.d;
                    int i10 = this.f1391b;
                    if (i10 == 3) {
                        boolean zT = detailEntity.t();
                        for (int i11 = 1; i11 < listR.size(); i11++) {
                            if (zT != ((DetailEntity) listR.get(i11)).t()) {
                                xXBaseActivity.dismissLoadingDialog();
                                Toaster.show(com.ledger.jz.R.string.detail_merge_error_borrow);
                            }
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                    double dH = 0.0d;
                    double dB = 0.0d;
                    for (DetailEntity detailEntity2 : listR) {
                        detailEntity2.z();
                        dH = com.ledger.jz.setting.currency.c.h(detailEntity.currency, detailEntity2) + dH;
                        if (detailEntity2.detailType == 0) {
                            dB = com.ledger.jz.setting.currency.c.b(detailEntity2.preferentialAmount, detailEntity2.currency, detailEntity.currency) + dB;
                        }
                        DetailPhotoModel detailPhotoModel = detailEntity2.photo;
                        if (detailPhotoModel != null && k0.a.C(detailPhotoModel.f1543s)) {
                            arrayList.addAll(detailEntity2.photo.f1543s);
                        }
                        if (!TextUtils.isEmpty(detailEntity2.remark)) {
                            linkedHashSet.add(detailEntity2.remark);
                        }
                        listR = listR;
                        cls = cls;
                    }
                    Class<DetailEntity> cls2 = cls;
                    List list = listR;
                    detailEntity.C(dH, detailEntity.currency);
                    if (i10 == 0) {
                        detailEntity.preferentialAmount = com.ledger.jz.core.util.d.A(dB);
                    }
                    if (!linkedHashSet.isEmpty()) {
                        StringBuilder sb = new StringBuilder();
                        boolean z4 = false;
                        for (String str : linkedHashSet) {
                            if (z4) {
                                sb.append("\n");
                            } else {
                                z4 = true;
                            }
                            sb.append(str);
                            if (sb.length() > 1000) {
                                detailEntity.remark = o1.a.u(sb.toString());
                            }
                        }
                        detailEntity.remark = o1.a.u(sb.toString());
                    }
                    if (k0.a.B(arrayList)) {
                        detailEntity.img = null;
                    } else {
                        detailEntity.img = DetailPhotoModel.b(arrayList);
                    }
                    detailEntity.A();
                    list.remove(0);
                    com.ledger.jz.core.db.h.n(cls2).q(list);
                    Toaster.show(com.ledger.jz.R.string.detail_merge_success);
                    xXBaseActivity.dismissLoadingDialog();
                    da.e.b().e(new k3.g(4));
                    AppWidget.b();
                }
                break;
            case 1:
                ParserModel parserModelInit = ((AutoDraftEntity) this.c).model.init();
                long jP = com.ledger.jz.core.db.q.P(parserModelInit.entity, parserModelInit, false);
                if (jP <= 0 || com.ledger.jz.core.state.d.f9459o) {
                    AutoWidget.sShowing = true;
                    com.ledger.jz.core.util.i.t(new com.ledger.jz.setting.auto.accessibility.e(this, parserModelInit, jP, 1));
                } else {
                    Toaster.show(com.ledger.jz.R.string.auto_tip_already_add);
                }
                break;
            case 2:
                ((BottomSheetBehavior) this.d).setState(this.f1391b);
                break;
            
            default: return;
        }
        } catch (Throwable _t) { _t.printStackTrace(); }
    }
}
