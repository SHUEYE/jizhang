// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.ledger.jz.setting.recycle;

import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.content.pm.ShortcutManagerCompat;
import androidx.work.WorkRequest;
import com.ledger.jz.core.db.q;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.book.vm.BookManageViewModel;
import com.ledger.jz.chart.vm.ChartListViewModel;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.AutoDraftEntity;
import com.ledger.jz.entity.AutoDraftEntity_;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.ShopGroupEntity;
import com.ledger.jz.entity.SmsEntity;
import com.ledger.jz.entity.SmsEntity_;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TagGroupEntity;
import com.ledger.jz.entity.TypeEntity;
import com.ledger.jz.main.MainActivity;
import com.ledger.jz.setting.auto.parser.ParserModel;
import com.ledger.jz.setting.auto.service.AutoConfig;
import com.ledger.jz.setting.auto.vm.AutoDraftViewModel;
import com.ledger.jz.setting.auto.vm.SmsViewModel;
import com.ledger.jz.setting.backup.manager.QuickSyncManager$Data;
import com.ledger.jz.setting.backup.vm.BackupFragmentViewModel;
import com.ledger.jz.setting.backup.worker.BackupService;
import com.ledger.jz.setting.base.BaseEditViewModel;
import com.ledger.jz.setting.base.BaseManageViewModel;
import com.ledger.jz.setting.bx.vm.BxFinishViewModel;
import com.ledger.jz.setting.bx.vm.BxWaitViewModel;
import com.ledger.jz.setting.export.p;
import com.ledger.jz.setting.shop.vm.ShopEditViewModel;
import com.ledger.jz.setting.tag.vm.TagEditViewModel;
import com.ledger.jz.setting.type.vm.TypeEditViewModel;
import com.ledger.jz.startup.StartupActivity;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.rd.PageIndicatorView;
import com.yanzhenjie.recyclerview.widget.StickyNestedScrollView;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToMany;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2323b;

    public /* synthetic */ j(int i10, Object obj) {
        this.f2322a = i10;
        this.f2323b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.book.vm.BookManageViewModel.access$000(com.ledger.jz.book.vm.BookManageViewModel):androidx.lifecycle.MutableLiveData */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.chart.vm.ChartListViewModel.f(com.ledger.jz.chart.vm.ChartListViewModel, int):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.auto.vm.AutoDraftViewModel.c(com.ledger.jz.setting.auto.vm.AutoDraftViewModel, int):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.auto.vm.SmsViewModel.b(com.ledger.jz.setting.auto.vm.SmsViewModel):com.ledger.jz.setting.auto.parser.a */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.backup.vm.BackupFragmentViewModel.a(com.ledger.jz.setting.backup.vm.BackupFragmentViewModel):androidx.lifecycle.MutableLiveData */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.bx.vm.BxFinishViewModel.c(com.ledger.jz.setting.bx.vm.BxFinishViewModel):com.ledger.jz.detail.search.vm.DetailFilterModel */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.bx.vm.BxWaitViewModel.b(com.ledger.jz.setting.bx.vm.BxWaitViewModel):com.ledger.jz.detail.search.vm.DetailFilterModel */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.recycle.RecycleForDetailActivity.k(com.ledger.jz.setting.recycle.RecycleForDetailActivity):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.shop.vm.ShopEditViewModel.access$000(com.ledger.jz.setting.shop.vm.ShopEditViewModel):com.ledger.jz.setting.base.h */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.tag.vm.TagEditViewModel.access$000(com.ledger.jz.setting.tag.vm.TagEditViewModel):com.ledger.jz.setting.base.h */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.type.vm.TypeEditViewModel.a(com.ledger.jz.setting.type.vm.TypeEditViewModel):boolean */
    /* JADX DEBUG: Class process forced to load method for inline: com.yanzhenjie.recyclerview.widget.StickyNestedScrollView.a(com.yanzhenjie.recyclerview.widget.StickyNestedScrollView):android.view.View */
    public final void run() {
        ItemTypeEntity itemTypeEntity;
        TypeEntity typeEntity;
        switch (this.f2322a) {
            case 0:
                ((k) this.f2323b).f2325b.showRollbackDialog();
                break;
            case 1:
                com.ledger.jz.widget.datepicker.b bVar = ((com.ledger.jz.widget.datepicker.a) this.f2323b).f2450b;
                bVar.f2451a.dismiss();
                if (bVar.f2453e == null) {
                    bVar.f2453e = new Date(0L);
                }
                if (bVar.f2454f == null) {
                    bVar.f2454f = new Date();
                }
                com.ledger.jz.setting.cycle.m.A(bVar.f2453e, bVar.f2454f);
                da.e.b().e(new com.ledger.jz.widget.datepicker.h(bVar.f2453e, bVar.f2454f));
                break;
            case 2:
                com.ledger.jz.widget.datepicker.b.a(((com.ledger.jz.widget.datepicker.a) this.f2323b).f2450b, -1);
                break;
            case 3:
            case 4:
                break;
            case 5:
                StickyNestedScrollView stickyNestedScrollView = (StickyNestedScrollView) this.f2323b;
                if (stickyNestedScrollView.currentlyStickingView != null) {
                    stickyNestedScrollView.invalidate(stickyNestedScrollView.getLeftForViewRelativeOnlyChild(stickyNestedScrollView.currentlyStickingView), stickyNestedScrollView.getBottomForViewRelativeOnlyChild(stickyNestedScrollView.currentlyStickingView), stickyNestedScrollView.getRightForViewRelativeOnlyChild(stickyNestedScrollView.currentlyStickingView), (int) (stickyNestedScrollView.stickyViewTopOffset + stickyNestedScrollView.currentlyStickingView.getHeight() + stickyNestedScrollView.getScrollY()));
                }
                stickyNestedScrollView.postDelayed(this, 16L);
                break;
            
            case 7:
                QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AutoDraftEntity.class).l();
                queryBuilderL.order(AutoDraftEntity_.id, 1);
                Query queryD = queryBuilderL.build();
                List<AutoDraftEntity> listR = queryD.find();
                queryD.close();
                AutoDraftViewModel autoDraftViewModel = (AutoDraftViewModel) this.f2323b;
                autoDraftViewModel.mUnreadNum = 0;
                for (AutoDraftEntity autoDraftEntity : listR) {
                    autoDraftEntity.iconRes = AutoConfig.getAppIcon(autoDraftEntity.packageName);
                    autoDraftEntity.appName = AutoConfig.getAppName(autoDraftEntity.packageName);
                    if (!autoDraftEntity.read) {
                        autoDraftViewModel.mUnreadNum++;
                    }
                }
                autoDraftViewModel.mLiveData.postValue(listR);
                break;
            case 8:
                d4.b bVar2 = (d4.b) this.f2323b;
                com.ledger.jz.setting.auto.billparser.e.o(bVar2.f6126a.shop, bVar2.f6127b, bVar2.g);
                ParserModel parserModel = bVar2.f6126a;
                com.ledger.jz.setting.auto.billparser.e.l(parserModel, parserModel.entity, bVar2.g, bVar2.f6133k);
                break;
            case 9:
                SmsViewModel smsViewModel = (SmsViewModel) this.f2323b;
                if (smsViewModel.mSmsDetailParser == null) {
                    smsViewModel.mSmsDetailParser = new com.ledger.jz.setting.auto.parser.a();
                }
                QueryBuilder queryBuilderL2 = com.ledger.jz.core.db.h.n(SmsEntity.class).l();
                queryBuilderL2.order(SmsEntity_.id, 1);
                Query queryD2 = queryBuilderL2.build();
                List listR2 = queryD2.find();
                queryD2.close();
                smsViewModel.mUnreadNum = 0;
                Iterator it = listR2.iterator();
                while (it.hasNext()) {
                    if (!((SmsEntity) it.next()).read) {
                        smsViewModel.mUnreadNum++;
                    }
                }
                smsViewModel.mLiveData.postValue(listR2);
                break;
            case 10:
                j8.a aVarN = com.ledger.jz.core.db.h.n(DetailEntity.class);
                QueryBuilder queryBuilderL3 = aVarN.l();
                Property<DetailEntity> property = DetailEntity_.shopId;
                ShopEditViewModel shopEditViewModel = (ShopEditViewModel) this.f2323b;
                queryBuilderL3.equal(property, ((ShopEntity) ((BaseEditViewModel) shopEditViewModel).mEntity).id);
                Query queryD3 = queryBuilderL3.build();
                List listR3 = queryD3.find();
                queryD3.close();
                if (k0.a.C(listR3)) {
                    Iterator it2 = listR3.iterator();
                    while (it2.hasNext()) {
                        ((DetailEntity) it2.next()).shopName = ((ShopEntity) ((BaseEditViewModel) shopEditViewModel).mEntity).name;
                    }
                }
                aVarN.k(listR3);
                break;
            case 11:
                ShopGroupEntity shopGroupEntity = (ShopGroupEntity) this.f2323b;
                shopGroupEntity.isDelete = true;
                com.ledger.jz.core.db.h.n(ShopGroupEntity.class).j(shopGroupEntity);
                List listF = shopGroupEntity.f();
                Iterator it3 = listF.iterator();
                while (it3.hasNext()) {
                    ((ShopEntity) it3.next()).isDelete = true;
                }
                com.ledger.jz.core.db.h.n(ShopEntity.class).k(listF);
                break;
            case 12:
                BookManageViewModel bookManageViewModel = (BookManageViewModel) this.f2323b;
                ((BaseManageViewModel) bookManageViewModel).mChildLiveData.postValue(bookManageViewModel.loadData(null));
                break;
            case 13:
                CountDownLatch countDownLatch = new CountDownLatch(1);
                c4.b.u().n(((i4.a) this.f2323b).f6492f, new p(25, countDownLatch));
                try {
                    countDownLatch.await();
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                    return;
                }
                break;
            case 14:
                j jVar = (j) this.f2323b;
                if (!((MainActivity) jVar.f2323b).isFinishingOrDestroyed()) {
                    BackupService.b((MainActivity) jVar.f2323b, false);
                    break;
                }
                break;
            case 15:
                QuickSyncManager$Data quickSyncManager$DataM = com.ledger.jz.setting.backup.backend.c.k(BaseApplication.f1092a.getSharedPreferences("jz_webdav", 0).getString("type", "webdav")).m();
                if (quickSyncManager$DataM == null) {
                    w.L("QuickSyncManager", "config not exits");
                } else {
                    long jO = com.ledger.jz.core.state.d.o("quick_sync_time", -1L);
                    if (quickSyncManager$DataM.time != jO) {
                        w.t("QuickSyncManager", "web:" + o1.h.y(quickSyncManager$DataM.time) + " local:" + o1.h.y(jO));
                        com.ledger.jz.core.util.i.t(new com.ledger.jz.setting.auto.accessibility.e(this, quickSyncManager$DataM, jO, 3));
                    } else {
                        w.t("QuickSyncManager", "time equal:" + o1.h.y(jO));
                        com.ledger.jz.core.util.i.t(new j(14, this));
                    }
                }
                o1.a.f7871b = false;
                break;
            case 16:
                com.ledger.jz.core.util.i.t(new a8.e(22, this, com.ledger.jz.setting.backup.backend.c.k(BaseApplication.f1092a.getSharedPreferences("jz_webdav", 0).getString("type", "webdav")).m()));
                break;
            case 17:
                long j3 = ((TagEntity) ((BaseEditViewModel) ((TagEditViewModel) this.f2323b)).mEntity).id;
                j8.a aVarN2 = com.ledger.jz.core.db.h.n(DetailEntity.class);
                QueryBuilder queryBuilderL4 = aVarN2.l();
                queryBuilderL4.filter(entity -> {
                    DetailEntity d = (DetailEntity) entity;
                    if (d.tags != null) {
                        for (TagEntity t : d.tags) {
                            if (t != null && t.id == j3) {
                                return true;
                            }
                        }
                    }
                    return false;
                });
                Query queryD4 = queryBuilderL4.build();
                List<DetailEntity> listR4 = queryD4.find();
                queryD4.close();
                if (k0.a.C(listR4)) {
                    for (DetailEntity detailEntity : listR4) {
                        detailEntity.tagName = TagEntity.i(detailEntity.tags);
                    }
                }
                aVarN2.k(listR4);
                break;
            case 18:
                TagGroupEntity tagGroupEntity = (TagGroupEntity) this.f2323b;
                tagGroupEntity.isDelete = true;
                com.ledger.jz.core.db.h.n(TagGroupEntity.class).j(tagGroupEntity);
                List listF2 = tagGroupEntity.f();
                Iterator it4 = listF2.iterator();
                while (it4.hasNext()) {
                    ((TagEntity) it4.next()).isDelete = true;
                }
                com.ledger.jz.core.db.h.n(TagEntity.class).k(listF2);
                break;
            case 19:
                BackupFragmentViewModel backupFragmentViewModel = (BackupFragmentViewModel) this.f2323b;
                backupFragmentViewModel.mLiveData.postValue(backupFragmentViewModel.mManager.i());
                break;
            case 20:
                TypeEditViewModel typeEditViewModel = (TypeEditViewModel) this.f2323b;
                String str = null;
                if (typeEditViewModel.mEditBigType) {
                    if (typeEditViewModel.mTypeEntity != null && typeEditViewModel.mTypeEntity.id > 0 && (typeEntity = (TypeEntity) com.ledger.jz.core.db.h.n(TypeEntity.class).d(typeEditViewModel.mTypeEntity.id)) != null) {
                        str = typeEntity.icon;
                    }
                } else if (typeEditViewModel.mItemTypeEntity != null && typeEditViewModel.mItemTypeEntity.id > 0 && (itemTypeEntity = (ItemTypeEntity) com.ledger.jz.core.db.h.n(ItemTypeEntity.class).d(typeEditViewModel.mItemTypeEntity.id)) != null) {
                    str = itemTypeEntity.icon;
                }
                for (String str2 : typeEditViewModel.mTempFile) {
                    if (!str2.equals(str)) {
                        String strR = h1.a.r(str2);
                        com.ledger.jz.core.state.l.e(strR);
                        j7.c.a("delete temp " + strR);
                    }
                }
                break;
            case 21:
                TypeEntity typeEntity2 = (TypeEntity) this.f2323b;
                typeEntity2.isDelete = true;
                com.ledger.jz.core.db.h.n(TypeEntity.class).j(typeEntity2);
                ToMany<ItemTypeEntity> toMany = typeEntity2.items;
                Iterator<ItemTypeEntity> it5 = toMany.iterator();
                while (it5.hasNext()) {
                    it5.next().isDelete = true;
                }
                com.ledger.jz.core.db.h.n(ItemTypeEntity.class).k(toMany);
                break;
            case 22:
                int iMin = Math.min(10, AppConfigEntity.b("chart_pie_item_count", 5)) - 1;
                ChartListViewModel chartListViewModel = (ChartListViewModel) this.f2323b;
                chartListViewModel.mPieItemCount = iMin;
                if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_speeding) {
                    QueryBuilder queryBuilderQuery = chartListViewModel.query();
                    queryBuilderQuery.equal(DetailEntity_.detailType, 0L);
                    Query queryD5 = chartListViewModel.filter(queryBuilderQuery).build();
                    List listR5 = queryD5.find();
                    queryD5.close();
                    chartListViewModel.updateDataByType(listR5, 0, false);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_speeding_item) {
                    QueryBuilder queryBuilderQuery2 = chartListViewModel.query();
                    queryBuilderQuery2.equal(DetailEntity_.detailType, 0L);
                    Query queryD6 = chartListViewModel.filter(queryBuilderQuery2).build();
                    List listR6 = queryD6.find();
                    queryD6.close();
                    chartListViewModel.updateDataByType(listR6, 0, true);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_income) {
                    QueryBuilder queryBuilderQuery3 = chartListViewModel.query();
                    queryBuilderQuery3.equal(DetailEntity_.detailType, 1L);
                    Query queryD7 = chartListViewModel.filter(queryBuilderQuery3).build();
                    List listR7 = queryD7.find();
                    queryD7.close();
                    chartListViewModel.updateDataByType(listR7, 1, true);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_income_big) {
                    QueryBuilder queryBuilderQuery4 = chartListViewModel.query();
                    queryBuilderQuery4.equal(DetailEntity_.detailType, 1L);
                    Query queryD8 = chartListViewModel.filter(queryBuilderQuery4).build();
                    List listR8 = queryD8.find();
                    queryD8.close();
                    chartListViewModel.updateDataByType(listR8, 1, false);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_speeding_month) {
                    QueryBuilder queryBuilderQuery5 = chartListViewModel.query(com.ledger.jz.core.util.d.p((chartListViewModel.mYearDate || chartListViewModel.mCustomDate) ? chartListViewModel.mStartDate : com.ledger.jz.setting.cycle.m.g(chartListViewModel.mEndDate)), com.ledger.jz.core.util.d.m(chartListViewModel.mEndDate));
                    queryBuilderQuery5.order(DetailEntity_.time, 1);
                    queryBuilderQuery5.order(DetailEntity_.id, 1);
                    queryBuilderQuery5.equal(DetailEntity_.detailType, 0L);
                    Query queryD9 = chartListViewModel.filter(queryBuilderQuery5).build();
                    List listR9 = queryD9.find();
                    queryD9.close();
                    chartListViewModel.updateDataByMonth(listR9, 0);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_income_month) {
                    QueryBuilder queryBuilderQuery6 = chartListViewModel.query(com.ledger.jz.core.util.d.p((chartListViewModel.mYearDate || chartListViewModel.mCustomDate) ? chartListViewModel.mStartDate : com.ledger.jz.setting.cycle.m.g(chartListViewModel.mEndDate)), com.ledger.jz.core.util.d.m(chartListViewModel.mEndDate));
                    queryBuilderQuery6.order(DetailEntity_.time, 1);
                    queryBuilderQuery6.order(DetailEntity_.id, 1);
                    queryBuilderQuery6.equal(DetailEntity_.detailType, 1L);
                    Query queryD10 = chartListViewModel.filter(queryBuilderQuery6).build();
                    List listR10 = queryD10.find();
                    queryD10.close();
                    chartListViewModel.updateDataByMonth(listR10, 1);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_balance_year) {
                    QueryBuilder queryBuilderQuery7 = chartListViewModel.query(null, com.ledger.jz.core.util.d.v(chartListViewModel.mEndDate));
                    Property<DetailEntity> property2 = DetailEntity_.detailType;
                    queryBuilderQuery7.equal(property2, 1L);
                    queryBuilderQuery7.or();
                    queryBuilderQuery7.equal(property2, 0L);
                    queryBuilderQuery7.order(DetailEntity_.time, 1);
                    queryBuilderQuery7.order(DetailEntity_.id, 1);
                    Query queryD11 = chartListViewModel.filter(queryBuilderQuery7).build();
                    List listR11 = queryD11.find();
                    queryD11.close();
                    chartListViewModel.updateBalanceDataByYear(listR11);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_balance) {
                    QueryBuilder queryBuilderQuery8 = chartListViewModel.query(com.ledger.jz.core.util.d.p(!chartListViewModel.mYearDate ? com.ledger.jz.setting.cycle.m.g(chartListViewModel.mEndDate) : chartListViewModel.mStartDate), com.ledger.jz.core.util.d.m(chartListViewModel.mEndDate));
                    Property<DetailEntity> property3 = DetailEntity_.detailType;
                    queryBuilderQuery8.equal(property3, 1L);
                    queryBuilderQuery8.or();
                    queryBuilderQuery8.equal(property3, 0L);
                    queryBuilderQuery8.order(DetailEntity_.time, 1);
                    queryBuilderQuery8.order(DetailEntity_.id, 1);
                    Query queryD12 = chartListViewModel.filter(queryBuilderQuery8).build();
                    List listR12 = queryD12.find();
                    queryD12.close();
                    chartListViewModel.updateBalanceDataByMonth(listR12);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_balance_day) {
                    QueryBuilder queryBuilderQuery9 = chartListViewModel.query();
                    Property<DetailEntity> property4 = DetailEntity_.detailType;
                    queryBuilderQuery9.equal(property4, 1L);
                    queryBuilderQuery9.or();
                    queryBuilderQuery9.equal(property4, 0L);
                    queryBuilderQuery9.order(DetailEntity_.time, 1);
                    queryBuilderQuery9.order(DetailEntity_.id, 1);
                    Query queryD13 = chartListViewModel.filter(queryBuilderQuery9).build();
                    List listR13 = queryD13.find();
                    queryD13.close();
                    chartListViewModel.updateBalanceDataByDay(listR13);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_speeding_account) {
                    QueryBuilder queryBuilderQuery10 = chartListViewModel.query();
                    queryBuilderQuery10.equal(DetailEntity_.detailType, 0L);
                    Query queryD14 = chartListViewModel.filter(queryBuilderQuery10).build();
                    List listR14 = queryD14.find();
                    queryD14.close();
                    chartListViewModel.updateDataByAccount(listR14, 0);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_income_account) {
                    QueryBuilder queryBuilderQuery11 = chartListViewModel.query();
                    queryBuilderQuery11.equal(DetailEntity_.detailType, 1L);
                    Query queryD15 = chartListViewModel.filter(queryBuilderQuery11).build();
                    List listR15 = queryD15.find();
                    queryD15.close();
                    chartListViewModel.updateDataByAccount(listR15, 1);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_speeding_member) {
                    QueryBuilder queryBuilderQuery12 = chartListViewModel.query();
                    queryBuilderQuery12.equal(DetailEntity_.detailType, 0L);
                    Query queryD16 = chartListViewModel.filter(queryBuilderQuery12).build();
                    List listR16 = queryD16.find();
                    queryD16.close();
                    chartListViewModel.updateDataByMember(listR16, 0);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_income_member) {
                    QueryBuilder queryBuilderQuery13 = chartListViewModel.query();
                    queryBuilderQuery13.equal(DetailEntity_.detailType, 1L);
                    Query queryD17 = chartListViewModel.filter(queryBuilderQuery13).build();
                    List listR17 = queryD17.find();
                    queryD17.close();
                    chartListViewModel.updateDataByMember(listR17, 1);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_speeding_tag) {
                    QueryBuilder queryBuilderQuery14 = chartListViewModel.query();
                    queryBuilderQuery14.equal(DetailEntity_.detailType, 0L);
                    Query queryD18 = chartListViewModel.filter(queryBuilderQuery14).build();
                    List listR18 = queryD18.find();
                    queryD18.close();
                    chartListViewModel.updateDataByTag(listR18, 0);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_income_tag) {
                    QueryBuilder queryBuilderQuery15 = chartListViewModel.query();
                    queryBuilderQuery15.equal(DetailEntity_.detailType, 1L);
                    Query queryD19 = chartListViewModel.filter(queryBuilderQuery15).build();
                    List listR19 = queryD19.find();
                    queryD19.close();
                    chartListViewModel.updateDataByTag(listR19, 1);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_speeding_shop) {
                    QueryBuilder queryBuilderQuery16 = chartListViewModel.query();
                    queryBuilderQuery16.equal(DetailEntity_.detailType, 0L);
                    Query queryD20 = chartListViewModel.filter(queryBuilderQuery16).build();
                    List listR20 = queryD20.find();
                    queryD20.close();
                    chartListViewModel.updateDataByShop(listR20, 0);
                } else if (chartListViewModel.mType == com.ledger.jz.R.string.chart_type_income_shop) {
                    QueryBuilder queryBuilderQuery17 = chartListViewModel.query();
                    queryBuilderQuery17.equal(DetailEntity_.detailType, 1L);
                    Query queryD21 = chartListViewModel.filter(queryBuilderQuery17).build();
                    List listR21 = queryD21.find();
                    queryD21.close();
                    chartListViewModel.updateDataByShop(listR21, 1);
                }
                break;
            case 23:
                XXBaseActivity<?> activity = ((StartupActivity) this.f2323b).getActivity();
                try {
                    if (ShortcutManagerCompat.isRequestPinShortcutSupported(activity)) {
                        Iterator<ShortcutInfoCompat> it6 = ShortcutManagerCompat.getShortcuts(activity, 4).iterator();
                        while (it6.hasNext()) {
                            if ("jz_detail_create".equals(it6.next().getId())) {
                                ShortcutManagerCompat.updateShortcuts(activity, Collections.singletonList(com.ledger.jz.detail.widget.c.a(activity)));
                                break;
                            }
                        }
                    }
                } catch (Exception e5) {
                    w.H(e5);
                    return;
                }
                break;
            case 24:
                ((k4.a) this.f2323b).d.stopSelf();
                break;
            case 25:
                break;
            case 26:
                try {
                    o0.a.b((o0.a) this.f2323b);
                } catch (Exception e10) {
                    h1.a.j(e10);
                    return;
                }
                break;
            case 27:
                m3.e eVar = (m3.e) this.f2323b;
                if (m3.e.g == null) {
                    m3.e.g = Executors.newSingleThreadExecutor(new com.ledger.jz.core.util.b("Location"));
                }
                eVar.f7655f = false;
                if (eVar.f7652a.isProviderEnabled("gps")) {
                    j7.c.a("开始GPS定位");
                    m3.b bVar3 = new m3.b(eVar, "gps");
                    eVar.f7652a.requestLocationUpdates("gps", WorkRequest.MIN_BACKOFF_MILLIS, 5.0f, bVar3);
                    m3.a aVar = new m3.a(eVar, bVar3, 0);
                    eVar.d = aVar;
                    eVar.c.postDelayed(aVar, WorkRequest.MIN_BACKOFF_MILLIS);
                } else {
                    eVar.c();
                }
                break;
            case 28:
                BxFinishViewModel bxFinishViewModel = (BxFinishViewModel) this.f2323b;
                bxFinishViewModel.mDetailList.postValue(BxWaitViewModel.transformData(q.j(2, bxFinishViewModel.mFilterModel, bxFinishViewModel.mBookId)));
                break;
            default:
                BxWaitViewModel bxWaitViewModel = (BxWaitViewModel) this.f2323b;
                bxWaitViewModel.mLiveData.postValue(BxWaitViewModel.transformData(q.j(1, bxWaitViewModel.mFilterModel, bxWaitViewModel.mBookId)));
                break;
        }
    }
}
