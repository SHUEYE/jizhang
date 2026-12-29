package com.ledger.jz.entity;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.ledger.jz.detail.vm.DetailCreateActivityViewModel;
import com.ledger.jz.setting.cycle.vm.CycleDetailModel;
import com.ledger.jz.setting.cycle.vm.InstallmentDetailViewModel;
import com.ledger.jz.setting.cycle.vm.InstallmentModel;
import com.ledger.jz.setting.cycle.vm.LegalWorkDayConfig;
import io.objectbox.annotation.Entity;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class CycleEntity {
    public static final int CUSTOM = 5;
    public static final int END_COUNT = 2;
    public static final int END_DATE = 1;
    public static final int END_NEVER = 0;
    public static final int EVERY_DAY = 0;
    public static final int EVERY_MONTH = 2;
    public static final int EVERY_MONTH_3 = 3;
    public static final int EVERY_WEEK = 1;
    public static final int EVERY_YEAR = 4;
    public static final int HANDLE_FEE_TYPE_AGE = 0;
    public static final int HANDLE_FEE_TYPE_FIRST = 1;
    public static final int RECENT_TYPE_END = 1;
    public static final int RECENT_TYPE_END_UP = 3;
    public static final int RECENT_TYPE_FIRST = 0;
    public static final int RECENT_TYPE_FIRST_UP = 2;
    public static final int TYPE_ALL = -1;
    public static final int TYPE_FAMILY = 3;
    public static final int TYPE_INSTALLMENT = 1;
    public static final int TYPE_NORMAL = 0;
    public static final int TYPE_REPAY = 2;
    public static final int WORK_DAY = 6;
    public static final int WORK_DAY_LEGAL = 7;
    public long accountId;
    public long bookId;
    public CustomData customList;
    public CycleDetailModel cycleDetailModel;
    public int cycleType;
    public String data;
    public DetailEntity detailEntity;
    public long endTime;
    public String errorMsg;
    public double handleFee;
    public int handleFeeType;
    public long id;
    public boolean isPause;
    public long nextCreateTime;
    public long order;
    public int recentType;
    public long startTime;
    public int num = 1;
    public int type = 2;
    public int endMode = 0;
    public int executeCount = 1;
    public int addCount = 0;
    public boolean error = false;
    public boolean disable = false;
    public boolean handleFeeInLimit = false;
    public boolean notIncludeSum = false;

    @Keep
    public static class CustomData implements Parcelable {
        public static final Parcelable.Creator<CustomData> CREATOR = new y();
        public ArrayList<CustomItem> list;

        public CustomData() {
        }

        public CustomData(Parcel parcel) {
            this.list = parcel.createTypedArrayList(CustomItem.CREATOR);
        }
        public int describeContents() {
            return 0;
        }

        public void readFromParcel(Parcel parcel) {
            this.list = parcel.createTypedArrayList(CustomItem.CREATOR);
        }
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeTypedList(this.list);
        }
    }

    @Keep
    public static class CustomItem implements Parcelable {
        public static final Parcelable.Creator<CustomItem> CREATOR = new z();
        public double amount;
        public double fee;
        public int index;

        public CustomItem() {
        }

        public CustomItem(Parcel parcel) {
            this.index = parcel.readInt();
            this.amount = parcel.readDouble();
            this.fee = parcel.readDouble();
        }
        public int describeContents() {
            return 0;
        }

        public void readFromParcel(Parcel parcel) {
            this.index = parcel.readInt();
            this.amount = parcel.readDouble();
            this.fee = parcel.readDouble();
        }
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.index);
            parcel.writeDouble(this.amount);
            parcel.writeDouble(this.fee);
        }
    }

    public CycleEntity() {
        Date date = new Date();
        this.id = date.getTime();
        long time = com.ledger.jz.setting.cycle.m.o(date).getTime();
        this.startTime = time;
        this.nextCreateTime = time;
        this.endTime = com.ledger.jz.setting.cycle.m.n(date).getTime();
        this.order = this.id;
    }

    public final void a(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(this.startTime);
        calendar.set(5, Math.min(calendar2.get(5), calendar.getActualMaximum(5)));
    }

    public final String b(Context context) {
        return f() ? context.getString(com.ledger.jz.R.string.cycle_installment_info, Integer.valueOf(this.addCount)) : context.getString(com.ledger.jz.R.string.cycle_info, Integer.valueOf(this.addCount));
    }

    public final double c() {
        j();
        ArrayList<InstallmentModel> arrayListGenInstallmentDetail = InstallmentDetailViewModel.genInstallmentDetail(this);
        double dL = 0.0d;
        if (arrayListGenInstallmentDetail != null) {
            for (int i10 = this.addCount; i10 < arrayListGenInstallmentDetail.size(); i10++) {
                InstallmentModel installmentModel = arrayListGenInstallmentDetail.get(i10);
                dL = this.handleFeeInLimit ? installmentModel.l() + installmentModel.k() + dL : installmentModel.k() + dL;
            }
        }
        return dL;
    }

    public final int d() {
        int i10 = this.type;
        if (i10 == 5) {
            return 7;
        }
        if (i10 == 6) {
            return 5;
        }
        if (i10 == 7) {
            return 6;
        }
        return i10;
    }

    public final void e(boolean z4) {
        if (z4) {
            this.nextCreateTime = this.startTime;
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (g(jCurrentTimeMillis)) {
                l();
            }
            return;
        }
        int i10 = this.type;
        if (i10 == 6) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.nextCreateTime);
            int i11 = calendar.get(7);
            if (i11 == 7 || i11 == 1) {
                l();
            }
        } else if (i10 == 7) {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(this.nextCreateTime);
            if (!LegalWorkDayConfig.a(calendar2)) {
                l();
            }
        }
        if (this.cycleType != 1 || this.addCount <= 0) {
            return;
        }
        for (int i12 = 0; i12 < this.addCount; i12++) {
            l();
        }
    }

    public final boolean f() {
        int i10 = this.cycleType;
        return i10 == 1 || i10 == 2;
    }

    public final boolean g(long j3) {
        if (j3 >= this.startTime && !i() && !this.error) {
            long j4 = this.nextCreateTime;
            if (j3 >= j4 && j4 >= this.startTime) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.cycleType == 2;
    }

    public final boolean i() {
        int i10 = this.endMode;
        if (i10 == 0) {
            return false;
        }
        if (i10 == 2) {
            return this.addCount >= this.executeCount;
        }
        return this.nextCreateTime > this.endTime;
    }

    public final void j() {
        CycleDetailModel cycleDetailModel = (CycleDetailModel) com.ledger.jz.utils.a.b(CycleDetailModel.class, this.data);
        this.cycleDetailModel = cycleDetailModel;
        if (cycleDetailModel != null) {
            this.detailEntity = cycleDetailModel.l();
        }
    }

    public final void k(CycleDetailModel cycleDetailModel) {
        this.detailEntity = cycleDetailModel.l();
        this.cycleDetailModel = cycleDetailModel;
        this.data = com.ledger.jz.utils.a.f(cycleDetailModel);
        this.customList = null;
    }

    public final void l() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(this.nextCreateTime);
        int i10 = this.type;
        if (i10 == 0) {
            calendar.add(5, 1);
        } else if (i10 == 1) {
            calendar.add(3, 1);
        } else if (i10 == 2) {
            calendar.add(2, 1);
            a(calendar);
        } else if (i10 == 3) {
            calendar.add(2, 3);
            a(calendar);
        } else if (i10 == 4) {
            calendar.add(1, 1);
            a(calendar);
        } else if (i10 == 6) {
            while (true) {
                calendar.add(5, 1);
                int i11 = calendar.get(7);
                if (i11 != 7 && i11 != 1) {
                    break;
                }
            }
        } else if (i10 != 7) {
            calendar.add(5, this.num);
        } else {
            do {
                calendar.add(5, 1);
            } while (!LegalWorkDayConfig.a(calendar));
        }
        this.nextCreateTime = calendar.getTimeInMillis();
    }

    public final boolean m() {
        this.error = false;
        this.errorMsg = null;
        DetailEntity detailEntity = this.detailEntity;
        if (detailEntity == null) {
            this.errorMsg = "明细解析失败";
            this.error = true;
        } else {
            String strVerifyDetailEntity = DetailCreateActivityViewModel.verifyDetailEntity(detailEntity);
            this.errorMsg = strVerifyDetailEntity;
            if (strVerifyDetailEntity != null) {
                this.errorMsg = "错误：" + this.errorMsg;
                this.error = true;
            }
        }
        return this.error;
    }
}
