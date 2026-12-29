package c5;

import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.cxincx.jz.core.db.h;
import com.cxincx.jz.core.db.m;
import com.cxincx.jz.core.db.q;
import com.bumptech.glide.RequestBuilder;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.detail.DetailCreateStarter;
import com.cxincx.jz.detail.DetailPhotoActivity;
import com.cxincx.jz.detail.base.l;
import com.cxincx.jz.detail.f0;
import com.cxincx.jz.detail.vm.DetailCalendarViewModel;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AccountEntity_;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.CurrencyEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.ItemTypeEntity_;
import com.cxincx.jz.main.home.VoiceResultModel;
import com.cxincx.jz.setting.SettingBookActivity;
import com.cxincx.jz.setting.auto.s;
import com.cxincx.jz.setting.base.BaseEditActivity;
import com.cxincx.jz.setting.base.BaseEditViewModel;
import com.cxincx.jz.setting.currency.vm.CurrencyManageViewModel;
import com.cxincx.jz.setting.export.ExportFragment;
import com.cxincx.jz.setting.export.ImportAccountActivity;
import com.cxincx.jz.setting.export.ImportDetailActivity;
import com.cxincx.jz.setting.export.ImportFragment;
import com.cxincx.jz.setting.export.vm.ExportViewModel;
import com.cxincx.jz.setting.recycle.vm.RecycleForBookViewModel;
import com.hjq.toast.Toaster;
import com.umeng.analytics.pro.bv;
import da.e;
import com.cxincx.jz.setting.backup.backend.g;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.c0;
import kotlin.reflect.w;
import m2.f;
import o1.i;
import x3.d;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.cxincx.jz.core.db.a {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f335f;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.d = i10;
        this.f335f = obj;
        this.f334e = obj2;
    }

    public a(ImportAccountActivity importAccountActivity, List list) {
        this.d = 7;
        this.f334e = list;
        this.f335f = importAccountActivity;
    }

    @Override
    public final Object d(Object... objArr) {
        Object obj = this.f335f;
        Object obj2 = this.f334e;
        switch (this.d) {
            case 0:
                h.I(new a8.c(8, this));
                e.b().e(new b5.a());
                return null;
            case 1:
                try {
                    XXBaseActivity<?> activity = ((DetailPhotoActivity) ((f0) obj).f1358b).getActivity();
                    File downloaded = com.bumptech.glide.Glide.with(activity).downloadOnly().load((String) obj2).submit().get();
                    return downloaded != null ? downloaded.getPath() : null;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    Toaster.show((CharSequence) e2.toString());
                    return null;
                }
            case 2:
                return ((ExportViewModel) obj2).exportBatch(((l) obj).c.getSelectSet().getValue());
            case 3:
                CurrencyManageViewModel.updateBaseCurrency((int) ((CurrencyEntity) obj2).id);
                return null;
            case 4:
                ((Runnable) obj2).run();
                return null;
            case 5:
                FragmentActivity activity2 = ((ImportFragment) obj).getActivity();
                String str3 = (String) obj2;
                File file = new File(str3);
                InputStream inputStreamOpen = null;
                FileOutputStream fileOutputStream = null;
                try {
                    inputStreamOpen = activity2.getAssets().open("import.csv");
                    if (file.exists()) {
                        com.cxincx.jz.core.state.l.f(file);
                    } else {
                        if (file.getParentFile() != null) {
                            file.getParentFile().mkdirs();
                        }
                        file.createNewFile();
                    }
                    fileOutputStream = new FileOutputStream(str3);
                    byte[] bArr = new byte[1024];
                    int i15;
                    while ((i15 = inputStreamOpen.read(bArr)) != -1) {
                        fileOutputStream.write(bArr, 0, i15);
                    }
                    return Boolean.TRUE;
                } catch (Throwable th) {
                    th.printStackTrace();
                    try {
                        com.cxincx.jz.core.state.l.f(file);
                    } catch (Exception e5) {
                        e5.printStackTrace();
                    }
                    return Boolean.FALSE;
                } finally {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            case 6:
                return ((g) obj).h(null, true);
            case 7:
                h.I(new i(10, this));
                return null;
            default:
                d dVar = (d) ((l5.a) obj).f7596b;
                Date date;
                if (dVar.f9427b == null) {
                    date = new Date();
                } else {
                    com.cxincx.jz.detail.i iVar = dVar.f9427b;
                    Calendar calendar = Calendar.getInstance();
                    DetailCalendarViewModel detailCalendarViewModel = (DetailCalendarViewModel) iVar.f1374b;
                    calendar.set(detailCalendarViewModel.getYear(), detailCalendarViewModel.getMonth() - 1, detailCalendarViewModel.getDay());
                    date = new Date(calendar.getTimeInMillis());
                }
                String str4 = (String) obj2;
                if (str4 != null && !str4.trim().isEmpty()) {
                    try {
                        if (Pattern.compile("(今天|明天|后天|昨天|前天|大前天|大后天|本月|上月|下月|今年|去年|明年)|(星期|周)[天日一二三四五六]|([零一二三四五六七八九十〇]+年)?([零一二三四五六七八九十]+月)?([零一二三四五六七八九十]+)[日号]").matcher(str4).find()) {
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.setTime(date);
                            x3.a.h0 h0Var = new x3.a.h0();
                            h0Var.f863b = calendar2;
                            h0Var.f862a = false;
                            String strC = x3.a.c(str4, h0Var);
                            if (!h0Var.f862a) {
                                strC = x3.a.b(strC, h0Var);
                            }
                            if (!h0Var.f862a) {
                                x3.a.d(strC, h0Var, date);
                            }
                            if (h0Var.f862a) {
                                date = calendar2.getTime();
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                Date date2 = date;
                StringBuilder sbW = androidx.appcompat.app.f.w(str4, " 解析到的日期:");
                sbW.append(o1.h.y(date2.getTime()));
                w.t("VoiceDateParser", sbW.toString());

                HashSet<AccountEntity> hashSet = new HashSet<>();
                QueryBuilder<AccountEntity> queryBuilderL = h.n(AccountEntity.class).l();
                queryBuilderL.equal(AccountEntity_.isDelete, false);
                q.a(queryBuilderL, 0L);
                Query<AccountEntity> queryD = queryBuilderL.build();
                List<AccountEntity> listR = queryD.find();
                queryD.close();
                boolean z10 = false;
                if (k0.a.C(listR)) {
                    for (AccountEntity accountEntity4 : listR) {
                        if (str4 != null && str4.contains(accountEntity4.name)) {
                            hashSet.add(accountEntity4);
                            j7.c.a("parse account:" + accountEntity4.name);
                            if (accountEntity4.type == 7) {
                                z10 = true;
                            }
                            if (hashSet.size() == 2) {
                                break;
                            }
                        }
                    }
                }
                AccountEntity accountEntity1 = null;
                AccountEntity accountEntity2 = null;
                int i10 = 0;
                boolean hasAccount = false;
                if (hashSet.size() == 2) {
                    for (String str5 : (List<String>) x3.d.f9425i) {
                        if (str4.contains(str5)) {
                            String[] strArrSplit = str4.split(str5);
                            if (strArrSplit.length == 2) {
                                for (AccountEntity accountEntity5 : hashSet) {
                                    if (strArrSplit[0].contains(accountEntity5.name)) {
                                        accountEntity1 = accountEntity5;
                                    } else if (strArrSplit[1].contains(accountEntity5.name)) {
                                        accountEntity2 = accountEntity5;
                                    }
                                }
                            }
                        }
                    }
                    if (z10) {
                        hasAccount = (accountEntity1 != null && accountEntity2 != null && accountEntity1.type != accountEntity2.type);
                        i10 = 3;
                    } else {
                        hasAccount = (accountEntity1 != null && accountEntity2 != null);
                        i10 = 2;
                    }
                } else if (hashSet.size() == 1) {
                    accountEntity1 = hashSet.iterator().next();
                    hasAccount = true;
                    i10 = 0;
                }
                int i11 = i10;
                if (i11 == 0 && str4 != null) {
                    for (Object kw : x3.d.f9424h) {
                        if (str4.contains((String) kw)) {
                            i11 = 1;
                            break;
                        }
                    }
                }
                long j9 = com.cxincx.jz.core.state.d.s().a().id;
                String strReplace;
                if (TextUtils.isEmpty(str4)) {
                    strReplace = str4;
                } else if (i11 == 3) {
                    if (str4.contains("入") || str4.contains("进")) {
                        strReplace = "借入";
                    } else if (str4.contains("出") || str4.contains("给")) {
                        strReplace = "借出";
                    } else if (str4.contains("还")) {
                        strReplace = "还款";
                    } else if (str4.contains("收")) {
                        strReplace = "收款";
                    } else {
                        strReplace = str4;
                    }
                } else if (i11 == 2) {
                    if (str4.contains("转") || str4.contains("取") || str4.contains("存")) {
                        strReplace = "账户互转";
                    } else if (str4.contains("还")) {
                        strReplace = "信用还款";
                    } else {
                        strReplace = str4;
                    }
                } else {
                    if (str4.contains("晚餐") || str4.contains("晚饭")) {
                        strReplace = "晚餐";
                    } else if (str4.contains("午餐") || str4.contains("午饭") || str4.contains("中饭")) {
                        strReplace = "午餐";
                    } else if (str4.contains("早餐") || str4.contains("早饭") || str4.contains("早点")) {
                        strReplace = "早餐";
                    } else if ("水费".equals(str4) || "电费".equals(str4)) {
                        strReplace = "水电";
                    } else if ("买菜".equals(str4)) {
                        strReplace = "买菜原料";
                    } else {
                        String strC2 = com.cxincx.jz.utils.e.c(str4, i11, false, new Date());
                        strReplace = strC2 != null ? strC2 : str4.replace("费", "");
                    }
                }

                ItemTypeEntity itemTypeEntity4 = null;
                if (strReplace != null) {
                    QueryBuilder<ItemTypeEntity> queryBuilderL2 = h.n(ItemTypeEntity.class).l();
                    queryBuilderL2.equal(ItemTypeEntity_.name, strReplace, QueryBuilder.StringOrder.CASE_SENSITIVE);
                    queryBuilderL2.equal(ItemTypeEntity_.detailType, i11);
                    queryBuilderL2.equal(ItemTypeEntity_.isDelete, false);
                    if (j9 > 1) {
                        queryBuilderL2.equal(ItemTypeEntity_.bookId, j9);
                    } else {
                        Property<ItemTypeEntity> property = ItemTypeEntity_.bookId;
                        androidx.appcompat.app.f.z(queryBuilderL2, property, j9, property);
                    }
                    Query<ItemTypeEntity> queryD2 = queryBuilderL2.build();
                    itemTypeEntity4 = queryD2.findFirst();
                    queryD2.close();
                }
                if (itemTypeEntity4 == null && str4 != null) {
                    QueryBuilder<ItemTypeEntity> queryBuilderL3 = h.n(ItemTypeEntity.class).l();
                    queryBuilderL3.equal(ItemTypeEntity_.detailType, i11);
                    queryBuilderL3.equal(ItemTypeEntity_.isDelete, false);
                    if (j9 > 1) {
                        queryBuilderL3.equal(ItemTypeEntity_.bookId, j9);
                    } else {
                        Property<ItemTypeEntity> property2 = ItemTypeEntity_.bookId;
                        androidx.appcompat.app.f.z(queryBuilderL3, property2, j9, property2);
                    }
                    Query<ItemTypeEntity> queryD3 = queryBuilderL3.build();
                    List<ItemTypeEntity> listR2 = queryD3.find();
                    queryD3.close();
                    if (k0.a.C(listR2)) {
                        for (ItemTypeEntity candidate : listR2) {
                            if (candidate.name != null && str4.contains(candidate.name)) {
                                itemTypeEntity4 = candidate;
                                break;
                            }
                        }
                    }
                }
                boolean isDefaultType = false;
                if (itemTypeEntity4 == null) {
                    String defName;
                    if (i11 == 1) {
                        defName = "其它";
                    } else if (i11 == 2) {
                        defName = "账户互转";
                    } else if (i11 == 3) {
                        defName = "借入";
                    } else {
                        defName = "购物其它";
                    }
                    ItemTypeEntity itemTypeEntityU = q.u(defName, i11, true, j9, null);
                    if (itemTypeEntityU != null) {
                        isDefaultType = (i11 != 2);
                        j7.c.a("parse default type:" + itemTypeEntityU.name);
                        itemTypeEntity4 = itemTypeEntityU;
                    }
                }
                double dA = 0.0d;
                try {
                    dA = com.cxincx.jz.core.util.d.A(com.cxincx.jz.utils.a.a(str4));
                } catch (Exception e16) {
                    e16.printStackTrace();
                }
                j7.c.a("parse amount:" + com.cxincx.jz.utils.b.a(dA));
                if (accountEntity1 == null && dVar.f9426a != null) {
                    accountEntity1 = dVar.f9426a;
                    if (DetailEntity.w(i11)) {
                        hasAccount = true;
                    }
                }
                if (!isDefaultType && hasAccount && accountEntity1 != null && itemTypeEntity4 != null && dA > 0.0d) {
                    DetailEntity detailEntity = new DetailEntity();
                    if (i11 != 3) {
                        detailEntity.account.setTarget(accountEntity1);
                        if (accountEntity2 != null) {
                            detailEntity.account2.setTarget(accountEntity2);
                        }
                    } else if ("借入".equals(itemTypeEntity4.name) || "收款".equals(itemTypeEntity4.name)) {
                        if (accountEntity1.type != 7) {
                            detailEntity.account.setTarget(accountEntity2);
                            detailEntity.account2.setTarget(accountEntity1);
                        } else {
                            detailEntity.account.setTarget(accountEntity1);
                            detailEntity.account2.setTarget(accountEntity2);
                        }
                    } else if (accountEntity1.type != 7) {
                        detailEntity.account.setTarget(accountEntity1);
                        detailEntity.account2.setTarget(accountEntity2);
                    } else {
                        detailEntity.account.setTarget(accountEntity2);
                        detailEntity.account2.setTarget(accountEntity1);
                    }
                    detailEntity.from = 1;
                    detailEntity.C(dA, com.cxincx.jz.core.state.d.s().a().currency);
                    detailEntity.members.add(h.p());
                    detailEntity.accountBook.setTarget(com.cxincx.jz.core.state.d.s().a());
                    detailEntity.detailType = i11;
                    detailEntity.itemType.setTarget(itemTypeEntity4);
                    detailEntity.type.setTarget(itemTypeEntity4.type.getTarget());
                    detailEntity.time = date2;
                    if (AppConfigEntity.a("voice_remark", true)) {
                        detailEntity.remark = str4;
                    }
                    m.j(detailEntity, 0.0d, false, 0.0d, true);
                    if (accountEntity2 != null) {
                        Toaster.show((CharSequence) BaseApplication.f1092a.getString(com.cxincx.jz.R.string.home_voice_create_success2, DetailEntity.i(i11), accountEntity1.name, accountEntity2.name));
                    } else {
                        Toaster.show((CharSequence) BaseApplication.f1092a.getString(com.cxincx.jz.R.string.home_voice_create_success, DetailEntity.i(i11), accountEntity1.name));
                    }
                    d3.b.a("voice_match");
                    return null;
                }
                VoiceResultModel voiceResultModel = new VoiceResultModel();
                voiceResultModel.f1989a = AppConfigEntity.a("voice_remark", true) ? str4 : null;
                voiceResultModel.f1990b = dA;
                voiceResultModel.c = itemTypeEntity4 != null ? itemTypeEntity4.id : -1L;
                voiceResultModel.d = i11;
                voiceResultModel.f1991e = accountEntity1 != null ? accountEntity1.id : -1L;
                voiceResultModel.f1992f = accountEntity2 != null ? accountEntity2.id : -1L;
                voiceResultModel.g = date2;
                return voiceResultModel;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v35, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r6v11, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r6v8, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r6v9, resolved type: java.lang.String */
    /* JADX WARN: Code duplicated, block: B:187:0x0396  */
    /* JADX WARN: Code duplicated, block: B:189:0x0399  */
    /* JADX WARN: Code duplicated, block: B:190:0x039f  */
    /* JADX WARN: Code duplicated, block: B:192:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:193:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:195:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:196:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:199:0x03bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:201:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:203:0x03da  */
    /* JADX WARN: Code duplicated, block: B:205:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:213:0x0407  */
    /* JADX WARN: Code duplicated, block: B:217:0x0412  */
    /* JADX WARN: Code duplicated, block: B:220:0x0418 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:254:0x0568  */
    /* JADX WARN: Code duplicated, block: B:255:0x056a  */
    /* JADX WARN: Code duplicated, block: B:257:0x056e  */
    /* JADX WARN: Code duplicated, block: B:258:0x0570  */
    /* JADX WARN: Code duplicated, block: B:261:0x0576  */
    /* JADX WARN: Code duplicated, block: B:265:0x0580  */
    /* JADX WARN: Code duplicated, block: B:370:0x0630 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x063a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x020b  */
    /* JADX WARN: Multi-variable type inference failed */

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.SettingBookActivity.h(com.cxincx.jz.setting.SettingBookActivity):com.cxincx.jz.databinding.SettingBookActivityBinding */
    /* JADX DEBUG: Multi-variable search result rejected for r0v13, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v9, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void m(Object obj) {
        Object obj2 = this.f334e;
        Object obj3 = this.f335f;
        switch (this.d) {
            case 0:
                ((XXBaseActivity) obj2).dismissLoadingDialog();
                Toaster.show(com.cxincx.jz.R.string.recycle_delete_success);
                ((RecycleForBookViewModel) obj3).loadData();
                break;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    c0.m(((DetailPhotoActivity) ((f0) obj3).f1358b).getActivity(), str);
                }
                break;
            case 2:
                String str2 = (String) obj;
                l lVar = (l) obj3;
                lVar.f1330a.dismissLoadingDialog();
                if (!TextUtils.isEmpty(str2)) {
                    ExportFragment.showExportSuccessDialog(lVar.f1330a, str2);
                } else {
                    Toaster.show(com.cxincx.jz.R.string.setting_export_failure);
                }
                break;
            case 3:
                SettingBookActivity settingBookActivity = (SettingBookActivity) obj3;
                settingBookActivity.dismissLoadingDialog();
                settingBookActivity.mBinding.tvBaseCurrency.setText(com.cxincx.jz.setting.currency.c.d(com.cxincx.jz.core.state.d.s().a().currency).name);
                break;
            case 4:
                BaseEditActivity baseEditActivity = (BaseEditActivity) obj3;
                baseEditActivity.dismissLoadingDialog();
                Intent intent = new Intent();
                intent.putExtra("result", ((BaseEditViewModel) baseEditActivity.getViewModel()).getEntity().a());
                intent.putExtra("result2", ((BaseEditViewModel) baseEditActivity.getViewModel()).isNewCreate());
                baseEditActivity.setResult(-1, intent);
                baseEditActivity.finish();
                break;
            case 5:
                if (!((Boolean) obj).booleanValue()) {
                    Toaster.show(com.cxincx.jz.R.string.import_get_file_failure);
                } else {
                    String str3 = (String) obj2;
                    t2.a.e(str3);
                    ImportFragment importFragment = (ImportFragment) obj3;
                    com.cxincx.jz.widget.dialog.d.f(importFragment.getActivity(), importFragment.getString(com.cxincx.jz.R.string.setting_get_template_success), importFragment.getString(com.cxincx.jz.R.string.import_get_file_success, str3), importFragment.getString(com.cxincx.jz.R.string.setting_export_success_btn), new s(19, this));
                }
                break;
            case 6:
                ((XXBaseActivity) obj2).dismissLoadingDialog();
                if (!TextUtils.isEmpty((String) obj)) {
                    Toaster.show(com.cxincx.jz.R.string.setting_backup_web_export_success_local);
                } else {
                    Toaster.show(com.cxincx.jz.R.string.setting_backup_export_failure);
                }
                break;
            case 7:
                ImportAccountActivity importAccountActivity = (ImportAccountActivity) obj3;
                importAccountActivity.dismissLoadingDialog();
                importAccountActivity.startActivity(new Intent(importAccountActivity, (Class<?>) ImportDetailActivity.class));
                importAccountActivity.finish();
                break;
            default:
                VoiceResultModel voiceResultModel = (VoiceResultModel) obj;
                l5.a aVar = (l5.a) obj3;
                d dVar = (d) aVar.f7596b;
                List list = x3.d.f9424h;
                dVar.c();
                if (voiceResultModel != null) {
                    d dVar2 = (d) aVar.f7596b;
                    com.cxincx.jz.detail.i iVar = dVar2.f9427b;
                    if (iVar == null) {
                        DetailCreateStarter.startToCreateNew(dVar2.d, voiceResultModel);
                    } else {
                        XXBaseActivity xXBaseActivity = dVar2.d;
                        Calendar calendar = Calendar.getInstance();
                        DetailCalendarViewModel detailCalendarViewModel = (DetailCalendarViewModel) iVar.f1374b;
                        calendar.set(detailCalendarViewModel.getYear(), detailCalendarViewModel.getMonth() - 1, detailCalendarViewModel.getDay());
                        DetailCreateStarter.startToCreateNew(xXBaseActivity, calendar.getTimeInMillis(), voiceResultModel);
                    }
                }
                break;
        }
    }
}
