package com.ledger.jz.entity;

import io.objectbox.converter.PropertyConverter;

/* JADX INFO: loaded from: classes3.dex */
public class CycleCustomDataConvert implements PropertyConverter<CycleEntity.CustomData, String> {
    /* JADX DEBUG: Method merged with bridge method: convertToDatabaseValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public String convertToDatabaseValue(CycleEntity.CustomData customData) {
        return com.ledger.jz.utils.a.f(customData);
    }

    /* JADX DEBUG: Method merged with bridge method: convertToEntityProperty(Ljava/lang/Object;)Ljava/lang/Object; */
    public CycleEntity.CustomData convertToEntityProperty(String str) {
        return (CycleEntity.CustomData) com.ledger.jz.utils.a.b(CycleEntity.CustomData.class, str);
    }
}
