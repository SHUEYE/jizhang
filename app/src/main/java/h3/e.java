package h3;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float[] f6328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean[] f6329b;
    public final /* synthetic */ RecyclerView c;

    public /* synthetic */ e(float[] fArr, boolean[] zArr, RecyclerView recyclerView) {
        this.f6328a = fArr;
        this.f6329b = zArr;
        this.c = recyclerView;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004d  */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float[] fArr = this.f6328a;
        boolean[] zArr = this.f6329b;
        RecyclerView recyclerView = this.c;
        if (action == 0) {
            fArr[0] = motionEvent.getX();
            fArr[1] = motionEvent.getY();
            zArr[0] = false;
            recyclerView.requestDisallowInterceptTouchEvent(true);
        } else if (action == 1) {
            recyclerView.requestDisallowInterceptTouchEvent(false);
            zArr[0] = false;
        } else if (action != 2) {
            if (action == 3) {
                recyclerView.requestDisallowInterceptTouchEvent(false);
                zArr[0] = false;
            }
        } else if (zArr[0]) {
            recyclerView.requestDisallowInterceptTouchEvent(true);
        } else {
            float fAbs = Math.abs(motionEvent.getX() - fArr[0]);
            float fAbs2 = Math.abs(motionEvent.getY() - fArr[1]);
            if (fAbs > 10.0f || fAbs2 > 10.0f) {
                if (fAbs > fAbs2) {
                    zArr[0] = true;
                    recyclerView.requestDisallowInterceptTouchEvent(true);
                } else {
                    recyclerView.requestDisallowInterceptTouchEvent(false);
                }
            }
        }
        return false;
    }
}
