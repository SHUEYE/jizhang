package com.ledger.jz.detail.base;

import android.view.View;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.detail.DetailBatchEditActivity;
import com.ledger.jz.detail.DetailBatchEditDialog;
import com.ledger.jz.detail.DetailMergeEditDialog;
import com.ledger.jz.detail.selector.BookSelectDialog;
import com.ledger.jz.entity.DetailEntity;
import com.google.android.material.button.MaterialButton;
import com.hjq.toast.Toaster;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f1328b;

    public /* synthetic */ i(l lVar, int i10) {
        this.f1327a = i10;
        this.f1328b = lVar;
    }
    public final void onClick(View view) {
        int i10 = 2;
        int i11 = 4;
        int i12 = 0;
        l lVar = this.f1328b;
        switch (this.f1327a) {
            case 0:
                HashSet<DetailEntity> value = lVar.c.getSelectSet().getValue();
                if (value.size() < 2) {
                    Toaster.show(com.ledger.jz.R.string.detail_merge_error);
                } else {
                    HashMap map = new HashMap();
                    for (DetailEntity detailEntity : value) {
                        int i13 = detailEntity.detailType;
                        if (i13 != 4) {
                            if (map.containsKey(Integer.valueOf(i13))) {
                                ((List) map.get(Integer.valueOf(detailEntity.detailType))).add(Long.valueOf(detailEntity.id));
                            } else {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(Long.valueOf(detailEntity.id));
                                map.put(Integer.valueOf(detailEntity.detailType), arrayList);
                            }
                        }
                    }
                    int size = map.size();
                    XxActivity xxActivity = lVar.f1330a;
                    if (size > 1) {
                        DetailMergeEditDialog.showDialog(xxActivity, map);
                    } else {
                        Iterator it = map.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            DetailMergeEditDialog.merge(xxActivity, ((Integer) entry.getKey()).intValue(), (List) entry.getValue());
                        }
                    }
                }
                break;
            case 1:
                o1.a.w(lVar.f1330a, 49, new c(3, this), null, true);
                break;
            case 2:
                HashSet<DetailEntity> value2 = lVar.c.getSelectSet().getValue();
                HashMap map2 = new HashMap();
                for (DetailEntity detailEntity2 : value2) {
                    int i14 = detailEntity2.detailType;
                    if (i14 != 4) {
                        if (map2.containsKey(Integer.valueOf(i14))) {
                            ((List) map2.get(Integer.valueOf(detailEntity2.detailType))).add(Long.valueOf(detailEntity2.id));
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(Long.valueOf(detailEntity2.id));
                            map2.put(Integer.valueOf(detailEntity2.detailType), arrayList2);
                        }
                    }
                }
                int size2 = map2.size();
                XxActivity xxActivity2 = lVar.f1330a;
                if (size2 > 1) {
                    DetailBatchEditDialog.showDialog(xxActivity2, map2);
                } else {
                    Iterator it2 = map2.entrySet().iterator();
                    if (it2.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        DetailBatchEditActivity.start(xxActivity2, ((Integer) entry2.getKey()).intValue(), (List) entry2.getValue());
                    }
                }
                break;
            case 3:
                if (com.ledger.jz.core.state.d.s().rc < s5.a.i()) {
                    HashSet<DetailEntity> value3 = lVar.c.getSelectSet().getValue();
                    MaterialButton materialButton = lVar.f1331b.tvLink;
                    com.ledger.jz.widget.dialog.d.q(materialButton, materialButton.getContext().getResources().getStringArray(com.ledger.jz.R.array.detail_check), 48, new f(lVar, value3, i12));
                } else {
                    o1.a.w(lVar.f1330a, 21, new c(i11, this), null, true);
                }
                break;
            case 4:
                o1.a.w(lVar.f1330a, 12, new c(5, this), null, true);
                break;
            case 5:
                lVar.d.k(BookSelectDialog.showDialog(lVar.f1330a, false, new h(this)));
                break;
            default:
                HashSet<DetailEntity> value4 = lVar.c.getSelectSet().getValue();
                int i15 = com.ledger.jz.R.string.batch_delete;
                Object[] objArr = {Integer.valueOf(value4.size())};
                XxActivity xxActivity3 = lVar.f1330a;
                com.ledger.jz.widget.dialog.d.e(xxActivity3, xxActivity3.getString(i15, objArr), new f(lVar, value4, i10));
                break;
        }
    }
}
