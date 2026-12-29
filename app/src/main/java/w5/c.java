package w5;

import com.flask.colorpicker.ColorPickerView;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9238a;

    static {
        int[] iArr = new int[ColorPickerView.WHEEL_TYPE.values().length];
        f9238a = iArr;
        try {
            iArr[ColorPickerView.WHEEL_TYPE.CIRCLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f9238a[ColorPickerView.WHEEL_TYPE.FLOWER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
