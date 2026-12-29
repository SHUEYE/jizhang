package com.cxincx.jz.chart;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.cxincx.jz.detail.DetailListActivity;
import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.detail.vm.DetailListViewModel;
import com.cxincx.jz.detail.vm.DetailQueryModel;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.ItemTypeEntity_;
import com.cxincx.jz.entity.TypeEntity;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class ChartDetailListActivity extends DetailListActivity {
    public static final String KEY = "init_chart_detail_param";
    public Params mParams;

    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1265b;
        public String c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1266e;
        public final int describeContents() {
            return 0;
        }
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeByte(this.f1264a ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f1265b ? (byte) 1 : (byte) 0);
            parcel.writeString(this.c);
            parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f1266e ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v15, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v17, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void startChart() {
        DetailFilterModel detailFilterModelCreateFromParcel;
        if (((DetailListViewModel) getViewModel()).getSearchModel().H == null) {
            detailFilterModelCreateFromParcel = new DetailFilterModel();
        } else {
            DetailFilterModel detailFilterModel = ((DetailListViewModel) getViewModel()).getSearchModel().H;
            detailFilterModel.getClass();
            Parcel parcelObtain = Parcel.obtain();
            try {
                detailFilterModel.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                detailFilterModelCreateFromParcel = DetailFilterModel.CREATOR.createFromParcel(parcelObtain);
                parcelObtain.recycle();
            } catch (Throwable th) {
                parcelObtain.recycle();
                throw th;
            }
        }
        DetailFilterModel detailFilterModel2 = detailFilterModelCreateFromParcel;
        DetailQueryModel searchModel = ((DetailListViewModel) getViewModel()).getSearchModel();
        long j3 = searchModel.f1551k;
        if (j3 != -1) {
            detailFilterModel2.f1459h = new long[]{j3};
        } else if (searchModel.f1553m != -1) {
            TypeEntity typeEntity = (TypeEntity) com.cxincx.jz.core.db.h.n(TypeEntity.class).d(searchModel.f1553m);
            long[] jArr = detailFilterModel2.f1459h;
            typeEntity.getClass();
            QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(ItemTypeEntity.class).l();
            queryBuilderL.equal(ItemTypeEntity_.isDelete, false);
            queryBuilderL.equal(ItemTypeEntity_.typeId, typeEntity.id);
            if (jArr != null && jArr.length > 0) {
                queryBuilderL.in(ItemTypeEntity_.id, jArr);
            }
            long j4 = typeEntity.bookId;
            if (j4 > 1) {
                queryBuilderL.equal(ItemTypeEntity_.bookId, j4);
            } else {
                Property<ItemTypeEntity> property = ItemTypeEntity_.bookId;
                androidx.appcompat.app.f.z(queryBuilderL, property, j4, property);
            }
            Query queryD = queryBuilderL.build();
            long[] jArrU = queryD.findIds(0L, 0L);
            queryD.close();
            detailFilterModel2.f1459h = jArrU;
        } else {
            long j9 = searchModel.v;
            if (j9 != -1) {
                detailFilterModel2.f1460i = new long[]{j9};
            } else {
                long j10 = searchModel.f1558r;
                if (j10 != -1) {
                    detailFilterModel2.f1463l = new long[]{j10};
                } else {
                    long j11 = searchModel.f1560t;
                    if (j11 != -1) {
                        detailFilterModel2.f1461j = new long[]{j11};
                    } else {
                        long j12 = searchModel.f1556p;
                        if (j12 != -1) {
                            detailFilterModel2.f1462k = new long[]{j12};
                        }
                    }
                }
            }
        }
        Params params = this.mParams;
        int i10 = params.f1265b ? com.cxincx.jz.R.string.chart_type_speeding_month : com.cxincx.jz.R.string.chart_type_income_month;
        boolean z4 = params.d;
        Date startDate = ((DetailListViewModel) getViewModel()).getStartDate();
        Date endDate = ((DetailListViewModel) getViewModel()).getEndDate();
        Params params2 = this.mParams;
        ChartListActivity.start(this, i10, z4, null, startDate, endDate, params2.f1266e, true, detailFilterModel2, 5, -1L, params2.c);
    }

    public static void startForChart(Context context, DetailQueryModel detailQueryModel, Params params) {
        Intent intent = new Intent(context, (Class<?>) ChartDetailListActivity.class);
        intent.putExtra("init", detailQueryModel);
        intent.putExtra(KEY, params);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(DetailListViewModel detailListViewModel) {
        super.initView(detailListViewModel);
    }
    public void onCreate(@Nullable Bundle bundle) {
        this.mParams = (Params) getIntent().getParcelableExtra(KEY);
        super.onCreate(bundle);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        Params params = this.mParams;
        if (params == null || !params.f1264a) {
            return true;
        }
        getMenuInflater().inflate(com.cxincx.jz.R.menu.activity_menu_chart_detail, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_line_chart) {
            return super.onOptionsItemSelected(menuItem);
        }
        startChart();
        return true;
    }
}
