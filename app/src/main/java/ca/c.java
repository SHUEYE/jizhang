package ca;

public abstract /* synthetic */ class c {
    public enum SetType {
        REGULAR,
        THREAD_SAFE
    }

    public static final /* synthetic */ int[] f365a;

    static {
        int[] iArr = new int[SetType.values().length];
        f365a = iArr;
        try {
            iArr[SetType.REGULAR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f365a[SetType.THREAD_SAFE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
