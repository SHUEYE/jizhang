package com.ledger.jz.widget;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.view.ViewCompat;
import com.ledger.jz.book.BookCoverActivity;
import com.yalantis.ucrop.UCrop;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {
    public static void a(BookCoverActivity bookCoverActivity, String str, String str2, int i10, int i11, int i12, int i13) {
        Uri uriFromFile = Uri.fromFile(new File(str));
        File file = new File(str2);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdir();
        }
        Uri uriFromFile2 = Uri.fromFile(file);
        UCrop.Options options = new UCrop.Options();
        options.setCompressionFormat(Bitmap.CompressFormat.JPEG);
        options.setCompressionQuality(80);
        options.setHideBottomControls(true);
        options.setToolbarColor(f6.e.b(bookCoverActivity, a6.c.colorSurface, ViewCompat.MEASURED_STATE_MASK));
        options.setToolbarWidgetColor(com.ledger.jz.core.util.c.d(bookCoverActivity));
        options.setToolbarTitle(bookCoverActivity.getString(com.ledger.jz.R.string.action_crop));
        UCrop.of(uriFromFile, uriFromFile2).withAspectRatio(i12, i13).withMaxResultSize(i10, i11).withOptions(options).start(bookCoverActivity);
    }
}
