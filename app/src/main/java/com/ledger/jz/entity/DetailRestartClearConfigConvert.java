package com.ledger.jz.entity;

import io.objectbox.converter.PropertyConverter;

/* JADX INFO: loaded from: classes3.dex */
public class DetailRestartClearConfigConvert implements PropertyConverter<DetailRestartClearConfig, String> {
    /* JADX DEBUG: Method merged with bridge method: convertToDatabaseValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public String convertToDatabaseValue(DetailRestartClearConfig detailRestartClearConfig) {
        return com.ledger.jz.utils.a.f(detailRestartClearConfig);
    }

    /* JADX DEBUG: Method merged with bridge method: convertToEntityProperty(Ljava/lang/Object;)Ljava/lang/Object; */
    public DetailRestartClearConfig convertToEntityProperty(String str) {
        return (DetailRestartClearConfig) com.ledger.jz.utils.a.b(DetailRestartClearConfig.class, str);
    }
}
