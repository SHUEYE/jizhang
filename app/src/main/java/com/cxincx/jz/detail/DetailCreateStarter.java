package com.cxincx.jz.detail;

import android.content.Context;
import android.content.Intent;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapActivity;
import com.cxincx.jz.detail.vm.CreditRepayModel;
import com.cxincx.jz.detail.vm.DetailCreateActivityViewModel;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailLinkEntity;
import com.cxincx.jz.main.home.VoiceResultModel;
import com.cxincx.jz.setting.cycle.CycleListActivity;
import com.cxincx.jz.setting.cycle.InstallmentDetailActivity;
import com.cxincx.jz.setting.cycle.vm.CycleDetailModel;
import com.hjq.toast.Toaster;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DetailCreateStarter extends SelectDialogWrapActivity<DetailCreateActivityViewModel> {
    public static final String INIT_BOOK = "INIT_BOOK";
    public static final String INIT_BX = "BX";
    public static final String INIT_COPY = "INIT_COPY";
    public static final String INIT_FOR_CYCLE = "FOR_CYCLE";
    public static final String INIT_FOR_CYCLE_DATA = "FOR_CYCLE_DATA";
    public static final String INIT_FOR_INSTALLMENT = "INIT_ONLY_SPEEDING";
    public static final String INIT_FROM_LINK = "INIT_FROM_LINK";
    public static final String INIT_PRE_INCOME = "PRE_INCOME";
    public static final String INIT_PRE_SPEEDING = "PRE_SPEEDING";
    public static final String INIT_REPAY = "INIT_REPAY";
    public static final String INIT_TAB = "INIT_TAB";
    public static final String INIT_TEMPLATE = "INIT_TEMPLATE";

    public static Intent createForCycle(Context context, CycleDetailModel cycleDetailModel, boolean z4, long j3) {
        Intent intent = new Intent(context, (Class<?>) DetailCreateActivity.class);
        intent.putExtra(INIT_FOR_CYCLE, true);
        intent.putExtra(INIT_FOR_INSTALLMENT, z4);
        intent.putExtra("init2", j3);
        if (cycleDetailModel != null) {
            intent.putExtra(INIT_FOR_CYCLE_DATA, cycleDetailModel);
        }
        return intent;
    }

    public static void startToCreateNew(Context context) {
        context.startActivity(new Intent(context, (Class<?>) DetailCreateActivity.class));
    }

    public static void startToCreateNew(Context context, int i10) {
        Intent intent = new Intent(context, (Class<?>) DetailCreateActivity.class);
        intent.putExtra(INIT_TAB, i10);
        context.startActivity(intent);
    }

    public static void startToCreateNew(Context context, long j3) {
        Intent intent = new Intent(context, (Class<?>) DetailCreateActivity.class);
        intent.putExtra("init4", j3);
        context.startActivity(intent);
    }

    public static void startToCreateNew(Context context, long j3, VoiceResultModel voiceResultModel) {
        Intent intent = new Intent(context, (Class<?>) DetailCreateActivity.class);
        intent.putExtra("init3", voiceResultModel);
        intent.putExtra("init4", j3);
        context.startActivity(intent);
    }

    public static void startToCreateNew(Context context, CreditRepayModel creditRepayModel) {
        Intent intent = new Intent(context, (Class<?>) DetailCreateActivity.class);
        intent.putExtra(INIT_REPAY, creditRepayModel);
        context.startActivity(intent);
    }

    public static void startToCreateNew(Context context, AccountEntity accountEntity) {
        startToCreateNew(context, accountEntity, false);
    }

    public static void startToCreateNew(Context context, AccountEntity accountEntity, boolean z4) {
        Intent intent = new Intent(context, (Class<?>) DetailCreateActivity.class);
        if (accountEntity != null) {
            intent.putExtra("init2", accountEntity.id);
        }
        intent.putExtra("INIT_TEMPLATE", z4);
        context.startActivity(intent);
    }

    public static void startToCreateNew(Context context, VoiceResultModel voiceResultModel) {
        Intent intent = new Intent(context, (Class<?>) DetailCreateActivity.class);
        intent.putExtra("init3", voiceResultModel);
        context.startActivity(intent);
    }

    public static void startToCreateNewBx(Context context, long j3) {
        Intent intent = new Intent(context, (Class<?>) DetailCreateActivity.class);
        intent.putExtra(INIT_BX, true);
        intent.putExtra(INIT_BOOK, j3);
        context.startActivity(intent);
    }

    public static void startToCreateNewByCopy(Context context, long j3) {
        Intent intentA = com.cxincx.jz.account.vm.e.a(context, DetailCreateActivity.class, "init", j3);
        intentA.putExtra(INIT_COPY, true);
        context.startActivity(intentA);
    }

    public static void startToCreateNewPreIncome(Context context, long j3) {
        Intent intent = new Intent(context, (Class<?>) DetailCreateActivity.class);
        intent.putExtra(INIT_PRE_INCOME, true);
        intent.putExtra(INIT_BOOK, j3);
        context.startActivity(intent);
    }

    public static void startToCreateNewPreSpeeding(Context context) {
        Intent intent = new Intent(context, (Class<?>) DetailCreateActivity.class);
        intent.putExtra(INIT_PRE_SPEEDING, true);
        context.startActivity(intent);
    }

    public static void startToEdit(Context context, DetailEntity detailEntity) {
        startToEdit(context, detailEntity, false, false);
    }

    public static void startToEdit(Context context, DetailEntity detailEntity, boolean z4, boolean z7) {
        long j3;
        ToOne<DetailLinkEntity> toOne;
        if (detailEntity == null) {
            j3 = -1;
        } else if (detailEntity.detailType == 4) {
            int i10 = detailEntity.from;
            if (i10 != 5) {
                if ((context instanceof CycleListActivity) || i10 != 3 || detailEntity.cycleId <= 0 || !"账单分期".equals(detailEntity.itemTypeName)) {
                    Toaster.show(com.cxincx.jz.R.string.detail_system_tip);
                    return;
                } else {
                    InstallmentDetailActivity.start(context, detailEntity.cycleId);
                    return;
                }
            }
            j3 = detailEntity.cycleId;
            Toaster.show(com.cxincx.jz.R.string.detail_refund_raw);
        } else {
            if ((z4 || com.cxincx.jz.core.state.d.g0) && !(context instanceof DetailLinkActivity) && (toOne = detailEntity.link) != null && toOne.getTarget() != null && detailEntity.link.getTarget().c()) {
                DetailLinkActivity.start(context, detailEntity.link.getTarget(), detailEntity.id, z7);
                return;
            }
            j3 = detailEntity.id;
        }
        Intent intentA = com.cxincx.jz.account.vm.e.a(context, DetailCreateActivity.class, "init", j3);
        if (context instanceof DetailLinkActivity) {
            intentA.putExtra(INIT_FROM_LINK, true);
        }
        if (z7) {
            intentA.setFlags(268435456);
            intentA.addFlags(8388608);
        }
        context.startActivity(intentA);
    }

    public static void startToEditFromAuto(Context context, DetailEntity detailEntity, boolean z4) {
        startToEdit(context, detailEntity, true, z4);
    }
}
