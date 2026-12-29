package com.cxincx.jz.setting.auto.accessibility;

import android.content.Context;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.app.AlertDialog;
import com.cxincx.jz.core.db.h;
import com.cxincx.jz.detail.l0;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.SmsEntity;
import com.cxincx.jz.main.MainActivity;
import com.cxincx.jz.setting.auto.AutoSettingActivity;
import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.setting.auto.j0;
import com.cxincx.jz.setting.auto.q;
import com.cxincx.jz.setting.auto.parser.ParserModel;
import com.cxincx.jz.setting.auto.service.AutoService;
import com.cxincx.jz.setting.auto.service.SmsBroadcastReceiver;
import com.cxincx.jz.setting.backup.manager.QuickSyncManager$Data;
import com.cxincx.jz.setting.backup.worker.BackupService;
import com.cxincx.jz.setting.recycle.j;
import com.hjq.toast.Toaster;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.reflect.w;
import com.cxincx.jz.core.util.i;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f257b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public e(Context context, String str, long j3) {
        this.f256a = 0;
        this.c = str;
        this.f257b = j3;
        this.d = context;
    }

    public /* synthetic */ e(Runnable runnable, Object obj, long j3, int i10) {
        this.f256a = i10;
        this.d = runnable;
        this.c = obj;
        this.f257b = j3;
    }
    public final void run() {
        switch (this.f256a) {
            case 0:
                SmsEntity smsEntityA = SmsBroadcastReceiver.a(this.f257b, (String) this.c);
                if (smsEntityA != null) {
                    h.n(SmsEntity.class).j(smsEntityA);
                    da.e.b().e(new z3.b());
                    w.E("add sms");
                    i.t(new a8.e(3, this, smsEntityA));
                }
                break;
            case 1:
                l0 l0Var = (l0) this.d;
                new AutoWidget((Context) l0Var.d, (ParserModel) this.c, this.f257b, l0Var.f1391b, null, null).show();
                break;
            case 2:
                j0 j0Var = (j0) this.d;
                new AutoWidget(j0Var.c, (ParserModel) this.c, this.f257b, j0Var.d, null, j0Var.f2044b.content).show();
                break;
            case 100: {
                String cfg = (String) this.c;
                ParserModel res = new com.cxincx.jz.setting.auto.parser.a().v(-2L, cfg);
                String msg = (res != null && res.error != null) ? res.error : "测试失败：未知错误";
                Toaster.show(msg);
                break;
            }
            case 101: {
                if (AutoService.f2065s || !com.cxincx.jz.core.state.d.w() || AutoWidget.sShowing) {
                    break;
                }
                if (!(this.c instanceof AutoService)) {
                    break;
                }
                AutoService svc = (AutoService) this.c;
                try {
                    AccessibilityNodeInfo root = svc.getRootInActiveWindow();
                    if (root == null) {
                        break;
                    }
                    String pkg = root.getPackageName() != null ? root.getPackageName().toString() : "";
                    svc.f2080p = 0;
                    svc.f2081q = new ArrayList();
                    svc.k(root);
                    ArrayList list = svc.f2081q;
                    svc.f2081q = null;
                    root.recycle();
                    if (list == null || list.size() < 4 || AutoWidget.sShowing) {
                        break;
                    }

                    // 1. Original page-similarity dedup (AutoService.f2067u + AutoService.f >= 50%)
                    String pageSig = AutoService.g(svc, list);
                    if (AutoService.f2067u != null && !TextUtils.isEmpty(pageSig) && AutoService.f(svc, AutoService.f2067u, pageSig)) {
                        break;
                    }

                    // 2. Original list/stats & chat page exclusion
                    if (k0.a.w("筛选", list) || k0.a.w("统计", list) || k0.a.w("月账单", list)
                        || k0.a.w("零钱通明细", list) || k0.a.w("添加照片", list)
                        || k0.a.w("切换到按住说话", list) || k0.a.w("按住 说话", list)
                        || k0.a.q("更多功能按钮", list) || k0.a.w("聊天信息", list)
                        || (k0.a.w("账单", list) && k0.a.w("常见问题", list))) {
                        break;
                    }

                    // 3. Original 2-scene gate (Payment completed OR Single bill detail)
                    boolean isPayDone = k0.a.w("支付成功", list) || k0.a.w("付款成功", list)
                        || k0.a.w("交易成功", list) || k0.a.w("收款成功", list)
                        || k0.a.w("转账成功", list) || k0.a.w("还款成功", list)
                        || k0.a.w("退款成功", list) || k0.a.w("充值成功", list)
                        || k0.a.w("到账成功", list) || k0.a.w("自动扣款成功", list)
                        || k0.a.w("代付成功", list) || k0.a.q("付款成功", list)
                        || k0.a.q("支付成功", list);
                    boolean isSingleDetail = k0.a.q("单号", list)
                        || k0.a.w("账单详情", list) || k0.a.w("收款详情", list)
                        || (k0.a.w("当前状态", list) && k0.a.w("支付时间", list))
                        || com.cxincx.jz.setting.auto.billparser.i.w(pkg, list) || com.cxincx.jz.setting.auto.billparser.i.B(pkg, list) || com.cxincx.jz.setting.auto.billparser.a.w(pkg, list);

                    if (!isPayDone && !isSingleDetail) {
                        break;
                    }

                    // Exclude multi-row bill list (4+ distinct amount items)
                    Pattern amtPat = Pattern.compile("^[¥￥+-]?\\s*\\d+\\.\\d{2}元?$");
                    int amtItems = 0;
                    StringBuilder sb = new StringBuilder();
                    int limit = Math.min(list.size(), 90);
                    for (int idx = 0; idx < limit; idx++) {
                        Object item = list.get(idx);
                        if (item != null) {
                            String s = item.toString().trim();
                            if (!s.isEmpty()) {
                                if (amtPat.matcher(s).matches()) {
                                    amtItems++;
                                }
                                if (sb.length() > 0) {
                                    sb.append(" | ");
                                }
                                sb.append(s);
                            }
                        }
                    }
                    if (amtItems >= 4 && !k0.a.q("单号", list)) {
                        break;
                    }

                    if (com.cxincx.jz.setting.auto.billparser.i.C(pkg) && !TextUtils.isEmpty(svc.f2074j)) {
                        sb.append(" | [支付前付款方式]: ").append(svc.f2074j);
                    } else if ("com.eg.android.AlipayGphone".equals(pkg) && !TextUtils.isEmpty(svc.f2075k)) {
                        sb.append(" | [支付前付款方式]: ").append(svc.f2075k);
                    }

                    String text = sb.toString();
                    ParserModel pm = new com.cxincx.jz.setting.auto.parser.a().v(-1L, pkg + "\n" + text);
                    if (pm != null && pm.entity != null && !AutoWidget.sShowing) {
                        String fp = pm.getString(99, false, false);
                        if (AutoService.v != null && AutoService.v.equals(fp)) {
                            AutoService.f2067u = pageSig;
                            break;
                        }
                        AutoService.f2067u = pageSig;
                        AutoService.v = fp;
                        svc.n(pm, false, pkg, text);
                    } else {
                        AutoService.f2067u = pageSig;
                    }
                } catch (Exception t) {
                    w.H(t);
                }
                break;
            }
            case 102: {
                Object[] args = (Object[]) this.c;
                AutoSettingActivity act = (AutoSettingActivity) args[0];
                String url = (String) args[1];
                String key = (String) args[2];
                ParserModel res = new com.cxincx.jz.setting.auto.parser.a().v(-3L, url + "\n" + key);
                if (res != null && !TextUtils.isEmpty(res.shop)) {
                    AppConfigEntity.d(res.shop, "ai_models_cache");
                    String[] models = res.shop.split("\n");
                    i.t(new e(null, new Object[]{act, models}, 0L, 103));
                } else {
                    String err = (res != null && res.error != null) ? res.error : "获取模型列表失败";
                    Toaster.show(err);
                }
                break;
            }
            case 103: {
                Object[] args = (Object[]) this.c;
                AutoSettingActivity act = (AutoSettingActivity) args[0];
                String[] models = (String[]) args[1];
                if (act != null && !act.isFinishingOrDestroyed() && models != null && models.length > 0) {
                    com.cxincx.jz.widget.dialog.d.o(act, models, false, new q(act, 103));
                }
                break;
            }
            default:
                MainActivity mainActivity = (MainActivity) ((j) this.d).f2323b;
                if (!mainActivity.isFinishingOrDestroyed()) {
                    QuickSyncManager$Data quickSyncManager$Data = (QuickSyncManager$Data) this.c;
                    if (quickSyncManager$Data.time <= this.f257b) {
                        w.t("QuickSyncManager", "start quick sync");
                        BackupService.c(mainActivity, false, false, true);
                    } else {
                        AlertDialog alertDialog = mainActivity.mQuickSyncDialog;
                        if (alertDialog == null || !alertDialog.isShowing()) {
                            w.t("QuickSyncManager", "showRecycleDialog");
                            mainActivity.mQuickSyncDialog = o1.a.a(mainActivity, quickSyncManager$Data);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
