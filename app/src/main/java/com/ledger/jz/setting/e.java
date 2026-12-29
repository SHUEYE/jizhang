package com.ledger.jz.setting;

import android.view.View;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountBookEntity_;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppWidgetDataSettingActivity f2235b;

    public /* synthetic */ e(AppWidgetDataSettingActivity appWidgetDataSettingActivity, int i10) {
        this.f2234a = i10;
        this.f2235b = appWidgetDataSettingActivity;
    }
    public final void onClick(View view) {
        switch (this.f2234a) {
            case 0:
                this.f2235b.save();
                break;
            case 1:
                com.ledger.jz.widget.dialog.d.k(this.f2235b.getActivity(), com.ledger.jz.R.array.setting_style_widget, new j(this));
                break;
            case 2:
                int i10 = com.ledger.jz.R.string.setting_action_add;
                AppWidgetDataSettingActivity appWidgetDataSettingActivity = this.f2235b;
                com.ledger.jz.widget.dialog.d.l(appWidgetDataSettingActivity.getActivity(), new String[]{appWidgetDataSettingActivity.getString(i10), appWidgetDataSettingActivity.getString(com.ledger.jz.R.string.setting_action_app), appWidgetDataSettingActivity.getString(com.ledger.jz.R.string.setting_action_both)}, new k(this));
                break;
            case 3:
                this.f2235b.showItems(new m(this));
                break;
            case 4:
                this.f2235b.showItems(new o(this));
                break;
            case 5:
                this.f2235b.showItems(new q(this));
                break;
            default:
                QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AccountBookEntity.class).l();
                queryBuilderL.equal(AccountBookEntity_.isDelete, false);
                queryBuilderL.order(AccountBookEntity_.order, 0);
                Query queryD = queryBuilderL.build();
                List listR = queryD.find();
                queryD.close();
                String[] strArr = new String[listR.size() + 1];
                int i11 = com.ledger.jz.R.string.auto_book_default_cur;
                AppWidgetDataSettingActivity appWidgetDataSettingActivity2 = this.f2235b;
                strArr[0] = appWidgetDataSettingActivity2.getString(i11);
                int i12 = 0;
                while (i12 < listR.size()) {
                    AccountBookEntity accountBookEntity = (AccountBookEntity) listR.get(i12);
                    i12++;
                    strArr[i12] = accountBookEntity.name;
                }
                com.ledger.jz.widget.dialog.d.o(appWidgetDataSettingActivity2.getActivity(), strArr, false, new r(this, strArr, listR));
                break;
        }
    }
}
