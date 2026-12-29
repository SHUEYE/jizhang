package k7;

import com.rd.draw.data.RtlMode;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7194a;

    static {
        int[] iArr = new int[RtlMode.values().length];
        f7194a = iArr;
        try {
            iArr[RtlMode.On.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7194a[RtlMode.Off.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7194a[RtlMode.Auto.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
