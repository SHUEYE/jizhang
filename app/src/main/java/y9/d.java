package y9;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f9497a = new d();
    public final void close() {
    }
    public final void flush() {
    }
    public final void publish(LogRecord record) {
        int i10;
        int iMin;
        kotlin.jvm.internal.k.e(record, "record");
        CopyOnWriteArraySet copyOnWriteArraySet = c.f9495a;
        String loggerName = record.getLoggerName();
        kotlin.jvm.internal.k.d(loggerName, "record.loggerName");
        int iIntValue = record.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            i10 = 5;
        } else {
            i10 = record.getLevel().intValue() == level.intValue() ? 4 : 3;
        }
        String message = record.getMessage();
        kotlin.jvm.internal.k.d(message, "record.message");
        Throwable thrown = record.getThrown();
        String strT = (String) c.f9496b.get(loggerName);
        if (strT == null) {
            strT = loggerName.length() > 23 ? loggerName.substring(0, 23) : loggerName;
        }
        if (Log.isLoggable(strT, i10)) {
            if (thrown != null) {
                message = message + '\n' + ((Object) Log.getStackTraceString(thrown));
            }
            int length = message.length();
            int i11 = 0;
            while (i11 < length) {
                int iF = message.indexOf('\n', i11);
                if (iF == -1) {
                    iF = length;
                }
                while (true) {
                    iMin = Math.min(iF, i11 + 4000);
                    String strSubstring = message.substring(i11, iMin);
                    kotlin.jvm.internal.k.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(i10, strT, strSubstring);
                    if (iMin >= iF) {
                        break;
                    } else {
                        i11 = iMin;
                    }
                }
                i11 = iMin + 1;
            }
        }
    }
}
