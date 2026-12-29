// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.ledger.jz.detail.vm;

import android.os.Parcel;
import android.os.Parcelable;
import com.ledger.jz.detail.search.vm.DetailFilterModel;
import com.ledger.jz.detail.search.vm.RefundParams;
import com.ledger.jz.entity.ChartSummaryEntity;
import com.ledger.jz.entity.CycleEntity;
import com.ledger.jz.entity.MemberAmountEntity$Item;
import com.ledger.jz.main.home.VoiceResultModel;
import com.ledger.jz.setting.bx.vm.BxParams;
import com.ledger.jz.setting.cycle.vm.CycleDetailModel;
import com.ledger.jz.setting.cycle.vm.InstallmentModel;

import com.google.android.material.internal.ParcelableSparseBooleanArray;
import com.google.android.material.internal.ParcelableSparseIntArray;
import com.rd.draw.data.PositionSavedState;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1573a;

    /* JADX DEBUG: Marked for inline */
    
    public /* synthetic */ a(int i10) {
        this.f1573a = i10;
    }
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f1573a) {
            case 0:
                CreditRepayModel creditRepayModel = new CreditRepayModel();
                creditRepayModel.f1539a = parcel.readInt();
                creditRepayModel.f1540b = parcel.readDouble();
                creditRepayModel.c = parcel.readLong();
                return creditRepayModel;
            case 1:
                DetailPhotoAutoDeleter$Item detailPhotoAutoDeleter$Item = new DetailPhotoAutoDeleter$Item();
                detailPhotoAutoDeleter$Item.f1541a = parcel.readString();
                detailPhotoAutoDeleter$Item.f1542b = parcel.readString();
                return detailPhotoAutoDeleter$Item;
            case 2:
                DetailQueryModel detailQueryModel = new DetailQueryModel();
                detailQueryModel.f1545b = com.ledger.jz.R.string.detail_empty_tip;
                detailQueryModel.c = true;
                detailQueryModel.d = true;
                detailQueryModel.f1546e = true;
                detailQueryModel.f1547f = true;
                detailQueryModel.g = true;
                detailQueryModel.f1551k = -1L;
                detailQueryModel.f1552l = null;
                detailQueryModel.f1553m = -1L;
                detailQueryModel.f1554n = -1;
                detailQueryModel.f1555o = null;
                detailQueryModel.f1556p = -1L;
                detailQueryModel.f1557q = null;
                detailQueryModel.f1558r = -1L;
                detailQueryModel.f1559s = null;
                detailQueryModel.f1560t = -1L;
                detailQueryModel.f1561u = null;
                detailQueryModel.v = -1L;
                detailQueryModel.f1562w = null;
                detailQueryModel.f1563x = -1;
                detailQueryModel.f1564y = false;
                detailQueryModel.f1565z = true;
                detailQueryModel.A = false;
                detailQueryModel.B = false;
                detailQueryModel.C = -1L;
                detailQueryModel.D = -1L;
                detailQueryModel.E = -1L;
                detailQueryModel.F = false;
                detailQueryModel.G = false;
                detailQueryModel.H = null;
                detailQueryModel.f1544a = parcel.readString();
                detailQueryModel.f1545b = parcel.readInt();
                detailQueryModel.c = parcel.readByte() != 0;
                detailQueryModel.d = parcel.readByte() != 0;
                detailQueryModel.f1546e = parcel.readByte() != 0;
                detailQueryModel.f1547f = parcel.readByte() != 0;
                detailQueryModel.g = parcel.readByte() != 0;
                long j3 = parcel.readLong();
                detailQueryModel.f1548h = j3 == -1 ? null : new Date(j3);
                long j4 = parcel.readLong();
                detailQueryModel.f1549i = j4 != -1 ? new Date(j4) : null;
                detailQueryModel.f1550j = parcel.readByte() != 0;
                detailQueryModel.f1551k = parcel.readLong();
                detailQueryModel.f1552l = parcel.createLongArray();
                detailQueryModel.f1553m = parcel.readLong();
                detailQueryModel.f1554n = parcel.readInt();
                detailQueryModel.f1555o = parcel.createIntArray();
                detailQueryModel.f1556p = parcel.readLong();
                detailQueryModel.f1557q = parcel.createLongArray();
                detailQueryModel.f1558r = parcel.readLong();
                detailQueryModel.f1559s = parcel.createLongArray();
                detailQueryModel.f1560t = parcel.readLong();
                detailQueryModel.f1561u = parcel.createLongArray();
                detailQueryModel.v = parcel.readLong();
                detailQueryModel.f1562w = parcel.createLongArray();
                detailQueryModel.f1563x = parcel.readInt();
                detailQueryModel.f1564y = parcel.readByte() != 0;
                detailQueryModel.f1565z = parcel.readByte() != 0;
                detailQueryModel.A = parcel.readByte() != 0;
                detailQueryModel.B = parcel.readByte() != 0;
                detailQueryModel.C = parcel.readLong();
                detailQueryModel.D = parcel.readLong();
                detailQueryModel.E = parcel.readLong();
                detailQueryModel.F = parcel.readByte() != 0;
                detailQueryModel.G = parcel.readByte() != 0;
                detailQueryModel.H = (DetailFilterModel) parcel.readParcelable(DetailFilterModel.class.getClassLoader());
                return detailQueryModel;
            case 3:
                DetailRefundModel detailRefundModel = new DetailRefundModel();
                detailRefundModel.f1570h = 0.0d;
                detailRefundModel.f1566a = parcel.readDouble();
                detailRefundModel.f1567b = parcel.readDouble();
                detailRefundModel.c = parcel.readLong();
                detailRefundModel.d = parcel.readLong();
                detailRefundModel.f1568e = parcel.readString();
                detailRefundModel.f1569f = parcel.readInt();
                detailRefundModel.f1570h = parcel.readDouble();
                detailRefundModel.f1571i = parcel.readDouble();
                detailRefundModel.f1572j = parcel.readDouble();
                return detailRefundModel;
            case 4:
                return new ChartSummaryEntity(parcel);
            case 5:
                return new MemberAmountEntity$Item(parcel);
            case 6:
                VoiceResultModel voiceResultModel = new VoiceResultModel();
                voiceResultModel.f1989a = parcel.readString();
                voiceResultModel.f1990b = parcel.readDouble();
                voiceResultModel.c = parcel.readLong();
                voiceResultModel.d = parcel.readInt();
                voiceResultModel.f1991e = parcel.readLong();
                voiceResultModel.f1992f = parcel.readLong();
                long j9 = parcel.readLong();
                voiceResultModel.g = j9 != -1 ? new Date(j9) : new Date();
                return voiceResultModel;
            case 7:
                CycleDetailModel cycleDetailModel = new CycleDetailModel();
                cycleDetailModel.f2201h = 0;
                cycleDetailModel.f2208o = true;
                cycleDetailModel.f2197a = parcel.readString();
                cycleDetailModel.f2198b = parcel.readInt();
                cycleDetailModel.c = (Long) parcel.readValue(Long.class.getClassLoader());
                cycleDetailModel.d = (Long) parcel.readValue(Long.class.getClassLoader());
                cycleDetailModel.f2199e = (Long) parcel.readValue(Long.class.getClassLoader());
                cycleDetailModel.f2200f = (Long) parcel.readValue(Long.class.getClassLoader());
                cycleDetailModel.g = parcel.readDouble();
                cycleDetailModel.f2201h = parcel.readInt();
                cycleDetailModel.f2202i = parcel.readByte() != 0;
                cycleDetailModel.f2203j = parcel.readInt();
                cycleDetailModel.f2204k = parcel.createLongArray();
                cycleDetailModel.f2205l = parcel.readString();
                cycleDetailModel.f2206m = (Long) parcel.readValue(Long.class.getClassLoader());
                cycleDetailModel.f2207n = parcel.readDouble();
                cycleDetailModel.f2208o = parcel.readByte() != 0;
                cycleDetailModel.f2209p = parcel.createLongArray();
                cycleDetailModel.img = parcel.readString();
                cycleDetailModel.f2210q = parcel.readDouble();
                cycleDetailModel.f2211r = parcel.readDouble();
                cycleDetailModel.f2212s = parcel.readByte() != 0;
                cycleDetailModel.f2213t = parcel.readByte() != 0;
                cycleDetailModel.f2214u = (Long) parcel.readValue(Long.class.getClassLoader());
                cycleDetailModel.v = parcel.readDouble();
                cycleDetailModel.f2215w = parcel.readString();
                cycleDetailModel.f2216x = parcel.readDouble();
                cycleDetailModel.f2217y = parcel.readDouble();
                return cycleDetailModel;
            case 8:
                InstallmentModel installmentModel = new InstallmentModel();
                long j10 = parcel.readLong();
                installmentModel.f2218a = j10 != -1 ? new Date(j10) : null;
                installmentModel.f2219b = parcel.readDouble();
                installmentModel.c = parcel.readDouble();
                installmentModel.d = parcel.readInt();
                installmentModel.f2220e = (CycleEntity.CustomItem) parcel.readParcelable(CycleEntity.CustomItem.class.getClassLoader());
                return installmentModel;
            case 9:
                return null;
            case 10:
                int i10 = parcel.readInt();
                ParcelableSparseBooleanArray parcelableSparseBooleanArray = new ParcelableSparseBooleanArray(i10);
                int[] iArr = new int[i10];
                boolean[] zArr = new boolean[i10];
                parcel.readIntArray(iArr);
                parcel.readBooleanArray(zArr);
                for (int i11 = 0; i11 < i10; i11++) {
                    parcelableSparseBooleanArray.put(iArr[i11], zArr[i11]);
                }
                return parcelableSparseBooleanArray;
            case 11:
                int i12 = parcel.readInt();
                ParcelableSparseIntArray parcelableSparseIntArray = new ParcelableSparseIntArray(i12);
                int[] iArr2 = new int[i12];
                int[] iArr3 = new int[i12];
                parcel.readIntArray(iArr2);
                parcel.readIntArray(iArr3);
                for (int i13 = 0; i13 < i12; i13++) {
                    parcelableSparseIntArray.put(iArr2[i13], iArr3[i13]);
                }
                return parcelableSparseIntArray;
            case 12:
                BxParams bxParams = new BxParams();
                bxParams.f2142a = parcel.readDouble();
                bxParams.f2143b = parcel.readLong();
                long j11 = parcel.readLong();
                bxParams.c = j11 != -1 ? new Date(j11) : null;
                bxParams.d = parcel.readLong();
                bxParams.f2144e = parcel.readInt();
                return bxParams;
            case 13:
                DetailFilterModel detailFilterModel = new DetailFilterModel();
                detailFilterModel.c = -1.0d;
                detailFilterModel.d = -1.0d;
                detailFilterModel.f1458f = new long[]{com.ledger.jz.core.state.d.s().a().id};
                detailFilterModel.f1470s = -1;
                detailFilterModel.f1471t = new int[]{1};
                long j12 = parcel.readLong();
                detailFilterModel.f1455a = j12 == -1 ? null : new Date(j12);
                long j13 = parcel.readLong();
                detailFilterModel.f1456b = j13 != -1 ? new Date(j13) : null;
                detailFilterModel.c = parcel.readDouble();
                detailFilterModel.d = parcel.readDouble();
                detailFilterModel.f1457e = parcel.readString();
                detailFilterModel.f1458f = parcel.createLongArray();
                detailFilterModel.g = parcel.createIntArray();
                detailFilterModel.f1459h = parcel.createLongArray();
                detailFilterModel.f1460i = parcel.createLongArray();
                detailFilterModel.f1461j = parcel.createLongArray();
                detailFilterModel.f1462k = parcel.createLongArray();
                detailFilterModel.f1463l = parcel.createLongArray();
                detailFilterModel.f1464m = parcel.createIntArray();
                detailFilterModel.f1465n = parcel.createIntArray();
                detailFilterModel.f1466o = parcel.readByte() != 0;
                detailFilterModel.f1467p = parcel.readByte() != 0;
                detailFilterModel.f1468q = parcel.createIntArray();
                detailFilterModel.f1469r = parcel.readByte() != 0;
                detailFilterModel.f1470s = parcel.readInt();
                detailFilterModel.f1471t = parcel.createIntArray();
                detailFilterModel.f1472u = parcel.createIntArray();
                detailFilterModel.v = parcel.readString();
                detailFilterModel.f1473w = parcel.readString();
                detailFilterModel.f1474x = parcel.readByte() != 0;
                return detailFilterModel;
            case 14:
                RefundParams refundParams = new RefundParams();
                refundParams.f1475a = parcel.readLong();
                refundParams.f1476b = parcel.readDouble();
                long j14 = parcel.readLong();
                refundParams.c = j14 != -1 ? new Date(j14) : null;
                refundParams.d = parcel.readString();
                refundParams.f1477e = parcel.readLong();
                return refundParams;
            
            case 16:
                return new PositionSavedState(parcel);
            case 17:
                return null;
            case 18:
                return null;
            case 19:
                return null;
            default:
                return null;
        }
    }
    public final Object[] newArray(int i10) {
        switch (this.f1573a) {
            case 0:
                return new CreditRepayModel[i10];
            case 1:
                return new DetailPhotoAutoDeleter$Item[i10];
            case 2:
                return new DetailQueryModel[i10];
            case 3:
                return new DetailRefundModel[i10];
            case 4:
                return new ChartSummaryEntity[i10];
            case 5:
                return new MemberAmountEntity$Item[i10];
            case 6:
                return new VoiceResultModel[i10];
            case 7:
                return new CycleDetailModel[i10];
            case 8:
                return new InstallmentModel[i10];
            case 9:
                return new Object[i10];
            case 10:
                return new ParcelableSparseBooleanArray[i10];
            case 11:
                return new ParcelableSparseIntArray[i10];
            case 12:
                return new BxParams[i10];
            case 13:
                return new DetailFilterModel[i10];
            case 14:
                return new RefundParams[i10];
            
            case 16:
                return new PositionSavedState[i10];
            case 17:
                return new Object[i10];
            case 18:
                return new Object[i10];
            case 19:
                return new Object[i10];
            default:
                return new Object[i10];
        }
    }
}
