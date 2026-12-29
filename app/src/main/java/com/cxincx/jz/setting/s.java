package com.cxincx.jz.setting;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.AccountBookEntity_;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoNotifySettingActivity f2331b;

    public /* synthetic */ s(AutoNotifySettingActivity autoNotifySettingActivity, int i10) {
        this.f2330a = i10;
        this.f2331b = autoNotifySettingActivity;
    }
    public final void onClick(View view) {
        switch (this.f2330a) {
            case 0:
                QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(AccountBookEntity.class).l();
                queryBuilderL.equal(AccountBookEntity_.isDelete, false);
                queryBuilderL.order(AccountBookEntity_.order, 0);
                Query queryD = queryBuilderL.build();
                List listR = queryD.find();
                queryD.close();
                String[] strArr = new String[listR.size() + 1];
                int i10 = com.cxincx.jz.R.string.auto_book_default_cur;
                AutoNotifySettingActivity autoNotifySettingActivity = this.f2331b;
                strArr[0] = autoNotifySettingActivity.getString(i10);
                int i11 = 0;
                while (i11 < listR.size()) {
                    AccountBookEntity accountBookEntity = (AccountBookEntity) listR.get(i11);
                    i11++;
                    strArr[i11] = accountBookEntity.name;
                }
                com.cxincx.jz.widget.dialog.d.o(autoNotifySettingActivity.getActivity(), strArr, false, new com.cxincx.jz.account.p(this, strArr, listR, 6));
                break;
            case 1:
                this.f2331b.showNotifyTypeDialog(new com.cxincx.jz.book.f(9, this));
                break;
            case 2:
                this.f2331b.showNotifyTypeDialog(new com.cxincx.jz.book.f(10, this));
                break;
            default:
                XXBaseActivity<?> activity = this.f2331b.getActivity();
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Intent intent = new Intent();
                        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                        intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
                        intent.putExtra("android.provider.extra.CHANNEL_ID", activity.getApplicationInfo().uid);
                        activity.startActivity(intent);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                try {
                    Intent intent2 = new Intent();
                    intent2.addFlags(268435456);
                    intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.fromParts("package", activity.getPackageName(), null));
                    activity.startActivity(intent2);
                    break;
                } catch (Exception e5) {
                    e5.printStackTrace();
                    try {
                        activity.startActivity(new Intent("android.settings.SETTINGS"));
                        return;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
                break;
        }
    }
}
