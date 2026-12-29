package j7;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.app.f;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6676b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Looper looper, String str) {
        super(looper);
        looper.getClass();
        str.getClass();
        this.f6675a = str;
        this.f6676b = 512000;
    }
    public final void handleMessage(Message message) {
        String str = (String) message.obj;
        String str2 = this.f6675a;
        str2.getClass();
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "logs".concat("_0.csv"));
        FileWriter fileWriter = null;
        int i10 = 0;
        File file3 = null;
        while (file2.exists()) {
            i10++;
            file3 = file2;
            file2 = new File(file, f.h(i10, "logs_", ".csv"));
        }
        if (file3 != null && file3.length() < this.f6676b) {
            file2 = file3;
        }
        try {
            FileWriter fileWriter2 = new FileWriter(file2, true);
            try {
                str.getClass();
                fileWriter2.append((CharSequence) str);
                fileWriter2.flush();
                fileWriter2.close();
            } catch (IOException unused) {
                fileWriter = fileWriter2;
                if (fileWriter != null) {
                    try {
                        fileWriter.flush();
                        fileWriter.close();
                    } catch (IOException unused2) {
                    }
                }
            }
        } catch (IOException unused3) {
        }
    }
}
