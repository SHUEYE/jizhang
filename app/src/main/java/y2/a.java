// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package y2;

import com.cxincx.jz.account.AccountBankSelectActivity;
import com.cxincx.jz.account.AccountChartActivity;
import com.cxincx.jz.account.AccountDetailActivity;
import com.cxincx.jz.account.AccountDetailCheckActivity;
import com.cxincx.jz.account.AccountEditActivity;
import com.cxincx.jz.account.AccountFragment;
import com.cxincx.jz.account.AccountListActivity;
import com.cxincx.jz.account.AccountTypeSelectActivity;
import com.cxincx.jz.book.BookManageActivity;
import com.cxincx.jz.book.BookTemplateActivity;
import com.cxincx.jz.chart.ChartFragment;
import com.cxincx.jz.chart.ChartListActivity;
import com.cxincx.jz.detail.DetailCalendarActivity;
import com.cxincx.jz.detail.DetailCreateActivity;
import com.cxincx.jz.detail.DetailCreateFragment;
import com.cxincx.jz.detail.DetailListActivity;
import com.cxincx.jz.detail.DetailTemplateFragment;
import com.cxincx.jz.detail.PreFragment;
import com.cxincx.jz.detail.search.SearchActivity;
import com.cxincx.jz.main.MainActivity;
import com.cxincx.jz.main.budget.BudgetDetailActivity;
import com.cxincx.jz.main.budget.BudgetFragment;
import com.cxincx.jz.main.home.HomeFragment;
import com.cxincx.jz.setting.SettingChartActivity;
import com.cxincx.jz.setting.SettingHomeActivity;
import com.cxincx.jz.setting.SettingThemeActivity;
import com.cxincx.jz.setting.auto.AutoDraftActivity;
import com.cxincx.jz.setting.auto.SmsActivity;
import com.cxincx.jz.setting.backup.BackupActivity;
import com.cxincx.jz.setting.backup.BackupFragment;
import com.cxincx.jz.setting.backup.BackupLoginActivity;
import com.cxincx.jz.setting.backup.worker.BackupTipService;
import com.cxincx.jz.setting.bx.BxFinishFragment;
import com.cxincx.jz.setting.bx.BxWaitFragment;
import com.cxincx.jz.setting.cycle.CycleActivity;
import com.cxincx.jz.setting.cycle.InstallmentDetailActivity;
import com.cxincx.jz.setting.export.ImportFragment;
import com.cxincx.jz.setting.export.ImportManageActivity;
import com.cxincx.jz.setting.lock.LockActivity;
import com.cxincx.jz.setting.recycle.RecycleTypeActivity;
import com.cxincx.jz.setting.type.TypeManageActivity;

