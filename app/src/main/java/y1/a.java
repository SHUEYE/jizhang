package y1;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements ThreadFactory {
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable);
    }
}
