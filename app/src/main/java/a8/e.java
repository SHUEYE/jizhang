// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package a8;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import com.ledger.jz.core.db.m;
import com.ledger.jz.core.db.q;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.account.j0;
import com.ledger.jz.account.vm.AccountEditViewModel;
import com.ledger.jz.account.y;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.book.vm.BookEditViewModel;
import com.ledger.jz.detail.vm.DetailBatchEditViewModel;
import com.ledger.jz.detail.vm.DetailCreateActivityViewModel;
import com.ledger.jz.detail.vm.DetailRefundModel;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.CurrencyEntity;
import com.ledger.jz.entity.CycleEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.DetailLinkEntity;
import com.ledger.jz.entity.MemberAmountEntity$Data;
import com.ledger.jz.entity.MemberAmountEntity$Item;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.SmsEntity;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.setting.auto.service.SmsBroadcastReceiver;
import com.ledger.jz.setting.auto.service.SmsDialogReceiver;
import com.ledger.jz.setting.backup.BackupActivity;
import com.ledger.jz.setting.backup.manager.QuickSyncManager$Data;
import com.ledger.jz.setting.backup.vm.BackupFragmentViewModel;
import com.ledger.jz.setting.backup.worker.BackupService;
import com.ledger.jz.setting.backup.worker.BackupTipService;
import com.ledger.jz.setting.base.BaseEditViewModel;
import com.ledger.jz.setting.bx.vm.BxConfirmViewModel;
import com.ledger.jz.setting.member.vm.MemberEditViewModel;
import com.ledger.jz.setting.recycle.vm.RecycleForBookViewModel;
import com.ledger.jz.setting.type.vm.TypeEditViewModel;
import com.ledger.jz.widget.CommonSettingTextView;
import com.hjq.toast.Toaster;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import da.j;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.w;
import m2.n;
import com.ledger.jz.core.util.g;
import com.ledger.jz.core.util.h;
import com.ledger.jz.core.util.i;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f52b;
    public final Object c;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f51a = i10;
        this.c = obj;
        this.f52b = obj2;
    }

    public /* synthetic */ e(int i10, Object obj, Object obj2, boolean z4) {
        this.f51a = i10;
        this.f52b = obj;
        this.c = obj2;
    }

    public e(f fVar, String str, Exception exc) {
        this.f51a = 0;
        this.c = fVar;
        this.f52b = str;
    }

    public e(da.e eVar) {
        this.f51a = 18;
        this.c = eVar;
        this.f52b = new o0.a(15, false);
    }

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        MemberAmountEntity$Data memberAmountEntity$Data;
        String str;
        int i10 = 2;
        int i11 = 1;
        int i12 = 0;
        switch (this.f51a) {
            case 0:
                f fVar = (f) this.c;
                fVar.d.n((String) this.f52b);
                if (fVar.g != null) {
                    g.a(new o5.a(fVar.f58j, i11));
                    return;
                }
                return;
            case 1:
                ((WebView) this.c).evaluateJavascript((String) this.f52b, new b0.a());
                return;
            case 2:
                ((b0.b) this.c).f227a.unregisterNetworkCallback((b0.b) this.f52b);
                return;
            case 3:
                com.ledger.jz.setting.auto.accessibility.e eVar = (com.ledger.jz.setting.auto.accessibility.e) this.c;
                SmsEntity smsEntity = (SmsEntity) this.f52b;
                long j3 = smsEntity.id;
                String str2 = smsEntity.content;
                int i13 = SmsBroadcastReceiver.f2084a;
                int i14 = com.ledger.jz.R.string.app_name;
                Context context = (Context) eVar.d;
                h hVar = new h(context, context.getString(i14), context.getString(com.ledger.jz.R.string.sms_notify_title), com.ledger.jz.R.drawable.ic_action_eco, str2);
                Bundle bundle = new Bundle();
                bundle.putLong("init", j3);
                Intent intent = new Intent();
                intent.putExtras(bundle);
                intent.setClass(BaseApplication.f1092a, SmsDialogReceiver.class);
                Context applicationContext = hVar.getApplicationContext();
                int i15 = h.f8651e;
                h.f8651e = 1 + i15;
                hVar.a(hVar.d.setContentIntent(PendingIntent.getBroadcast(applicationContext, i15, intent, 201326592)));
                return;
            case 4:
                XxActivity xxActivity = (XxActivity) ((e) this.c).c;
                if (xxActivity.isFinishingOrDestroyed()) {
                    return;
                }
                String string = xxActivity.getString(com.ledger.jz.R.string.sms_notify_title);
                SmsEntity smsEntity2 = (SmsEntity) this.f52b;
                com.ledger.jz.widget.dialog.d.i(xxActivity, string, smsEntity2.content, xxActivity.getString(com.ledger.jz.R.string.sms_confirm), new com.ledger.jz.setting.auto.accessibility.f(i12, xxActivity, smsEntity2), xxActivity.getString(com.ledger.jz.R.string.setting_update_btn_ignore));
                return;
            case 5:
                String str3 = (String) this.f52b;
                com.ledger.jz.core.state.d.A(str3, "sms_clip_last");
                SmsEntity smsEntityA = SmsBroadcastReceiver.a(System.currentTimeMillis(), str3);
                if (smsEntityA != null) {
                    i.t(new e(4, this, smsEntityA));
                    return;
                }
                return;
            case 6:
                RecycleForBookViewModel recycleForBookViewModel = (RecycleForBookViewModel) this.c;
                HashSet<AccountBookEntity> hashSet = (HashSet<AccountBookEntity>) recycleForBookViewModel.mSelectSet.getValue();
                j8.a aVarN = com.ledger.jz.core.db.h.n(DetailEntity.class);
                for (AccountBookEntity accountBookEntity : hashSet) {
                    accountBookEntity.isDelete = false;
                    QueryBuilder queryBuilderL = aVarN.l();
                    queryBuilderL.equal(DetailEntity_.isDelete, true);
                    queryBuilderL.equal(DetailEntity_.accountBookId, accountBookEntity.id);
                    Query queryD = queryBuilderL.build();
                    List listR = queryD.find();
                    queryD.close();
                    if (k0.a.C(listR)) {
                        ((boolean[]) this.f52b)[0] = true;
                        Iterator it = listR.iterator();
                        while (it.hasNext()) {
                            ((DetailEntity) it.next()).isDelete = false;
                        }
                        aVarN.k(listR);
                    }
                }
                com.ledger.jz.core.db.h.n(AccountBookEntity.class).k(hashSet);
                hashSet.clear();
                recycleForBookViewModel.mSelectSet.postValue(hashSet);
                return;
            case 7:
                return;
            case 8:
                com.ledger.jz.account.b bVar = (com.ledger.jz.account.b) this.c;
                CommonSettingTextView commonSettingTextView = ((y) bVar.f1137b).f1239b.mBinding.tvCurrency;
                CurrencyEntity currencyEntity = (CurrencyEntity) this.f52b;
                commonSettingTextView.setText(currencyEntity.name);
                ((AccountEditViewModel) ((y) bVar.f1137b).f1239b.getViewModel()).getEntity().currency = (int) currencyEntity.id;
                return;
            case 9:
                Intent intent2 = new Intent();
                intent2.putExtra("result", ((com.ledger.jz.setting.type.h) this.f52b).f2377a);
                j0 j0Var = (j0) this.c;
                j0Var.f1163a.setResult(-1, intent2);
                j0Var.f1163a.finish();
                return;
            case 10:
                com.ledger.jz.detail.base.a aVar = (com.ledger.jz.detail.base.a) this.c;
                for (DetailEntity detailEntity : (List<DetailEntity>) aVar.f1312e) {
                    if (detailEntity != null) {
                        DetailLinkEntity target = detailEntity.link.getTarget();
                        DetailLinkEntity detailLinkEntity = (DetailLinkEntity) this.f52b;
                        if (target != null && k0.a.C(detailEntity.link.getTarget().list)) {
                            for (DetailEntity detailEntity2 : detailEntity.link.getTarget().list) {
                                if (detailEntity.id != detailEntity2.id) {
                                    detailEntity2.link.setTarget(detailLinkEntity);
                                    com.ledger.jz.core.db.h.n(DetailEntity.class).j(detailEntity2);
                                }
                            }
                        }
                        detailEntity.link.setTarget(detailLinkEntity);
                    }
                }
                com.ledger.jz.core.db.h.n(DetailEntity.class).k(aVar.f1312e);
                return;
            case 11:
                j8.a aVarN2 = com.ledger.jz.core.db.h.n(DetailEntity.class);
                DetailBatchEditViewModel detailBatchEditViewModel = (DetailBatchEditViewModel) this.c;
                for (DetailEntity detailEntity3 : (List<DetailEntity>) aVarN2.e(detailBatchEditViewModel.mIds)) {
                    if (detailEntity3.detailType == 0 && detailEntity3.m() > 0.0d) {
                        List<DetailEntity> listA = q.A(detailEntity3.id, false);
                        if (k0.a.C(listA)) {
                            detailEntity3.refundList = new ArrayList();
                            for (DetailEntity detailEntity4 : listA) {
                                DetailRefundModel detailRefundModel = new DetailRefundModel();
                                detailRefundModel.f1567b = detailEntity4.h();
                                detailRefundModel.c = detailEntity4.time.getTime();
                                detailRefundModel.f1568e = detailEntity4.remark;
                                detailRefundModel.d = detailEntity4.account.getTargetId();
                                detailRefundModel.f1566a = detailEntity4.h() + (detailEntity3.h() - detailEntity3.m());
                                detailRefundModel.f1569f = detailEntity3.currency;
                                detailEntity3.refundList.add(detailRefundModel);
                            }
                        }
                    }
                    if (detailBatchEditViewModel.mDate != null) {
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(detailEntity3.time);
                        calendar.set(detailBatchEditViewModel.mDate.get(1), detailBatchEditViewModel.mDate.get(i10), detailBatchEditViewModel.mDate.get(5));
                        detailEntity3.time = calendar.getTime();
                    }
                    if (detailBatchEditViewModel.mTime != null) {
                        Calendar calendar2 = Calendar.getInstance();
                        calendar2.setTime(detailEntity3.time);
                        calendar2.set(11, detailBatchEditViewModel.mTime.get(11));
                        calendar2.set(12, detailBatchEditViewModel.mTime.get(12));
                        detailEntity3.time = calendar2.getTime();
                    }
                    if (detailBatchEditViewModel.mItemTypeEntity != null) {
                        detailEntity3.itemType.setTarget(detailBatchEditViewModel.mItemTypeEntity);
                        detailEntity3.type.setTarget(detailBatchEditViewModel.mItemTypeEntity.type.getTarget());
                    }
                    if (detailBatchEditViewModel.mAccountEntity != null) {
                        detailEntity3.account.setTarget(detailBatchEditViewModel.mAccountEntity);
                    }
                    if (detailBatchEditViewModel.mAccountEntity2 != null) {
                        detailEntity3.account2.setTarget(detailBatchEditViewModel.mAccountEntity2);
                    }
                    if (detailBatchEditViewModel.mClearShop) {
                        detailEntity3.shop.setTarget(null);
                    } else if (detailBatchEditViewModel.mShopEntity != null) {
                        detailEntity3.shop.setTarget(detailBatchEditViewModel.mShopEntity);
                    }
                    if (detailBatchEditViewModel.mReplaceMember) {
                        if (k0.a.C(detailBatchEditViewModel.mReplaceMemberFrom) && detailEntity3.members.removeAll(detailBatchEditViewModel.mReplaceMemberFrom) && k0.a.C(detailBatchEditViewModel.mReplaceMemberTo)) {
                            ArrayList arrayList = new ArrayList();
                            for (MemberEntity memberEntity : detailBatchEditViewModel.mReplaceMemberTo) {
                                if (!detailEntity3.members.contains(memberEntity)) {
                                    arrayList.add(memberEntity);
                                }
                            }
                            detailEntity3.members.addAll(arrayList);
                            if (detailBatchEditViewModel.mReplaceMemberFrom.size() == 1 && detailBatchEditViewModel.mReplaceMemberFrom.size() == arrayList.size() && (memberAmountEntity$Data = detailEntity3.memberAmount) != null && k0.a.C(memberAmountEntity$Data.data)) {
                                for (MemberAmountEntity$Item memberAmountEntity$Item : detailEntity3.memberAmount.data) {
                                    if (memberAmountEntity$Item != null && memberAmountEntity$Item.memberId == ((MemberEntity) detailBatchEditViewModel.mReplaceMemberFrom.get(0)).id) {
                                        memberAmountEntity$Item.memberId = ((MemberEntity) arrayList.get(0)).id;
                                    }
                                }
                            } else {
                                detailEntity3.memberAmount = null;
                            }
                        }
                    } else if (k0.a.C(detailBatchEditViewModel.mMemberEntityList)) {
                        if (!detailBatchEditViewModel.mAddMember) {
                            detailEntity3.members.clear();
                            detailEntity3.members.addAll(detailBatchEditViewModel.mMemberEntityList);
                        } else if (detailBatchEditViewModel.mMemberEntityList.size() > 0) {
                            ArrayList arrayList2 = new ArrayList();
                            for (MemberEntity memberEntity2 : detailBatchEditViewModel.mMemberEntityList) {
                                if (!detailEntity3.members.contains(memberEntity2)) {
                                    arrayList2.add(memberEntity2);
                                }
                            }
                            detailEntity3.members.addAll(arrayList2);
                        }
                        detailEntity3.memberAmount = null;
                    }
                    if (detailBatchEditViewModel.mReplaceTag) {
                        if (k0.a.C(detailBatchEditViewModel.mReplaceTagFrom) && detailEntity3.tags.removeAll(detailBatchEditViewModel.mReplaceTagFrom) && k0.a.C(detailBatchEditViewModel.mReplaceTagTo)) {
                            ArrayList arrayList3 = new ArrayList();
                            for (TagEntity tagEntity : detailBatchEditViewModel.mReplaceTagTo) {
                                if (!detailEntity3.tags.contains(tagEntity)) {
                                    arrayList3.add(tagEntity);
                                }
                            }
                            detailEntity3.tags.addAll(arrayList3);
                        }
                    } else if (detailBatchEditViewModel.mTagEntityList != null) {
                        if (!detailBatchEditViewModel.mAddTag) {
                            detailEntity3.tags.clear();
                            detailEntity3.tags.addAll(detailBatchEditViewModel.mTagEntityList);
                        } else if (detailBatchEditViewModel.mTagEntityList.size() > 0) {
                            ArrayList arrayList4 = new ArrayList();
                            for (TagEntity tagEntity2 : detailBatchEditViewModel.mTagEntityList) {
                                if (!detailEntity3.tags.contains(tagEntity2)) {
                                    arrayList4.add(tagEntity2);
                                }
                            }
                            detailEntity3.tags.addAll(arrayList4);
                        }
                    }
                    if (detailBatchEditViewModel.mAddRemark) {
                        if (!TextUtils.isEmpty(detailBatchEditViewModel.mAddRemarkStr)) {
                            if (detailEntity3.remark == null) {
                                detailEntity3.remark = detailBatchEditViewModel.mAddRemarkStr;
                            } else {
                                detailEntity3.remark = o1.a.u(detailEntity3.remark + detailBatchEditViewModel.mAddRemarkStr);
                            }
                        }
                    } else if (detailBatchEditViewModel.mReplaceRemark) {
                        if (detailEntity3.remark != null && !TextUtils.isEmpty(detailBatchEditViewModel.mReplaceRemarkFrom)) {
                            if (detailBatchEditViewModel.mReplaceRemarkTo == null) {
                                detailBatchEditViewModel.mReplaceRemarkTo = "";
                            }
                            detailEntity3.remark = o1.a.u(detailEntity3.remark.replace(detailBatchEditViewModel.mReplaceRemarkFrom, detailBatchEditViewModel.mReplaceRemarkTo));
                        }
                    } else if (detailBatchEditViewModel.mRemark != null) {
                        detailEntity3.remark = detailBatchEditViewModel.mRemark;
                    }
                    if (detailBatchEditViewModel.mCurrency != -1) {
                        detailEntity3.C(detailEntity3.h(), detailBatchEditViewModel.mCurrency);
                        if (k0.a.C(detailEntity3.refundList)) {
                            double d = 0.0d;
                            for (DetailRefundModel detailRefundModel2 : detailEntity3.refundList) {
                                detailRefundModel2.f1569f = detailBatchEditViewModel.mCurrency;
                                d += detailRefundModel2.f1567b;
                            }
                            detailEntity3.D(d, detailBatchEditViewModel.mCurrency);
                        }
                    }
                    if (detailBatchEditViewModel.mDetailType == 0 || detailBatchEditViewModel.mDetailType == 1) {
                        if (detailBatchEditViewModel.mBudget != -1) {
                            detailEntity3.isReimbursement = detailBatchEditViewModel.mBudget == 1;
                        }
                        if (detailBatchEditViewModel.mIncludeSpeeding != -1) {
                            detailEntity3.isNotInclude = detailBatchEditViewModel.mIncludeSpeeding == 1;
                        }
                        if (detailBatchEditViewModel.mRefund == 0) {
                            detailEntity3.refundAmount = 0.0d;
                            detailEntity3.refundCurrencyAmount = 0.0d;
                        } else if (detailBatchEditViewModel.mRefund == 1) {
                            detailEntity3.D(detailEntity3.h(), detailEntity3.currency);
                            DetailRefundModel detailRefundModel3 = new DetailRefundModel();
                            detailRefundModel3.d = detailEntity3.account.getTarget().id;
                            detailRefundModel3.c = detailEntity3.time.getTime() + 1;
                            detailRefundModel3.f1567b = detailEntity3.h();
                            detailRefundModel3.f1569f = detailEntity3.currency;
                            ArrayList arrayList5 = new ArrayList();
                            detailEntity3.refundList = arrayList5;
                            arrayList5.add(detailRefundModel3);
                        }
                    }
                    if (detailBatchEditViewModel.mDetailType == 0 && detailBatchEditViewModel.mBx != -1) {
                        detailEntity3.bx = detailBatchEditViewModel.mBx;
                    }
                    String strVerifyDetailEntity = DetailCreateActivityViewModel.verifyDetailEntity(detailEntity3);
                    boolean[] zArr = (boolean[]) this.f52b;
                    if (strVerifyDetailEntity == null) {
                        m.j(detailEntity3, 0.0d, false, 0.0d, false);
                        zArr[0] = true;
                    } else {
                        Toaster.show((CharSequence) strVerifyDetailEntity);
                        zArr[0] = false;
                    }
                    i10 = 2;
                }
                return;
            case 12:
                ((com.ledger.jz.setting.cycle.c) this.c).f2164a.startListActivityOrEditActivity((CycleEntity) this.f52b);
                return;
            case 13:
                MemberEditViewModel memberEditViewModel = (MemberEditViewModel) this.c;
                memberEditViewModel.save((String) this.f52b, memberEditViewModel.getEntity().icon);
                return;
            case 14:
            case 15:
            case 16:
            case 17:
            case 26:
            case 27:
                return;
            case 18:
                j jVarV = ((o0.a) this.f52b).v();
                if (jVarV == null) {
                    throw new IllegalStateException("No pending post available");
                }
                ((da.e) this.c).c(jVarV);
                return;
            case 19:
                QueryBuilder queryBuilderL2 = com.ledger.jz.core.db.h.n(DetailEntity.class).l();
                queryBuilderL2.equal(DetailEntity_.isDelete, false);
                queryBuilderL2.equal(DetailEntity_.accountBookId, ((AccountBookEntity) ((BaseEditViewModel) ((BookEditViewModel) this.c)).mEntity).id);
                Query queryD2 = queryBuilderL2.build();
                List listR2 = queryD2.find();
                queryD2.close();
                if (k0.a.C(listR2)) {
                    ((boolean[]) this.f52b)[0] = true;
                    Iterator it2 = listR2.iterator();
                    while (it2.hasNext()) {
                        ((DetailEntity) it2.next()).isDelete = true;
                    }
                    com.ledger.jz.core.db.h.n(DetailEntity.class).k(listR2);
                    return;
                }
                return;
            case 20:
                c4.b bVarU = c4.b.u();
                String str5 = (String) this.f52b;
                bVarU.getClass();
                StringBuilder sb = new StringBuilder("uploadImage ");
                File file = (File) this.c;
                sb.append(file.getName());
                w.t("AliyunpanHelper", sb.toString());
                try {
                    bVarU.N(bVarU.k(str5, file.getName(), null), file, false);
                    w.t("AliyunpanHelper", "upload success");
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 21:
                Iterator it3 = ((ArrayList) this.f52b).iterator();
                while (it3.hasNext()) {
                    ((com.ledger.jz.setting.backup.backend.c) this.c).b((i4.a) it3.next());
                }
                return;
            case 22:
                BackupActivity backupActivity = (BackupActivity) ((com.ledger.jz.setting.recycle.j) this.c).f2323b;
                backupActivity.dismissLoadingDialog();
                QuickSyncManager$Data quickSyncManager$Data = (QuickSyncManager$Data) this.f52b;
                if (quickSyncManager$Data == null) {
                    backupActivity.mBinding.switchQuickSync.setChecked(true);
                    BackupService.c(backupActivity, false, false, true);
                    return;
                } else if (quickSyncManager$Data.time != com.ledger.jz.core.state.d.o("quick_sync_time", -1L)) {
                    o1.a.a(backupActivity, quickSyncManager$Data);
                    return;
                } else {
                    backupActivity.mBinding.switchQuickSync.setChecked(true);
                    return;
                }
            case 23:
                com.ledger.jz.setting.backup.backend.j jVar = (com.ledger.jz.setting.backup.backend.j) this.c;
                jVar.getClass();
                j7.c.a("upload");
                if (!DeviceConfig.isOnline(BaseApplication.f1092a)) {
                    BaseApplication baseApplication = BaseApplication.f1092a;
                    int i16 = com.ledger.jz.R.string.base_network_not_connect;
                    try {
                        str = (String) baseApplication.getPackageManager().getApplicationLabel(baseApplication.getPackageManager().getApplicationInfo(baseApplication.getPackageName(), 0));
                    } catch (PackageManager.NameNotFoundException unused) {
                        str = "";
                    }
                    Toaster.show((CharSequence) baseApplication.getString(i16, str));
                    return;
                }
                XXBaseActivity xXBaseActivity = (XXBaseActivity) this.f52b;
                BackupTipService.b(xXBaseActivity, false);
                xXBaseActivity.showLoadingDialog(com.ledger.jz.R.string.setting_backup_exporting);
                com.ledger.jz.setting.backup.worker.BackupUploadTask fVar2 = new com.ledger.jz.setting.backup.worker.BackupUploadTask(i10, jVar, xXBaseActivity);
                jVar.f6308b = fVar2;
                fVar2.f(new Void[0]);
                return;
            case 24:
                ((BackupFragmentViewModel) this.c).getManager().b((i4.a) this.f52b);
                return;
            case 25:
                j8.a aVarN3 = com.ledger.jz.core.db.h.n(DetailEntity.class);
                QueryBuilder queryBuilderL3 = aVarN3.l();
                queryBuilderL3.equal(DetailEntity_.typeId, ((TypeEditViewModel) this.c).mTypeEntity.id);
                Query queryD3 = queryBuilderL3.build();
                List listR3 = queryD3.find();
                queryD3.close();
                if (k0.a.C(listR3)) {
                    Iterator it4 = listR3.iterator();
                    while (it4.hasNext()) {
                        ((DetailEntity) it4.next()).typeName = (String) this.f52b;
                    }
                }
                aVarN3.k(listR3);
                return;
            case 28:
                BxConfirmViewModel bxConfirmViewModel = (BxConfirmViewModel) this.c;
                for (DetailEntity detailEntity5 : bxConfirmViewModel.mList) {
                    DetailLinkEntity target2 = detailEntity5.link.getTarget();
                    DetailLinkEntity detailLinkEntity2 = (DetailLinkEntity) this.f52b;
                    if (target2 != null && "报销关联".equals(detailEntity5.link.getTarget().name) && k0.a.C(detailEntity5.link.getTarget().list)) {
                        for (DetailEntity detailEntity6 : detailEntity5.link.getTarget().list) {
                            if (detailEntity6.id != detailEntity5.id) {
                                detailEntity6.link.setTarget(detailLinkEntity2);
                                com.ledger.jz.core.db.h.n(DetailEntity.class).j(detailEntity6);
                            }
                        }
                    }
                    detailEntity5.link.setTarget(detailLinkEntity2);
                    detailEntity5.bx = 2;
                }
                com.ledger.jz.core.db.h.n(DetailEntity.class).k(bxConfirmViewModel.mList);
                return;
            default:
                return;
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.book.vm.BookEditViewModel.access$000(com.ledger.jz.book.vm.BookEditViewModel):com.ledger.jz.setting.base.h */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.vm.DetailBatchEditViewModel.m(com.ledger.jz.detail.vm.DetailBatchEditViewModel):long[] */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.bx.vm.BxConfirmViewModel.a(com.ledger.jz.setting.bx.vm.BxConfirmViewModel):java.util.List */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.cycle.CycleActivity.p(com.ledger.jz.setting.cycle.CycleActivity, com.ledger.jz.entity.CycleEntity):void */
    /* JADX DEBUG: Multi-variable search result rejected for r0v55, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v24, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
}
