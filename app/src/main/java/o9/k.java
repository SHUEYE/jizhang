package o9;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8005a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8006b;
    public c c;
    public h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f8007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8008f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public File f8009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8010i;

    public k() {
        new ArrayList();
        this.f8006b = null;
        this.c = new c();
        this.d = new h(4);
        this.f8007e = new i();
        this.f8010i = false;
        this.g = -1L;
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException _e) {
            throw new RuntimeException(_e);
        }
    }
}
