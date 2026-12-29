package b3;

import androidx.work.Data;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.ledger.jz.core.db.h;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.account.worker.CreditNotifyWorker;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AccountEntity_;
import com.ledger.jz.entity.AppConfigEntity;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import j7.c;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static long a(Calendar calendar, int i10) {
        return (((((long) AppConfigEntity.b("notify_credit_time", 6)) * 3600000) + calendar.getTimeInMillis()) - (((long) i10) * 86400000)) - System.currentTimeMillis();
    }

    public static void b(long j3) {
        c.a("cancelAllWorkByTag id=" + j3);
        WorkManager.getInstance(BaseApplication.f1092a).cancelAllWorkByTag("repay_" + j3);
    }

    public static void c() {
        WorkManager.getInstance(BaseApplication.f1092a).cancelAllWorkByTag("credit");
        c.a("cancelAllWorkByTag credit");
        QueryBuilder queryBuilderL = h.n(AccountEntity.class).l();
        queryBuilderL.equal(AccountEntity_.isDelete, false);
        queryBuilderL.equal(AccountEntity_.type, 2L);
        queryBuilderL.notEqual(AccountEntity_.notifyType, 0L);
        Query queryD = queryBuilderL.build();
        List<AccountEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            for (AccountEntity accountEntity : listR) {
                d(accountEntity.id, accountEntity.notifyType, (Calendar) accountEntity.g().f1029b);
            }
        }
    }

    public static void d(long j3, int i10, Calendar calendar) {
        c.a("createNotifyWorker id=" + j3 + " notifyType=" + i10 + " repayDate=" + o1.h.x(calendar.getTimeInMillis()));
        b(j3);
        if (i10 == 1) {
            e(1, j3, a(calendar, 0));
            return;
        }
        if (i10 == 2) {
            e(2, j3, a(calendar, 3));
            e(1, j3, a(calendar, 0));
        } else if (i10 == 3) {
            e(3, j3, a(calendar, 7));
            e(1, j3, a(calendar, 0));
        }
    }

    public static void e(int i10, long j3, long j4) {
        if (j4 < 0) {
            return;
        }
        WorkManager.getInstance(BaseApplication.f1092a).enqueue(new OneTimeWorkRequest.Builder(CreditNotifyWorker.class).setInputData(new Data.Builder().putLong("id", j3).putInt("type", i10).build()).addTag("repay_" + j3).addTag("credit").setInitialDelay(j4, TimeUnit.MILLISECONDS).build());
    }
}
