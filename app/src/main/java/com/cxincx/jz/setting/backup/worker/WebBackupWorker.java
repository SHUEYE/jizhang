package com.cxincx.jz.setting.backup.worker;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.ListenableWorker;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.cxincx.base.activity.BaseApplication;
import j7.c;

/* JADX INFO: loaded from: classes3.dex */
public class WebBackupWorker extends Worker {
    public static final String ID = "WebBackup";

    public WebBackupWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static void cancelRequest() {
        c.a("WebBackupWorker cancelRequest");
        WorkManager.getInstance(BaseApplication.f1092a).cancelAllWorkByTag(ID);
    }
    @NonNull
    public ListenableWorker.Result doWork() {
        return ListenableWorker.Result.success();
    }
}
