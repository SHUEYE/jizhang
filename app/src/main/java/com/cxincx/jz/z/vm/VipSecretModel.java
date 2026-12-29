package com.cxincx.jz.z.vm;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes3.dex */
public class VipSecretModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("b")
    @Keep
    public String f2561b;

    @Keep
    public String d;

    @Keep
    public String dt;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("o")
    @Keep
    public String f2562o;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("t")
    @Keep
    public String f2563t;

    @Keep
    public int type;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("u")
    @Keep
    public String f2564u;

    @Keep
    public int v;

    public static boolean a(int i10) {
        return i10 >= 4 && i10 <= 7;
    }

    public static boolean b(int i10) {
        return (i10 >= 1 && i10 <= 9) || i10 == 11;
    }

    public static boolean c(int i10) {
        return i10 >= 8 && i10 <= 11;
    }
}
