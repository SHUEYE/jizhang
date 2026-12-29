package com.cxincx.jz.entity;

import io.objectbox.converter.PropertyConverter;

/* JADX INFO: loaded from: classes3.dex */
public class DetailActionConvert implements PropertyConverter<DetailActionConfig, String> {
    /* JADX DEBUG: Method merged with bridge method: convertToDatabaseValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public String convertToDatabaseValue(DetailActionConfig detailActionConfig) {
        return com.cxincx.jz.utils.a.f(detailActionConfig);
    }

    /* JADX DEBUG: Method merged with bridge method: convertToEntityProperty(Ljava/lang/Object;)Ljava/lang/Object; */
    public DetailActionConfig convertToEntityProperty(String str) {
        return (DetailActionConfig) com.cxincx.jz.utils.a.b(DetailActionConfig.class, str);
    }
}
