package v5;

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends ColorDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f9168b;
    public final Paint c;
    public final Paint d;

    public b(int i10) {
        super(i10);
        l5.a aVarK = c0.b.k();
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = (Paint) aVarK.f7596b;
        paint.setStyle(style);
        paint.setStrokeWidth(this.f9167a);
        paint.setColor(-6381922);
        this.f9168b = paint;
        l5.a aVarK2 = c0.b.k();
        Paint.Style style2 = Paint.Style.FILL;
        Paint paint2 = (Paint) aVarK2.f7596b;
        paint2.setStyle(style2);
        paint2.setColor(0);
        this.c = paint2;
        l5.a aVarK3 = c0.b.k();
        BitmapShader bitmapShaderD = c0.b.d(26);
        Paint paint3 = (Paint) aVarK3.f7596b;
        paint3.setShader(bitmapShaderD);
        this.d = paint3;
    }
    public final void draw(Canvas canvas) {
        canvas.drawColor(0);
        float width = canvas.getWidth() / 2.0f;
        float f3 = width / 8.0f;
        this.f9167a = f3;
        Paint paint = this.f9168b;
        paint.setStrokeWidth(f3);
        int color = getColor();
        Paint paint2 = this.c;
        paint2.setColor(color);
        canvas.drawCircle(width, width, width - this.f9167a, this.d);
        canvas.drawCircle(width, width, width - this.f9167a, paint2);
        canvas.drawCircle(width, width, width - this.f9167a, paint);
    }
    public final void setColor(int i10) {
        super.setColor(i10);
        invalidateSelf();
    }
}
