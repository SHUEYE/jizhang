package fa;

import da.m;
import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f6282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c4.b[] f6283b;

    public a(Class cls, c4.b[] bVarArr) {
        this.f6282a = cls;
        this.f6283b = bVarArr;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Class */
    /* JADX WARN: Multi-variable type inference failed */
    public final m a(String str, Class cls, ThreadMode threadMode) {
        Class cls2 = this.f6282a;
        try {
            return new m(cls2.getDeclaredMethod(str, cls), cls, threadMode, 0, false);
        } catch (NoSuchMethodException e2) {
            throw new EventBusException("Could not find subscriber method in " + cls2 + ". Maybe a missing ProGuard rule?", e2);
        }
    }
}
