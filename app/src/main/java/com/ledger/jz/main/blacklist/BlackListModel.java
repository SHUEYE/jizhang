package com.ledger.jz.main.blacklist;

import androidx.annotation.Keep;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BlackListModel {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("s")
    @Keep
    public List<Item> f1965s;

    @Keep
    public static class Item {
        public String id;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @com.google.gson.annotations.SerializedName("t")
        public int f1966t;
    }
}
