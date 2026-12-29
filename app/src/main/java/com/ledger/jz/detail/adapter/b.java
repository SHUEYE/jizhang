package com.ledger.jz.detail.adapter;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.Html;
import android.text.TextUtils;
import android.widget.TextView;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.databinding.DetailListItemBinding;
import com.ledger.jz.detail.vm.DetailPhotoModel;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailLinkEntity;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.setting.type.vm.TypeManageViewModel;
import com.ledger.jz.widget.AmountTextView;
import com.google.android.material.checkbox.MaterialCheckBox;
import io.objectbox.relation.ToOne;
import java.util.Calendar;
import java.util.HashSet;
import o1.h;
import com.ledger.jz.core.util.j;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DetailListItemBinding f1298b;
    public boolean c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashSet f1299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1300f;

    public b(Context context, DetailListItemBinding detailListItemBinding, boolean z4) {
        this.f1297a = context;
        this.f1298b = detailListItemBinding;
        this.f1300f = z4;
        a(detailListItemBinding);
        detailListItemBinding.tvAccount.setMaxWidth(f1.b.m() / 2);
        AmountTextView amountTextView = detailListItemBinding.tvAmountRaw;
        amountTextView.setPaintFlags(amountTextView.getPaintFlags() | 16);
    }

    public static void a(DetailListItemBinding detailListItemBinding) {
        int iMin = Math.min((f1.b.m() - f1.b.j(BaseApplication.f1092a, 94.0f)) / 4, f1.b.j(BaseApplication.f1092a, 100.0f));
        j.n(iMin, detailListItemBinding.img1, iMin);
        j.n(iMin, detailListItemBinding.img2, iMin);
        j.n(iMin, detailListItemBinding.img3, iMin);
        j.n(iMin, detailListItemBinding.img4, iMin);
    }

    public final void b(boolean z4) {
        DetailListItemBinding detailListItemBinding = this.f1298b;
        if (z4) {
            detailListItemBinding.tvAccount.setVisibility(0);
        } else {
            detailListItemBinding.tvAccount.setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0321  */
    /* JADX WARN: Code duplicated, block: B:103:0x0327  */
    /* JADX WARN: Code duplicated, block: B:80:0x027c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x027e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0292  */
    /* JADX WARN: Code duplicated, block: B:83:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:85:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:86:0x02ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:89:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:91:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:99:0x0318  */
    public final void c(DetailEntity detailEntity, boolean z4, boolean z7, boolean z10) {
        String str;
        double dM = 0.0d;
        String strQ;
        ToOne<DetailLinkEntity> toOne;
        DetailPhotoModel detailPhotoModel;
        int i10 = 3;
        int i11 = 1;
        int i12 = 0;
        DetailListItemBinding detailListItemBinding = this.f1298b;
        if (!z10) {
            if (this.c) {
                detailListItemBinding.imgIcon.setVisibility(8);
                detailListItemBinding.ckb.setVisibility(0);
                MaterialCheckBox materialCheckBox = detailListItemBinding.ckb;
                HashSet hashSet = this.f1299e;
                materialCheckBox.setChecked(hashSet != null && hashSet.contains(detailEntity));
            } else {
                detailListItemBinding.imgIcon.setVisibility(0);
                detailListItemBinding.ckb.setVisibility(8);
                l3.b.i(detailEntity.itemType.getTarget(), detailListItemBinding.imgIcon, detailEntity.bx, detailEntity.isNotInclude);
            }
        }
        if (!com.ledger.jz.core.state.d.f9462r || detailEntity.v()) {
            detailListItemBinding.imgReconciliation.setVisibility(8);
        } else {
            detailListItemBinding.imgReconciliation.setVisibility(0);
        }
        if (com.ledger.jz.core.state.d.f9469z && TypeManageViewModel.hasBigType(detailEntity.detailType)) {
            str = detailEntity.type.getTarget().name + "-" + detailEntity.itemType.getTarget().name;
        } else {
            str = detailEntity.itemType.getTarget().name;
        }
        if (detailEntity.f().id != com.ledger.jz.core.state.d.s().a().id) {
            String str2 = detailEntity.f().name;
            if (str2.length() > 5) {
                str2 = str2.substring(0, 5) + "…";
            }
            str = "[" + str2 + "] " + str;
        }
        detailListItemBinding.tvName.setText(str);
        Context context = this.f1297a;
        if (z7 || z4) {
            double dH = detailEntity.memberSumAmount;
            if (dH == -1.0d) {
                dH = detailEntity.h() - detailEntity.m();
            }
            if (this.d) {
                detailListItemBinding.tvAmount.setText(com.ledger.jz.utils.b.c(detailEntity.currency, com.ledger.jz.core.state.d.v ? com.ledger.jz.utils.b.g(dH) : com.ledger.jz.utils.b.d(dH)));
            } else {
                detailListItemBinding.tvAmount.setText(com.ledger.jz.utils.b.c(detailEntity.currency, DetailEntity.p(dH, detailEntity.detailType)));
            }
            detailListItemBinding.tvAmount.setTextColor(DetailEntity.q(context, detailEntity.detailType, detailEntity.bx, detailEntity.isNotInclude));
        }
        double d = 0.0d;
        if (detailEntity.detailType == 0) {
            int i13 = detailEntity.bx;
            if (i13 == 2) {
                detailListItemBinding.tvBx.setVisibility(0);
                detailListItemBinding.tvBx.setText(com.ledger.jz.R.string.bx_finish);
                detailListItemBinding.tvBx.setTextColor(com.ledger.jz.core.util.c.g(context));
            } else if (i13 == 1) {
                detailListItemBinding.tvBx.setVisibility(0);
                double d7 = detailEntity.bxCurrencyAmount;
                if (d7 > 0.0d) {
                    detailListItemBinding.tvBx.setText(context.getString(com.ledger.jz.R.string.bx_finish_wait, com.ledger.jz.utils.b.c(detailEntity.currency, com.ledger.jz.utils.b.g(Math.max(0.0d, (detailEntity.currencyAmount - d7) - detailEntity.refundCurrencyAmount)))));
                    detailListItemBinding.tvBx.setTextColor(context.getColor(com.ledger.jz.R.color.bx_wait));
                } else {
                    detailListItemBinding.tvBx.setText(com.ledger.jz.R.string.bx_wait);
                    detailListItemBinding.tvBx.setTextColor(context.getColor(com.ledger.jz.R.color.bx_wait));
                }
            } else {
                detailListItemBinding.tvBx.setVisibility(8);
            }
            if (!com.ledger.jz.core.state.d.P && detailEntity.preferentialAmount > 0.0d) {
                dM = detailEntity.preferentialAmount;
                detailListItemBinding.tvPreferential.setVisibility(0);
                detailListItemBinding.tvPreferential.setText(context.getString(com.ledger.jz.R.string.detail_create_preferential_for_list, com.ledger.jz.utils.b.d(detailEntity.preferentialAmount)));
                if (com.ledger.jz.core.state.d.f9447e) {
                    detailListItemBinding.tvPreferential.setTextColor(context.getColor(com.ledger.jz.R.color.icon_type_green));
                    detailListItemBinding.tvPreferential.setBackgroundTintList(ColorStateList.valueOf(context.getColor(com.ledger.jz.R.color.icon_bg_green)));
                } else {
                    detailListItemBinding.tvPreferential.setTextColor(context.getColor(com.ledger.jz.R.color.icon_type_red));
                    detailListItemBinding.tvPreferential.setBackgroundTintList(ColorStateList.valueOf(context.getColor(com.ledger.jz.R.color.icon_bg_red)));
                }
            } else {
                dM = 0.0d;
                detailListItemBinding.tvPreferential.setVisibility(8);
            }
        } else {
            dM = 0.0d;
            detailListItemBinding.tvPreferential.setVisibility(8);
            detailListItemBinding.tvBx.setVisibility(8);
        }
        if (detailEntity.x() && detailEntity.refundAmount > 0.0d) {
            if (z4) {
                dM += detailEntity.m();
            }
            detailListItemBinding.tvRefund.setVisibility(0);
            detailListItemBinding.tvRefund.setText(context.getString(com.ledger.jz.R.string.detail_refund_amount_for_list, com.ledger.jz.utils.b.c(detailEntity.currency, com.ledger.jz.utils.b.g(detailEntity.m()))));
            detailListItemBinding.tvRefund.setTextColor(DetailEntity.q(context, 1, 0, false));
        } else {
            detailListItemBinding.tvRefund.setVisibility(8);
        }
        if (dM > 0.0d) {
            if (z4) {
                detailListItemBinding.tvAmountRaw.setText(com.ledger.jz.utils.b.d((detailEntity.h() + dM) - detailEntity.m()));
            } else {
                detailListItemBinding.tvAmountRaw.setText(com.ledger.jz.utils.b.d(detailEntity.h() + dM));
            }
        } else {
            detailListItemBinding.tvAmountRaw.setText("");
        }
        if (z4) {
            b(false);
        } else if (z7) {
            b(true);
            strQ = androidx.appcompat.app.f.q(new StringBuilder("["), detailEntity.f().name, "]");
            if (DetailEntity.w(detailEntity.detailType)) {
                StringBuilder sbW = androidx.appcompat.app.f.w(strQ, " ");
                sbW.append(detailEntity.e());
                strQ = sbW.toString();
            }
            detailListItemBinding.tvAccount.setText(strQ);
        } else {
            detailListItemBinding.tvAccount.setText(BaseApplication.f1092a.getString(com.ledger.jz.R.string.account_detail_item_balance, com.ledger.jz.utils.b.e(detailEntity.balanceAmount)));
        }
        toOne = detailEntity.link;
        if (toOne != null && toOne.getTarget() != null && detailEntity.link.getTarget().c()) {
            detailListItemBinding.imgLink.setVisibility(0);
        } else {
            detailListItemBinding.imgLink.setVisibility(8);
        }
        if (detailEntity.from == 3) {
            detailListItemBinding.imgCycle.setVisibility(0);
        } else {
            detailListItemBinding.imgCycle.setVisibility(8);
        }
        detailPhotoModel = detailEntity.photo;
        if (detailPhotoModel == null || !k0.a.C(detailPhotoModel.f1543s)) {
            detailListItemBinding.layoutImage.setVisibility(8);
            detailListItemBinding.imgMask.setVisibility(8);
            return;
        }
        if (!com.ledger.jz.core.state.d.f9467x) {
            detailListItemBinding.layoutImage.setVisibility(8);
            detailListItemBinding.imgMask.setVisibility(0);
            return;
        }
        detailListItemBinding.imgMask.setVisibility(8);
        detailListItemBinding.layoutImage.setVisibility(0);
        com.ledger.jz.utils.b.r(context, detailEntity.photo.f1543s.get(0), detailListItemBinding.img1);
        detailListItemBinding.imgCard1.setOnClickListener(new a(this, detailEntity, i12));
        int size = detailEntity.photo.f1543s.size();
        if (size == 1) {
            detailListItemBinding.imgCard2.setVisibility(8);
            detailListItemBinding.imgCard3.setVisibility(8);
            detailListItemBinding.imgCard4.setVisibility(8);
            detailListItemBinding.imgCard2.setOnClickListener(null);
            detailListItemBinding.imgCard3.setOnClickListener(null);
            detailListItemBinding.imgCard4.setOnClickListener(null);
            return;
        }
        if (size == 2) {
            detailListItemBinding.imgCard2.setVisibility(0);
            detailListItemBinding.imgCard3.setVisibility(8);
            detailListItemBinding.imgCard4.setVisibility(8);
            com.ledger.jz.utils.b.r(context, detailEntity.photo.f1543s.get(1), detailListItemBinding.img2);
            detailListItemBinding.imgCard2.setOnClickListener(new a(this, detailEntity, i11));
            detailListItemBinding.imgCard3.setOnClickListener(null);
            detailListItemBinding.imgCard4.setOnClickListener(null);
            return;
        }
        if (size == 3) {
            detailListItemBinding.imgCard2.setVisibility(0);
            detailListItemBinding.imgCard3.setVisibility(0);
            detailListItemBinding.imgCard4.setVisibility(8);
            com.ledger.jz.utils.b.r(context, detailEntity.photo.f1543s.get(1), detailListItemBinding.img2);
            com.ledger.jz.utils.b.r(context, detailEntity.photo.f1543s.get(2), detailListItemBinding.img3);
            detailListItemBinding.imgCard2.setOnClickListener(new a(this, detailEntity, 2));
            detailListItemBinding.imgCard3.setOnClickListener(new a(this, detailEntity, i10));
            detailListItemBinding.imgCard4.setOnClickListener(null);
            return;
        }
        detailListItemBinding.imgCard2.setVisibility(0);
        detailListItemBinding.imgCard3.setVisibility(0);
        detailListItemBinding.imgCard4.setVisibility(0);
        com.ledger.jz.utils.b.r(context, detailEntity.photo.f1543s.get(1), detailListItemBinding.img2);
        com.ledger.jz.utils.b.r(context, detailEntity.photo.f1543s.get(2), detailListItemBinding.img3);
        com.ledger.jz.utils.b.r(context, detailEntity.photo.f1543s.get(3), detailListItemBinding.img4);
        detailListItemBinding.imgCard2.setOnClickListener(new a(this, detailEntity, 4));
        detailListItemBinding.imgCard3.setOnClickListener(new a(this, detailEntity, 5));
        detailListItemBinding.imgCard4.setOnClickListener(new a(this, detailEntity, 6));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a7  */
    public final void d(DetailEntity detailEntity, boolean z4, boolean z7) {
        boolean z10;
        boolean z11;
        int i10;
        String strE;
        String strH;
        String string;
        String strE2;
        String strN;
        String string2;
        int i11;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        boolean z12 = com.ledger.jz.core.state.d.J;
        boolean z13 = this.f1300f;
        if (z12) {
            sb.append(h.h(detailEntity.time.getTime(), false, !z4, z13));
            sb.append(" ");
        } else if (z4) {
            String strN2 = h.n(detailEntity.time.getTime());
            sb.append(h.h(detailEntity.time.getTime(), false, false, z13));
            sb.append(" ");
            sb.append(strN2);
            sb.append(" ");
        } else {
            sb.append(h.n(detailEntity.time.getTime()));
            sb.append(" ");
        }
        String strH2 = null;
        if (!com.ledger.jz.core.state.d.f9468y || com.ledger.jz.core.state.d.K) {
            z10 = false;
        } else {
            if (k0.a.C(detailEntity.members) && ((i11 = detailEntity.detailType) == 0 || i11 == 1)) {
                StringBuilder sb3 = new StringBuilder();
                int size = detailEntity.members.size();
                for (int i12 = 0; i12 < size; i12++) {
                    if (i12 > 0) {
                        sb3.append(" · ");
                    }
                    sb3.append(detailEntity.members.get(i12).name);
                }
                string2 = sb3.toString();
            } else {
                string2 = null;
            }
            if (string2 != null) {
                sb.append(string2);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (com.ledger.jz.core.state.d.f9466w && !com.ledger.jz.core.state.d.L && (strN = detailEntity.n()) != null) {
            if (z10) {
                sb.append(" · ");
            } else {
                z10 = true;
            }
            sb.append(strN);
        }
        if (com.ledger.jz.core.state.d.f9461q && !z7 && !DetailEntity.w(detailEntity.detailType) && (strE2 = detailEntity.e()) != null) {
            if (z10) {
                sb.append(" · ");
            } else {
                z10 = true;
            }
            sb.append(strE2);
        }
        boolean z14 = com.ledger.jz.core.state.d.f9463s;
        DetailListItemBinding detailListItemBinding = this.f1298b;
        if (!z14 || TextUtils.isEmpty(detailEntity.remark)) {
            detailListItemBinding.tvRemark.setVisibility(8);
        } else if (com.ledger.jz.core.state.d.f9464t) {
            detailListItemBinding.tvRemark.setVisibility(0);
            TextView textView = detailListItemBinding.tvRemark;
            String str = detailEntity.remark;
            textView.setText(str != null ? str.replace("\n", " ") : "");
        } else {
            detailListItemBinding.tvRemark.setVisibility(8);
            if (z10) {
                sb.append(" · ");
            }
            String str2 = detailEntity.remark;
            sb.append(str2 != null ? str2.replace("\n", " ") : "");
        }
        detailListItemBinding.tvDate.setText(sb.toString());
        int i13 = detailEntity.detailType;
        Context context = this.f1297a;
        if (i13 != 3 || detailEntity.borrowDate == null || detailEntity.itemType.getTarget().g()) {
            z11 = false;
        } else {
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            if (detailEntity.borrowDate.getTime() >= calendar.getTimeInMillis()) {
                calendar.setTime(detailEntity.borrowDate);
                strH = h.q(calendar);
            } else {
                strH = h.h(detailEntity.borrowDate.getTime(), false, false, false);
            }
            if ("借出".equals(detailEntity.itemType.getTarget().name)) {
                StringBuilder sbV = androidx.appcompat.app.f.v(strH);
                sbV.append(context.getString(com.ledger.jz.R.string.detail_create_borrow_date_collect2));
                string = sbV.toString();
            } else {
                StringBuilder sbV2 = androidx.appcompat.app.f.v(strH);
                sbV2.append(context.getString(com.ledger.jz.R.string.detail_create_borrow_date_repay2));
                string = sbV2.toString();
            }
            sb2.append(string);
            z11 = true;
        }
        if (com.ledger.jz.core.state.d.f9465u && !com.ledger.jz.core.state.d.M) {
            strH2 = TagEntity.h(context, detailEntity.tags);
        }
        if (!TextUtils.isEmpty(strH2)) {
            if (z11) {
                sb2.append(" ");
            }
            sb2.append(strH2);
        }
        String string3 = sb2.toString();
        if (TextUtils.isEmpty(string3)) {
            detailListItemBinding.tvTag.setVisibility(8);
        } else {
            detailListItemBinding.tvTag.setVisibility(0);
            detailListItemBinding.tvTag.setText(Html.fromHtml(string3));
        }
        if (!z7) {
            b(true);
        } else if (!com.ledger.jz.core.state.d.f9461q || (strE = detailEntity.e()) == null) {
            b(false);
        } else {
            b(true);
            detailListItemBinding.tvAccount.setText(strE);
        }
        if (!detailEntity.isNotInclude && !detailEntity.isReimbursement) {
            detailListItemBinding.tvInclude.setVisibility(8);
            return;
        }
        detailListItemBinding.tvInclude.setVisibility(0);
        TextView textView2 = detailListItemBinding.tvInclude;
        boolean z15 = detailEntity.isNotInclude;
        boolean z16 = detailEntity.isReimbursement;
        if (z16 && z15) {
            i10 = com.ledger.jz.R.string.detail_not_include_all;
        } else if (z15) {
            i10 = com.ledger.jz.R.string.detail_not_include_speeding;
        } else {
            i10 = z16 ? com.ledger.jz.R.string.budget_not_include : com.ledger.jz.R.string.detail_include_all;
        }
        textView2.setText(i10);
    }
}
