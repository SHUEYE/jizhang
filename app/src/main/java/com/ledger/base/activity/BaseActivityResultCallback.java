package com.ledger.base.activity;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseActivityResultCallback implements ActivityResultCallback<ActivityResult> {
    public abstract void onActivityResult(int i10, Intent intent);

    /* JADX DEBUG: Method merged with bridge method: onActivityResult(Ljava/lang/Object;)V */
    public void onActivityResult(ActivityResult activityResult) {
        onActivityResult(activityResult.getResultCode(), activityResult.getData());
    }
}
