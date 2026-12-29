package a8;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.ledger.jz.core.db.h;
import com.bumptech.glide.RequestManager;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.activity.PagingViewModel;
import com.ledger.base.widget.BottomSheetRecyclerView;
import com.ledger.jz.account.t0;
import com.ledger.jz.account.vm.AccountChartViewModel;
import com.ledger.jz.account.vm.AccountDetailCheckViewModel;
import com.ledger.jz.account.vm.AccountFragmentViewModel;
import com.ledger.jz.account.vm.AccountGroupSortViewModel;
import com.ledger.jz.account.vm.AccountIconViewModel;
import com.ledger.jz.account.vm.AccountManageViewModel;
import com.ledger.jz.account.vm.AccountTypeSelectViewModel;
import com.ledger.jz.account.vm.j;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.book.BookCoverActivity;
import com.ledger.jz.book.vm.BookEditViewModel;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountBookEntity_;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AccountEntity_;
import com.ledger.jz.entity.AccountGroupEntity;
import com.ledger.jz.entity.AccountGroupEntity_;
import com.ledger.jz.entity.BudgetEntity;
import com.ledger.jz.entity.BudgetEntity_;
import com.ledger.jz.entity.BudgetGroupEntity;
import com.ledger.jz.entity.BudgetGroupEntity_;
import com.ledger.jz.entity.BudgetItemEntity;
import com.ledger.jz.entity.BudgetItemEntity_;
import com.ledger.jz.entity.ChartSummaryEntity;
import com.ledger.jz.entity.ChartSummaryEntity_;
import com.ledger.jz.entity.CycleEntity;
import com.ledger.jz.entity.CycleEntity_;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.ImportTypeMapEntity;
import com.ledger.jz.entity.ImportTypeMapEntity_;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.ItemTypeEntity_;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.MemberEntity_;
import com.ledger.jz.entity.SearchHistoryEntity;
import com.ledger.jz.entity.SearchHistoryEntity_;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.ShopEntity_;
import com.ledger.jz.entity.ShopGroupEntity;
import com.ledger.jz.entity.ShopGroupEntity_;
import com.ledger.jz.entity.SmsEntity;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TagEntity_;
import com.ledger.jz.entity.TagGroupEntity;
import com.ledger.jz.entity.TagGroupEntity_;
import com.ledger.jz.entity.TemplateEntity;
import com.ledger.jz.entity.TemplateEntity_;
import com.ledger.jz.entity.TypeEntity;
import com.ledger.jz.entity.TypeEntity_;
import com.ledger.jz.setting.auto.SmsActivity;
import com.ledger.jz.setting.auto.parser.ParserModel;
import com.ledger.jz.setting.auto.vm.AutoDraftViewModel;
import com.ledger.jz.setting.recycle.vm.RecycleForAccountViewModel;
import com.ledger.jz.setting.recycle.vm.RecycleForBookViewModel;
import com.ledger.jz.setting.recycle.vm.RecycleForDetailViewModel;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToOne;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.ReferenceQueue;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.reflect.w;
import com.ledger.jz.core.util.g;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f49b;

    public /* synthetic */ c(int i10, Object obj) {
        this.f48a = i10;
        this.f49b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ToOne<ItemTypeEntity> toOne;
        long j3;
        double dH;
        int i10 = 10;
        int r14 = 0;
        int i11 = 0;
        Object obj = this.f49b;
        switch (this.f48a) {
            case 0:
                ((d) obj).f50a.d.l();
                break;
            case 1:
                l5.a aVar = ((f) obj).d;
                aVar.getClass();
                j7.c.a("voice mRecording = false");
                x3.d dVar = (x3.d) aVar.f7596b;
                dVar.g = false;
                if (!x3.d.a(dVar)) {
                    dVar.f9428e.tvState.setText(com.ledger.jz.R.string.home_voice_complete);
                    break;
                }
                break;
            case 2:
                String strT = com.ledger.jz.account.vm.b.t();
                com.ledger.jz.account.vm.e.g("sms clip read:", strT);
                XxActivity xxActivity = (XxActivity) obj;
                if (!xxActivity.isFinishingOrDestroyed() && !TextUtils.isEmpty(strT)) {
                    if (strT.equals(com.ledger.jz.core.state.d.q("sms_clip_last", ""))) {
                        w.K("sms same data,return");
                    } else {
                        g.a(new e(5, strT, xxActivity, false));
                    }
                    break;
                }
                break;
            case 3:
                com.ledger.jz.setting.auto.accessibility.f fVar = (com.ledger.jz.setting.auto.accessibility.f) obj;
                SmsActivity.parse((XxActivity) fVar.f259b, (SmsEntity) fVar.c, 1);
                break;
            case 4:
                MemberEntity memberEntity = (MemberEntity) obj;
                MemberEntity memberEntityO = h.o(memberEntity.bookId);
                memberEntityO.isDefault = false;
                h.n(MemberEntity.class).j(memberEntityO);
                if (memberEntity.bookId > 0) {
                    QueryBuilder queryBuilderL = h.n(MemberEntity.class).l();
                    queryBuilderL.equal(MemberEntity_.isDefault, true);
                    queryBuilderL.equal(MemberEntity_.bookId, memberEntity.bookId);
                    Query queryD = queryBuilderL.build();
                    List listR = queryD.find();
                    queryD.close();
                    if (k0.a.C(listR)) {
                        j7.c.a("refreshDefaultMember fix isDefault");
                        Iterator it = listR.iterator();
                        while (it.hasNext()) {
                            ((MemberEntity) it.next()).isDefault = false;
                        }
                        h.n(MemberEntity.class).k(listR);
                    }
                }
                memberEntity.isDefault = true;
                h.n(MemberEntity.class).j(memberEntity);
                h.d = memberEntity;
                break;
            case 5:
                c4.a aVar2 = (c4.a) obj;
                String str = (String) aVar2.f329b;
                c4.b bVar = (c4.b) aVar2.c;
                AutoDraftViewModel.saveDraft(str, (DetailEntity) bVar.c, (ParserModel) bVar.d);
                break;
            case 6:
                QueryBuilder queryBuilderL2 = h.n(AccountEntity.class).l();
                queryBuilderL2.equal(AccountEntity_.isDelete, true);
                queryBuilderL2.notEqual(AccountEntity_.deleteState, 2L);
                Query queryD2 = queryBuilderL2.build();
                ((RecycleForAccountViewModel) obj).mAccountList.postValue(queryD2.find());
                queryD2.close();
                break;
            case 7:
                QueryBuilder queryBuilderL3 = h.n(AccountBookEntity.class).l();
                queryBuilderL3.equal(AccountBookEntity_.isDelete, true);
                Query queryD3 = queryBuilderL3.build();
                ((RecycleForBookViewModel) obj).mBookList.postValue(queryD3.find());
                queryD3.close();
                break;
            case 8:
                c5.a aVar3 = (c5.a) obj;
                HashSet<AccountBookEntity> hashSet = (HashSet<AccountBookEntity>) ((RecycleForBookViewModel) aVar3.f335f).mSelectSet.getValue();
                for (AccountBookEntity accountBookEntity : hashSet) {
                    QueryBuilder queryBuilderL4 = h.n(DetailEntity.class).l();
                    queryBuilderL4.equal(DetailEntity_.accountBookId, accountBookEntity.id);
                    Query queryD4 = queryBuilderL4.build();
                    queryD4.remove();
                    queryD4.close();
                    QueryBuilder queryBuilderL5 = h.n(ItemTypeEntity.class).l();
                    queryBuilderL5.equal(ItemTypeEntity_.bookId, accountBookEntity.id);
                    Query queryD5 = queryBuilderL5.build();
                    queryD5.remove();
                    queryD5.close();
                    QueryBuilder queryBuilderL6 = h.n(TypeEntity.class).l();
                    queryBuilderL6.equal(TypeEntity_.bookId, accountBookEntity.id);
                    Query queryD6 = queryBuilderL6.build();
                    queryD6.remove();
                    queryD6.close();
                    QueryBuilder queryBuilderL7 = h.n(BudgetEntity.class).l();
                    queryBuilderL7.equal(BudgetEntity_.bookId, accountBookEntity.id);
                    Query queryD7 = queryBuilderL7.build();
                    queryD7.remove();
                    queryD7.close();
                    QueryBuilder queryBuilderL8 = h.n(BudgetItemEntity.class).l();
                    queryBuilderL8.equal(BudgetItemEntity_.bookId, accountBookEntity.id);
                    Query queryD8 = queryBuilderL8.build();
                    queryD8.remove();
                    queryD8.close();
                    QueryBuilder queryBuilderL9 = h.n(BudgetGroupEntity.class).l();
                    queryBuilderL9.equal(BudgetGroupEntity_.bookId, accountBookEntity.id);
                    Query queryD9 = queryBuilderL9.build();
                    queryD9.remove();
                    queryD9.close();
                    QueryBuilder queryBuilderL10 = h.n(CycleEntity.class).l();
                    queryBuilderL10.equal(CycleEntity_.bookId, accountBookEntity.id);
                    Query queryD10 = queryBuilderL10.build();
                    queryD10.remove();
                    queryD10.close();
                    QueryBuilder queryBuilderL11 = h.n(TemplateEntity.class).l();
                    queryBuilderL11.equal(TemplateEntity_.bookId, accountBookEntity.id);
                    Query queryD11 = queryBuilderL11.build();
                    queryD11.remove();
                    queryD11.close();
                    QueryBuilder queryBuilderL12 = h.n(TagEntity.class).l();
                    queryBuilderL12.equal(TagEntity_.bookId, accountBookEntity.id);
                    Query queryD12 = queryBuilderL12.build();
                    queryD12.remove();
                    queryD12.close();
                    QueryBuilder queryBuilderL13 = h.n(TagGroupEntity.class).l();
                    queryBuilderL13.equal(TagGroupEntity_.bookId, accountBookEntity.id);
                    Query queryD13 = queryBuilderL13.build();
                    queryD13.remove();
                    queryD13.close();
                    QueryBuilder queryBuilderL14 = h.n(MemberEntity.class).l();
                    queryBuilderL14.equal(MemberEntity_.bookId, accountBookEntity.id);
                    Query queryD14 = queryBuilderL14.build();
                    queryD14.remove();
                    queryD14.close();
                    QueryBuilder queryBuilderL15 = h.n(ShopEntity.class).l();
                    queryBuilderL15.equal(ShopEntity_.bookId, accountBookEntity.id);
                    Query queryD15 = queryBuilderL15.build();
                    queryD15.remove();
                    queryD15.close();
                    QueryBuilder queryBuilderL16 = h.n(ShopGroupEntity.class).l();
                    queryBuilderL16.equal(ShopGroupEntity_.bookId, accountBookEntity.id);
                    Query queryD16 = queryBuilderL16.build();
                    queryD16.remove();
                    queryD16.close();
                    QueryBuilder queryBuilderL17 = h.n(SearchHistoryEntity.class).l();
                    queryBuilderL17.equal(SearchHistoryEntity_.bookId, accountBookEntity.id);
                    Query queryD17 = queryBuilderL17.build();
                    queryD17.remove();
                    queryD17.close();
                    QueryBuilder queryBuilderL18 = h.n(ImportTypeMapEntity.class).l();
                    queryBuilderL18.equal(ImportTypeMapEntity_.bookId, accountBookEntity.id);
                    Query queryD18 = queryBuilderL18.build();
                    queryD18.remove();
                    queryD18.close();
                    QueryBuilder queryBuilderL19 = h.n(ChartSummaryEntity.class).l();
                    queryBuilderL19.equal(ChartSummaryEntity_.bookId, accountBookEntity.id);
                    Query queryD19 = queryBuilderL19.build();
                    queryD19.remove();
                    queryD19.close();
                }
                h.n(AccountBookEntity.class).q(hashSet);
                hashSet.clear();
                ((RecycleForBookViewModel) aVar3.f335f).mSelectSet.postValue(hashSet);
                break;
            case 9:
                QueryBuilder queryBuilderL20 = h.n(DetailEntity.class).l();
                queryBuilderL20.equal(DetailEntity_.isDelete, true);
                queryBuilderL20.order(DetailEntity_.time, 1);
                queryBuilderL20.order(DetailEntity_.id, 1);
                Query queryD20 = queryBuilderL20.build();
                List<DetailEntity> listR2 = queryD20.find();
                queryD20.close();
                ArrayList arrayList = new ArrayList();
                for (DetailEntity detailEntity : listR2) {
                    if (detailEntity.detailType != 4 || detailEntity.from != 5) {
                        ToOne<TypeEntity> toOne2 = detailEntity.type;
                        if (toOne2 != null && toOne2.getTarget() != null && (toOne = detailEntity.itemType) != null && toOne.getTarget() != null) {
                            detailEntity.z();
                            arrayList.add(detailEntity);
                        }
                    }
                }
                ((RecycleForDetailViewModel) obj).mDetailList.postValue(arrayList);
                break;
            case 10:
            case 11:
            case 13:
                break;
            case 12:
                Process.setThreadPriority(10);
                ((Runnable) obj).run();
                break;
            case 14:
                PagingViewModel pagingViewModel = (PagingViewModel) obj;
                List list = (List) pagingViewModel.mLiveData.getValue();
                List listLoadPageData = pagingViewModel.loadPageData(pagingViewModel.mLimit * pagingViewModel.mCurrentPage, pagingViewModel.mLimit);
                if (k0.a.C(listLoadPageData)) {
                    if (listLoadPageData.size() < pagingViewModel.mLimit) {
                        pagingViewModel.mHasMoreData = false;
                    }
                    if (list == null) {
                        list = listLoadPageData;
                    } else {
                        list.addAll(listLoadPageData);
                    }
                } else {
                    pagingViewModel.mHasMoreData = false;
                }
                pagingViewModel.mLiveData.postValue(list);
                break;
            case 15:
                BottomSheetRecyclerView bottomSheetRecyclerView = (BottomSheetRecyclerView) obj;
                int height = bottomSheetRecyclerView.getHeight();
                if (bottomSheetRecyclerView.isFromActivity) {
                    height -= u2.b.c(bottomSheetRecyclerView.getContext());
                }
                bottomSheetRecyclerView.interceptCount = height / f1.b.j(BaseApplication.f1092a, bottomSheetRecyclerView.itemHeightDp);
                j7.c.a("recyclerview height is " + height + " count " + bottomSheetRecyclerView.interceptCount);
                break;
            case 16:
                AccountChartViewModel accountChartViewModel = ((com.ledger.jz.account.vm.c) obj).f1208b;
                accountChartViewModel.loadAccountLineData();
                accountChartViewModel.loadAccountPieData();
                break;
            case 17:
                ((com.ledger.jz.account.vm.c) obj).f1208b.loadAccountPieData();
                break;
            case 18:
                AccountDetailCheckViewModel accountDetailCheckViewModel = (AccountDetailCheckViewModel) obj;
                accountDetailCheckViewModel.mAccountEntity.i();
                QueryBuilder queryBuilderL21 = h.n(DetailEntity.class).l();
                queryBuilderL21.equal(DetailEntity_.isDelete, false);
                Property<DetailEntity> property = DetailEntity_.isPre;
                com.ledger.jz.account.vm.e.d(queryBuilderL21, property, false, property);
                queryBuilderL21.equal(DetailEntity_.accountId, accountDetailCheckViewModel.mAccountEntity.id);
                queryBuilderL21.or();
                queryBuilderL21.equal(DetailEntity_.account2Id, accountDetailCheckViewModel.mAccountEntity.id);
                queryBuilderL21.filter(new io.objectbox.query.QueryFilter<DetailEntity>() {
                    @Override
                    public boolean keep(DetailEntity d) {
                        return !DetailEntity.w(d.detailType) || accountDetailCheckViewModel.mAccountEntity.id == d.account.getTargetId();
                    }
                });
                queryBuilderL21.order(DetailEntity_.time, 1);
                queryBuilderL21.order(DetailEntity_.id, 1);
                Query queryD21 = queryBuilderL21.build();
                List listR3 = queryD21.find();
                queryD21.close();
                double dH2 = 0.0d;
                for (int size = listR3.size() - 1; size >= 0; size--) {
                    DetailEntity detailEntity2 = (DetailEntity) listR3.get(size);
                    detailEntity2.z();
                    int i12 = detailEntity2.detailType;
                    if (i12 == 1) {
                        dH = com.ledger.jz.setting.currency.c.h(accountDetailCheckViewModel.mAccountEntity.currency, detailEntity2);
                    } else {
                        if (i12 == 0) {
                            dH2 -= com.ledger.jz.setting.currency.c.h(accountDetailCheckViewModel.mAccountEntity.currency, detailEntity2);
                        } else if (i12 == 3 || i12 == 2) {
                            if (detailEntity2.account.getTarget().id == accountDetailCheckViewModel.mAccountEntity.id) {
                                dH2 -= com.ledger.jz.setting.currency.c.h(accountDetailCheckViewModel.mAccountEntity.currency, detailEntity2);
                            } else if (detailEntity2.account2.getTarget().id == accountDetailCheckViewModel.mAccountEntity.id) {
                                dH2 += com.ledger.jz.setting.currency.c.h(accountDetailCheckViewModel.mAccountEntity.currency, detailEntity2);
                            }
                        } else if (i12 == 4) {
                            dH = com.ledger.jz.setting.currency.c.h(accountDetailCheckViewModel.mAccountEntity.currency, detailEntity2);
                        }
                        detailEntity2.balanceAmount = dH2;
                        continue;
                    }
                    dH2 += dH;
                    detailEntity2.balanceAmount = dH2;
                }
                accountDetailCheckViewModel.mBalance = dH2;
                if (accountDetailCheckViewModel.mAccountEntity.type == 2) {
                    QueryBuilder queryBuilderL22 = h.n(CycleEntity.class).l();
                    queryBuilderL22.equal(CycleEntity_.cycleType, 1L);
                    queryBuilderL22.equal(CycleEntity_.accountId, accountDetailCheckViewModel.mAccountEntity.id);
                    Query queryD22 = queryBuilderL22.build();
                    List<CycleEntity> listR4 = queryD22.find();
                    queryD22.close();
                    if (k0.a.C(listR4)) {
                        double dC = 0.0d;
                        for (CycleEntity cycleEntity : listR4) {
                            if (!cycleEntity.notIncludeSum) {
                                double dC2 = cycleEntity.c();
                                DetailEntity detailEntity3 = cycleEntity.detailEntity;
                                dC += com.ledger.jz.setting.currency.c.c(com.ledger.jz.setting.currency.c.a(dC2, detailEntity3 == null ? accountDetailCheckViewModel.mAccountEntity.currency : detailEntity3.currency), accountDetailCheckViewModel.mAccountEntity.currency);
                            }
                        }
                        accountDetailCheckViewModel.mBalance -= dC;
                    }
                }
                accountDetailCheckViewModel.mDetailList.postValue(listR3);
                break;
            case 19:
                AccountFragmentViewModel accountFragmentViewModel = (AccountFragmentViewModel) ((c) obj).f49b;
                accountFragmentViewModel.loadAccountAmount(accountFragmentViewModel.loadList());
                break;
            case 20:
                ((AccountFragmentViewModel) obj).updateAccountHide();
                h.H(new c(19, this));
                break;
            case 21:
                Iterator it2 = ((com.ledger.jz.core.db.b) obj).f306b.iterator();
                while (it2.hasNext()) {
                    ((j) it2.next()).b();
                }
                break;
            case 22:
                String[] stringArray = BaseApplication.f1092a.getResources().getStringArray(com.ledger.jz.R.array.account_type_name);
                ArrayList arrayList2 = new ArrayList(8);
                while (r14 <= 7) {
                    j jVar = new j((int) r14);
                    jVar.c = stringArray[r14];
                    arrayList2.add(jVar);
                    r14++;
                }
                QueryBuilder queryBuilderL23 = h.n(AccountGroupEntity.class).l();
                queryBuilderL23.greaterOrEqual(AccountGroupEntity_.id, 100L);
                Query queryD23 = queryBuilderL23.build();
                List listR5 = queryD23.find();
                queryD23.close();
                if (k0.a.C(listR5)) {
                    Iterator it3 = listR5.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(new j((AccountGroupEntity) it3.next()));
                    }
                }
                Collections.sort(arrayList2);
                ((AccountGroupSortViewModel) obj).mLiveData.postValue(arrayList2);
                break;
            case 23:
                AccountIconViewModel accountIconViewModel = (AccountIconViewModel) obj;
                accountIconViewModel.mLiveData.postValue(accountIconViewModel.getIconList(accountIconViewModel.mLoadAllCustom));
                break;
            case 24:
                ((AccountManageViewModel) ((c) obj).f49b).loadList();
                break;
            case 25:
                h.H(new c(24, this));
                break;
            case 26:
                String[] stringArray2 = BaseApplication.f1092a.getResources().getStringArray(com.ledger.jz.R.array.account_type_name);
                String[] stringArray3 = BaseApplication.f1092a.getResources().getStringArray(com.ledger.jz.R.array.account_type_sub_name);
                AccountTypeSelectViewModel accountTypeSelectViewModel = (AccountTypeSelectViewModel) obj;
                int length = accountTypeSelectViewModel.mAccountEditMode ? stringArray2.length - 1 : stringArray2.length;
                ArrayList arrayList3 = new ArrayList(length);
                while (i11 < length) {
                    int i13 = i11;
                    arrayList3.add(new t0(i13, stringArray2[i11], stringArray3[i11], AccountGroupEntity.a(i11), null));
                    i11 = i13 + 1;
                }
                QueryBuilder queryBuilderL24 = h.n(AccountGroupEntity.class).l();
                Property<AccountGroupEntity> property2 = AccountGroupEntity_.id;
                queryBuilderL24.greaterOrEqual(property2, 100L);
                queryBuilderL24.order(property2, 1);
                Query queryD24 = queryBuilderL24.build();
                List<AccountGroupEntity> listR6 = queryD24.find();
                queryD24.close();
                if (k0.a.C(listR6)) {
                    for (AccountGroupEntity accountGroupEntity : listR6) {
                        arrayList3.add(new t0((int) accountGroupEntity.id, accountGroupEntity.name, TextUtils.isEmpty(accountGroupEntity.remark) ? BaseApplication.f1092a.getString(com.ledger.jz.R.string.account_type_custom2) : accountGroupEntity.remark, AccountGroupEntity.a(100), accountGroupEntity));
                    }
                }
                accountTypeSelectViewModel.mLiveData.postValue(arrayList3);
                break;
            case 27:
                h1.a.w(((BookCoverActivity) ((com.ledger.jz.book.a) obj).f1245b).getActivity(), false);
                break;
            case 28:
                com.ledger.jz.setting.currency.c.l(((com.ledger.jz.book.b) obj).c.getActivity(), new a2.a(i10, this));
                break;
            default:
                com.ledger.jz.book.c cVar2 = (com.ledger.jz.book.c) obj;
                ((BookEditViewModel) cVar2.d.getViewModel()).save(cVar2.f1249b, cVar2.c);
                break;
        }
    }
}
