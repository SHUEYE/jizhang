package a0;

import android.app.Person;
import android.os.Parcelable;
import android.text.PrecomputedText;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CHECK_CAST (android.app.Person) (r0v0 android.os.Parcelable) */
    public static /* bridge */ /* synthetic */ Person g(Parcelable parcelable) {
        return (Person) parcelable;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CHECK_CAST (android.app.Person) (r0v0 java.lang.Object) */
    public static /* bridge */ /* synthetic */ Person h(Object obj) {
        return (Person) obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r1v0 android.text.TextPaint) A[MD:(android.text.TextPaint):void (c)] call: android.text.PrecomputedText.Params.Builder.<init>(android.text.TextPaint):void type: CONSTRUCTOR */
    public static /* synthetic */ PrecomputedText.Params.Builder n(TextPaint textPaint) {
        return new PrecomputedText.Params.Builder(textPaint);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CHECK_CAST (android.text.PrecomputedText) (r0v0 java.lang.Object) */
    public static /* bridge */ /* synthetic */ PrecomputedText q(Object obj) {
        return (PrecomputedText) obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: INSTANCE_OF (r0v0 java.lang.Object) android.text.PrecomputedText */
    public static /* bridge */ /* synthetic */ boolean z(Object obj) {
        return obj instanceof PrecomputedText;
    }
}
