package com.ledger.jz.entity;

import androidx.annotation.Keep;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class MemberAmountEntity$Data {
    public ArrayList<MemberAmountEntity$Item> data;

    public MemberAmountEntity$Data() {
    }

    public MemberAmountEntity$Data(MemberAmountEntity$Data memberAmountEntity$Data) {
        if (memberAmountEntity$Data.data != null) {
            this.data = new ArrayList<>(memberAmountEntity$Data.data);
        }
    }
}
