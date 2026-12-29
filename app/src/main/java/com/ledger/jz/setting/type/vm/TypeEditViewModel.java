package com.ledger.jz.setting.type.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.ledger.jz.core.db.h;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.ItemTypeEntity_;
import com.ledger.jz.entity.TypeEntity;
import com.ledger.jz.entity.TypeEntity_;
import com.ledger.jz.setting.recycle.j;
import da.e;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k0.a;
import k3.f;
import l3.b;
import com.ledger.jz.core.util.g;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class TypeEditViewModel extends BaseViewModel {
    public static final int BG_COUNT = 14;
    public int mDetailType;
    public boolean mEditBigType;
    public boolean mEditMode;
    public boolean mFromSelectDialog;
    public long mInitTypeId;
    public ItemTypeEntity mItemTypeEntity;
    public List<String> mTempFile;
    public int mTint;
    public TypeEntity mTypeEntity;

    public void clearTempFile() {
        if (a.C(this.mTempFile)) {
            g.a(new j(20, this));
        }
    }

    public int getDetailType() {
        return this.mDetailType;
    }

    public ItemTypeEntity getItemTypeEntity() {
        return this.mItemTypeEntity;
    }

    public List<String> getTempFile() {
        if (this.mTempFile == null) {
            this.mTempFile = new ArrayList();
        }
        return this.mTempFile;
    }

    public int getTint() {
        return this.mTint;
    }

    public TypeEntity getTypeEntity() {
        return this.mTypeEntity;
    }

    public boolean isEditBigType() {
        return this.mEditBigType;
    }

    public boolean isEditMode() {
        return this.mEditMode;
    }

    public boolean isOnlyEditIcon() {
        if (this.mEditBigType) {
            return false;
        }
        return TypeManageViewModel.isOnlyEditIcon(this.mItemTypeEntity);
    }
    public void loadData() {
    }

    public long save(String str, boolean z4) {
        String str2;
        String str3;
        boolean z7 = false;
        if (this.mEditBigType) {
            boolean z10 = (!this.mEditMode || (str3 = this.mTypeEntity.name) == null || str3.equals(str)) ? false : true;
            this.mTypeEntity.name = str;
            h.n(TypeEntity.class).j(this.mTypeEntity);
            if (z4) {
                List listF = this.mTypeEntity.f();
                if (a.C(listF)) {
                    Iterator it = listF.iterator();
                    while (it.hasNext()) {
                        ((ItemTypeEntity) it.next()).tint = this.mTypeEntity.tint;
                    }
                    h.n(ItemTypeEntity.class).k(listF);
                    e.b().e(new f(1));
                }
            }
            if (z10) {
                h.I(new a8.e(25, this, str));
            }
            if (this.mEditMode) {
                e.b().e(new f(0));
            }
            return this.mTypeEntity.id;
        }
        boolean z11 = (!this.mEditMode || (str2 = this.mItemTypeEntity.name) == null || str2.equals(str)) ? false : true;
        if (this.mEditMode && this.mInitTypeId != this.mTypeEntity.id) {
            z7 = true;
        }
        this.mItemTypeEntity.name = str;
        h.n(ItemTypeEntity.class).j(this.mItemTypeEntity);
        if (z11 || z7) {
            h.I(new h5.a(this, z11, str, z7));
        }
        if (this.mEditMode) {
            e eVarB = e.b();
            f fVar = new f(1);
            fVar.f7172a = 1;
            eVarB.e(fVar);
        }
        e eVarB2 = e.b();
        long j3 = this.mItemTypeEntity.id;
        boolean z12 = !this.mEditMode;
        boolean z13 = this.mFromSelectDialog;
        k3.h hVar = new k3.h();
        hVar.f7174a = j3;
        hVar.f7175b = z12;
        hVar.c = z13;
        eVarB2.e(hVar);
        return this.mItemTypeEntity.id;
    }
    public void setArguments(@NonNull Bundle bundle) {
        long j3 = bundle.getLong("init");
        if (j3 > 0) {
            this.mTypeEntity = (TypeEntity) h.n(TypeEntity.class).d(j3);
        }
        this.mDetailType = bundle.getInt("init6", 0);
        this.mFromSelectDialog = bundle.getBoolean("init7", false);
        if (bundle.getBoolean("init4", false)) {
            this.mEditBigType = true;
            TypeEntity typeEntity = this.mTypeEntity;
            if (typeEntity == null) {
                TypeEntity typeEntity2 = new TypeEntity();
                this.mTypeEntity = typeEntity2;
                typeEntity2.detailType = this.mDetailType;
                typeEntity2.bookId = bundle.getLong("init5", d.s().a().id);
            } else {
                this.mEditMode = true;
                if (b.f(typeEntity.icon)) {
                    getTempFile().add(this.mTypeEntity.icon);
                }
            }
        } else {
            this.mEditBigType = false;
            long j4 = bundle.getLong("init2", -1L);
            if (j4 > 0) {
                ItemTypeEntity itemTypeEntity = (ItemTypeEntity) h.n(ItemTypeEntity.class).d(j4);
                this.mItemTypeEntity = itemTypeEntity;
                this.mEditMode = true;
                this.mInitTypeId = itemTypeEntity.type.getTargetId();
                if (b.f(this.mItemTypeEntity.icon)) {
                    getTempFile().add(this.mItemTypeEntity.icon);
                }
            } else {
                ItemTypeEntity itemTypeEntity2 = new ItemTypeEntity();
                this.mItemTypeEntity = itemTypeEntity2;
                TypeEntity typeEntity3 = this.mTypeEntity;
                itemTypeEntity2.detailType = typeEntity3.detailType;
                itemTypeEntity2.tint = typeEntity3.tint;
                itemTypeEntity2.type.setTarget(typeEntity3);
                ItemTypeEntity itemTypeEntity3 = this.mItemTypeEntity;
                itemTypeEntity3.bookId = this.mTypeEntity.bookId;
                itemTypeEntity3.name = bundle.getString("init3", "");
            }
        }
        if (this.mEditBigType) {
            this.mTint = this.mTypeEntity.tint;
        } else {
            this.mTint = this.mItemTypeEntity.tint;
        }
        if (this.mTint > 14) {
            this.mTint = 0;
        }
    }

    public void setItemTypeEntity(ItemTypeEntity itemTypeEntity) {
        this.mItemTypeEntity = itemTypeEntity;
    }

    public void setTint(int i10) {
        this.mTint = i10;
    }

    public void setTypeEntity(TypeEntity typeEntity) {
        this.mTypeEntity = typeEntity;
        ItemTypeEntity itemTypeEntity = this.mItemTypeEntity;
        if (itemTypeEntity != null) {
            itemTypeEntity.type.setTarget(typeEntity);
        }
    }

    public boolean verifyItemName(String str) {
        if (this.mEditBigType) {
            QueryBuilder queryBuilderL = h.n(TypeEntity.class).l();
            queryBuilderL.equal(TypeEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
            queryBuilderL.equal(TypeEntity_.isDelete, false);
            queryBuilderL.equal(TypeEntity_.detailType, this.mTypeEntity.detailType);
            long j3 = this.mTypeEntity.bookId;
            if (j3 > 1) {
                queryBuilderL.equal(TypeEntity_.bookId, j3);
            } else {
                Property<TypeEntity> property = TypeEntity_.bookId;
                androidx.appcompat.app.f.z(queryBuilderL, property, j3, property);
            }
            Query queryD = queryBuilderL.build();
            TypeEntity typeEntity = (TypeEntity) queryD.findFirst();
            queryD.close();
            if (typeEntity == null || typeEntity.id == this.mTypeEntity.id) {
                return true;
            }
        } else {
            QueryBuilder queryBuilderL2 = h.n(ItemTypeEntity.class).l();
            queryBuilderL2.equal(ItemTypeEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
            queryBuilderL2.equal(ItemTypeEntity_.isDelete, false);
            queryBuilderL2.equal(ItemTypeEntity_.detailType, this.mTypeEntity.detailType);
            queryBuilderL2.equal(ItemTypeEntity_.typeId, this.mTypeEntity.id);
            long j4 = this.mTypeEntity.bookId;
            if (j4 > 1) {
                queryBuilderL2.equal(ItemTypeEntity_.bookId, j4);
            } else {
                Property<ItemTypeEntity> property2 = ItemTypeEntity_.bookId;
                androidx.appcompat.app.f.z(queryBuilderL2, property2, j4, property2);
            }
            Query queryD2 = queryBuilderL2.build();
            ItemTypeEntity itemTypeEntity = (ItemTypeEntity) queryD2.findFirst();
            queryD2.close();
            if (itemTypeEntity == null || itemTypeEntity.id == this.mItemTypeEntity.id) {
                return true;
            }
        }
        return false;
    }
}