import com.cxincx.jz.about.FreeEditionActivity;
import java.io.Serializable;
import java.util.HashMap;
import org.greenrobot.eventbus.ThreadMode;
import com.cxincx.jz.core.event.p;
import com.cxincx.jz.core.event.q;
import com.cxincx.jz.core.event.r;
import com.cxincx.jz.core.event.s;
import com.cxincx.jz.core.event.t;
import com.cxincx.jz.core.event.u;
import com.cxincx.jz.core.event.v;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements fa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f9489a = new HashMap();

    static {
        ThreadMode threadMode = ThreadMode.MAIN;
        a(new fa.a(MainActivity.class, new c4.b[]{new c4.b("onEventThemeChanged", (Object) com.cxincx.jz.core.event.i.class, (Serializable) threadMode, 13), new c4.b("onEventFontScaleUpdated", (Object) com.cxincx.jz.core.event.k.class, (Serializable) threadMode, 13), new c4.b("onEventAmountFontUpdated", (Object) com.cxincx.jz.core.event.a.class, (Serializable) threadMode, 13), new c4.b("onEventUnLockSuccessEvent", (Object) w4.e.class, (Serializable) threadMode, 13), new c4.b("onEventVipChanged", (Object) o5.b.class, (Serializable) threadMode, 13), new c4.b("onEventRemoteConfigUpdate", (Object) d3.a.class, (Serializable) threadMode, 13), new c4.b("onEventBackupImportCompleted", (Object) com.cxincx.jz.core.event.b.class, (Serializable) threadMode, 13), new c4.b("onEventHideTabChangedEvent", (Object) com.cxincx.jz.core.event.o.class, (Serializable) threadMode, 13), new c4.b("onEventBottomBarStyleChanged", (Object) com.cxincx.jz.core.event.d.class, (Serializable) threadMode, 13)}));
        ;
        a(new fa.a(DetailCalendarActivity.class, new c4.b[]{new c4.b("onEventDateChanged", (Object) com.cxincx.jz.utils.f.class, (Serializable) threadMode, 13), new c4.b("onEventDetailTypeRename", (Object) k3.f.class, (Serializable) threadMode, 13), new c4.b("onEventDetailUpdate", (Object) k3.g.class, (Serializable) threadMode, 13), new c4.b("onEventAccountUpdateEvent", (Object) z2.e.class, (Serializable) threadMode, 13)}));
        a(new fa.a(BudgetDetailActivity.class, new c4.b[]{new c4.b("onEventBudgetUpdate", (Object) r3.a.class, (Serializable) threadMode, 13), new c4.b("onEventDateChangedEvent", (Object) com.cxincx.jz.utils.f.class, (Serializable) threadMode, 13)}));
        a(new fa.a(PreFragment.class, new c4.b[]{new c4.b("onEventDetailUpdate", (Object) k3.g.class, (Serializable) threadMode, 13), new c4.b("onEventPreBookChanged", (Object) k3.i.class, (Serializable) threadMode, 13), new c4.b("onEventDetailTypeRename", (Object) k3.f.class, (Serializable) threadMode, 13)}));
        a(new fa.a(CycleActivity.class, new c4.b[]{new c4.b("onEventVipChanged", (Object) o5.b.class, (Serializable) threadMode, 13), new c4.b("onEventCycleUpdate", (Object) o4.a.class, (Serializable) threadMode, 13), new c4.b("onEventDetailTypeRename", (Object) k3.f.class, (Serializable) threadMode, 13)}));
        ;
        a(new fa.a(ChartListActivity.class, new c4.b[]{new c4.b("onEventUpdateList", (Object) k3.g.class, (Serializable) threadMode, 13), new c4.b("onEventDateUpdate", (Object) com.cxincx.jz.widget.datepicker.h.class, (Serializable) threadMode, 13), new c4.b("onEventDetailTypeRename", (Object) k3.f.class, (Serializable) threadMode, 13)}));
        a(new fa.a(BxFinishFragment.class, new c4.b[]{new c4.b("onEventBxBookChanged", (Object) l4.a.class, (Serializable) threadMode, 13), new c4.b("onEventDetailUpdate", (Object) k3.g.class, (Serializable) threadMode, 13), new c4.b("onEventDetailTypeRename", (Object) k3.f.class, (Serializable) threadMode, 13)}));
        a(new fa.a(BxWaitFragment.class, new c4.b[]{new c4.b("onEventBxBookChanged", (Object) l4.a.class, (Serializable) threadMode, 13), new c4.b("onEventDetailUpdate", (Object) k3.g.class, (Serializable) threadMode, 13), new c4.b("onEventDetailTypeRename", (Object) k3.f.class, (Serializable) threadMode, 13)}));
        a(new fa.a(InstallmentDetailActivity.class, new c4.b[]{new c4.b("onEventCycleUpdate", (Object) o4.a.class, (Serializable) threadMode, 13)}));
        a(new fa.a(BookManageActivity.class, new c4.b[]{new c4.b("onEventBookUpdate", (Object) e3.b.class, (Serializable) threadMode, 13), new c4.b("onEventBookUpdate", (Object) e3.c.class, (Serializable) threadMode, 13)}));
        a(new fa.a(BackupLoginActivity.class, new c4.b[]{new c4.b("onEventWebLoginEvent", (Object) f4.c.class, (Serializable) threadMode, 13)}));
        a(new fa.a(TypeManageActivity.class, new c4.b[]{new c4.b("onEventHideIncomeBigTypeChanged", (Object) com.cxincx.jz.core.event.l.class, (Serializable) threadMode, 13)}));
        a(new fa.a(DetailCreateFragment.class, new c4.b[]{new c4.b("onEventDetailCreateCopyEvent", (Object) k3.b.class, (Serializable) threadMode, 13), new c4.b("onEventDetailCreateRestartEvent", (Object) k3.c.class, (Serializable) threadMode, 13), new c4.b("onEventUseTemplateEvent", (Object) k3.j.class, (Serializable) threadMode, 13), new c4.b("onEventDetailTypeEdit", (Object) k3.e.class, (Serializable) threadMode, 13), new c4.b("onEventDetailBookUpdateEvent", (Object) k3.a.class, (Serializable) threadMode, 13)}));
        a(new fa.a(BudgetFragment.class, new c4.b[]{new c4.b("onEventUpdateList", (Object) k3.g.class, (Serializable) threadMode, 13), new c4.b("onEventUpdateList", (Object) com.cxincx.jz.utils.f.class, (Serializable) threadMode, 13), new c4.b("onEventUpdateList", (Object) r3.a.class, (Serializable) threadMode, 13), new c4.b("onEventUpdateList", (Object) o5.b.class, (Serializable) threadMode, 13)}));
        a(new fa.a(AccountDetailActivity.class, new c4.b[]{new c4.b("onEventDetailUpdate", (Object) k3.g.class, (Serializable) threadMode, 13), new c4.b("onEventAccountUpdate", (Object) z2.e.class, (Serializable) threadMode, 13), new c4.b("onEventDeleteAccount", (Object) z2.b.class, (Serializable) threadMode, 13), new c4.b("onEventCreditManageFeeUpdate", (Object) z2.f.class, (Serializable) threadMode, 13)}));
        a(new fa.a(AutoDraftActivity.class, new c4.b[]{new c4.b("onEventDateUpdate", (Object) z3.a.class, (Serializable) threadMode, 13)}));
        a(new fa.a(AccountBankSelectActivity.class, new c4.b[]{new c4.b("onEventAccountCreate", (Object) z2.e.class, (Serializable) threadMode, 13)}));
        a(new fa.a(AccountChartActivity.class, new c4.b[]{new c4.b("onVipStateChanged", (Object) o5.b.class, (Serializable) threadMode, 13), new c4.b("onDetailUpdateEvent", (Object) k3.g.class, (Serializable) threadMode, 13)}));
        a(new fa.a(ChartFragment.class, new c4.b[]{new c4.b("onEventImportFinish", (Object) com.cxincx.jz.core.event.b.class, (Serializable) threadMode, 13), new c4.b("onEventHideTagChanged", (Object) p.class, (Serializable) threadMode, 13), new c4.b("onEventHideShopChanged", (Object) com.cxincx.jz.core.event.n.class, (Serializable) threadMode, 13), new c4.b("onEventHideIncomeBigTypeChanged", (Object) com.cxincx.jz.core.event.l.class, (Serializable) threadMode, 13), new c4.b("onEventHideMemberChanged", (Object) com.cxincx.jz.core.event.m.class, (Serializable) threadMode, 13), new c4.b("onEventDateUpdate", (Object) com.cxincx.jz.widget.datepicker.h.class, (Serializable) threadMode, 13), new c4.b("onEventMonthStartChanged", (Object) u.class, (Serializable) threadMode, 13), new c4.b("onEventUpdateList", (Object) k3.g.class, (Serializable) threadMode, 13), new c4.b("onEventDetailStyleChangedEvent", (Object) com.cxincx.jz.core.event.h.class, (Serializable) threadMode, 13), new c4.b("onEventChartOrderChangedEvent", (Object) com.cxincx.jz.core.event.f.class, (Serializable) threadMode, 13), new c4.b("onEventChartSummaryOpenEvent", (Object) com.cxincx.jz.core.event.g.class, (Serializable) threadMode, 13), new c4.b("onEventBookUpdateEvent", (Object) e3.b.class, (Serializable) threadMode, 13), new c4.b("onEventBookChangedEvent", (Object) e3.c.class, (Serializable) threadMode, 13), new c4.b("onEventDateChanged", (Object) com.cxincx.jz.utils.f.class, (Serializable) threadMode, 13), new c4.b("onEventDetailTypeRename", (Object) k3.f.class, (Serializable) threadMode, 13)}));
        a(new fa.a(AccountEditActivity.class, new c4.b[]{new c4.b("onEventTypeNameChanged", (Object) z2.c.class, (Serializable) threadMode, 13)}));
        a(new fa.a(BackupFragment.class, new c4.b[]{new c4.b("onEvent", (Object) f4.a.class, (Serializable) threadMode, 13)}));
        a(new fa.a(SettingChartActivity.class, new c4.b[]{new c4.b("onEventMonthStartDayChangedEvent", (Object) u.class, (Serializable) threadMode, 13)}));
        a(new fa.a(LockActivity.class, new c4.b[]{new c4.b("onUnLockSuccess", (Object) w4.e.class, (Serializable) threadMode, 13), new c4.b("onVipStateChanged", (Object) o5.b.class, (Serializable) threadMode, 13)}));
        a(new fa.a(ImportFragment.class, new c4.b[]{new c4.b("onImportUriUpdateEvent", (Object) q4.a.class, (Serializable) threadMode, 13)}));
        a(new fa.a(SearchActivity.class, new c4.b[]{new c4.b("onEventDetailUpdate", (Object) k3.g.class, (Serializable) threadMode, 13)}));
        a(new fa.a(AccountDetailCheckActivity.class, new c4.b[]{new c4.b("onEventDetailUpdate", (Object) k3.g.class, (Serializable) threadMode, 13)}));
        a(new fa.a(HomeFragment.class, new c4.b[]{new c4.b("onEventVipChanged", (Object) o5.b.class, (Serializable) threadMode, 13), new c4.b("onEventWebBackupEvent", (Object) f4.b.class, (Serializable) threadMode, 13), new c4.b("onEventBookCoverUpdateEvent", (Object) e3.a.class, (Serializable) threadMode, 13), new c4.b("onEventDetailStyleChangedEvent", (Object) com.cxincx.jz.core.event.h.class, (Serializable) threadMode, 13), new c4.b("onEventHomeDetailCountChangedEvent", (Object) r.class, (Serializable) threadMode, 13), new c4.b("onFabPositionChangedEvent", (Object) com.cxincx.jz.core.event.j.class, (Serializable) threadMode, 13), new c4.b("onHomeHideBudgetMoreChangedEvent", (Object) s.class, (Serializable) threadMode, 13), new c4.b("onEventUpdateList", (Object) k3.g.class, (Serializable) threadMode, 13), new c4.b("onEventAccountUpdateEvent", (Object) z2.e.class, (Serializable) threadMode, 13), new c4.b("onEventSmsUpdateEvent", (Object) z3.b.class, (Serializable) threadMode, 13), new c4.b("onEventAutoDraftUpdateEvent", (Object) z3.a.class, (Serializable) threadMode, 13), new c4.b("onEventHomeOrderChangedEvent", (Object) t.class, (Serializable) threadMode, 13), new c4.b("onEventHomeDataSettingChangedEvent", (Object) q.class, (Serializable) threadMode, 13), new c4.b("onEventHideIncomeBigTypeChangedEvent", (Object) com.cxincx.jz.core.event.l.class, (Serializable) threadMode, 13), new c4.b("onEventBookChangedEvent", (Object) e3.c.class, (Serializable) threadMode, 13), new c4.b("onEventBudgetItemUpdateEvent", (Object) r3.a.class, (Serializable) threadMode, 13), new c4.b("onEventBookHideChangedEvent", (Object) com.cxincx.jz.core.event.c.class, (Serializable) threadMode, 13), new c4.b("onEventBookUpdateEvent", (Object) e3.b.class, (Serializable) threadMode, 13), new c4.b("onEventMonthStartDayChangedEvent", (Object) u.class, (Serializable) threadMode, 13), new c4.b("onEventDateChanged", (Object) com.cxincx.jz.utils.f.class, (Serializable) threadMode, 13), new c4.b("onEventDetailTypeRename", (Object) k3.f.class, (Serializable) threadMode, 13), new c4.b("onEventCycleUpdate", (Object) o4.a.class, (Serializable) threadMode, 13), new c4.b("onEventBudgetStateChanged", (Object) com.cxincx.jz.core.event.e.class, (Serializable) threadMode, 13)}));
        a(new fa.a(BackupTipService.class, new c4.b[]{new c4.b("onEvent", (Object) k4.b.class, (Serializable) threadMode, 13)}));
        a(new fa.a(DetailListActivity.class, new c4.b[]{new c4.b("onEventDetailTypeRename", (Object) k3.f.class, (Serializable) threadMode, 13), new c4.b("onEventDetailUpdate", (Object) k3.g.class, (Serializable) threadMode, 13), new c4.b("onEventDateUpdate", (Object) com.cxincx.jz.widget.datepicker.h.class, (Serializable) threadMode, 13)}));
        a(new fa.a(ImportManageActivity.class, new c4.b[]{new c4.b("onEventDetailUpdate", (Object) k3.g.class, (Serializable) threadMode, 13)}));
        a(new fa.a(DetailCreateActivity.class, new c4.b[]{new c4.b("onEventShopEdit", (Object) d5.a.class, (Serializable) threadMode, 13), new c4.b("onEventTagEdit", (Object) f5.a.class, (Serializable) threadMode, 13), new c4.b("onEventMemberEdit", (Object) x4.a.class, (Serializable) threadMode, 13), new c4.b("onEventItemTypeEdit", (Object) k3.h.class, (Serializable) threadMode, 13)}));
        a(new fa.a(AccountTypeSelectActivity.class, new c4.b[]{new c4.b("onEventAccountCreate", (Object) z2.e.class, (Serializable) threadMode, 13), new c4.b("onEventAccountCreate", (Object) z2.d.class, (Serializable) threadMode, 13)}));
        a(new fa.a(SmsActivity.class, new c4.b[]{new c4.b("onEventDateUpdate", (Object) z3.b.class, (Serializable) threadMode, 13)}));
        a(new fa.a(AccountListActivity.class, new c4.b[]{new c4.b("onEventAccountUpdate", (Object) z2.e.class, (Serializable) threadMode, 13), new c4.b("onEventDetailUpdate", (Object) k3.g.class, (Serializable) threadMode, 13), new c4.b("onEventAccountAutoHide", (Object) z2.a.class, (Serializable) threadMode, 13)}));
        a(new fa.a(DetailTemplateFragment.class, new c4.b[]{new c4.b("onEventDetailTemplateUpdateEvent", (Object) k3.d.class, (Serializable) threadMode, 13), new c4.b("onEventVipStateChangedEvent", (Object) o5.b.class, (Serializable) threadMode, 13)}));
        a(new fa.a(BookTemplateActivity.class, new c4.b[]{new c4.b("onEventBookUpdate", (Object) e3.b.class, (Serializable) threadMode, 13)}));
        a(new fa.a(AccountFragment.class, new c4.b[]{new c4.b("onEventUpdateList", (Object) z2.e.class, (Serializable) threadMode, 13), new c4.b("onEventUpdateList", (Object) z2.d.class, (Serializable) threadMode, 13), new c4.b("onEventUpdateList", (Object) k3.g.class, (Serializable) threadMode, 13), new c4.b("onEventUpdateList", (Object) z2.f.class, (Serializable) threadMode, 13), new c4.b("onEventDateChanged", (Object) com.cxincx.jz.utils.f.class, (Serializable) threadMode, 13), new c4.b("onEventBookChangedEvent", (Object) e3.c.class, (Serializable) threadMode, 13), new c4.b("onEventBookUpdateEvent", (Object) e3.b.class, (Serializable) threadMode, 13), new c4.b("onEventBookCoverUpdateEvent", (Object) e3.a.class, (Serializable) threadMode, 13), new c4.b("onEventBookHideChangedEvent", (Object) com.cxincx.jz.core.event.c.class, (Serializable) threadMode, 13), new c4.b("onEventShowAccountCountChangedEvent", (Object) v.class, (Serializable) threadMode, 13)}));
        a(new fa.a(SettingThemeActivity.class, new c4.b[]{new c4.b("onEventFontScaleUpdated", (Object) com.cxincx.jz.core.event.k.class, (Serializable) threadMode, 13)}));
        a(new fa.a(BackupActivity.class, new c4.b[]{new c4.b("onEventVipChanged", (Object) o5.b.class, (Serializable) threadMode, 13), new c4.b("onEventWebAccountUpdateEvent", (Object) f4.a.class, (Serializable) threadMode, 13), new c4.b("onEventBackupImportCompletedEvent", (Object) com.cxincx.jz.core.event.b.class, (Serializable) threadMode, 13)}));
        a(new fa.a(SettingHomeActivity.class, new c4.b[]{new c4.b("onEventThemeChanged", (Object) com.cxincx.jz.core.event.i.class, (Serializable) threadMode, 13), new c4.b("onEventFontScaleUpdated", (Object) com.cxincx.jz.core.event.k.class, (Serializable) threadMode, 13)}));
        a(new fa.a(RecycleTypeActivity.class, new c4.b[]{new c4.b("onEventAccountCountUpdateEvent", (Object) b5.a.class, (Serializable) threadMode, 13)}));
    }

    public static void a(fa.a aVar) {
        f9489a.put(aVar.f6282a, aVar);
    }
}
