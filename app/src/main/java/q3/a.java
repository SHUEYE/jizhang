package q3;

import androidx.work.Data;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.ledger.jz.core.db.h;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.detail.worker.BorrowNotifyWorker;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.setting.cycle.m;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import j7.c;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static void a() {
        WorkManager.getInstance(BaseApplication.f1092a).cancelAllWorkByTag("borrow");
        c.a("BorrowWorkManager cancelAllWorkByTag borrow");
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        queryBuilderL.equal(DetailEntity_.detailType, 3L);
        Property<DetailEntity> property = DetailEntity_.borrowDate;
        queryBuilderL.notNull(property);
        queryBuilderL.lessOrEqual(property, m.o(new Date()));
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            for (DetailEntity detailEntity : listR) {
                b(detailEntity.id, detailEntity.borrowDate);
            }
        }
    }

    public static void b(long j3, Date date) {
        c.a("BorrowWorkManager createNotifyWorker id=" + j3 + " repayDate=" + o1.h.x(date.getTime()));
        StringBuilder sb = new StringBuilder("BorrowWorkManager cancelAllWorkByTag id=");
        sb.append(j3);
        c.a(sb.toString());
        WorkManager.getInstance(BaseApplication.f1092a).cancelAllWorkByTag("borrow_" + j3);
        long jB = ((((long) AppConfigEntity.b("notify_borrow_time", 6)) * 3600000) + date.getTime()) - System.currentTimeMillis();
        if (jB < 0) {
            w.K("BorrowWorkManager duration < 0 skip");
            return;
        }
        WorkManager.getInstance(BaseApplication.f1092a).enqueue(new OneTimeWorkRequest.Builder(BorrowNotifyWorker.class).setInputData(new Data.Builder().putLong("id", j3).build()).addTag("borrow_" + j3).addTag("borrow").setInitialDelay(jB, TimeUnit.MILLISECONDS).build());
    }
}
