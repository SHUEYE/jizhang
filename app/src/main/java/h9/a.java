package h9;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import net.lingala.zip4j.ZipFile;
import net.lingala.zip4j.model.ZipParameters;

public final class a implements Closeable, AutoCloseable {
    private final ZipFile zipFile;

    public a(String path) {
        this.zipFile = new ZipFile(path);
    }

    public a(File file) {
        this.zipFile = new ZipFile(file);
    }

    public a(String path, char[] password) {
        this.zipFile = new ZipFile(path, password);
    }

    public a(File file, char[] password) {
        this.zipFile = new ZipFile(file, password);
    }

    public void a(File file, o9.l params) throws IOException {
        ZipParameters zp = new ZipParameters();
        if (params != null) {
            zp.setEncryptFiles(params.c);
            if (params.d != null) {
                zp.setEncryptionMethod(params.d);
            }
            if (params.f8014f != null) {
                zp.setAesKeyStrength(params.f8014f);
            }
        }
        this.zipFile.addFile(file, zp);
    }

    public void b(File folder) throws IOException {
        this.zipFile.addFolder(folder);
    }

    public void d(String destPath) throws IOException {
        this.zipFile.extractAll(destPath);
    }

    public boolean s() {
        return this.zipFile.isValidZipFile();
    }

    @Override
    public void close() throws IOException {
        this.zipFile.close();
    }
}
