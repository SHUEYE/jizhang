package com.ledger.jz.setting;

import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.databinding.SettingDetailStyleActivityBinding;
import com.ledger.jz.entity.DetailEntity;

/* JADX INFO: loaded from: classes3.dex */
public class DetailStyleSettingActivity extends XxActivity<BaseViewModel> {
    public SettingDetailStyleActivityBinding mBinding;

    public void setAccountVisibility(boolean z4) {
        if (z4) {
            this.mBinding.layout.tvAccount.setVisibility(0);
        } else {
            this.mBinding.layout.tvAccount.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateView() {
        boolean z4;
        if (com.ledger.jz.core.state.d.f9462r) {
            this.mBinding.layout.imgReconciliation.setVisibility(0);
        } else {
            this.mBinding.layout.imgReconciliation.setVisibility(8);
        }
        if (com.ledger.jz.core.state.d.v) {
            this.mBinding.layout.tvAmount.setText(com.ledger.jz.utils.b.g(1000.0d));
        } else {
            this.mBinding.layout.tvAmount.setText(com.ledger.jz.utils.b.d(1000.0d));
        }
        if (this.mBinding.switchItemShowType.c.isChecked()) {
            this.mBinding.layout.tvName.setText("餐饮-午餐");
        } else {
            this.mBinding.layout.tvName.setText("午餐");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(o1.h.h(System.currentTimeMillis(), false, false, false));
        sb.append(" ");
        if (!com.ledger.jz.core.state.d.J) {
            sb.append("12:00 ");
        }
        if (!com.ledger.jz.core.state.d.f9468y || com.ledger.jz.core.state.d.K) {
            z4 = false;
        } else {
            sb.append("自己");
            z4 = true;
        }
        if (com.ledger.jz.core.state.d.f9466w && !com.ledger.jz.core.state.d.L) {
            if (z4) {
                sb.append(" · ");
            } else {
                z4 = true;
            }
            sb.append("商家");
        }
        if (com.ledger.jz.core.state.d.f9463s && !com.ledger.jz.core.state.d.f9464t) {
            if (z4) {
                sb.append(" · ");
            }
            sb.append("这是一条示例备注");
        }
        this.mBinding.layout.tvDate.setText(sb.toString());
        if (com.ledger.jz.core.state.d.f9463s && com.ledger.jz.core.state.d.f9464t) {
            this.mBinding.layout.tvRemark.setText("这是一条示例备注");
            this.mBinding.layout.tvRemark.setVisibility(0);
        } else {
            this.mBinding.layout.tvRemark.setVisibility(8);
        }
        StringBuilder sb2 = new StringBuilder();
        if (com.ledger.jz.core.state.d.f9465u && !com.ledger.jz.core.state.d.M) {
            sb2.append((CharSequence) Html.fromHtml("<font color='" + com.ledger.jz.core.util.c.c(f6.e.b(this, R.attr.colorPrimary, ViewCompat.MEASURED_STATE_MASK)) + "'>#标签1 #标签2</font>"));
        }
        String string = sb2.toString();
        if (TextUtils.isEmpty(string)) {
            this.mBinding.layout.tvTag.setVisibility(8);
        } else {
            this.mBinding.layout.tvTag.setVisibility(0);
            this.mBinding.layout.tvTag.setText(Html.fromHtml(string));
        }
        if (com.ledger.jz.core.state.d.f9461q) {
            setAccountVisibility(true);
            this.mBinding.layout.tvAccount.setText("微信钱包");
        } else {
            setAccountVisibility(false);
        }
        if (!com.ledger.jz.core.state.d.f9467x) {
            this.mBinding.layout.layoutImage.setVisibility(8);
            this.mBinding.layout.imgMask.setVisibility(0);
            return;
        }
        this.mBinding.layout.layoutImage.setVisibility(0);
        this.mBinding.layout.img1.setVisibility(0);
        this.mBinding.layout.img2.setVisibility(8);
        this.mBinding.layout.img3.setVisibility(8);
        this.mBinding.layout.img4.setVisibility(8);
        this.mBinding.layout.imgMask.setVisibility(8);
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public void initContentView() {
        SettingDetailStyleActivityBinding settingDetailStyleActivityBindingInflate = SettingDetailStyleActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingDetailStyleActivityBindingInflate;
        setContentView(settingDetailStyleActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(0, this.mBinding.scrollView);
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.layout.tvAmount.setTextColor(DetailEntity.q(this, 0, 0, false));
        ImageView imageView = this.mBinding.layout.imgIcon;
        if (!TextUtils.isEmpty("午餐")) {
            if (l3.b.f("午餐")) {
                imageView.setBackground(null);
                imageView.setPadding(0, 0, 0, 0);
                com.ledger.jz.utils.b.o("午餐", imageView, com.ledger.jz.core.state.d.f0);
            } else {
                com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
                int dimensionPixelOffset = imageView.getContext().getResources().getDimensionPixelOffset(com.ledger.jz.R.dimen.icon_padding);
                imageView.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
                imageView.setImageDrawable(com.ledger.jz.core.util.j.a(imageView.getContext(), ((Integer) l3.b.b().get("午餐")).intValue(), l3.b.d(imageView.getContext(), 0, 0, false, 0)));
                imageView.setBackground(com.ledger.jz.core.util.j.a(imageView.getContext(), com.ledger.jz.R.drawable.bg_circle, l3.b.c(imageView.getContext(), 0, 0, false, 0)));
            }
        }
        this.mBinding.switchItemShowRec.setChecked(com.ledger.jz.core.state.d.f9462r);
        this.mBinding.switchItemShowRec.setOnCheckedChangeListener(new g0(this, 1));
        this.mBinding.switchItemShowAccount.setChecked(com.ledger.jz.core.state.d.f9461q);
        this.mBinding.switchItemShowAccount.setOnCheckedChangeListener(new g0(this, 2));
        this.mBinding.switchItemShowRemark.setChecked(com.ledger.jz.core.state.d.f9463s);
        this.mBinding.switchItemShowRemark.setOnCheckedChangeListener(new g0(this, 3));
        this.mBinding.switchItemRemarkSingle.setChecked(com.ledger.jz.core.state.d.f9464t);
        this.mBinding.switchItemRemarkSingle.setOnCheckedChangeListener(new g0(this, 4));
        this.mBinding.switchItemShowTag.setChecked(com.ledger.jz.core.state.d.f9465u);
        this.mBinding.switchItemShowTag.setOnCheckedChangeListener(new g0(this, 5));
        this.mBinding.switchItemShowMicrometer.setChecked(com.ledger.jz.core.state.d.v);
        this.mBinding.switchItemShowMicrometer.setOnCheckedChangeListener(new g0(this, 6));
        this.mBinding.switchItemShowType.setChecked(com.ledger.jz.core.state.d.f9469z);
        this.mBinding.switchItemShowType.setOnCheckedChangeListener(new g0(this, 7));
        this.mBinding.switchItemShowMember.setChecked(com.ledger.jz.core.state.d.f9468y);
        this.mBinding.switchItemShowMember.setOnCheckedChangeListener(new g0(this, 8));
        this.mBinding.switchItemShowShop.setChecked(com.ledger.jz.core.state.d.f9466w);
        this.mBinding.switchItemShowShop.setOnCheckedChangeListener(new g0(this, 9));
        com.ledger.jz.detail.adapter.b.a(this.mBinding.layout);
        q1.a aVarA = q1.b.a();
        aVarA.f8636e = f6.e.b(this, a6.c.colorOnSecondaryContainer, ViewCompat.MEASURED_STATE_MASK);
        aVarA.f8637f = f1.b.j(BaseApplication.f1092a, 12.0f);
        this.mBinding.layout.img1.setImageDrawable(aVarA.a(f6.e.b(this, a6.c.colorSecondaryContainer, ViewCompat.MEASURED_STATE_MASK), "示例图片"));
        this.mBinding.layout.img1.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.mBinding.switchItemShowImage.setChecked(com.ledger.jz.core.state.d.f9467x);
        this.mBinding.switchItemShowImage.setOnCheckedChangeListener(new g0(this, 0));
        if (com.ledger.jz.core.state.d.M) {
            this.mBinding.switchItemShowTag.setVisibility(8);
        }
        if (com.ledger.jz.core.state.d.L) {
            this.mBinding.switchItemShowShop.setVisibility(8);
        }
        if (com.ledger.jz.core.state.d.K) {
            this.mBinding.switchItemShowMember.setVisibility(8);
        }
        updateView();
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
