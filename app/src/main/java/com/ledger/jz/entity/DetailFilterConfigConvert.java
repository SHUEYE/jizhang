package com.ledger.jz.entity;

import android.text.TextUtils;
import com.ledger.jz.detail.search.vm.DetailFilterModel;
import io.objectbox.converter.PropertyConverter;

/* JADX INFO: loaded from: classes3.dex */
public class DetailFilterConfigConvert implements PropertyConverter<DetailFilterModel, String> {
    /* JADX DEBUG: Method merged with bridge method: convertToDatabaseValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public String convertToDatabaseValue(DetailFilterModel detailFilterModel) {
        if (detailFilterModel == null) {
            return null;
        }
        try {
            return com.ledger.jz.utils.b.k().toJson(detailFilterModel);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX DEBUG: Method merged with bridge method: convertToEntityProperty(Ljava/lang/Object;)Ljava/lang/Object; */
    public DetailFilterModel convertToEntityProperty(String str) {
        Object objB = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                objB = com.ledger.jz.utils.b.k().fromJson(str, DetailFilterModel.class);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return (DetailFilterModel) objB;
    }
}
