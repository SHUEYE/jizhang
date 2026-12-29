package o0;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import com.cxincx.jz.account.AccountDetailActivity;
import com.cxincx.jz.account.vm.AccountDetailViewModel;
import com.cxincx.jz.chart.ChartListActivity;
import com.cxincx.jz.chart.b;
import com.cxincx.jz.chart.vm.ChartListViewModel;
import com.cxincx.jz.detail.DetailCreateStarter;
import com.cxincx.jz.detail.search.SearchActivity;
import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.detail.widget.s;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.h0;
import com.cxincx.jz.setting.bx.BxFinishFragment;
import com.cxincx.jz.setting.bx.vm.BxFinishViewModel;
import com.cxincx.jz.setting.cycle.m;
import com.cxincx.jz.widget.c;
import com.thegrizzlylabs.sardineandroid.impl.SardineException;
import com.thegrizzlylabs.sardineandroid.model.Allprop;
import com.thegrizzlylabs.sardineandroid.model.Propfind;
import com.umeng.analytics.pro.cl;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import com.yanzhenjie.recyclerview.e;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import m2.f;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements v2.a, v2.b {
    public static a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Object f7867e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f7869b;
    public Object c;

    public a(int i10) {
        this.f7868a = i10;
        switch (i10) {
            case 11:
                this.f7869b = new Rect();
                this.c = new Rect();
                break;
            case 18:
                this.f7869b = new ArrayList();
                this.c = new HashMap();
                break;
            case 22:
                this.f7869b = new HashMap();
                this.c = null;
                break;
            default:
                this.f7869b = null;
                this.c = new HashMap();
                break;
        }
    }

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f7868a = i10;
        this.f7869b = obj;
        this.c = obj2;
    }

    public /* synthetic */ a(int i10, Object obj, Object obj2, boolean z4) {
        this.f7868a = i10;
        this.c = obj;
        this.f7869b = obj2;
    }

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [a8.e.<init>(da.e):void, com.alipay.apmobilesecuritysdk.c.a.a(android.content.Context, s0.a):void, com.cxincx.jz.setting.auto.service.AutoService.onServiceConnected():void, com.yanzhenjie.recyclerview.SwipeRecyclerView.setOnItemClickListener(com.yanzhenjie.recyclerview.e):void, da.a.<init>(da.e):void, da.g.<init>(da.e, android.os.Looper):void, i4.e.c():o0.a] */
    public /* synthetic */ a(int i10, boolean z4) {
        this.f7868a = i10;
    }

    public a(Context context, String str) {
        this.f7868a = 0;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ce  */
    public static void b(a aVar) {}

    public static String q(a aVar, String str) {
        aVar.getClass();
        return aVar.t((Context) aVar.f7869b).getString("sdk_user_".concat(str), null);
    }


    public void B(String str) {
        x1.b bVar;
        synchronized (this) {
            try {
                Object obj = ((HashMap) this.f7869b).get(str);
                f.c(obj, "Argument must not be null");
                bVar = (x1.b) obj;
                int i10 = bVar.f9411b;
                if (i10 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + bVar.f9411b);
                }
                int i11 = i10 - 1;
                bVar.f9411b = i11;
                if (i11 == 0) {
                    x1.b bVar2 = (x1.b) ((HashMap) this.f7869b).remove(str);
                    if (!bVar2.equals(bVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + bVar + ", but actually removed: " + bVar2 + ", safeKey: " + str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        bVar.f9410a.unlock();
    }


    private com.thegrizzlylabs.sardineandroid.impl.OkHttpSardine getSardine() {
        if (!(this.c instanceof com.thegrizzlylabs.sardineandroid.impl.OkHttpSardine)) {
            if (this.f7869b instanceof okhttp3.OkHttpClient) {
                this.c = new com.thegrizzlylabs.sardineandroid.impl.OkHttpSardine((okhttp3.OkHttpClient) this.f7869b);
            } else {
                this.c = new com.thegrizzlylabs.sardineandroid.impl.OkHttpSardine();
            }
        }
        return (com.thegrizzlylabs.sardineandroid.impl.OkHttpSardine) this.c;
    }

    public void D(String str, String str2) {
        getSardine().setCredentials(str, str2);
    }

    public void putFile(String url, File file) throws IOException {
        getSardine().put(url, file, (String) null);
    }

    public void putBytes(String url, byte[] data) throws IOException {
        getSardine().put(url, data);
    }
    public void a() {
        ((ChartListActivity) this.c).startDetailListActivity((i3.a) this.f7869b);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v13, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v15, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v17, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r15v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void d(int i10) {
        ChartListActivity chartListActivity = (ChartListActivity) this.c;
        ChartListActivity.start(chartListActivity.getActivity(), ((ChartListViewModel) chartListActivity.getViewModel()).getType() == com.cxincx.jz.R.string.chart_type_income_big ? com.cxincx.jz.R.string.chart_type_income : com.cxincx.jz.R.string.chart_type_speeding_item, ((ChartListViewModel) chartListActivity.getViewModel()).isYearDate(), chartListActivity.mBinding.layoutTime.tvTitle.getText().toString(), ((ChartListViewModel) chartListActivity.getViewModel()).getStartDate(), ((ChartListViewModel) chartListActivity.getViewModel()).getEndDate(), ((ChartListViewModel) chartListActivity.getViewModel()).isCustomDate(), ((ChartListViewModel) chartListActivity.getViewModel()).isShowTimeWidget(), ((ChartListViewModel) chartListActivity.getViewModel()).getFilterModel(), 0, ((i3.a) this.f7869b).f6479f, null);
    }
    public void e(int i10, View view) {
        switch (this.f7868a) {
            case 5:
                AccountDetailActivity accountDetailActivity = (AccountDetailActivity) this.c;
                if (!accountDetailActivity.mYearAdapter.isParentItem(i10)) {
                    int parentItemPosition = accountDetailActivity.mYearAdapter.getParentItemPosition(i10);
                    DetailEntity detailEntity = (DetailEntity) ((com.cxincx.jz.detail.vm.f) accountDetailActivity.mYearAdapter.getGroupList().get(parentItemPosition)).f1093a.get(accountDetailActivity.mYearAdapter.getChildItemPosition(i10));
                    AccountDetailViewModel accountDetailViewModel = (AccountDetailViewModel) this.f7869b;
                    if (!accountDetailViewModel.isBatchMode()) {
                        DetailCreateStarter.startToEdit(accountDetailActivity.getActivity(), detailEntity);
                    } else {
                        accountDetailViewModel.selectItem(detailEntity);
                        accountDetailActivity.mYearAdapter.notifyItemChanged(i10);
                    }
                } else {
                    accountDetailActivity.mYearAdapter.handleOnClickParent(i10);
                }
                break;
            default:
                int headerCount = i10 - ((SwipeRecyclerView) this.f7869b).getHeaderCount();
                if (headerCount >= 0) {
                    ((e) this.c).e(headerCount, view);
                }
                break;
        }
    }

    public void f(JSONObject jSONObject, String str, boolean z4) {
    }

    public void g(String str) throws IOException {
        getSardine().createDirectory(str);
    }
    public void h(long j3) {
        ((DetailEntity) this.f7869b).borrowDate = new Date(j3);
        ((com.cxincx.jz.main.home.f) this.c).i(null);
    }
    public void i(Object obj) {
        ((String[]) this.f7869b)[0] = (String) obj;
        ((CountDownLatch) this.c).countDown();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void j() {
        switch (this.f7868a) {
            case 4:
                ((AccountDetailActivity) this.c).mBatchUiHelper.d((DetailEntity) this.f7869b);
                break;
            default:
                BxFinishFragment bxFinishFragment = (BxFinishFragment) this.c;
                DetailFilterModel filterModel = ((BxFinishViewModel) bxFinishFragment.getViewModel()).getFilterModel();
                if (filterModel == null) {
                    filterModel = new DetailFilterModel();
                }
                filterModel.f1464m = new int[]{2};
                filterModel.f1458f = new long[]{((BxFinishViewModel) bxFinishFragment.getViewModel()).getBookId()};
                filterModel.f1470s = 0;
                SearchActivity.startForBatch(bxFinishFragment.getActivity(), filterModel, ((DetailEntity) this.f7869b).id);
                break;
        }
    }

    public synchronized void k(da.j jVar) {
        try {
            da.j jVar2 = (da.j) this.c;
            if (jVar2 != null) {
                jVar2.c = jVar;
                this.c = jVar;
            } else {
                if (((da.j) this.f7869b) != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.c = jVar;
                this.f7869b = jVar;
            }
            notifyAll();
        } catch (Exception ignored) {
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.export.ImportDetailActivity.j(com.cxincx.jz.setting.export.ImportDetailActivity, com.cxincx.jz.entity.DetailEntity):void */
    public void l(int i10, Object obj) {
        switch (this.f7868a) {
            case 7:
                Integer num = (Integer) obj;
                ChartListViewModel chartListViewModel = (ChartListViewModel) this.f7869b;
                int type = chartListViewModel.getType();
                int iIntValue = num.intValue();
                ChartListActivity chartListActivity = (ChartListActivity) this.c;
                if (type == iIntValue) {
                    chartListActivity.mBinding.rvList.smoothScrollToPosition(0);
                } else {
                    chartListActivity.mTitleBinding.tvTitle.setText(num.intValue());
                    chartListViewModel.setType(num.intValue());
                    chartListViewModel.loadData();
                    chartListActivity.showContentLoading();
                }
                break;
            default:
                ((com.cxincx.jz.setting.export.n) this.c).f2261b.updateAccount((DetailEntity) this.f7869b);
                break;
        }
    }
    public void m() {
    }

    public boolean n(String str) throws IOException {
        return getSardine().exists(str);
    }

    public InputStream o(String str) throws IOException {
        return getSardine().get(str);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onDelete() {
        switch (this.f7868a) {
            case 4:
                ((AccountDetailViewModel) ((AccountDetailActivity) this.c).getViewModel()).deleteEntity((DetailEntity) this.f7869b);
                break;
            default:
                com.cxincx.jz.core.db.m.g((DetailEntity) this.f7869b, true);
                break;
        }
    }


    public synchronized List r(String str) {
        List arrayList;
        if (!((ArrayList) this.f7869b).contains(str)) {
            ((ArrayList) this.f7869b).add(str);
        }
        arrayList = (List) ((HashMap) this.c).get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            ((HashMap) this.c).put(str, arrayList);
        }
        return arrayList;
    }

    public synchronized ArrayList s(Class cls, Class cls2) {
        return new ArrayList();
    }

    public SharedPreferences t(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("YunpanSdk-" + ((String) this.c) + ".sp", 0);
        k.d(sharedPreferences, "getSharedPreferences(\"Yu…p\", Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    public String toString() {
        return super.toString();
    }


    public synchronized da.j v() {
        da.j jVar;
        jVar = (da.j) this.f7869b;
        if (jVar != null) {
            da.j jVar2 = jVar.c;
            this.f7869b = jVar2;
            if (jVar2 == null) {
                this.c = null;
            }
        }
        return jVar;
    }

    public synchronized da.j w() {
        try {
            if (((da.j) this.f7869b) == null) {
                wait(1000);
            }
        } catch (Exception ignored) {
        }
        return v();
    }

    public List x(String str, Propfind propfind) throws IOException {
        return getSardine().list(str);
    }


}
