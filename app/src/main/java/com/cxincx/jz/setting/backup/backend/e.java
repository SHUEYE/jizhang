package com.cxincx.jz.setting.backup.backend;

import java.io.File;
import java.io.FileFilter;
import com.cxincx.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements FileFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6299b;

    public /* synthetic */ e(String str, int i10) {
        this.f6298a = i10;
        this.f6299b = str;
    }
    public final boolean accept(File file) {
        switch (this.f6298a) {
            case 0:
                String name = file.getName();
                StringBuilder sb = new StringBuilder();
                sb.append(this.f6299b);
                sb.append(File.separator);
                sb.append(name);
                return !l.s(sb.toString()) && d.a(name);
            default:
                String name2 = file.getName();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f6299b);
                sb2.append("/");
                sb2.append(name2);
                return !l.s(sb2.toString()) && d.a(name2);
        }
    }
}
