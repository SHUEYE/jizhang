package com.ledger.base.adapter;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f1101a;

    static {
        int[] iArr = new int[GroupRecyclerAdapter.ItemType.values().length];
        f1101a = iArr;
        try {
            iArr[GroupRecyclerAdapter.ItemType.GROUP_TITLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f1101a[GroupRecyclerAdapter.ItemType.FIRST_CHILD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f1101a[GroupRecyclerAdapter.ItemType.NOT_FIRST_CHILD.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
