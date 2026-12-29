package com.ledger.jz.setting.base;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.setting.base.h;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseEditViewModel<Entity extends h> extends BaseViewModel {
    public static final int FROM_MANAGE_ACTIVITY = 0;
    public static final int FROM_SELECT_DIALOG_MULTI = 2;
    public static final int FROM_SELECT_DIALOG_SINGLE = 1;
    public long mBookId;
    public Entity mEntity;
    public int mFrom;
    public boolean mNewCreate;

    public abstract Entity createNewEntity(long j3, long j4, String str);

    public long getBookId() {
        return this.mBookId;
    }

    public Entity getEntity() {
        return this.mEntity;
    }

    public boolean isNewCreate() {
        return this.mNewCreate;
    }
    public void loadData() {
    }

    public abstract Entity loadEntity(long j3);
    public void setArguments(@NonNull Bundle bundle) {
        long j3 = bundle.getLong("init", -1L);
        this.mBookId = bundle.getLong("init2", com.ledger.jz.core.state.d.c());
        this.mFrom = bundle.getInt("init5", 0);
        if (j3 > 0) {
            this.mNewCreate = false;
            this.mEntity = (Entity) loadEntity(j3);
        } else {
            this.mNewCreate = true;
            this.mEntity = (Entity) createNewEntity(this.mBookId, bundle.getLong("init4", -1L), bundle.getString("init3", ""));
        }
    }

    public void setNewCreate(boolean z4) {
        this.mNewCreate = z4;
    }
}
