package m9;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import net.lingala.zip4j.model.enums.RandomAccessFileMode;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends RandomAccessFile implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File[] f7685b;
    public RandomAccessFile c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f7687f;

    public g(File file, String str, File[] fileArr) throws IOException {
        super(file, str);
        this.d = new byte[1];
        this.f7686e = 0;
        super.close();
        if (RandomAccessFileMode.WRITE.getValue().equals(str)) {
            throw new IllegalArgumentException("write mode is not allowed for NumberedSplitRandomAccessFile");
        }
        int i10 = 1;
        for (File file2 : fileArr) {
            String name = file2.getName();
            String strSubstring = !name.contains(".") ? "" : name.substring(name.lastIndexOf(".") + 1);
            try {
                if (i10 != Integer.parseInt(strSubstring)) {
                    throw new IOException("Split file number " + i10 + " does not exist");
                }
                i10++;
            } catch (NumberFormatException unused) {
                throw new IOException(androidx.appcompat.app.f.D("Split file extension not in expected format. Found: ", strSubstring, " expected of format: .001, .002, etc"));
            }
        }
        this.c = new RandomAccessFile(file, str);
        this.f7685b = fileArr;
        this.f7684a = file.length();
        this.f7687f = str;
    }

    public final void a(int i10) throws IOException {
        if (this.f7686e == i10) {
            return;
        }
        File[] fileArr = this.f7685b;
        if (i10 > fileArr.length - 1) {
            throw new IOException("split counter greater than number of split files");
        }
        RandomAccessFile randomAccessFile = this.c;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        this.c = new RandomAccessFile(fileArr[i10], this.f7687f);
        this.f7686e = i10;
    }
    public final void close() throws IOException {
        RandomAccessFile randomAccessFile = this.c;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        super.close();
    }
    public final long getFilePointer() throws IOException {
        return this.c.getFilePointer();
    }
    public final long length() throws IOException {
        return this.c.length();
    }
    public final int read() throws IOException {
        byte[] bArr = this.d;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.c.read(bArr, i10, i11);
        if (i12 != -1) {
            return i12;
        }
        int i13 = this.f7686e;
        if (i13 == this.f7685b.length - 1) {
            return -1;
        }
        a(i13 + 1);
        return read(bArr, i10, i11);
    }
    public final void seek(long j3) throws IOException {
        long j4 = this.f7684a;
        int i10 = (int) (j3 / j4);
        if (i10 != this.f7686e) {
            a(i10);
        }
        this.c.seek(j3 - (((long) i10) * j4));
    }
    public final void write(int i10) {
        throw new UnsupportedOperationException();
    }
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
        throw null;
    }
    public final void write(byte[] bArr, int i10, int i11) {
        throw new UnsupportedOperationException();
    }
}
