package e6;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f6217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f6218b;
    public final Paint c;
    public f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f6219e;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: e6.g */
    /* JADX WARN: Multi-variable type inference failed */
    public b(g gVar) {
        this.f6217a = (ViewGroup) gVar;
        View view = (View) gVar;
        this.f6218b = view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.ViewGroup, e6.g] */
    public final void a(Canvas canvas) {
        Canvas canvas2;
        f fVar = this.d;
        boolean z4 = fVar == null || fVar.c == Float.MAX_VALUE;
        Paint paint = this.c;
        g r2 = (g) this.f6217a;
        View view = this.f6218b;
        if (z4) {
            r2.actualDraw(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, view.getWidth(), view.getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        } else {
            r2.actualDraw(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, view.getWidth(), view.getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        }
        Drawable drawable = this.f6219e;
        if (drawable == null || this.d == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        float fWidth = this.d.f6224a - (bounds.width() / 2.0f);
        float fHeight = this.d.f6225b - (bounds.height() / 2.0f);
        canvas2.translate(fWidth, fHeight);
        this.f6219e.draw(canvas2);
        canvas2.translate(-fWidth, -fHeight);
    }

    public final f b() {
        f fVar = this.d;
        if (fVar == null) {
            return null;
        }
        f fVar2 = new f(fVar);
        if (fVar2.c == Float.MAX_VALUE) {
            float f3 = fVar2.f6224a;
            float f7 = fVar2.f6225b;
            View view = this.f6218b;
            fVar2.c = s5.a.h(f3, f7, view.getWidth(), view.getHeight());
        }
        return fVar2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.ViewGroup, e6.g] */
    public final boolean c() {
        if (this.f6218b.isOpaque()) {
            f fVar = this.d;
            if (fVar == null || fVar.c == Float.MAX_VALUE) {
                return true;
            }
        }
        return false;
    }

    public final void d(Drawable drawable) {
        this.f6219e = drawable;
        this.f6218b.invalidate();
    }

    public final void e(int i10) {
        this.c.setColor(i10);
        this.f6218b.invalidate();
    }

    public final void f(f fVar) {
        View view = this.f6218b;
        if (fVar == null) {
            this.d = null;
        } else {
            f fVar2 = this.d;
            if (fVar2 == null) {
                this.d = new f(fVar);
            } else {
                float f3 = fVar.f6224a;
                float f7 = fVar.f6225b;
                float f10 = fVar.c;
                fVar2.f6224a = f3;
                fVar2.f6225b = f7;
                fVar2.c = f10;
            }
            if (fVar.c + 1.0E-4f >= s5.a.h(fVar.f6224a, fVar.f6225b, view.getWidth(), view.getHeight())) {
                this.d.c = Float.MAX_VALUE;
            }
        }
        view.invalidate();
    }
}
