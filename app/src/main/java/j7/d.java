// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package j7;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.ImageDecoder;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.ArrayMap;
import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.m;
import com.bumptech.glide.load.EncodeStrategy;
import com.ledger.jz.account.AccountDetailActivity;
import com.ledger.jz.account.AccountDetailCheckActivity;
import com.ledger.jz.account.vm.AccountDetailCheckViewModel;
import com.ledger.jz.account.vm.AccountDetailViewModel;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.chart.ChartListActivity;
import com.ledger.jz.chart.vm.ChartListViewModel;
import com.ledger.jz.detail.search.SearchActivity;
import com.ledger.jz.detail.search.vm.DetailFilterModel;
import com.ledger.jz.detail.selector.AccountSelectDialog;
import com.ledger.jz.detail.vm.DetailQueryModel;
import com.ledger.jz.detail.widget.s;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.h0;
import com.ledger.jz.setting.bx.BxWaitFragment;
import com.ledger.jz.setting.bx.vm.BxWaitViewModel;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import com.yanzhenjie.recyclerview.f;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.reflect.w;
import net.lingala.zip4j.exception.ZipException;
import okio.ByteString;
import v1.g;
import v1.i;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements f, com.ledger.base.adapter.e, com.ledger.jz.chart.b, com.ledger.jz.widget.dialog.b, com.ledger.jz.detail.selector.base.e, s, v2.a, OnPermissionCallback, i9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6679b;
    public Object c;

    public d(int i10) {
        this.f6678a = i10;
        switch (i10) {
            case 19:
                this.f6679b = new AtomicReference();
                this.c = new ArrayMap();
                break;
            default:
                this.f6679b = new ThreadLocal();
                this.c = new ArrayList();
                break;
        }
    }

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f6678a = i10;
        this.c = obj;
        this.f6679b = obj2;
    }

    public /* synthetic */ d(int i10, Object obj, Object obj2, boolean z4) {
        this.f6678a = i10;
        this.f6679b = obj;
        this.c = obj2;
    }

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.yanzhenjie.recyclerview.SwipeRecyclerView.setOnItemLongClickListener(com.yanzhenjie.recyclerview.f):void, v0.b.<init>():void] */
    public /* synthetic */ d(int i10, boolean z4) {
        this.f6678a = i10;
    }

    public d(i1.a aVar) {
        this.f6678a = 4;
        this.f6679b = new HashMap();
        this.c = aVar;
    }

    public d(char[] cArr, long j3, boolean z4) throws ZipException {
        this.f6678a = 20;
        k9.b bVar = new k9.b();
        this.f6679b = bVar;
        if (cArr == null || cArr.length <= 0) {
            throw new ZipException("input password is null or empty, cannot initialize standard encrypter");
        }
        bVar.b(cArr, z4);
        byte[] bArr = new byte[12];
        SecureRandom secureRandom = new SecureRandom();
        for (int i10 = 0; i10 < 12; i10++) {
            byte bNextInt = (byte) secureRandom.nextInt(256);
            k9.b bVar2 = (k9.b) this.f6679b;
            byte bA = (byte) ((bVar2.a() & 255) ^ bNextInt);
            bVar2.c(bNextInt);
            bArr[i10] = bA;
        }
        this.c = bArr;
        bVar.b(cArr, z4);
        byte[] bArr2 = (byte[]) this.c;
        bArr2[11] = (byte) (j3 >>> 24);
        bArr2[10] = (byte) (j3 >>> 16);
        e(0, bArr2.length, bArr2);
    }


    /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x006d, TryCatch #0 {IOException -> 0x006d, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:25:0x005b), top: B:30:0x0000 }] */

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.chart.ChartListActivity.m(com.ledger.jz.chart.ChartListActivity, i3.a):void */
    public void a() {
        ((ChartListActivity) this.c).startDetailListActivity((i3.a) this.f6679b);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.tencent.bugly.proguard.r.a(com.tencent.bugly.proguard.r, com.tencent.bugly.crashreport.biz.UserInfoBean, boolean):void */
    public void a(boolean z4, String str) {
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.account.AccountDetailActivity.k(com.ledger.jz.account.AccountDetailActivity):com.ledger.jz.detail.adapter.DetailYearListAdapter */
    public void b(int i10, View view) {
        switch (this.f6678a) {
            case 5:
                if (!((AccountDetailViewModel) this.f6679b).isBatchMode()) {
                    AccountDetailActivity accountDetailActivity = (AccountDetailActivity) this.c;
                    if (!accountDetailActivity.mYearAdapter.isParentItem(i10)) {
                        accountDetailActivity.showDeleteItemDialog(accountDetailActivity.mYearAdapter.getGroupList(), accountDetailActivity.mYearAdapter.getParentItemPosition(i10), accountDetailActivity.mYearAdapter.getChildItemPosition(i10));
                    }
                } else {
                    view.performClick();
                }
                break;
            default:
                int headerCount = i10 - ((SwipeRecyclerView) this.f6679b).getHeaderCount();
                if (headerCount >= 0) {
                    ((f) this.c).b(headerCount, view);
                }
                break;
        }
    }
    public EncodeStrategy c(g gVar) {
        return EncodeStrategy.TRANSFORMED;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void d(int i10) {
        int i11;
        ChartListActivity chartListActivity = (ChartListActivity) this.c;
        int i12 = 2;
        if (((ChartListViewModel) chartListActivity.getViewModel()).isSpeedingType()) {
            i11 = com.ledger.jz.R.string.chart_type_speeding_item;
        } else if (((ChartListViewModel) chartListActivity.getViewModel()).isIncomeType()) {
            i11 = com.ledger.jz.R.string.chart_type_income;
            i12 = 3;
        } else {
            i11 = i10 == 2 ? com.ledger.jz.R.string.chart_type_income : com.ledger.jz.R.string.chart_type_speeding_item;
            i12 = 4;
        }
        int i13 = i11;
        int i14 = i12;
        ChartListViewModel chartListViewModel = (ChartListViewModel) chartListActivity.getViewModel();
        i3.a aVar = (i3.a) this.f6679b;
        DetailQueryModel detailQueryModelCreateSearchModel = chartListViewModel.createSearchModel(aVar);
        ChartListActivity.start(chartListActivity.getActivity(), i13, false, null, detailQueryModelCreateSearchModel.f1548h, detailQueryModelCreateSearchModel.f1549i, true, false, ((ChartListViewModel) chartListActivity.getViewModel()).getFilterModel(), i14, aVar.f6479f, null);
    }
    public int e(int i10, int i11, byte[] bArr) {
        if (i11 < 0) {
            throw new RuntimeException(new ZipException("invalid length specified to decrpyt data"));
        }
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            byte b10 = bArr[i12];
            k9.b bVar = (k9.b) this.f6679b;
            byte bA = (byte) ((bVar.a() & 255) ^ b10);
            bVar.c(b10);
            bArr[i12] = bA;
        }
        return i11;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.selector.AccountSelectDialog.h(com.ledger.jz.detail.selector.AccountSelectDialog, com.ledger.jz.entity.AccountEntity, double):void */
    public void f(Dialog dialog, String str) {
        double dB = com.ledger.jz.core.util.d.B(str);
        if (dB <= 0.0d) {
            Toaster.show(com.ledger.jz.R.string.common_error_amount_invalid);
            return;
        }
        dialog.dismiss();
        AccountSelectDialog accountSelectDialog = (AccountSelectDialog) this.c;
        accountSelectDialog.addMultiAccount((AccountEntity) this.f6679b, dB);
        accountSelectDialog.updateMultiView();
    }
    public int getPaddingEnd() {
        return ((ExtendedFloatingActionButton) this.c).getPaddingEnd();
    }
    public int getPaddingStart() {
        return ((ExtendedFloatingActionButton) this.c).getPaddingStart();
    }
    public ViewGroup.LayoutParams h() {
        return new ViewGroup.LayoutParams(-1, -2);
    }

    public void i() {}

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void j() {
        BxWaitFragment bxWaitFragment = (BxWaitFragment) this.c;
        DetailFilterModel filterModel = ((BxWaitViewModel) bxWaitFragment.getViewModel()).getFilterModel();
        if (filterModel == null) {
            filterModel = new DetailFilterModel();
        }
        filterModel.f1464m = new int[]{1};
        filterModel.f1458f = new long[]{((BxWaitViewModel) bxWaitFragment.getViewModel()).getBookId()};
        filterModel.f1470s = 0;
        SearchActivity.startForBatch(bxWaitFragment.getActivity(), filterModel, ((DetailEntity) this.f6679b).id);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.account.AccountDetailCheckActivity.h(com.ledger.jz.account.AccountDetailCheckActivity):com.ledger.jz.detail.adapter.DetailReconciliationListAdapter */
    public void k(View view, int i10, Object obj, int i11) {
        DetailEntity detailEntity = (DetailEntity) obj;
        detailEntity.refundAccountId = !detailEntity.v() ? -100L : 0L;
        h.n(DetailEntity.class).j(detailEntity);
        AccountDetailCheckViewModel accountDetailCheckViewModel = (AccountDetailCheckViewModel) this.f6679b;
        int currentMode = accountDetailCheckViewModel.getCurrentMode();
        AccountDetailCheckActivity accountDetailCheckActivity = (AccountDetailCheckActivity) this.c;
        if (currentMode == 2) {
            accountDetailCheckActivity.mAdapter.notifyItemChanged(i10);
        } else {
            accountDetailCheckActivity.mAdapter.getData().remove(i10);
            accountDetailCheckActivity.mAdapter.notifyItemRemoved(i10);
        }
        accountDetailCheckViewModel.setUse(true);
    }
    public void l(int i10, Object obj) {
        ((com.ledger.jz.widget.datepicker.g) this.c).f2464a.dismiss();
        Calendar calendar = (Calendar) this.f6679b;
        calendar.set(2, i10);
        da.e.b().e(new com.ledger.jz.widget.datepicker.h(calendar, false));
    }

    public boolean m() {
        return ((Boolean) this.c) != null;
    }

    public void n(Object obj) {
        String strDeepToString;
        if (obj == null) {
            strDeepToString = "null";
        } else if (!obj.getClass().isArray()) {
            strDeepToString = obj.toString();
        } else if (obj instanceof boolean[]) {
            strDeepToString = Arrays.toString((boolean[]) obj);
        } else if (obj instanceof byte[]) {
            strDeepToString = Arrays.toString((byte[]) obj);
        } else if (obj instanceof char[]) {
            strDeepToString = Arrays.toString((char[]) obj);
        } else if (obj instanceof short[]) {
            strDeepToString = Arrays.toString((short[]) obj);
        } else if (obj instanceof int[]) {
            strDeepToString = Arrays.toString((int[]) obj);
        } else if (obj instanceof long[]) {
            strDeepToString = Arrays.toString((long[]) obj);
        } else if (obj instanceof float[]) {
            strDeepToString = Arrays.toString((float[]) obj);
        } else if (obj instanceof double[]) {
            strDeepToString = Arrays.toString((double[]) obj);
        } else {
            strDeepToString = obj instanceof Object[] ? Arrays.deepToString((Object[]) obj) : "Couldn't find a correct type for the object";
        }
        q(3, strDeepToString, new Object[0]);
    }
    public void onDelete() {
        m.g((DetailEntity) this.f6679b, true);
    }
    public void onDenied(List list, boolean z4) {
        if (!z4) {
            Toaster.show(com.ledger.jz.R.string.permission_sd_request_failure);
        } else {
            Toaster.show(com.ledger.jz.R.string.permission_sd_denied_never);
            XXPermissions.startPermissionActivity((Activity) this.f6679b, (List<String>) list);
        }
    }
    public void onGranted(List list, boolean z4) {
        if (z4) {
            da.e.b().e(new h0(24));
            com.ledger.jz.setting.backup.backend.g gVar = (com.ledger.jz.setting.backup.backend.g) this.c;
            gVar.getClass();
            int i10 = com.ledger.jz.R.string.setting_backup_exporting;
            XXBaseActivity xXBaseActivity = (XXBaseActivity) this.f6679b;
            xXBaseActivity.showLoadingDialog(i10);
            new c5.a(6, gVar, xXBaseActivity).f(new Void[0]);
        }
    }

    public synchronized void p(int i10, String str, String str2) {
        boolean z4;
        try {
            if (str2.length() == 0) {
                str2 = "Empty/NULL log message";
            }
            for (Object _o : (ArrayList) this.c) {
                com.ledger.jz.core.util.e eVar = (com.ledger.jz.core.util.e) _o;
                switch (eVar.f8648a) {
                    case 0:
                        z4 = w.c;
                        break;
                    default:
                        z4 = w.c;
                        break;
                }
                if (z4) {
                    eVar.a(i10, str, str2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void q(int i10, String str, Object... objArr) {
        str.getClass();
        ThreadLocal threadLocal = (ThreadLocal) this.f6679b;
        String str2 = (String) threadLocal.get();
        if (str2 != null) {
            threadLocal.remove();
        } else {
            str2 = null;
        }
        if (objArr.length != 0) {
            str = String.format(str, objArr);
        }
        p(i10, str2, str);
    }

    public void s(Class cls, Class cls2, Class cls3, List list) {
        synchronized (((ArrayMap) this.c)) {
            ((ArrayMap) this.c).put(new m2.l(cls, cls2, cls3), list);
        }
    }
}
