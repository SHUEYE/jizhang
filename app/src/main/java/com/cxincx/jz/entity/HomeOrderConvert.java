package com.cxincx.jz.entity;

import io.objectbox.converter.PropertyConverter;

/* JADX INFO: loaded from: classes3.dex */
public class HomeOrderConvert implements PropertyConverter<HomeOrderConfig, String> {
    /* JADX DEBUG: Method merged with bridge method: convertToDatabaseValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public String convertToDatabaseValue(HomeOrderConfig homeOrderConfig) {
        return com.cxincx.jz.utils.a.f(homeOrderConfig);
    }

    /* JADX DEBUG: Method merged with bridge method: convertToEntityProperty(Ljava/lang/Object;)Ljava/lang/Object; */
    public HomeOrderConfig convertToEntityProperty(String str) {
        return (HomeOrderConfig) com.cxincx.jz.utils.a.b(HomeOrderConfig.class, str);
    }
}
