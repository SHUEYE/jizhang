package com.ledger.jz.detail.vm;

import androidx.annotation.Keep;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class DetailPhotoModel {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Keep
    @com.google.gson.annotations.SerializedName("s")
    public ArrayList<String> f1543s;

    public static String b(ArrayList arrayList) {
        DetailPhotoModel detailPhotoModel = new DetailPhotoModel();
        detailPhotoModel.f1543s = arrayList;
        return com.ledger.jz.utils.a.f(detailPhotoModel);
    }

    public final String a() {
        if (!k0.a.C(this.f1543s)) {
            return "";
        }
        StringBuilder sb = new StringBuilder(this.f1543s.get(0));
        int size = this.f1543s.size();
        for (int i10 = 1; i10 < size; i10++) {
            String str = this.f1543s.get(i10);
            sb.append("，");
            sb.append(str);
        }
        return sb.toString();
    }
}
