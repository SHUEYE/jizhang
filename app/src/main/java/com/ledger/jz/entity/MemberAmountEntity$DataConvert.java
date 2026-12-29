package com.ledger.jz.entity;

import io.objectbox.converter.PropertyConverter;

/* JADX INFO: loaded from: classes3.dex */
public class MemberAmountEntity$DataConvert implements PropertyConverter<MemberAmountEntity$Data, String> {
    /* JADX DEBUG: Method merged with bridge method: convertToDatabaseValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public String convertToDatabaseValue(MemberAmountEntity$Data memberAmountEntity$Data) {
        return com.ledger.jz.utils.a.f(memberAmountEntity$Data);
    }

    /* JADX DEBUG: Method merged with bridge method: convertToEntityProperty(Ljava/lang/Object;)Ljava/lang/Object; */
    public MemberAmountEntity$Data convertToEntityProperty(String str) {
        return (MemberAmountEntity$Data) com.ledger.jz.utils.a.b(MemberAmountEntity$Data.class, str);
    }
}
