package m7;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.IntEvaluator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.cxincx.jz.setting.auto.u;
import com.rd.animation.type.f;
import com.rd.animation.type.g;
import com.rd.animation.type.i;
import com.rd.animation.type.k;
import com.rd.animation.type.l;
import com.rd.draw.data.Orientation;
import java.util.Iterator;
import o7.e;
import o7.h;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f7658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k7.b f7659b;
    public com.rd.animation.type.a c;
    public r7.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7661f;

    public final void a() {
        i iVar;
        long j3;
        r7.a aVar = this.d;
        int i10 = a.f7657a[aVar.a().ordinal()];
        c cVar = this.f7658a;
        boolean z4 = false;
        switch (i10) {
            case 1:
                this.f7659b.a(null);
                break;
            case 2:
                int i11 = aVar.f8919j;
                int i12 = aVar.f8918i;
                long j4 = aVar.f8925p;
                if (cVar.f7662a == null) {
                    cVar.f7662a = new com.rd.animation.type.b(cVar.f7668j);
                }
                com.rd.animation.type.b bVar = cVar.f7662a;
                if (bVar.c != null && (bVar.f4148e != i12 || bVar.f4149f != i11)) {
                    bVar.f4148e = i12;
                    bVar.f4149f = i11;
                    ((ValueAnimator) bVar.c).setValues(bVar.e(false), bVar.e(true));
                }
                bVar.b(j4);
                if (this.f7661f) {
                    bVar.f(this.f7660e);
                } else {
                    bVar.c();
                }
                this.c = bVar;
                break;
            case 3:
                int i13 = aVar.f8919j;
                int i14 = aVar.f8918i;
                int i15 = aVar.f8913a;
                float f3 = aVar.f8917h;
                long j9 = aVar.f8925p;
                if (cVar.f7663b == null) {
                    cVar.f7663b = new g(cVar.f7668j);
                }
                g gVar = cVar.f7663b;
                gVar.h(i14, i13, i15, f3);
                gVar.b(j9);
                if (this.f7661f) {
                    gVar.f(this.f7660e);
                } else {
                    gVar.c();
                }
                this.c = gVar;
                break;
            case 4:
                boolean z7 = aVar.f8920k;
                int i16 = z7 ? aVar.f8927r : aVar.f8929t;
                int i17 = z7 ? aVar.f8928s : aVar.f8927r;
                int iE = t0.b.e(aVar, i16);
                int iE2 = t0.b.e(aVar, i17);
                boolean z10 = i17 > i16;
                int i18 = aVar.f8913a;
                long j10 = aVar.f8925p;
                if (cVar.c == null) {
                    cVar.c = new l(cVar.f7668j);
                }
                l lVar = cVar.c;
                if (lVar.d != iE || lVar.f4168e != iE2 || lVar.f4169f != i18 || lVar.g != z10) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
                    lVar.c = animatorSet;
                    lVar.d = iE;
                    lVar.f4168e = iE2;
                    lVar.f4169f = i18;
                    lVar.g = z10;
                    int i19 = iE - i18;
                    int i20 = iE + i18;
                    h hVar = lVar.f4170h;
                    hVar.f7916a = i19;
                    hVar.f7917b = i20;
                    k kVarD = lVar.d(z10);
                    long j11 = lVar.f4146a / 2;
                    ((AnimatorSet) lVar.c).playSequentially(lVar.e(kVarD.f4166a, kVarD.f4167b, j11, false, hVar), lVar.e(kVarD.c, kVarD.d, j11, true, hVar));
                }
                lVar.b(j10);
                if (this.f7661f) {
                    lVar.f(this.f7660e);
                } else {
                    lVar.c();
                }
                this.c = lVar;
                break;
            case 5:
                int i21 = aVar.f8919j;
                int i22 = aVar.f8918i;
                int i23 = aVar.f8913a;
                int i24 = aVar.g;
                long j12 = aVar.f8925p;
                if (cVar.f7664e == null) {
                    f fVar = new f(cVar.f7668j);
                    fVar.f4157h = new o7.c();
                    cVar.f7664e = fVar;
                }
                f fVar2 = cVar.f7664e;
                if (fVar2.c != null && (fVar2.f4148e != i22 || fVar2.f4149f != i21 || fVar2.f4158i != i23 || fVar2.f4159j != i24)) {
                    fVar2.f4148e = i22;
                    fVar2.f4149f = i21;
                    fVar2.f4158i = i23;
                    fVar2.f4159j = i24;
                    ((ValueAnimator) fVar2.c).setValues(fVar2.e(false), fVar2.e(true), fVar2.g(false), fVar2.g(true), fVar2.h(false), fVar2.h(true));
                }
                fVar2.b(j12);
                if (this.f7661f) {
                    fVar2.f(this.f7660e);
                } else {
                    fVar2.c();
                }
                this.c = fVar2;
                break;
            case 6:
                boolean z11 = aVar.f8920k;
                int i25 = z11 ? aVar.f8927r : aVar.f8929t;
                int i26 = z11 ? aVar.f8928s : aVar.f8927r;
                int iE3 = t0.b.e(aVar, i25);
                int iE4 = t0.b.e(aVar, i26);
                long j13 = aVar.f8925p;
                if (cVar.d == null) {
                    com.rd.animation.type.b bVar2 = new com.rd.animation.type.b(cVar.f7668j, 1);
                    bVar2.f4148e = -1;
                    bVar2.f4149f = -1;
                    bVar2.g = new e();
                    cVar.d = bVar2;
                }
                com.rd.animation.type.b bVar3 = cVar.d;
                if (bVar3.c != null && (bVar3.f4148e != iE3 || bVar3.f4149f != iE4)) {
                    bVar3.f4148e = iE3;
                    bVar3.f4149f = iE4;
                    PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt("ANIMATION_COORDINATE", iE3, iE4);
                    propertyValuesHolderOfInt.setEvaluator(new IntEvaluator());
                    ((ValueAnimator) bVar3.c).setValues(propertyValuesHolderOfInt);
                }
                bVar3.b(j13);
                if (this.f7661f) {
                    float f7 = this.f7660e;
                    Animator animator = bVar3.c;
                    if (animator != null) {
                        long j14 = (long) (f7 * bVar3.f4146a);
                        if (((ValueAnimator) animator).getValues() != null && ((ValueAnimator) bVar3.c).getValues().length > 0) {
                            ((ValueAnimator) bVar3.c).setCurrentPlayTime(j14);
                        }
                    }
                } else {
                    bVar3.c();
                }
                this.c = bVar3;
                break;
            case 7:
                boolean z12 = aVar.f8920k;
                int i27 = z12 ? aVar.f8927r : aVar.f8929t;
                int i28 = z12 ? aVar.f8928s : aVar.f8927r;
                int iE5 = t0.b.e(aVar, i27);
                int iE6 = t0.b.e(aVar, i28);
                boolean z13 = i28 > i27;
                int i29 = aVar.f8913a;
                long j15 = aVar.f8925p;
                if (cVar.f7665f == null) {
                    i iVar2 = new i(cVar.f7668j);
                    iVar2.f4163i = new o7.g();
                    cVar.f7665f = iVar2;
                }
                i iVar3 = cVar.f7665f;
                if (iVar3.d == iE5 && iVar3.f4168e == iE6 && iVar3.f4169f == i29 && iVar3.g == z13) {
                    iVar = iVar3;
                    j3 = j15;
                } else {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.setInterpolator(new AccelerateDecelerateInterpolator());
                    iVar3.c = animatorSet2;
                    iVar3.d = iE5;
                    iVar3.f4168e = iE6;
                    iVar3.f4169f = i29;
                    iVar3.g = z13;
                    int i30 = i29 * 2;
                    o7.g gVar2 = iVar3.f4163i;
                    gVar2.f7916a = iE5 - i29;
                    gVar2.f7917b = iE5 + i29;
                    gVar2.c = i30;
                    k kVarD2 = iVar3.d(z13);
                    double d = iVar3.f4146a;
                    long j16 = (long) (d * 0.8d);
                    long j17 = (long) (d * 0.2d);
                    long j18 = (long) (d * 0.5d);
                    ValueAnimator valueAnimatorE = iVar3.e(kVarD2.f4166a, kVarD2.f4167b, j16, false, iVar3.f4163i);
                    iVar = iVar3;
                    ValueAnimator valueAnimatorE2 = iVar3.e(kVarD2.c, kVarD2.d, j16, true, iVar.f4163i);
                    valueAnimatorE2.setStartDelay(j17);
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i30, i29);
                    valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                    valueAnimatorOfInt.setDuration(j18);
                    valueAnimatorOfInt.addUpdateListener(new u(12, iVar));
                    ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i29, i30);
                    valueAnimatorOfInt2.setInterpolator(new AccelerateDecelerateInterpolator());
                    valueAnimatorOfInt2.setDuration(j18);
                    valueAnimatorOfInt2.addUpdateListener(new u(12, iVar));
                    valueAnimatorOfInt2.setStartDelay(j18);
                    ((AnimatorSet) iVar.c).playTogether(valueAnimatorE, valueAnimatorE2, valueAnimatorOfInt, valueAnimatorOfInt2);
                    j3 = j15;
                }
                iVar.b(j3);
                if (this.f7661f) {
                    iVar.g(this.f7660e);
                } else {
                    iVar.c();
                }
                this.c = iVar;
                break;
            case 8:
                boolean z14 = aVar.f8920k;
                int i31 = z14 ? aVar.f8927r : aVar.f8929t;
                int i32 = z14 ? aVar.f8928s : aVar.f8927r;
                int iE7 = t0.b.e(aVar, i31);
                int iE8 = t0.b.e(aVar, i32);
                int i33 = aVar.d;
                int i34 = aVar.c;
                if (aVar.b() != Orientation.HORIZONTAL) {
                    i33 = i34;
                }
                int i35 = aVar.f8913a;
                int i36 = (3 * i35) + i33;
                int i37 = i35 + i33;
                long j19 = aVar.f8925p;
                if (cVar.g == null) {
                    com.rd.animation.type.e eVar = new com.rd.animation.type.e(cVar.f7668j);
                    eVar.f4156i = new o7.b();
                    cVar.g = eVar;
                }
                com.rd.animation.type.e eVar2 = cVar.g;
                eVar2.b(j19);
                eVar2.e(iE7, iE8, i36, i37, i35);
                if (this.f7661f) {
                    float f10 = this.f7660e;
                    Animator animator2 = eVar2.c;
                    if (animator2 != null) {
                        long j20 = (long) (f10 * eVar2.f4146a);
                        Iterator<Animator> it = ((AnimatorSet) animator2).getChildAnimations().iterator();
                        while (it.hasNext()) {
                            ValueAnimator valueAnimator = (ValueAnimator) it.next();
                            long duration = valueAnimator.getDuration();
                            long j21 = z4 ? j20 - duration : j20;
                            if (j21 >= 0) {
                                if (j21 >= duration) {
                                    j21 = duration;
                                }
                                if (valueAnimator.getValues() != null && valueAnimator.getValues().length > 0) {
                                    valueAnimator.setCurrentPlayTime(j21);
                                }
                                if (!z4 && duration >= eVar2.f4146a) {
                                    z4 = true;
                                }
                            }
                        }
                    }
                } else {
                    eVar2.c();
                }
                this.c = eVar2;
                break;
            case 9:
                boolean z15 = aVar.f8920k;
                int i38 = z15 ? aVar.f8927r : aVar.f8929t;
                int i39 = z15 ? aVar.f8928s : aVar.f8927r;
                int iE9 = t0.b.e(aVar, i38);
                int iE10 = t0.b.e(aVar, i39);
                long j22 = aVar.f8925p;
                if (cVar.f7666h == null) {
                    com.rd.animation.type.b bVar4 = new com.rd.animation.type.b(cVar.f7668j, 2);
                    bVar4.f4148e = -1;
                    bVar4.f4149f = -1;
                    bVar4.g = new o7.f();
                    cVar.f7666h = bVar4;
                }
                com.rd.animation.type.b bVar5 = cVar.f7666h;
                if (bVar5.c != null && (bVar5.f4148e != iE9 || bVar5.f4149f != iE10)) {
                    bVar5.f4148e = iE9;
                    bVar5.f4149f = iE10;
                    PropertyValuesHolder propertyValuesHolderOfInt2 = PropertyValuesHolder.ofInt("ANIMATION_COORDINATE", iE9, iE10);
                    propertyValuesHolderOfInt2.setEvaluator(new IntEvaluator());
                    PropertyValuesHolder propertyValuesHolderOfInt3 = PropertyValuesHolder.ofInt("ANIMATION_COORDINATE_REVERSE", iE10, iE9);
                    propertyValuesHolderOfInt3.setEvaluator(new IntEvaluator());
                    ((ValueAnimator) bVar5.c).setValues(propertyValuesHolderOfInt2, propertyValuesHolderOfInt3);
                }
                bVar5.b(j22);
                if (this.f7661f) {
                    float f11 = this.f7660e;
                    Animator animator3 = bVar5.c;
                    if (animator3 != null) {
                        long j23 = (long) (f11 * bVar5.f4146a);
                        if (((ValueAnimator) animator3).getValues() != null && ((ValueAnimator) bVar5.c).getValues().length > 0) {
                            ((ValueAnimator) bVar5.c).setCurrentPlayTime(j23);
                        }
                    }
                } else {
                    bVar5.c();
                }
                this.c = bVar5;
                break;
            case 10:
                int i40 = aVar.f8919j;
                int i41 = aVar.f8918i;
                int i42 = aVar.f8913a;
                float f12 = aVar.f8917h;
                long j24 = aVar.f8925p;
                if (cVar.f7667i == null) {
                    cVar.f7667i = new com.rd.animation.type.h(cVar.f7668j);
                }
                com.rd.animation.type.h hVar2 = cVar.f7667i;
                hVar2.h(i41, i40, i42, f12);
                hVar2.b(j24);
                if (this.f7661f) {
                    hVar2.f(this.f7660e);
                } else {
                    hVar2.c();
                }
                this.c = hVar2;
                break;
        }
    }
}
