package com.ledger.base.utils.io;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class FileUtils$FileExistsException extends IOException {
    public static final long serialVersionUID = 1;

    public FileUtils$FileExistsException() {
    }

    public FileUtils$FileExistsException(File file) {
        super("File " + file + " exists");
    }

    public FileUtils$FileExistsException(String str) {
        super(str);
    }
}
