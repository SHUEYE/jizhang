package t3;

import android.content.Context;
import android.content.Intent;
import androidx.core.view.ViewCompat;
import com.ledger.jz.account.AccountChartActivity;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.detail.DetailCalendarActivity;
import com.ledger.jz.detail.DetailCreateStarter;
import com.ledger.jz.detail.DetailListActivity;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.main.budget.BudgetActivity;
import com.ledger.jz.main.entry.QuickEntryActivity;
import com.ledger.jz.setting.auto.AutoDraftActivity;
import com.ledger.jz.setting.auto.AutoSettingActivity;
import com.ledger.jz.setting.auto.SmsActivity;
import com.ledger.jz.setting.export.ExportImportHomeActivity;
import com.ledger.jz.setting.recycle.RecycleTypeActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9026b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Context context, int i10) {
        super(context);
        this.f9026b = i10;
    }

    public static void i(XXBaseActivity xXBaseActivity) {
        if (com.ledger.jz.core.state.d.s().cdc < s5.a.q(30, -30)) {
            xXBaseActivity.startActivity(new Intent(xXBaseActivity, (Class<?>) DetailCalendarActivity.class));
        } else {
            o1.a.w(xXBaseActivity, 48, new com.ledger.jz.setting.backup.backend.h(xXBaseActivity, 1), null, false);
        }
    }
    public final int a() {
        switch (this.f9026b) {
            case 0:
                return f6.e.b(this.f9028a, a6.c.colorSurfaceVariant, ViewCompat.MEASURED_STATE_MASK);
            case 1:
                return this.f9028a.getColor(com.ledger.jz.R.color.type_3);
            case 2:
                return this.f9028a.getColor(com.ledger.jz.R.color.type_10);
            case 3:
                return this.f9028a.getColor(com.ledger.jz.R.color.type_7);
            case 4:
                return this.f9028a.getColor(com.ledger.jz.R.color.type_4);
            case 5:
                return this.f9028a.getColor(com.ledger.jz.R.color.type_7);
            case 6:
                return this.f9028a.getColor(com.ledger.jz.R.color.type_2);
            case 7:
                return this.f9028a.getColor(com.ledger.jz.R.color.type_5);
            case 8:
                return this.f9028a.getColor(com.ledger.jz.R.color.type_7);
            case 9:
                return this.f9028a.getColor(com.ledger.jz.R.color.type_9);
            case 10:
                return this.f9028a.getColor(com.ledger.jz.R.color.type_10);
            default:
                return this.f9028a.getColor(com.ledger.jz.R.color.type_10);
        }
    }
    public final int b() {
        switch (this.f9026b) {
            case 0:
                return com.ledger.jz.core.util.c.e(this.f9028a);
            case 1:
                return this.f9028a.getColor(com.ledger.jz.R.color.on_type_3);
            case 2:
                return this.f9028a.getColor(com.ledger.jz.R.color.on_type_10);
            case 3:
                return this.f9028a.getColor(com.ledger.jz.R.color.on_type_7);
            case 4:
                return this.f9028a.getColor(com.ledger.jz.R.color.on_type_4);
            case 5:
                return this.f9028a.getColor(com.ledger.jz.R.color.on_type_7);
            case 6:
                return this.f9028a.getColor(com.ledger.jz.R.color.on_type_2);
            case 7:
                return this.f9028a.getColor(com.ledger.jz.R.color.on_type_5);
            case 8:
                return this.f9028a.getColor(com.ledger.jz.R.color.on_type_7);
            case 9:
                return this.f9028a.getColor(com.ledger.jz.R.color.on_type_9);
            case 10:
                return this.f9028a.getColor(com.ledger.jz.R.color.on_type_10);
            default:
                return this.f9028a.getColor(com.ledger.jz.R.color.on_type_10);
        }
    }
    public final int c() {
        switch (this.f9026b) {
            case 0:
                return com.ledger.jz.R.drawable.ic_photo_manage;
            case 1:
                return com.ledger.jz.R.drawable.ic_draft;
            case 2:
                return com.ledger.jz.R.drawable.ic_menu_auto;
            case 3:
                return com.ledger.jz.R.drawable.ic_sms;
            case 4:
                return com.ledger.jz.R.drawable.ic_action_import;
            case 5:
                return com.ledger.jz.R.drawable.ic_action_import2;
            case 6:
                return com.ledger.jz.R.drawable.ic_default_budget;
            case 7:
                return com.ledger.jz.R.drawable.ic_calendar;
            case 8:
                return com.ledger.jz.R.drawable.ic_chart_pie;
            case 9:
                return com.ledger.jz.R.drawable.ic_detail;
            case 10:
                return com.ledger.jz.R.drawable.ic_action_delete;
            default:
                return com.ledger.jz.R.drawable.ic_template;
        }
    }
    public final int d() {
        switch (this.f9026b) {
            case 0:
                return -1;
            case 1:
                return 103;
            case 2:
                return 101;
            case 3:
                return 102;
            case 4:
                return 10;
            case 5:
                return 9;
            case 6:
                return 2;
            case 7:
                return 0;
            case 8:
                return 300;
            case 9:
                return 1;
            case 10:
                return 11;
            default:
                return 3;
        }
    }
    public final String e() {
        switch (this.f9026b) {
            case 0:
                return this.f9028a.getString(com.ledger.jz.R.string.detail_type_all);
            case 1:
                return this.f9028a.getString(com.ledger.jz.R.string.auto_draft);
            case 2:
                return this.f9028a.getString(com.ledger.jz.R.string.vip_text_1);
            case 3:
                return this.f9028a.getString(com.ledger.jz.R.string.sms_title2);
            case 4:
                return this.f9028a.getString(com.ledger.jz.R.string.setting_export_export);
            case 5:
                return this.f9028a.getString(com.ledger.jz.R.string.setting_export_import);
            case 6:
                return this.f9028a.getString(com.ledger.jz.R.string.budget_label);
            case 7:
                return this.f9028a.getString(com.ledger.jz.R.string.action_calendar2);
            case 8:
                return this.f9028a.getString(com.ledger.jz.R.string.account_chart_label);
            case 9:
                return this.f9028a.getString(com.ledger.jz.R.string.new_detail_label);
            case 10:
                return this.f9028a.getString(com.ledger.jz.R.string.menu_recycle);
            default:
                return this.f9028a.getString(com.ledger.jz.R.string.template_title);
        }
    }
    public final void g() {
        switch (this.f9026b) {
            case 0:
                h(new Intent(this.f9028a, (Class<?>) QuickEntryActivity.class));
                break;
            case 1:
                h(new Intent(this.f9028a, (Class<?>) AutoDraftActivity.class));
                break;
            case 2:
                h(new Intent(this.f9028a, (Class<?>) AutoSettingActivity.class));
                break;
            case 3:
                h(new Intent(this.f9028a, (Class<?>) SmsActivity.class));
                break;
            case 4:
                ExportImportHomeActivity.start(this.f9028a, true);
                break;
            case 5:
                ExportImportHomeActivity.start(this.f9028a, false);
                break;
            case 6:
                h(new Intent(this.f9028a, (Class<?>) BudgetActivity.class));
                break;
            case 7:
                i((XXBaseActivity) this.f9028a);
                break;
            case 8:
                h(new Intent(this.f9028a, (Class<?>) AccountChartActivity.class));
                break;
            case 9:
                DetailListActivity.start(this.f9028a);
                break;
            case 10:
                h(new Intent(this.f9028a, (Class<?>) RecycleTypeActivity.class));
                break;
            default:
                DetailCreateStarter.startToCreateNew(this.f9028a, (AccountEntity) null, true);
                break;
        }
    }
}
