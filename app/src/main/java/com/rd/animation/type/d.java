package com.rd.animation.type;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f4152a;

    static {
        int[] iArr = new int[DropAnimation$AnimationType.values().length];
        f4152a = iArr;
        try {
            iArr[DropAnimation$AnimationType.Width.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f4152a[DropAnimation$AnimationType.Height.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f4152a[DropAnimation$AnimationType.Radius.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
