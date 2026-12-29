package com.cxincx.jz.detail.vm;

import android.text.TextUtils;
import com.cxincx.jz.core.db.q;
import com.cxincx.jz.detail.base.BaseDetailListViewModel;
import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import com.cxincx.jz.entity.DetailLinkEntity_;
import com.cxincx.jz.entity.LocationEntity;
import com.cxincx.jz.entity.LocationEntity_;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailListViewModel f1599a;

    public i(DetailListViewModel detailListViewModel) {
        this.f1599a = detailListViewModel;
    }
    public final void run() {
        Date date;
        int[] iArr;
        int[] iArr2;
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        long[] jArr4;
        DetailFilterModel detailFilterModel;
        int[] iArr3;
        Date date2;
        int[] iArr4;
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        DetailListViewModel detailListViewModel = this.f1599a;
        q.R(queryBuilderL, detailListViewModel.mKeyWord);
        DetailQueryModel detailQueryModel = detailListViewModel.mSearchModel;
        if (!detailQueryModel.F) {
            DetailFilterModel detailFilterModel2 = detailQueryModel.H;
            if (detailFilterModel2 == null) {
                queryBuilderL.equal(DetailEntity_.accountBookId, com.cxincx.jz.core.state.d.s().a().id);
            } else {
                long[] jArr5 = detailFilterModel2.f1458f;
                if (jArr5 != null) {
                    queryBuilderL.in(DetailEntity_.accountBookId, jArr5);
                }
            }
        }
        DetailQueryModel detailQueryModel2 = detailListViewModel.mSearchModel;
        if (!detailQueryModel2.G) {
            DetailFilterModel detailFilterModel3 = detailQueryModel2.H;
            if (detailFilterModel3 != null) {
                int[] iArr5 = detailFilterModel3.f1471t;
                if (iArr5 != null && iArr5.length == 1) {
                    if (iArr5[0] == 2) {
                        queryBuilderL.equal(DetailEntity_.isPre, true);
                    } else {
                        Property<DetailEntity> property = DetailEntity_.isPre;
                        com.cxincx.jz.account.vm.e.d(queryBuilderL, property, false, property);
                    }
                }
            } else {
                Property<DetailEntity> property2 = DetailEntity_.isPre;
                com.cxincx.jz.account.vm.e.d(queryBuilderL, property2, false, property2);
            }
        }
        DetailFilterModel detailFilterModel4 = detailListViewModel.mSearchModel.H;
        if (detailFilterModel4 != null && (iArr4 = detailFilterModel4.f1472u) != null && iArr4.length == 1) {
            queryBuilderL.equal(DetailEntity_.refundAccountId, iArr4[0] == 1 ? -100L : 0L);
        }
        DetailQueryModel detailQueryModel3 = detailListViewModel.mSearchModel;
        Date date3 = detailQueryModel3.f1548h;
        if (date3 == null || (date2 = detailQueryModel3.f1549i) == null) {
            DetailFilterModel detailFilterModel5 = detailQueryModel3.H;
            if (detailFilterModel5 != null && ((date = detailFilterModel5.f1455a) != null || detailFilterModel5.f1456b != null)) {
                if (date == null) {
                    queryBuilderL.lessOrEqual(DetailEntity_.time, detailFilterModel5.f1456b);
                } else {
                    Date date4 = detailFilterModel5.f1456b;
                    if (date4 == null) {
                        queryBuilderL.greaterOrEqual(DetailEntity_.time, date);
                    } else {
                        queryBuilderL.between(DetailEntity_.time, date, date4);
                    }
                }
            }
        } else {
            queryBuilderL.between(DetailEntity_.time, date3, date2);
        }
        DetailFilterModel detailFilterModel6 = detailListViewModel.mSearchModel.H;
        if (detailFilterModel6 != null) {
            double d = detailFilterModel6.c;
            if (d != -1.0d || detailFilterModel6.d != -1.0d) {
                double d7 = detailFilterModel6.d;
                if (d7 == -1.0d) {
                    d7 = Double.MAX_VALUE;
                }
                queryBuilderL.between(DetailEntity_.amount, d, d7);
            }
        }
        DetailQueryModel detailQueryModel4 = detailListViewModel.mSearchModel;
        int i10 = detailQueryModel4.f1563x;
        if (i10 != -1) {
            queryBuilderL.equal(DetailEntity_.from, i10);
            DetailQueryModel detailQueryModel5 = detailListViewModel.mSearchModel;
            int i11 = detailQueryModel5.f1563x;
            if (i11 == 3 || i11 == 4) {
                long j3 = detailQueryModel5.D;
                if (j3 > 0) {
                    queryBuilderL.equal(DetailEntity_.cycleId, j3);
                }
            }
        } else {
            DetailFilterModel detailFilterModel7 = detailQueryModel4.H;
            if (detailFilterModel7 != null && (iArr = detailFilterModel7.g) != null) {
                queryBuilderL.in(DetailEntity_.from, iArr);
            }
        }
        long j4 = detailListViewModel.mSearchModel.E;
        if (j4 != -1) {
            queryBuilderL.equal(DetailEntity_.linkId, j4);
        }
        DetailQueryModel detailQueryModel6 = detailListViewModel.mSearchModel;
        if (detailQueryModel6.f1565z) {
            DetailFilterModel detailFilterModel8 = detailQueryModel6.H;
            if (detailFilterModel8 != null && (iArr2 = detailFilterModel8.f1464m) != null) {
                queryBuilderL.in(DetailEntity_.bx, iArr2);
            }
        } else {
            Property<DetailEntity> property3 = DetailEntity_.bx;
            queryBuilderL.isNull(property3);
            queryBuilderL.or();
            queryBuilderL.equal(property3, 0L);
        }
        DetailQueryModel detailQueryModel7 = detailListViewModel.mSearchModel;
        long j9 = detailQueryModel7.f1551k;
        if (j9 != -1) {
            queryBuilderL.equal(DetailEntity_.itemTypeId, j9);
        } else {
            long j10 = detailQueryModel7.f1553m;
            if (j10 != -1) {
                queryBuilderL.equal(DetailEntity_.typeId, j10);
                DetailFilterModel detailFilterModel9 = detailListViewModel.mSearchModel.H;
                if (detailFilterModel9 != null && (jArr2 = detailFilterModel9.f1459h) != null) {
                    queryBuilderL.in(DetailEntity_.itemTypeId, jArr2);
                }
            } else {
                long[] jArr6 = detailQueryModel7.f1552l;
                if (jArr6 != null) {
                    queryBuilderL.in(DetailEntity_.itemTypeId, jArr6);
                } else {
                    DetailFilterModel detailFilterModel10 = detailQueryModel7.H;
                    if (detailFilterModel10 != null && (jArr = detailFilterModel10.f1459h) != null) {
                        queryBuilderL.in(DetailEntity_.itemTypeId, jArr);
                    }
                }
            }
        }
        DetailQueryModel detailQueryModel8 = detailListViewModel.mSearchModel;
        long j11 = detailQueryModel8.v;
        if (j11 != -1) {
            queryBuilderL.equal(DetailEntity_.accountId, j11);
        } else {
            long[] jArr7 = detailQueryModel8.f1562w;
            if (jArr7 != null) {
                queryBuilderL.in(DetailEntity_.accountId, jArr7);
            } else {
                DetailFilterModel detailFilterModel11 = detailQueryModel8.H;
                if (detailFilterModel11 != null && (jArr3 = detailFilterModel11.f1460i) != null) {
                    queryBuilderL.in(DetailEntity_.accountId, jArr3);
                    queryBuilderL.or();
                    queryBuilderL.in(DetailEntity_.account2Id, detailListViewModel.mSearchModel.H.f1460i);
                }
            }
        }
        DetailQueryModel detailQueryModel9 = detailListViewModel.mSearchModel;
        long j12 = detailQueryModel9.f1558r;
        if (j12 == -1) {
            long[] jArr8 = detailQueryModel9.f1559s;
            if (jArr8 != null) {
                queryBuilderL.in(DetailEntity_.shopId, jArr8);
            } else {
                DetailFilterModel detailFilterModel12 = detailQueryModel9.H;
                if (detailFilterModel12 != null && (jArr4 = detailFilterModel12.f1463l) != null) {
                    queryBuilderL.in(DetailEntity_.shopId, jArr4);
                }
            }
        } else if (j12 == 0) {
            Property<DetailEntity> property4 = DetailEntity_.shopId;
            queryBuilderL.isNull(property4);
            queryBuilderL.or();
            queryBuilderL.equal(property4, 0L);
        } else {
            queryBuilderL.equal(DetailEntity_.shopId, j12);
        }
        DetailFilterModel detailFilterModel13 = detailListViewModel.mSearchModel.H;
        if (detailFilterModel13 != null && (iArr3 = detailFilterModel13.f1465n) != null) {
            queryBuilderL.in(DetailEntity_.currency, iArr3);
        }
        DetailQueryModel detailQueryModel10 = detailListViewModel.mSearchModel;
        if (detailQueryModel10.A) {
            queryBuilderL.equal(DetailEntity_.isReimbursement, false);
        } else {
            DetailFilterModel detailFilterModel14 = detailQueryModel10.H;
            if (detailFilterModel14 != null && detailFilterModel14.f1468q != null) {
                queryBuilderL.equal(DetailEntity_.isReimbursement, detailFilterModel14.k());
            }
        }
        DetailQueryModel detailQueryModel11 = detailListViewModel.mSearchModel;
        if (detailQueryModel11.B) {
            Property<DetailEntity> property5 = DetailEntity_.isNotInclude;
            com.cxincx.jz.account.vm.e.d(queryBuilderL, property5, false, property5);
        } else {
            DetailFilterModel detailFilterModel15 = detailQueryModel11.H;
            if (detailFilterModel15 != null && detailFilterModel15.f1469r) {
                queryBuilderL.equal(DetailEntity_.isNotInclude, true);
            }
        }
        DetailFilterModel detailFilterModel16 = detailListViewModel.mSearchModel.H;
        if (detailFilterModel16 != null) {
            if (detailFilterModel16.f1466o) {
                queryBuilderL.greater(DetailEntity_.refundAmount, 0L);
            }
            if (detailListViewModel.mSearchModel.H.f1467p) {
                queryBuilderL.greater(DetailEntity_.preferentialAmount, 0L);
                detailListViewModel.mSearchModel.f1554n = 0;
            }
            if (detailListViewModel.mSearchModel.H.f1474x) {
                Property<DetailEntity> property6 = DetailEntity_.img;
                queryBuilderL.notNull(property6);
                queryBuilderL.notEqual(property6, "{\"s\":[]}", QueryBuilder.StringOrder.CASE_SENSITIVE);
            }
            if (!TextUtils.isEmpty(detailListViewModel.mSearchModel.H.f1457e)) {
                for (String str : detailListViewModel.mSearchModel.H.f1457e.split(" ")) {
                    if (!TextUtils.isEmpty(str)) {
                        queryBuilderL.contains(DetailEntity_.remark, str, QueryBuilder.StringOrder.CASE_INSENSITIVE);
                    }
                }
            }
            if (!TextUtils.isEmpty(detailListViewModel.mSearchModel.H.v)) {
                QueryBuilder queryBuilderB = queryBuilderL.link(DetailEntity_.location);
                Property<LocationEntity> property7 = LocationEntity_.address;
                String str2 = detailListViewModel.mSearchModel.H.v;
                QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_INSENSITIVE;
                queryBuilderB.contains(property7, str2, stringOrder);
                queryBuilderB.or();
                queryBuilderB.contains(LocationEntity_.addressDetail, detailListViewModel.mSearchModel.H.v, stringOrder);
            }
            if (!TextUtils.isEmpty(detailListViewModel.mSearchModel.H.f1473w)) {
                queryBuilderL.link(DetailEntity_.link).contains(DetailLinkEntity_.name, detailListViewModel.mSearchModel.H.f1473w, QueryBuilder.StringOrder.CASE_INSENSITIVE);
            }
        }
        DetailQueryModel detailQueryModel12 = detailListViewModel.mSearchModel;
        int i12 = detailQueryModel12.f1554n;
        if (i12 != -1) {
            queryBuilderL.equal(DetailEntity_.detailType, i12);
        } else {
            int[] iArr6 = detailQueryModel12.f1555o;
            if (iArr6 != null) {
                queryBuilderL.in(DetailEntity_.detailType, iArr6);
            } else if (detailQueryModel12.f1563x != 3) {
                q.S(queryBuilderL);
            }
        }
        if (detailListViewModel.mSearchModel.f1564y) {
            queryBuilderL.order(DetailEntity_.id, 1);
        }
        DetailQueryModel detailQueryModel13 = detailListViewModel.mSearchModel;
        if (detailQueryModel13.f1556p != -1 || detailQueryModel13.f1560t != -1 || detailQueryModel13.f1557q != null || detailQueryModel13.f1561u != null || ((detailFilterModel = detailQueryModel13.H) != null && (detailFilterModel.f1462k != null || detailFilterModel.f1461j != null))) {
            queryBuilderL.filter(new h(this, 0));
        }
        Query queryD = queryBuilderL.build();
        long j13 = detailListViewModel.mSearchModel.C;
        if (j13 > 0) {
            ((BaseDetailListViewModel) detailListViewModel).mDetailList = queryD.find(0L, j13);
        } else {
            ((BaseDetailListViewModel) detailListViewModel).mDetailList = queryD.find();
        }
        queryD.close();
        detailListViewModel.mGroupList.postValue(detailListViewModel.transformData());
    }
}
