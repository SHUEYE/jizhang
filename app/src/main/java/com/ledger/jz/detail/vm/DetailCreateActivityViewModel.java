package com.ledger.jz.detail.vm;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.ledger.jz.core.db.q;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.detail.DetailCreateStarter;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailRestartConfig;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.TemplateEntity;
import com.ledger.jz.entity.TypeEntity;
import com.ledger.jz.main.home.VoiceResultModel;
import com.ledger.jz.setting.auto.AutoWidget;
import com.ledger.jz.setting.auto.service.AutoService;
import com.ledger.jz.setting.cycle.vm.CycleDetailModel;
import com.hjq.toast.Toaster;
import io.objectbox.relation.ToOne;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailCreateActivityViewModel extends BaseViewModel {
    public e mAutoParams;
    public CreditRepayModel mCreditRepayModel;
    public CycleDetailModel mCycleDetailModel;
    public DetailEntity mEditEntity;
    public boolean mFromAuto;
    public AccountEntity mInitAccountEntity;
    public AccountEntity mInitAccountEntity2;
    public AccountBookEntity mInitBook;
    public boolean mInitBx;
    public Date mInitDate;
    public boolean mInitPreIncome;
    public boolean mInitPreSpeeding;
    public VoiceResultModel mVoiceResultModel;
    public boolean isEditMode = false;
    public boolean isKeyboardCanClose = false;
    public final MutableLiveData<c> mNewDetailCommonModelLiveData = new MutableLiveData<>();
    public boolean mForCycle = false;
    public boolean mForInstallment = false;
    public boolean mCopyMode = false;
    public final j mAutoDeleter = new j();

    public void initDetailCommonModel() {
        DetailEntity detailEntity = this.mEditEntity;
        if (detailEntity != null) {
            this.isEditMode = true;
            this.isKeyboardCanClose = true;
            c cVar = new c();
            cVar.d = detailEntity.f();
            cVar.f1579h = this.mEditEntity.h();
            DetailEntity detailEntity2 = this.mEditEntity;
            cVar.f1575a = detailEntity2.amount;
            cVar.f1581j = detailEntity2.accountAmount;
            cVar.f1582k = detailEntity2.accountAmount2;
            Calendar calendar = Calendar.getInstance();
            cVar.c = calendar;
            calendar.setTime(this.mEditEntity.time);
            cVar.f1576b = this.mEditEntity.remark;
            cVar.f1578f = new ArrayList(this.mEditEntity.tags);
            cVar.g = com.ledger.jz.setting.currency.c.d(this.mEditEntity.currency);
            cVar.f1583l = this.mEditEntity.location.getTarget();
            cVar.f1580i = this.mEditEntity.shop.getTarget();
            DetailEntity detailEntity3 = this.mEditEntity;
            detailEntity3.photo = (DetailPhotoModel) com.ledger.jz.utils.a.b(DetailPhotoModel.class, detailEntity3.img);
            DetailEntity detailEntity4 = this.mEditEntity;
            DetailPhotoModel detailPhotoModel = detailEntity4.photo;
            if (detailPhotoModel != null) {
                cVar.f1577e = detailPhotoModel.f1543s;
            }
            f1.b.t(detailEntity4, false);
            this.mNewDetailCommonModelLiveData.setValue(cVar);
        }
    }

    public static String verifyDetailEntity(DetailEntity detailEntity) {
        ToOne<TypeEntity> toOne;
        if (detailEntity.h() < 0.0d && detailEntity.detailType != 4) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.common_error_amount_invalid);
        }
        if (detailEntity.h() > 9.99999999999E9d) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.common_error_amount_max);
        }
        ToOne<AccountBookEntity> toOne2 = detailEntity.accountBook;
        if (toOne2 == null || toOne2.getTarget() == null) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_book_error);
        }
        ToOne<ItemTypeEntity> toOne3 = detailEntity.itemType;
        if (toOne3 == null || toOne3.getTarget() == null || (toOne = detailEntity.type) == null || toOne.getTarget() == null) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_type_error);
        }
        if (detailEntity.itemType.getTarget().detailType != detailEntity.detailType || detailEntity.type.getTarget().detailType != detailEntity.detailType) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_type_detail_error);
        }
        List<com.ledger.jz.detail.selector.e> list = detailEntity.multiAccounts;
        if (list != null) {
            if (list.size() < 2) {
                return BaseApplication.f1092a.getString(com.ledger.jz.R.string.account_multi_none);
            }
            if (detailEntity.h() != com.ledger.jz.detail.selector.e.a(detailEntity.multiAccounts)) {
                return BaseApplication.f1092a.getString(com.ledger.jz.R.string.account_multi_amount_error);
            }
            for (com.ledger.jz.detail.selector.e eVar : detailEntity.multiAccounts) {
                List<Long> list2 = eVar.f1486a.books;
                if (list2 != null && !list2.contains(Long.valueOf(detailEntity.accountBook.getTarget().id))) {
                    return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_account_book_error, eVar.f1486a.name, detailEntity.accountBook.getTarget().name);
                }
            }
        }
        if (DetailEntity.w(detailEntity.detailType)) {
            if (detailEntity.multiAccounts == null) {
                ToOne<AccountEntity> toOne4 = detailEntity.account;
                if (toOne4 == null || toOne4.getTarget() == null) {
                    return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_account_error);
                }
                if (detailEntity.account.getTarget().books != null && !detailEntity.account.getTarget().books.contains(Long.valueOf(detailEntity.accountBook.getTarget().id))) {
                    return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_account_book_error, detailEntity.account.getTarget().name, detailEntity.accountBook.getTarget().name);
                }
            }
            ToOne<ShopEntity> toOne5 = detailEntity.shop;
            if (toOne5 != null && toOne5.getTarget() != null && detailEntity.shop.getTarget().bookId > 0 && detailEntity.shop.getTarget().bookId != detailEntity.accountBook.getTarget().id) {
                return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_account_book_error, detailEntity.shop.getTarget().name, detailEntity.accountBook.getTarget().name);
            }
            int i10 = detailEntity.detailType;
            if (i10 == 1 && detailEntity.isPre && detailEntity.refundAmount > 0.0d) {
                return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_pre_has_refund);
            }
            if (i10 == 0 && detailEntity.isPre && detailEntity.refundAmount > 0.0d) {
                return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_pre_has_refund_speeding);
            }
            if (detailEntity.memberAmount != null && detailEntity.h() - detailEntity.m() != detailEntity.l()) {
                return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_member_amount, com.ledger.jz.utils.b.a(detailEntity.l()), com.ledger.jz.utils.b.a(detailEntity.h() - detailEntity.m()));
            }
        } else {
            ToOne<AccountEntity> toOne6 = detailEntity.account2;
            if (toOne6 == null || toOne6.getTarget() == null) {
                return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_account_error);
            }
            List<com.ledger.jz.detail.selector.e> list3 = detailEntity.multiAccounts;
            if (list3 == null) {
                ToOne<AccountEntity> toOne7 = detailEntity.account;
                if (toOne7 == null || toOne7.getTarget() == null) {
                    return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_account_error);
                }
                if (detailEntity.account.getTarget().id == detailEntity.account2.getTarget().id) {
                    return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_account_same_error);
                }
                if (detailEntity.account.getTarget().books != null && !detailEntity.account.getTarget().books.contains(Long.valueOf(detailEntity.accountBook.getTarget().id))) {
                    return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_account_book_error, detailEntity.account.getTarget().name, detailEntity.accountBook.getTarget().name);
                }
                if (detailEntity.t() && detailEntity.account.getTarget().type != 7) {
                    return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_account_borrow_error1);
                }
            } else {
                Iterator<com.ledger.jz.detail.selector.e> it = list3.iterator();
                while (it.hasNext()) {
                    if (it.next().f1486a.id == detailEntity.account2.getTarget().id) {
                        return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_account_same_error);
                    }
                }
                if (detailEntity.t()) {
                    Iterator<com.ledger.jz.detail.selector.e> it2 = detailEntity.multiAccounts.iterator();
                    while (it2.hasNext()) {
                        if (it2.next().f1486a.type != 7) {
                            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_account_borrow_error1);
                        }
                    }
                }
            }
            if (detailEntity.account2.getTarget().books != null && !detailEntity.account2.getTarget().books.contains(Long.valueOf(detailEntity.accountBook.getTarget().id))) {
                return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_account_book_error, detailEntity.account2.getTarget().name, detailEntity.accountBook.getTarget().name);
            }
            if (detailEntity.u() && detailEntity.account2.getTarget().type != 7) {
                return BaseApplication.f1092a.getString(com.ledger.jz.R.string.new_detail_tip_account_borrow_error2);
            }
        }
        if (!detailEntity.members.isEmpty()) {
            return null;
        }
        detailEntity.members.add(com.ledger.jz.core.db.h.o(detailEntity.accountBook.getTarget().id));
        return null;
    }

    public void copy() {
        this.mEditEntity = null;
        this.isEditMode = false;
        c value = getCommonModelLiveData().getValue();
        if (!AppConfigEntity.a("copy_save_time", false)) {
            value.c.setTime(new Date());
        }
        value.f1583l = null;
        getCommonModelLiveData().setValue(value);
    }

    public void delete() {
        DetailEntity detailEntity = this.mEditEntity;
        if (detailEntity != null) {
            com.ledger.jz.core.db.m.g(detailEntity, true);
        }
    }

    public j getAutoDeleter() {
        return this.mAutoDeleter;
    }

    public e getAutoParams() {
        return this.mAutoParams;
    }

    public MutableLiveData<c> getCommonModelLiveData() {
        if (this.mNewDetailCommonModelLiveData.getValue() == null) {
            c cVar = new c();
            AccountBookEntity accountBookEntity = this.mInitBook;
            if (accountBookEntity != null) {
                cVar.d = accountBookEntity;
            } else {
                cVar.d = com.ledger.jz.core.state.d.s().a();
            }
            Calendar calendar = Calendar.getInstance();
            cVar.c = calendar;
            Date date = this.mInitDate;
            if (date != null) {
                calendar.setTime(date);
            } else if (this.mForCycle && !this.mForInstallment) {
                cVar.c = com.ledger.jz.setting.cycle.m.p(calendar.getTime(), Boolean.TRUE);
            }
            CreditRepayModel creditRepayModel = this.mCreditRepayModel;
            if (creditRepayModel != null) {
                cVar.f1575a = Math.abs(creditRepayModel.f1540b);
            } else {
                VoiceResultModel voiceResultModel = this.mVoiceResultModel;
                cVar.f1575a = voiceResultModel == null ? 0.0d : voiceResultModel.f1990b;
            }
            double d = cVar.f1575a;
            cVar.f1579h = d;
            cVar.f1581j = d;
            cVar.f1582k = d;
            VoiceResultModel voiceResultModel2 = this.mVoiceResultModel;
            cVar.f1576b = voiceResultModel2 == null ? null : voiceResultModel2.f1989a;
            this.mNewDetailCommonModelLiveData.setValue(cVar);
        }
        return this.mNewDetailCommonModelLiveData;
    }

    public CreditRepayModel getCreditRepayModel() {
        return this.mCreditRepayModel;
    }

    public CycleDetailModel getCycleDetailModel() {
        return this.mCycleDetailModel;
    }

    public DetailEntity getEditEntity() {
        return this.mEditEntity;
    }

    public AccountEntity getInitAccountEntity() {
        return this.mInitAccountEntity;
    }

    public AccountEntity getInitAccountEntity2() {
        return this.mInitAccountEntity2;
    }

    public int getInitPageItem() {
        DetailEntity detailEntity = this.mEditEntity;
        if (detailEntity != null) {
            return Math.min(detailEntity.detailType, 3);
        }
        CreditRepayModel creditRepayModel = this.mCreditRepayModel;
        if (creditRepayModel != null) {
            int i10 = creditRepayModel.f1539a;
            if (i10 == 2) {
                return 2;
            }
            if (i10 == 7) {
                return 3;
            }
            if (i10 == 91) {
                return 1;
            }
            if (i10 == 90) {
                return 0;
            }
        }
        VoiceResultModel voiceResultModel = this.mVoiceResultModel;
        if (voiceResultModel != null) {
            return voiceResultModel.d;
        }
        AccountEntity accountEntity = this.mInitAccountEntity;
        if (accountEntity != null && accountEntity.type == 7) {
            return 3;
        }
        if (this.mInitPreIncome) {
            return 1;
        }
        if (this.mInitPreSpeeding || this.mInitBx) {
            return 0;
        }
        return com.ledger.jz.core.state.d.W;
    }

    public VoiceResultModel getVoiceResultModel() {
        return this.mVoiceResultModel;
    }

    public void initEntity(long j3, long j4, long j9) {
        if (j3 > 0) {
            DetailEntity detailEntity = (DetailEntity) com.ledger.jz.core.db.h.n(DetailEntity.class).d(j3);
            this.mEditEntity = detailEntity;
            if (this.mCopyMode && detailEntity != null) {
                detailEntity.refundCurrencyAmount = 0.0d;
                detailEntity.refundAmount = 0.0d;
                detailEntity.bxCurrencyAmount = 0.0d;
                detailEntity.bxAmount = 0.0d;
                detailEntity.C(detailEntity.currencyAmount, detailEntity.currency);
            }
            DetailEntity detailEntity2 = this.mEditEntity;
            if (detailEntity2 != null && detailEntity2.detailType == 4) {
                if (detailEntity2.itemType.getTarget() == null || !"余额变更".equals(this.mEditEntity.itemType.getTarget().name)) {
                    this.mEditEntity.itemType.setTarget(null);
                    this.mEditEntity.type.setTarget(null);
                } else {
                    DetailEntity detailEntity3 = this.mEditEntity;
                    detailEntity3.from = 7;
                    ItemTypeEntity itemTypeEntityS = q.s(detailEntity3.f().id, this.mEditEntity.account.getTarget(), this.mEditEntity.amount);
                    this.mEditEntity.itemType.setTarget(itemTypeEntityS);
                    this.mEditEntity.type.setTarget(itemTypeEntityS.type.getTarget());
                }
                DetailEntity detailEntity4 = this.mEditEntity;
                double d = detailEntity4.amount;
                if (d >= 0.0d) {
                    detailEntity4.detailType = 1;
                } else {
                    detailEntity4.amount = com.ledger.jz.core.util.d.A(-d);
                    this.mEditEntity.detailType = 0;
                }
            }
            initDetailCommonModel();
        }
        if (j4 > 0) {
            this.mInitAccountEntity = (AccountEntity) com.ledger.jz.core.db.h.n(AccountEntity.class).d(j4);
        }
        if (j9 > 0) {
            this.mInitAccountEntity2 = (AccountEntity) com.ledger.jz.core.db.h.n(AccountEntity.class).d(j9);
        }
    }

    public boolean isCopyMode() {
        return this.mCopyMode;
    }

    public boolean isEditMode() {
        return this.isEditMode;
    }

    public boolean isForCycle() {
        return this.mForCycle;
    }

    public boolean isForInstallment() {
        return this.mForInstallment;
    }

    public boolean isFromAuto() {
        return this.mFromAuto;
    }

    public boolean isInitBx() {
        return this.mInitBx;
    }

    public boolean isInitPreIncome() {
        return this.mInitPreIncome;
    }

    public boolean isInitPreSpeeding() {
        return this.mInitPreSpeeding;
    }

    public boolean isKeyboardCanClose() {
        return this.isKeyboardCanClose;
    }
    public void loadData() {
    }

    public void restart(DetailRestartConfig detailRestartConfig) {
        this.mEditEntity = null;
        this.isEditMode = false;
        c value = getCommonModelLiveData().getValue();
        if (detailRestartConfig.clearAmount) {
            value.f1575a = 0.0d;
            value.f1579h = 0.0d;
            value.f1581j = 0.0d;
            value.f1582k = 0.0d;
        }
        if (detailRestartConfig.clearImage) {
            value.f1577e = null;
        }
        if (detailRestartConfig.clearRemark) {
            value.f1576b = null;
        }
        if (detailRestartConfig.clearDate) {
            value.c = Calendar.getInstance();
        } else {
            value.c.add(14, 1);
        }
        if (detailRestartConfig.clearShop) {
            value.f1580i = null;
        }
        if (detailRestartConfig.clearTag) {
            value.f1578f = null;
        }
        getCommonModelLiveData().setValue(value);
    }

    public boolean save(DetailEntity detailEntity, double d, boolean z4, double d7) {
        c value = this.mNewDetailCommonModelLiveData.getValue();
        detailEntity.accountBook.setTarget(value.d);
        detailEntity.currencyAmount = value.a();
        detailEntity.currency = value.b();
        detailEntity.amount = value.f1575a;
        detailEntity.accountAmount = value.f1581j;
        detailEntity.accountAmount2 = value.f1582k;
        detailEntity.time = value.c.getTime();
        detailEntity.remark = o1.a.u(value.f1576b);
        detailEntity.tags.clear();
        detailEntity.location.setTarget(value.f1583l);
        if (k0.a.C(value.f1578f)) {
            detailEntity.tags.addAll(value.f1578f);
        }
        if (k0.a.B(value.f1577e)) {
            detailEntity.img = null;
        } else {
            detailEntity.img = DetailPhotoModel.b(value.f1577e);
        }
        if (DetailEntity.w(detailEntity.detailType)) {
            detailEntity.shop.setTarget(value.f1580i);
        } else {
            detailEntity.shop.setTarget(null);
        }
        String strVerifyDetailEntity = verifyDetailEntity(detailEntity);
        if (strVerifyDetailEntity != null) {
            Toaster.show((CharSequence) strVerifyDetailEntity);
            return false;
        }
        if (!this.mForCycle) {
            if (!this.isEditMode) {
                if (detailEntity.isPre) {
                    ConfigEntity configEntityS = com.ledger.jz.core.state.d.s();
                    int i10 = configEntityS.pc + 1;
                    configEntityS.pc = i10;
                    if (i10 <= s5.a.k()) {
                        com.ledger.jz.core.db.h.n(ConfigEntity.class).j(configEntityS);
                    }
                }
                if (detailEntity.currency > 0) {
                    ConfigEntity configEntityS2 = com.ledger.jz.core.state.d.s();
                    int i11 = configEntityS2.cc + 1;
                    configEntityS2.cc = i11;
                    if (i11 <= s5.a.m()) {
                        com.ledger.jz.core.db.h.n(ConfigEntity.class).j(configEntityS2);
                    }
                }
                if (detailEntity.detailType == 3 && detailEntity.borrowDate != null) {
                    ConfigEntity configEntityS3 = com.ledger.jz.core.state.d.s();
                    int i12 = configEntityS3.bdc + 1;
                    configEntityS3.bdc = i12;
                    if (i12 <= s5.a.q(5, -5)) {
                        com.ledger.jz.core.db.h.n(ConfigEntity.class).j(configEntityS3);
                    }
                }
            }
            com.ledger.jz.core.db.m.k(detailEntity, d, z4, d7, this.isEditMode);
            if (!this.isEditMode && detailEntity.isPre && !this.mInitPreSpeeding && !this.mInitPreIncome) {
                if (detailEntity.detailType == 0) {
                    Toaster.show(com.ledger.jz.R.string.pre_save_speeding);
                } else {
                    Toaster.show(com.ledger.jz.R.string.pre_save_income);
                }
            }
            if (isFromAuto()) {
                AutoService.p();
            }
        }
        return true;
    }
    public void setArguments(@NonNull Bundle bundle) {
        long j3;
        long j4 = 0L;
        long j9 = 0L;
        long j10;
        e eVar;
        if (bundle.getBoolean(AutoWidget.INIT_AUTO, false) && (eVar = e.f1586h) != null) {
            this.mFromAuto = true;
            this.mAutoParams = eVar;
            this.mEditEntity = eVar.d;
            e.f1586h = null;
            initDetailCommonModel();
        }
        long j11 = bundle.getLong("init", -1L);
        long j12 = bundle.getLong("init2", -1L);
        boolean z4 = bundle.getBoolean(DetailCreateStarter.INIT_FOR_CYCLE, false);
        this.mForCycle = z4;
        if (z4) {
            this.mForInstallment = bundle.getBoolean(DetailCreateStarter.INIT_FOR_INSTALLMENT, false);
            CycleDetailModel cycleDetailModel = (CycleDetailModel) bundle.getParcelable(DetailCreateStarter.INIT_FOR_CYCLE_DATA);
            this.mCycleDetailModel = cycleDetailModel;
            if (cycleDetailModel != null) {
                this.mEditEntity = cycleDetailModel.l();
                initDetailCommonModel();
            }
        }
        VoiceResultModel voiceResultModel = (VoiceResultModel) bundle.getParcelable("init3");
        this.mVoiceResultModel = voiceResultModel;
        if (voiceResultModel != null) {
            long j13 = voiceResultModel.f1991e;
            if (j13 != -1) {
                j12 = j13;
            }
            j3 = voiceResultModel.f1992f;
            Date date = voiceResultModel.g;
            if (date == null) {
                date = new Date();
            }
            this.mInitDate = date;
        } else {
            j3 = -1;
        }
        long j14 = bundle.getLong("init4", -1L);
        if (j14 > 0) {
            this.mInitDate = new Date(j14);
        }
        this.mInitPreIncome = bundle.getBoolean(DetailCreateStarter.INIT_PRE_INCOME, false);
        this.mInitPreSpeeding = bundle.getBoolean(DetailCreateStarter.INIT_PRE_SPEEDING, false);
        this.mInitBx = bundle.getBoolean(DetailCreateStarter.INIT_BX, false);
        this.mCopyMode = bundle.getBoolean(DetailCreateStarter.INIT_COPY, false);
        long j15 = bundle.getLong(DetailCreateStarter.INIT_BOOK, 0L);
        if (j15 > 0) {
            this.mInitBook = (AccountBookEntity) com.ledger.jz.core.db.h.n(AccountBookEntity.class).d(j15);
        }
        CreditRepayModel creditRepayModel = (CreditRepayModel) bundle.getParcelable(DetailCreateStarter.INIT_REPAY);
        this.mCreditRepayModel = creditRepayModel;
        if (creditRepayModel != null) {
            int i10 = creditRepayModel.f1539a;
            if (i10 != 2) {
                if (i10 != 7) {
                    j4 = creditRepayModel.c;
                } else if (creditRepayModel.f1540b > 0.0d) {
                    j4 = creditRepayModel.c;
                    j11 = j11;
                    j9 = -1;
                } else {
                    j10 = creditRepayModel.c;
                }
                initEntity(j11, j4, j9);
            }
            j10 = creditRepayModel.c;
            j4 = -1;
            j9 = j10;
            j11 = j11;
            initEntity(j11, j4, j9);
        }
        j4 = j12;
        j9 = j3;
        initEntity(j11, j4, j9);
    }

    public void useTemplate(TemplateEntity templateEntity) {
        da.e.b().e(new k3.j(templateEntity));
        c value = getCommonModelLiveData().getValue();
        if (value == null) {
            return;
        }
        value.g = com.ledger.jz.setting.currency.c.d(templateEntity.currency);
        double d = templateEntity.currencyAmount;
        if (d > 0.0d) {
            value.f1579h = d;
            value.d(templateEntity.account.getTarget() == null ? com.ledger.jz.core.state.d.s().a().currency : templateEntity.account.getTarget().currency, templateEntity.account2.getTarget() == null ? com.ledger.jz.core.state.d.s().a().currency : templateEntity.account2.getTarget().currency);
        }
        if (!TextUtils.isEmpty(templateEntity.remark)) {
            value.f1576b = templateEntity.remark;
        }
        if (k0.a.C(templateEntity.tags)) {
            value.f1578f = new ArrayList(templateEntity.tags);
        }
        value.f1580i = templateEntity.shop.getTarget();
        getCommonModelLiveData().setValue(value);
    }
}
