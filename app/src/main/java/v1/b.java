package v1;

import com.bumptech.glide.load.ImageHeaderParser;


/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9152a;

    static {
        int[] iArr = new int[ImageHeaderParser.ImageType.values().length];
        f9152a = iArr;
        try {
            iArr[ImageHeaderParser.ImageType.WEBP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f9152a[ImageHeaderParser.ImageType.WEBP_A.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f9152a[ImageHeaderParser.ImageType.ANIMATED_WEBP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
