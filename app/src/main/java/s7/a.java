package s7;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.rd.animation.type.AnimationType;
import t7.b;
import t7.c;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t7.a f8978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f8979b;
    public b c;
    public t7.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f8980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t7.a f8981f;
    public c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f8982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f8983i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f8984j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8985k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8986l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8987m;

    public final void a(Canvas canvas, boolean z4) {
        Paint paint;
        if (this.f8979b != null) {
            int i10 = this.f8985k;
            int i11 = this.f8986l;
            int i12 = this.f8987m;
            t7.a aVar = this.f8978a;
            r7.a aVar2 = (r7.a) aVar.f17b;
            float f3 = aVar2.f8913a;
            int i13 = aVar2.g;
            float f7 = aVar2.f8917h;
            int i14 = aVar2.f8919j;
            int i15 = aVar2.f8918i;
            int i16 = aVar2.f8927r;
            AnimationType animationTypeA = aVar2.a();
            if ((animationTypeA == AnimationType.SCALE && !z4) || (animationTypeA == AnimationType.SCALE_DOWN && z4)) {
                f3 *= f7;
            }
            if (i10 != i16) {
                i14 = i15;
            }
            if (animationTypeA != AnimationType.FILL || i10 == i16) {
                paint = (Paint) aVar.f16a;
            } else {
                paint = (Paint) aVar.c;
                paint.setStrokeWidth(i13);
            }
            paint.setColor(i14);
            canvas.drawCircle(i11, i12, f3, paint);
        }
    }
}
