package com.cxincx.jz.detail.vm;

import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.TagEntity;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements io.objectbox.query.QueryFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f1598b;

    public /* synthetic */ h(Runnable runnable, int i10) {
        this.f1597a = i10;
        this.f1598b = runnable;
    }
    @Override
    public final boolean keep(Object obj) {
        return b(obj);
    }
    public final boolean b(Object obj) {
        boolean z4;
        long[] jArr;
        boolean zB;
        boolean zB2;
        boolean z7;
        boolean zB3;
        switch (this.f1597a) {
            case 0:
                DetailEntity detailEntity = (DetailEntity) obj;
                i iVar = (i) this.f1598b;
                long j3 = iVar.f1599a.mSearchModel.f1556p;
                DetailListViewModel detailListViewModel = iVar.f1599a;
                if (j3 != -1 && k0.a.C(detailEntity.members)) {
                    Iterator<MemberEntity> it = detailEntity.members.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z4 = false;
                        } else if (it.next().id == detailListViewModel.mSearchModel.f1556p) {
                            z4 = true;
                        }
                    }
                } else if (detailListViewModel.mSearchModel.f1557q == null || !k0.a.C(detailEntity.members)) {
                    DetailFilterModel detailFilterModel = detailListViewModel.mSearchModel.H;
                    if (detailFilterModel != null && detailFilterModel.f1462k != null && k0.a.C(detailEntity.members)) {
                        Iterator<MemberEntity> it2 = detailEntity.members.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z4 = false;
                            } else if (k0.a.A(detailListViewModel.mSearchModel.H.f1462k, it2.next().id)) {
                            }
                        }
                    }
                    z4 = true;
                } else {
                    Iterator<MemberEntity> it3 = detailEntity.members.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z4 = false;
                        } else if (k0.a.A(detailListViewModel.mSearchModel.f1557q, it3.next().id)) {
                            z4 = true;
                        }
                    }
                }
                DetailQueryModel detailQueryModel = detailListViewModel.mSearchModel;
                long j4 = detailQueryModel.f1560t;
                if (j4 == -1) {
                    long[] jArr2 = detailQueryModel.f1561u;
                    if (jArr2 != null) {
                        zB = k0.a.A(jArr2, 0L) ? k0.a.B(detailEntity.tags) : false;
                        if (!zB && k0.a.C(detailEntity.tags)) {
                            Iterator<TagEntity> it4 = detailEntity.tags.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    if (k0.a.A(detailListViewModel.mSearchModel.f1561u, it4.next().id)) {
                                        zB2 = true;
                                    }
                                }
                            }
                        }
                        zB2 = zB;
                    } else {
                        DetailFilterModel detailFilterModel2 = detailQueryModel.H;
                        if (detailFilterModel2 != null && (jArr = detailFilterModel2.f1461j) != null) {
                            zB = k0.a.A(jArr, 0L) ? k0.a.B(detailEntity.tags) : false;
                            if (!zB) {
                                Iterator<TagEntity> it5 = detailEntity.tags.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        if (k0.a.A(detailListViewModel.mSearchModel.H.f1461j, it5.next().id)) {
                                        }
                                    }
                                }
                            }
                            zB2 = zB;
                        }
                        zB2 = true;
                    }
                } else if (j4 == 0) {
                    zB2 = k0.a.B(detailEntity.tags);
                } else {
                    if (k0.a.C(detailEntity.tags)) {
                        Iterator<TagEntity> it6 = detailEntity.tags.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                if (it6.next().id == detailListViewModel.mSearchModel.f1560t) {
                                    zB2 = true;
                                }
                            }
                        }
                    }
                    zB2 = false;
                }
                return z4 && zB2;
            default:
                DetailEntity detailEntity2 = (DetailEntity) obj;
                l lVar = (l) this.f1598b;
                long[] jArr3 = lVar.f1604a.mFilterModel.f1462k;
                PreFragmentViewModel preFragmentViewModel = lVar.f1604a;
                if (jArr3 == null || !k0.a.C(detailEntity2.members)) {
                    z7 = false;
                } else {
                    Iterator<MemberEntity> it7 = detailEntity2.members.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            z7 = false;
                        } else if (k0.a.A(preFragmentViewModel.mFilterModel.f1462k, it7.next().id)) {
                            z7 = true;
                        }
                    }
                }
                if (preFragmentViewModel.mFilterModel.f1461j != null) {
                    zB3 = k0.a.A(preFragmentViewModel.mFilterModel.f1461j, 0L) ? k0.a.B(detailEntity2.tags) : false;
                    if (!zB3) {
                        Iterator<TagEntity> it8 = detailEntity2.tags.iterator();
                        while (it8.hasNext()) {
                            if (k0.a.A(preFragmentViewModel.mFilterModel.f1461j, it8.next().id)) {
                                zB3 = true;
                            }
                        }
                    }
                } else {
                    zB3 = false;
                }
                if (preFragmentViewModel.mFilterModel.f1462k == null || preFragmentViewModel.mFilterModel.f1461j == null) {
                    if (z7 || zB3) {
                        return true;
                    }
                } else if (z7 && zB3) {
                    return true;
                }
                return false;
        }
    }
}
