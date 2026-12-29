package com.ledger.jz.entity;

import io.objectbox.converter.PropertyConverter;

/* JADX INFO: loaded from: classes3.dex */
public class DetailActionConvert implements PropertyConverter<DetailActionConfig, String> {
    /* JADX DEBUG: Method merged with bridge method: convertToDatabaseValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public String convertToDatabaseValue(DetailActionConfig detailActionConfig) {
        return com.ledger.jz.utils.a.f(detailActionConfig);
    }

    /* JADX DEBUG: Method merged with bridge method: convertToEntityProperty(Ljava/lang/Object;)Ljava/lang/Object; */
    public DetailActionConfig convertToEntityProperty(String str) {
        return (DetailActionConfig) com.ledger.jz.utils.a.b(DetailActionConfig.class, str);
    }
}
