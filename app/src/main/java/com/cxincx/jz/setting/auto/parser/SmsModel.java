package com.cxincx.jz.setting.auto.parser;

import androidx.annotation.Keep;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class SmsModel {
    public ArrayList<Item> d;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("t")
    public long f2054t;

    @Keep
    public static class Item {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @com.google.gson.annotations.SerializedName("b")
        public String f2055b;
        public int d;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @com.google.gson.annotations.SerializedName("r")
        public String f2056r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @com.google.gson.annotations.SerializedName("s")
        public String f2057s;

        public Item copyItem(String str) {
            Item item = new Item();
            item.f2055b = this.f2055b;
            item.f2056r = this.f2056r;
            item.d = this.d;
            item.f2057s = str;
            return item;
        }
    }
}
