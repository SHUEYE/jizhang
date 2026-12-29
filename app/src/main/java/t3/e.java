package t3;

import android.content.Context;
import com.ledger.jz.chart.ChartListActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends b {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Context context, int i10) {
        super(context, 1);
        this.c = i10;
    }
    public final int c() {
        switch (this.c) {
            case 0:
                return com.ledger.jz.R.drawable.ic_chart_outline;
            case 1:
                return com.ledger.jz.R.drawable.ic_action_chart_line;
            case 2:
                return com.ledger.jz.R.drawable.ic_chart_outline;
            case 3:
                return com.ledger.jz.R.drawable.ic_chart_outline;
            case 4:
                return com.ledger.jz.R.drawable.ic_chart_outline;
            case 5:
                return com.ledger.jz.R.drawable.ic_chart_outline;
            default:
                return com.ledger.jz.R.drawable.ic_chart_outline;
        }
    }
    public final int d() {
        switch (this.c) {
            case 0:
                return 312;
            case 1:
                return 317;
            case 2:
                return 302;
            case 3:
                return 308;
            case 4:
                return 310;
            case 5:
                return 306;
            default:
                return 304;
        }
    }
    public final String e() {
        switch (this.c) {
            case 0:
                return this.f9028a.getString(com.ledger.jz.R.string.chart_type_income_account);
            case 1:
                return this.f9028a.getString(com.ledger.jz.R.string.chart_type_income_month);
            case 2:
                boolean z4 = com.ledger.jz.core.state.d.Q;
                Context context = this.f9028a;
                return z4 ? context.getString(com.ledger.jz.R.string.chart_type_income_item) : context.getString(com.ledger.jz.R.string.chart_type_income);
            case 3:
                return this.f9028a.getString(com.ledger.jz.R.string.chart_type_income_member);
            case 4:
                return this.f9028a.getString(com.ledger.jz.R.string.chart_type_income_shop);
            case 5:
                return this.f9028a.getString(com.ledger.jz.R.string.chart_type_income_tag);
            default:
                return this.f9028a.getString(com.ledger.jz.R.string.chart_type_income_big);
        }
    }
    public final void g() {
        switch (this.c) {
            case 0:
                ChartListActivity.start(this.f9028a, com.ledger.jz.R.string.chart_type_income_account);
                break;
            case 1:
                ChartListActivity.start(this.f9028a, com.ledger.jz.R.string.chart_type_income_month);
                break;
            case 2:
                ChartListActivity.start(this.f9028a, com.ledger.jz.R.string.chart_type_income);
                break;
            case 3:
                ChartListActivity.start(this.f9028a, com.ledger.jz.R.string.chart_type_income_member);
                break;
            case 4:
                ChartListActivity.start(this.f9028a, com.ledger.jz.R.string.chart_type_income_shop);
                break;
            case 5:
                ChartListActivity.start(this.f9028a, com.ledger.jz.R.string.chart_type_income_tag);
                break;
            default:
                ChartListActivity.start(this.f9028a, com.ledger.jz.R.string.chart_type_income_big);
                break;
        }
    }
}
