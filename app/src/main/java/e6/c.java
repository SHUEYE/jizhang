package e6;

import android.animation.TypeEvaluator;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements TypeEvaluator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f6220b = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f6221a = new f(0.0f, 0.0f, 0.0f);
    public final Object evaluate(float f3, Object obj, Object obj2) {
        f fVar = (f) obj;
        f fVar2 = (f) obj2;
        float fU = s5.a.u(fVar.f6224a, fVar2.f6224a, f3);
        float fU2 = s5.a.u(fVar.f6225b, fVar2.f6225b, f3);
        float fU3 = s5.a.u(fVar.c, fVar2.c, f3);
        f fVar3 = this.f6221a;
        fVar3.f6224a = fU;
        fVar3.f6225b = fU2;
        fVar3.c = fU3;
        return fVar3;
    }
}
