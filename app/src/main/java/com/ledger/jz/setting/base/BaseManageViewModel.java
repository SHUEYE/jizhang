package com.ledger.jz.setting.base;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.setting.base.h;
import com.ledger.jz.setting.base.i;
import com.hjq.toast.Toaster;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseManageViewModel<GroupModel extends i, ChildModel extends h> extends BaseViewModel {
    public static final int MOVE_CHILD = 1;
    public static final int MOVE_CHILD_WITH_DELETE = 2;
    public static final int MOVE_NONE = 0;
    public ChildModel mMoveEntity;
    public final MutableLiveData<List<GroupModel>> mGroupLiveData = new MutableLiveData<>();
    public final MutableLiveData<List<ChildModel>> mChildLiveData = new MutableLiveData<>();
    public final MutableLiveData<HashSet<ChildModel>> mSelectSet = new MutableLiveData<>(new HashSet());
    public boolean mBatchMode = false;
    public int mMoveMode = 0;
    public long mBookId = com.ledger.jz.core.state.d.c();

    public void copyAll(long j3) {
        copyToOtherBook(this.mSelectSet.getValue(), j3);
        selectNone();
        Toaster.show(com.ledger.jz.R.string.copy_success);
    }

    public abstract void copyToOtherBook(Collection<ChildModel> collection, long j3);

    public void deleteAll() {
        HashSet<ChildModel> value = this.mSelectSet.getValue();
        if (value != null && value.size() > 0) {
            Iterator<ChildModel> it = value.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
            updateChildToDB(value);
        }
        selectNone();
        Toaster.show(com.ledger.jz.R.string.delete_success);
        loadData();
    }

    public List<ChildModel> getAllChildModel() {
        List<GroupModel> value = this.mGroupLiveData.getValue();
        if (value == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<GroupModel> it = value.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().f());
        }
        return arrayList;
    }

    public long getBookId() {
        return this.mBookId;
    }

    public MutableLiveData<List<ChildModel>> getChildLiveData() {
        return this.mChildLiveData;
    }

    public MutableLiveData<List<GroupModel>> getGroupLiveData() {
        return this.mGroupLiveData;
    }

    public ChildModel getMoveEntity() {
        return this.mMoveEntity;
    }

    public int getMoveMode() {
        return this.mMoveMode;
    }

    public MutableLiveData<HashSet<ChildModel>> getSelectSet() {
        return this.mSelectSet;
    }

    public abstract boolean hasGroup();

    public boolean isBatchMode() {
        return this.mBatchMode;
    }

    public boolean isMoveMode() {
        return this.mMoveMode != 0;
    }

    public abstract void moveDetail(ChildModel childmodel, ChildModel childmodel2, boolean z4);

    public abstract List<ChildModel> searchKeyword(String str);

    public void selectAll() {
        List<ChildModel> value = this.mChildLiveData.getValue();
        if (k0.a.C(value)) {
            HashSet<ChildModel> value2 = this.mSelectSet.getValue();
            value2.clear();
            Iterator<ChildModel> it = value.iterator();
            while (it.hasNext()) {
                value2.add(it.next());
            }
            this.mSelectSet.setValue(value2);
        }
    }

    public void selectGroup(GroupModel groupmodel, BaseManageGroupAdapter<GroupModel, ChildModel, ?> baseManageGroupAdapter) {
        List<ChildModel> listF = groupmodel.f();
        int iIsGroupSelected = baseManageGroupAdapter.isGroupSelected(listF);
        HashSet<ChildModel> value = this.mSelectSet.getValue();
        if (iIsGroupSelected == 1) {
            value.removeAll(listF);
        } else {
            value.addAll(listF);
        }
        this.mSelectSet.setValue(value);
    }

    public void selectItem(ChildModel childmodel) {
        HashSet<ChildModel> value = this.mSelectSet.getValue();
        if (value.contains(childmodel)) {
            value.remove(childmodel);
        } else {
            value.add(childmodel);
        }
        this.mSelectSet.setValue(value);
    }

    public void selectNone() {
        HashSet<ChildModel> value = this.mSelectSet.getValue();
        value.clear();
        this.mSelectSet.setValue(value);
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mBookId = bundle.getLong(BaseManageActivity.INIT_BOOK_ID, com.ledger.jz.core.state.d.c());
    }

    public void setBatchMode(boolean z4) {
        this.mBatchMode = z4;
        if (z4) {
            return;
        }
        this.mSelectSet.getValue().clear();
    }

    public void setMoveEntity(ChildModel childmodel) {
        this.mMoveEntity = childmodel;
    }

    public void setMoveMode(int i10) {
        this.mMoveMode = i10;
    }

    public abstract void updateChildToDB(Collection<ChildModel> collection);
}
