package com.cxincx.jz.core.db;

import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.TagEntity;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements io.objectbox.query.QueryFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailFilterModel f325b;

    public /* synthetic */ o(DetailFilterModel detailFilterModel, int i10) {
        this.f324a = i10;
        this.f325b = detailFilterModel;
    }
    @Override
    public final boolean keep(Object obj) {
        return b(obj);
    }

    public final boolean b(Object obj) {
        boolean z4;
        boolean zB;
        boolean z7;
        boolean zB2;
        switch (this.f324a) {
            case 0:
                DetailEntity detailEntity = (DetailEntity) obj;
                DetailFilterModel detailFilterModel = this.f325b;
                if (detailFilterModel.f1462k == null || !k0.a.C(detailEntity.members)) {
                    z4 = false;
                } else {
                    Iterator<MemberEntity> it = detailEntity.members.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (k0.a.A(detailFilterModel.f1462k, it.next().id)) {
                                z4 = true;
                            }
                        } else {
                            z4 = false;
                        }
                    }
                }
                long[] jArr = detailFilterModel.f1461j;
                if (jArr != null) {
                    zB = k0.a.A(jArr, 0L) ? k0.a.B(detailEntity.tags) : false;
                    if (!zB) {
                        Iterator<TagEntity> it2 = detailEntity.tags.iterator();
                        while (it2.hasNext()) {
                            if (k0.a.A(detailFilterModel.f1461j, it2.next().id)) {
                                zB = true;
                            }
                        }
                    }
                } else {
                    zB = false;
                }
                if (detailFilterModel.f1462k == null || detailFilterModel.f1461j == null) {
                    if (z4 || zB) {
                        return true;
                    }
                } else if (z4 && zB) {
                    return true;
                }
                return false;
            default:
                DetailEntity detailEntity2 = (DetailEntity) obj;
                DetailFilterModel detailFilterModel2 = this.f325b;
                if (detailFilterModel2.f1462k == null || !k0.a.C(detailEntity2.members)) {
                    z7 = false;
                } else {
                    Iterator<MemberEntity> it3 = detailEntity2.members.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (k0.a.A(detailFilterModel2.f1462k, it3.next().id)) {
                                z7 = true;
                            }
                        } else {
                            z7 = false;
                        }
                    }
                }
                long[] jArr2 = detailFilterModel2.f1461j;
                if (jArr2 != null) {
                    zB2 = k0.a.A(jArr2, 0L) ? k0.a.B(detailEntity2.tags) : false;
                    if (!zB2) {
                        Iterator<TagEntity> it4 = detailEntity2.tags.iterator();
                        while (it4.hasNext()) {
                            if (k0.a.A(detailFilterModel2.f1461j, it4.next().id)) {
                                zB2 = true;
                            }
                        }
                    }
                } else {
                    zB2 = false;
                }
                if (detailFilterModel2.f1462k == null || detailFilterModel2.f1461j == null) {
                    if (z7 || zB2) {
                        return true;
                    }
                } else if (z7 && zB2) {
                    return true;
                }
                return false;
        }
    }
}
