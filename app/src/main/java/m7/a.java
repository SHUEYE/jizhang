package m7;

import com.rd.animation.type.AnimationType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7657a;

    static {
        int[] iArr = new int[AnimationType.values().length];
        f7657a = iArr;
        try {
            iArr[AnimationType.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7657a[AnimationType.COLOR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7657a[AnimationType.SCALE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f7657a[AnimationType.WORM.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f7657a[AnimationType.FILL.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f7657a[AnimationType.SLIDE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f7657a[AnimationType.THIN_WORM.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f7657a[AnimationType.DROP.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f7657a[AnimationType.SWAP.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f7657a[AnimationType.SCALE_DOWN.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
