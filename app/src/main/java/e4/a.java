package e4;

import com.alicloud.databox.opensdk.AliyunpanAction;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f6209a;

    static {
        int[] iArr = new int[AliyunpanAction.values().length];
        f6209a = iArr;
        try {
            iArr[AliyunpanAction.NOTIFY_LOGIN_SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f6209a[AliyunpanAction.NOTIFY_LOGOUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f6209a[AliyunpanAction.NOTIFY_LOGIN_CANCEL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f6209a[AliyunpanAction.NOTIFY_LOGIN_FAILED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f6209a[AliyunpanAction.NOTIFY_RESET_STATUS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
