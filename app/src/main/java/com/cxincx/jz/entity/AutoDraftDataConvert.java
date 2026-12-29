package com.cxincx.jz.entity;

import com.cxincx.jz.setting.auto.parser.AutoDraftModel;
import io.objectbox.converter.PropertyConverter;

/* JADX INFO: loaded from: classes3.dex */
public class AutoDraftDataConvert implements PropertyConverter<AutoDraftModel, String> {
    /* JADX DEBUG: Method merged with bridge method: convertToDatabaseValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public String convertToDatabaseValue(AutoDraftModel autoDraftModel) {
        return com.cxincx.jz.utils.a.f(autoDraftModel);
    }

    /* JADX DEBUG: Method merged with bridge method: convertToEntityProperty(Ljava/lang/Object;)Ljava/lang/Object; */
    public AutoDraftModel convertToEntityProperty(String str) {
        return (AutoDraftModel) com.cxincx.jz.utils.a.b(AutoDraftModel.class, str);
    }
}
