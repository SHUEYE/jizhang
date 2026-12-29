package com.cxincx.jz.detail.search.vm;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.appcompat.app.f;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.jz.core.db.h;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.AccountBookEntity_;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AccountEntity_;
import com.cxincx.jz.entity.CommonFilterEntity;
import com.cxincx.jz.entity.CurrencyEntity;
import com.cxincx.jz.entity.CurrencyEntity_;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.ItemTypeEntity_;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.MemberEntity_;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.ShopEntity_;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.entity.TagEntity_;
import io.objectbox.Property;
import io.objectbox.query.PropertyQuery;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import k0.a;
import o1.i;
import com.cxincx.jz.core.util.g;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class SearchFilterViewModel extends BaseViewModel {
    public static final int MAX_COUNT = 3;
    public int mDetailTypeMode;
    public DetailFilterModel mFilterModel;
    public int mFrom;
    public final MutableLiveData<List<CommonFilterEntity>> mLiveData = new MutableLiveData<>();

    public static String getAccountName(@NonNull long[] jArr) {
        QueryBuilder queryBuilderL = h.n(AccountEntity.class).l();
        queryBuilderL.in(AccountEntity_.id, getQueryArray(jArr));
        Query queryD = queryBuilderL.build();
        String[] strArrA = (queryD).property(AccountEntity_.name).findStrings();
        queryD.close();
        return getName(strArrA, jArr.length);
    }

    public static String getBookName(@NonNull long[] jArr) {
        QueryBuilder queryBuilderL = h.n(AccountBookEntity.class).l();
        queryBuilderL.in(AccountBookEntity_.id, getQueryArray(jArr));
        Query queryD = queryBuilderL.build();
        String[] strArrA = (queryD).property(AccountBookEntity_.name).findStrings();
        queryD.close();
        return getName(strArrA, jArr.length);
    }

    public static String getBudgetName(@NonNull int[] iArr) {
        StringBuilder sb = new StringBuilder();
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb.append(iArr[i10] == 1 ? "计入预算" : "不计入预算");
            if (i10 < length - 1) {
                sb.append("，");
            }
        }
        return sb.toString();
    }

    public static String getBxName(@NonNull int[] iArr) {
        StringBuilder sb = new StringBuilder();
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb.append(DetailEntity.g(iArr[i10]));
            if (i10 < length - 1) {
                sb.append("，");
            }
        }
        return sb.toString();
    }

    public static String getCheckName(@NonNull int[] iArr) {
        StringBuilder sb = new StringBuilder();
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb.append(iArr[i10] == 1 ? "已核对" : "未核对");
            if (i10 < length - 1) {
                sb.append("，");
            }
        }
        return sb.toString();
    }

    public static String getCurrencyName(@NonNull int[] iArr) {
        long[] jArr;
        QueryBuilder queryBuilderL = h.n(CurrencyEntity.class).l();
        Property<CurrencyEntity> property = CurrencyEntity_.id;
        if (iArr == null) {
            jArr = null;
        } else {
            jArr = new long[iArr.length];
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                jArr[i10] = iArr[i10];
            }
        }
        queryBuilderL.in(property, getQueryArray(jArr));
        Query queryD = queryBuilderL.build();
        String[] strArrA = (queryD).property(CurrencyEntity_.name).findStrings();
        queryD.close();
        String name = getName(strArrA, iArr.length);
        if (!a.z(iArr, 0)) {
            return name;
        }
        if (TextUtils.isEmpty(name)) {
            return CurrencyEntity.RMB.name;
        }
        return CurrencyEntity.RMB.name + "，" + name;
    }

    public static String getFromName(@NonNull int[] iArr) {
        StringBuilder sb = new StringBuilder();
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb.append(DetailEntity.j(iArr[i10]));
            if (i10 < length - 1) {
                sb.append("，");
            }
        }
        return sb.toString();
    }

    public static String getMemberName(@NonNull long[] jArr) {
        QueryBuilder queryBuilderL = h.n(MemberEntity.class).l();
        queryBuilderL.in(MemberEntity_.id, getQueryArray(jArr));
        Query queryD = queryBuilderL.build();
        String[] strArrA = (queryD).property(MemberEntity_.name).findStrings();
        queryD.close();
        return getName(strArrA, jArr.length);
    }

    public static String getName(String[] strArr, int i10) {
        StringBuilder sb = new StringBuilder();
        for (int i11 = 0; i11 < strArr.length; i11++) {
            sb.append(strArr[i11]);
            if (i11 < strArr.length - 1) {
                sb.append("，");
            }
        }
        if (i10 > 3) {
            sb.append("等");
            sb.append(i10);
            sb.append("个");
        }
        return sb.toString();
    }

    public static String getPreName(@NonNull int[] iArr) {
        StringBuilder sb = new StringBuilder();
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb.append(iArr[i10] == 1 ? "正常" : "应收应付");
            if (i10 < length - 1) {
                sb.append("，");
            }
        }
        return sb.toString();
    }

    public static long[] getQueryArray(@NonNull long[] jArr) {
        return jArr.length > 3 ? Arrays.copyOf(jArr, 3) : jArr;
    }

    public static String getShopName(@NonNull long[] jArr) {
        QueryBuilder queryBuilderL = h.n(ShopEntity.class).l();
        queryBuilderL.in(ShopEntity_.id, getQueryArray(jArr));
        Query queryD = queryBuilderL.build();
        String[] strArrA = (queryD).property(ShopEntity_.name).findStrings();
        queryD.close();
        String name = getName(strArrA, jArr.length);
        if (a.A(jArr, 0L)) {
            return TextUtils.isEmpty(name) ? "无商家" : f.C("无商家，", name);
        }
        return name;
    }

    public static String getTagName(@NonNull long[] jArr) {
        QueryBuilder queryBuilderL = h.n(TagEntity.class).l();
        queryBuilderL.in(TagEntity_.id, getQueryArray(jArr));
        Query queryD = queryBuilderL.build();
        String[] strArrA = (queryD).property(TagEntity_.name).findStrings();
        queryD.close();
        String name = getName(strArrA, jArr.length);
        if (a.A(jArr, 0L)) {
            return TextUtils.isEmpty(name) ? "无标签" : f.C("无标签，", name);
        }
        return name;
    }

    public static String getTypeName(@NonNull long[] jArr) {
        QueryBuilder queryBuilderL = h.n(ItemTypeEntity.class).l();
        queryBuilderL.in(ItemTypeEntity_.id, getQueryArray(jArr));
        Query queryD = queryBuilderL.build();
        String[] strArrA = (queryD).property(ItemTypeEntity_.name).findStrings();
        queryD.close();
        return getName(strArrA, jArr.length);
    }

    public CommonFilterEntity addCommonFilter(String str) {
        CommonFilterEntity commonFilterEntity = new CommonFilterEntity();
        commonFilterEntity.bookId = (((long) (this.mFrom + 1)) * 10000000000000000L) + d.c();
        commonFilterEntity.text = str;
        commonFilterEntity.order = System.currentTimeMillis();
        commonFilterEntity.filter = this.mFilterModel;
        h.n(CommonFilterEntity.class).j(commonFilterEntity);
        return commonFilterEntity;
    }

    public void deleteCommonFilter(CommonFilterEntity commonFilterEntity) {
        h.n(CommonFilterEntity.class).p(commonFilterEntity);
    }

    public int getDetailTypeMode() {
        return this.mDetailTypeMode;
    }

    public DetailFilterModel getFilterModel() {
        if (this.mFilterModel == null) {
            this.mFilterModel = new DetailFilterModel();
        }
        return this.mFilterModel;
    }

    public MutableLiveData<List<CommonFilterEntity>> getLiveData() {
        return this.mLiveData;
    }

    public boolean isFromAccount() {
        return this.mFrom == 3;
    }

    public boolean isFromBx() {
        return this.mFrom == 1;
    }

    public boolean isFromCalendar() {
        return this.mFrom == 5;
    }

    public boolean isFromChart() {
        return this.mFrom == 2;
    }

    public boolean isFromPreIncome() {
        return this.mFrom == 4;
    }

    public boolean isFromSearch() {
        return this.mFrom == 0;
    }

    public boolean isSameName(String str) {
        List<CommonFilterEntity> value = this.mLiveData.getValue();
        if (value == null) {
            return false;
        }
        Iterator<CommonFilterEntity> it = value.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().text)) {
                return true;
            }
        }
        return false;
    }
    public void loadData() {
        g.a(new i(1, this));
    }

    public void resetFilterModel() {
        this.mFilterModel = new DetailFilterModel();
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mFilterModel = (DetailFilterModel) bundle.getParcelable("init");
        this.mFrom = bundle.getInt("init2", 0);
        this.mDetailTypeMode = bundle.getInt("init3", 0);
    }

    public void useCommon(CommonFilterEntity commonFilterEntity) {
        commonFilterEntity.order = System.currentTimeMillis();
        h.n(CommonFilterEntity.class).j(commonFilterEntity);
    }
}
