package com.cxincx.jz.entity;

import io.objectbox.converter.PropertyConverter;

/* JADX INFO: loaded from: classes3.dex */
public class DataConfigConvert implements PropertyConverter<ConfigEntity.DataConfig, String> {
    /* JADX DEBUG: Method merged with bridge method: convertToDatabaseValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public String convertToDatabaseValue(ConfigEntity.DataConfig dataConfig) {
        return com.cxincx.jz.utils.a.f(dataConfig);
    }

    /* JADX DEBUG: Method merged with bridge method: convertToEntityProperty(Ljava/lang/Object;)Ljava/lang/Object; */
    public ConfigEntity.DataConfig convertToEntityProperty(String str) {
        return (ConfigEntity.DataConfig) com.cxincx.jz.utils.a.b(ConfigEntity.DataConfig.class, str);
    }
}
