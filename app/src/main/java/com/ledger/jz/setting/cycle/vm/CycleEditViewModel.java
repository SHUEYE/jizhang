package com.ledger.jz.setting.cycle.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.k;
import com.ledger.jz.core.db.m;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.detail.vm.DetailCreateActivityViewModel;
import com.ledger.jz.entity.CycleEntity;
import com.ledger.jz.entity.DetailEntity;
import da.e;
import java.util.Calendar;
import java.util.Date;
import kotlin.reflect.w;
import com.ledger.jz.core.util.g;

/* JADX INFO: loaded from: classes3.dex */
public class CycleEditViewModel extends BaseViewModel {
    public CycleEntity mCycleEntity;
    public boolean mEditMode;

    public CycleEntity createDefaultCycleEntity() {
        return new CycleEntity();
    }

    public CycleDetailModel getCycleDetailModel() {
        return getCycleEntity().cycleDetailModel;
    }

    public CycleEntity getCycleEntity() {
        if (this.mCycleEntity == null) {
            this.mCycleEntity = createDefaultCycleEntity();
        }
        return this.mCycleEntity;
    }

    public boolean isEditMode() {
        return this.mEditMode;
    }
    public void loadData() {
    }
    public void onNoArguments() {
        this.mCycleEntity = createDefaultCycleEntity();
    }

    public void save() {
        CycleEntity cycleEntity = this.mCycleEntity;
        DetailEntity detailEntity = cycleEntity.detailEntity;
        if (detailEntity == null) {
            return;
        }
        cycleEntity.errorMsg = null;
        cycleEntity.error = false;
        cycleEntity.bookId = detailEntity.accountBook.getTarget().id;
        CycleEntity cycleEntity2 = this.mCycleEntity;
        cycleEntity2.accountId = cycleEntity2.detailEntity.account.getTargetId();
        CycleEntity cycleEntity3 = this.mCycleEntity;
        if (cycleEntity3.cycleType == 1) {
            cycleEntity3.e(false);
        } else {
            cycleEntity3.e(this.mEditMode);
        }
        h.n(CycleEntity.class).j(this.mCycleEntity);
        e.b().e(new o4.a());
        CycleEntity cycleEntity4 = this.mCycleEntity;
        if (cycleEntity4.cycleType == 1 && cycleEntity4.nextCreateTime > System.currentTimeMillis()) {
            e.b().e(new z2.e());
        }
        if (!this.mEditMode && this.mCycleEntity.h()) {
            this.mCycleEntity.j();
            DetailEntity detailEntity2 = this.mCycleEntity.detailEntity;
            if (detailEntity2 == null || DetailCreateActivityViewModel.verifyDetailEntity(detailEntity2) != null) {
                w.K("cycle data invalid, error");
                return;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.mCycleEntity.detailEntity.time.getTime() - 1);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(Math.min(System.currentTimeMillis(), this.mCycleEntity.startTime));
            calendar2.set(11, calendar.get(11));
            calendar2.set(12, calendar.get(12));
            calendar2.set(13, calendar.get(13));
            calendar2.set(14, calendar.get(14));
            this.mCycleEntity.detailEntity.time = calendar2.getTime();
            CycleEntity cycleEntity5 = this.mCycleEntity;
            DetailEntity detailEntity3 = cycleEntity5.detailEntity;
            detailEntity3.from = 3;
            detailEntity3.cycleId = cycleEntity5.id;
            detailEntity3.installment = 0;
            detailEntity3.remark = "申请账单分期";
            detailEntity3.A();
            m.h();
        }
        g.a(new k(this.mCycleEntity, 2));
    }
    public void setArguments(@NonNull Bundle bundle) {
        DetailEntity detailEntity;
        long j3 = bundle.getLong("init", -1L);
        if (j3 != -1) {
            CycleEntity cycleEntity = (CycleEntity) h.n(CycleEntity.class).d(j3);
            this.mCycleEntity = cycleEntity;
            if (cycleEntity != null) {
                cycleEntity.j();
                this.mEditMode = true;
            }
        } else {
            long j4 = bundle.getLong("init2", -1L);
            if (j4 != -1 && (detailEntity = (DetailEntity) h.n(DetailEntity.class).d(j4)) != null) {
                detailEntity.time = com.ledger.jz.setting.cycle.m.o(new Date());
                CycleEntity cycleEntityCreateDefaultCycleEntity = createDefaultCycleEntity();
                this.mCycleEntity = cycleEntityCreateDefaultCycleEntity;
                cycleEntityCreateDefaultCycleEntity.bookId = detailEntity.f().id;
                CycleDetailModel cycleDetailModel = new CycleDetailModel();
                cycleDetailModel.k(detailEntity, 0.0d, false, 0.0d);
                this.mCycleEntity.k(cycleDetailModel);
            }
        }
        if (this.mCycleEntity == null) {
            this.mCycleEntity = createDefaultCycleEntity();
        }
    }
}
