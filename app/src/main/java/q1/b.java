package q1;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends ShapeDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f8639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8640b;
    public final int c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8641e;

    public b(a aVar) {
        super(aVar.d);
        this.c = -1;
        this.d = -1;
        this.f8640b = aVar.f8638h ? aVar.f8634a.toUpperCase() : aVar.f8634a;
        int i10 = aVar.f8635b;
        this.f8641e = aVar.f8637f;
        Paint paint = new Paint();
        this.f8639a = paint;
        paint.setColor(aVar.f8636e);
        paint.setAntiAlias(true);
        paint.setFakeBoldText(aVar.g);
        paint.setStyle(Paint.Style.FILL);
        paint.setTypeface(aVar.c);
        paint.setTextAlign(Paint.Align.CENTER);
        float f3 = 0;
        paint.setStrokeWidth(f3);
        Paint paint2 = new Paint();
        paint2.setColor(Color.rgb((int) (Color.red(i10) * 0.9f), (int) (Color.green(i10) * 0.9f), (int) (Color.blue(i10) * 0.9f)));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f3);
        getPaint().setColor(i10);
    }

    public static a a() {
        a aVar = new a();
        aVar.f8634a = "";
        aVar.f8635b = -7829368;
        aVar.f8636e = -1;
        aVar.d = new RectShape();
        aVar.c = Typeface.create("sans-serif-light", 0);
        aVar.f8637f = -1;
        aVar.g = false;
        aVar.f8638h = false;
        return aVar;
    }
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        int iWidth = this.d;
        if (iWidth < 0) {
            iWidth = bounds.width();
        }
        int iHeight = this.c;
        if (iHeight < 0) {
            iHeight = bounds.height();
        }
        int iMin = this.f8641e;
        if (iMin < 0) {
            iMin = Math.min(iWidth, iHeight) / 2;
        }
        Paint paint = this.f8639a;
        paint.setTextSize(iMin);
        canvas.drawText(this.f8640b, iWidth / 2, (iHeight / 2) - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        canvas.restoreToCount(iSave);
    }
    public final int getIntrinsicHeight() {
        return this.c;
    }
    public final int getIntrinsicWidth() {
        return this.d;
    }
    public final int getOpacity() {
        return -3;
    }
    public final void setAlpha(int i10) {
        this.f8639a.setAlpha(i10);
    }
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f8639a.setColorFilter(colorFilter);
    }
}
