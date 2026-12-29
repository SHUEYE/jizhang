package m9;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import net.lingala.zip4j.model.enums.RandomAccessFileMode;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RandomAccessFile f7697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f7698b;
    public int c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f7700f;
    public final void a(o9.e eVar) throws IOException {
        if (this.d) {
            int i10 = this.f7699e;
            int i11 = eVar.v;
            if (i10 != i11) {
                b(i11);
                this.f7699e = eVar.v;
            }
        }
        this.f7697a.seek(eVar.f7991x);
    }

    public final void b(int i10) throws IOException {
        int i11 = this.c;
        File file = this.f7698b;
        if (i10 != i11) {
            String canonicalPath = file.getCanonicalPath();
            file = new File(canonicalPath.substring(0, canonicalPath.lastIndexOf(".")) + (i10 >= 9 ? ".z" : ".z0") + (i10 + 1));
        }
        if (file.exists()) {
            this.f7697a.close();
            this.f7697a = new RandomAccessFile(file, RandomAccessFileMode.READ.getValue());
        } else {
            throw new FileNotFoundException("zip split file does not exist: " + file);
        }
    }
    public final void close() throws IOException {
        RandomAccessFile randomAccessFile = this.f7697a;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
    }
    public final int read() throws IOException {
        byte[] bArr = this.f7700f;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0];
    }
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f7697a.read(bArr, i10, i11);
        if ((i12 == i11 && i12 != -1) || !this.d) {
            return i12;
        }
        b(this.f7699e + 1);
        this.f7699e++;
        if (i12 < 0) {
            i12 = 0;
        }
        int i13 = this.f7697a.read(bArr, i12, i11 - i12);
        return i13 > 0 ? i12 + i13 : i12;
    }
}
