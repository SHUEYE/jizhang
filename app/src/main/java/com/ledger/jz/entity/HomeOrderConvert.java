package com.ledger.jz.entity;

import io.objectbox.converter.PropertyConverter;

/* JADX INFO: loaded from: classes3.dex */
public class HomeOrderConvert implements PropertyConverter<HomeOrderConfig, String> {
    /* JADX DEBUG: Method merged with bridge method: convertToDatabaseValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public String convertToDatabaseValue(HomeOrderConfig homeOrderConfig) {
        return com.ledger.jz.utils.a.f(homeOrderConfig);
    }

    /* JADX DEBUG: Method merged with bridge method: convertToEntityProperty(Ljava/lang/Object;)Ljava/lang/Object; */
    public HomeOrderConfig convertToEntityProperty(String str) {
        return (HomeOrderConfig) com.ledger.jz.utils.a.b(HomeOrderConfig.class, str);
    }
}
