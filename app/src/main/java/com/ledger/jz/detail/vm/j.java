package com.ledger.jz.detail.vm;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f1600a;

    public final void a(String str, String str2) {
        if (this.f1600a == null) {
            this.f1600a = new ArrayList();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator it = this.f1600a.iterator();
        while (it.hasNext()) {
            if (str.equals(((DetailPhotoAutoDeleter$Item) it.next()).f1541a)) {
                j7.c.a("DetailPhotoAutoDeleter already exist ".concat(str));
                return;
            }
        }
        ArrayList arrayList = this.f1600a;
        DetailPhotoAutoDeleter$Item detailPhotoAutoDeleter$Item = new DetailPhotoAutoDeleter$Item();
        detailPhotoAutoDeleter$Item.f1541a = str;
        detailPhotoAutoDeleter$Item.f1542b = str2;
        arrayList.add(detailPhotoAutoDeleter$Item);
        j7.c.a("DetailPhotoAutoDeleter add ".concat(str));
    }
}
