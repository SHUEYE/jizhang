package t4;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9034a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9035b = false;
    public String c;
    public String d;

    public final void a(int i10) {
        if (i10 == 0 || i10 == 1) {
            if (TextUtils.isEmpty(this.c)) {
                this.c = "无账户";
            }
        } else if (i10 == 2 || i10 == 3) {
            if (TextUtils.isEmpty(this.c)) {
                this.c = "无账户";
            }
            if (TextUtils.isEmpty(this.d)) {
                this.d = "无账户";
            }
        }
    }
}
