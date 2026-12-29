package com.ledger.jz.setting.currency.vm;

import androidx.annotation.Keep;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class CurrencyModel {
    public ArrayList<Item> items;
    public String time;

    @Keep
    public static class Item {
        public String code;
        public int id;
        public String name;
        public float rate;

        public Item() {
        }

        public Item(int i10, String str, String str2, float f3) {
            this.id = i10;
            this.name = str;
            this.code = str2;
            this.rate = f3;
        }
    }
}
