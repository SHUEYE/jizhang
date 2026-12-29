package h4;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements FileFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ int f6336a;
    public final boolean accept(File file) {
        switch (this.f6336a) {
            case 0:
                return file.getName().startsWith("记账模板");
            default:
                return Pattern.matches("cpu[0-9]+", file.getName());
        }
    }
}
