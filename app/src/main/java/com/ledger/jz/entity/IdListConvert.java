package com.ledger.jz.entity;

import android.text.TextUtils;
import io.objectbox.converter.PropertyConverter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class IdListConvert implements PropertyConverter<List<Long>, String> {
    public static String getIdString(long j3) {
        return "[" + j3 + "]";
    }

    /* JADX DEBUG: Method merged with bridge method: convertToDatabaseValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public String convertToDatabaseValue(List<Long> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder(getIdString(list.get(0).longValue()));
        for (int i10 = 1; i10 < list.size(); i10++) {
            sb.append("#");
            sb.append(getIdString(list.get(i10).longValue()));
        }
        return sb.toString();
    }

    /* JADX DEBUG: Method merged with bridge method: convertToEntityProperty(Ljava/lang/Object;)Ljava/lang/Object; */
    public List<Long> convertToEntityProperty(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("#");
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            arrayList.add(Long.valueOf(Long.parseLong(str2.replace("[", "").replace("]", ""))));
        }
        return arrayList;
    }
}
