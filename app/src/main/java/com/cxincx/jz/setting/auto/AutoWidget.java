package com.cxincx.jz.setting.auto;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.activity.BaseBottomSheetDialog;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.databinding.AutoWidgetLayoutBinding;
import com.cxincx.jz.detail.adapter.DetailCommonTypeAdapter;
import com.cxincx.jz.detail.selector.AccountSelectDialog;
import com.cxincx.jz.detail.selector.BookSelectDialog;
import com.cxincx.jz.detail.selector.MemberSelectDialog;
import com.cxincx.jz.detail.selector.ShopSelectDialog;
import com.cxincx.jz.detail.selector.TagSelectDialog;
import com.cxincx.jz.detail.selector.TypeSelectDialog;
import com.cxincx.jz.detail.selector.base.BaseSelectDialog;
import com.cxincx.jz.detail.vm.DetailCreateActivityViewModel;
import com.cxincx.jz.detail.widget.DetailActionChip;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.AutoRemarkMapEntity;
import com.cxincx.jz.entity.AutoRemarkMapEntity_;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.entity.TypeEntity;
import com.cxincx.jz.setting.auto.parser.ParserModel;
import com.cxincx.jz.setting.auto.service.AutoService;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textview.MaterialTextView;
import com.hjq.toast.Toaster;
import io.objectbox.Property;
import io.objectbox.query.PropertyQuery;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToMany;
import io.objectbox.relation.ToOne;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AutoWidget extends BaseBottomSheetDialog<BaseViewModel> {
    public static final int FROM_AUTO_SERVICE = 0;
    public static final int FROM_DRAFT = 3;
    public static final int FROM_SMS_ACTIVITY = 1;
    public static final int FROM_SMS_BROADCAST = 2;
    public static final String INIT_AUTO = "auto";
    public static final String INIT_AUTO_DATA = "auto_data";
    public static volatile boolean sShowing;
    public boolean mBgAnimating;
    public View mBgView;
    public AutoWidgetLayoutBinding mBinding;
    public BottomSheetBehavior<FrameLayout> mBottomSheetBehavior;
    public DetailCommonTypeAdapter mCommonTypeAdapter;
    public final Context mContext;
    public TranslateAnimation mErrorAnim;
    public Observer<List<com.cxincx.jz.detail.selector.e>> mMultiObserver;
    public FrameLayout mSheetView;
    public final boolean mShowBalanceTip;
    public final boolean mShowCommonType;
    public final d4.b vm;
    public boolean uiPreview;
    public Boolean uiPreviewTop;

    public AutoWidget(Context context, ParserModel parserModel, long j3, int i10, String str, String str2) {
        super(com.cxincx.jz.ui.UiThemes.wrap(context), null);
        this.mBgAnimating = false;
        this.mContext = context instanceof android.app.Activity ? context : com.cxincx.jz.ui.UiThemes.wrap(context);
        this.vm = new d4.b(parserModel, j3, str, str2, i10);
        this.mShowCommonType = AppConfigEntity.a("auto_show_common_type", true);
        this.mShowBalanceTip = AppConfigEntity.a("auto_show_balance_tip", true);
    }

    public AutoWidget(Context context, d4.b bVar) {
        this(context, bVar.f6126a, 0L, bVar.f6129f, bVar.d, bVar.f6128e);
    }
    @Override public Context getRealContext() { return this.mContext; }

    /* JADX INFO: Access modifiers changed from: private */
    public com.cxincx.jz.detail.vm.e createDetailCreateParams() {
        d4.b bVar = this.vm;
        DetailEntity detailEntity = bVar.f6127b;
        com.cxincx.jz.detail.vm.e eVar = new com.cxincx.jz.detail.vm.e();
        eVar.f1587a = 0.0d;
        eVar.f1588b = false;
        eVar.c = 0.0d;
        eVar.d = detailEntity;
        ParserModel parserModel = bVar.f6126a;
        eVar.f1587a = parserModel.handlingFee;
        eVar.f1588b = parserModel.outIncludeHandlingFee;
        eVar.c = parserModel.interest;
        return eVar;
    }

    public String getAmountText() {
        String string = this.mBinding.tvAmount.getText().toString();
        return TextUtils.isEmpty(string) ? this.mBinding.tvAmount.getHint().toString() : string;
    }

    public com.cxincx.jz.detail.selector.base.e getAutoWidgetCallback(String str) {
        hideKeyboard();
        return new j7.d(9, this, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideKeyboard() {
        if (this.mBinding.tvAmount.isFocused()) {
            this.mBinding.tvAmount.clearFocus();
            kotlin.collections.z.i(this.mBinding.tvAmount, this.mContext);
        }
    }

    public void initBookView(boolean z4) {
        if (!z4) {
            this.mBinding.tvBook.setText(com.cxincx.jz.R.string.app_name);
            this.mBinding.tvBook.setBackground(null);
            this.mBinding.tvBook.setCompoundDrawables(null, null, null, null);
        } else if (!com.cxincx.jz.core.state.d.I) {
            this.mBinding.tvBook.setText(this.vm.f6127b.f().name);
            this.mBinding.tvBook.setOnClickListener(new z(this, 1));
        } else {
            this.mBinding.tvBook.setText(com.cxincx.jz.R.string.app_name);
            this.mBinding.tvBook.setBackground(null);
            this.mBinding.tvBook.setCompoundDrawables(null, null, null, null);
        }
    }

    public void initViewOnEdit() {
        initBookView(false);
        this.mBinding.layoutCreate.setVisibility(8);
        showError(com.cxincx.jz.R.string.auto_tip_already_add, false);
        if (!com.cxincx.jz.core.state.d.b("auto_edit_tip", false)) {
            this.mBinding.layoutTip.setVisibility(0);
            this.mBinding.imgCloseTip.setOnClickListener(new w(this, 0));
        }
        this.mBinding.btnSave.setText(com.cxincx.jz.R.string.auto_edit_already_add);
        this.mBinding.btnSave.setOnClickListener(new w(this, 1));
        this.mBinding.btnDraft.setVisibility(0);
        this.mBinding.btnDraft.setText(com.cxincx.jz.R.string.auto_create_already_add);
        this.mBinding.btnDraft.setOnClickListener(new w(this, 2));
        this.mBinding.btnCancel.setText(com.cxincx.jz.R.string.auto_edit_replace);
        this.mBinding.btnCancel.setTextColor(com.cxincx.jz.core.util.c.b(this.mContext));
        this.mBinding.btnCancel.setOnClickListener(new w(this, 3));
    }

    public void initViewOnNewCreate() {
        this.mBinding.layoutCreate.setVisibility(0);
        TabLayout tabLayout = this.mBinding.tab;
        tabLayout.selectTab(tabLayout.getTabAt(this.vm.f6127b.detailType), true);
        this.mBinding.tab.addOnTabSelectedListener(new x(this, 0));
        AutoWidgetLayoutBinding autoWidgetLayoutBinding = this.mBinding;
        d4.b bVar = this.vm;
        new c4.b(this, autoWidgetLayoutBinding, bVar.f6126a, bVar.d, bVar.f6129f);
        this.mBinding.imgCamera.setOnClickListener(new w(this, 4));
        updateDetailType();
        updateTime();
        initBookView(true);
        String strA = com.cxincx.jz.utils.b.a(this.vm.f6127b.h());
        this.mBinding.tvAmount.setText(strA);
        this.mBinding.tvAmount.setHint(strA);
        int i10 = this.vm.f6129f;
        if ((i10 == 2 || i10 == 1) && !com.cxincx.jz.core.state.d.O) {
            this.mBinding.chips.f1621u.setVisibility(0);
            this.mBinding.chips.f1621u.setText(com.cxincx.jz.setting.currency.c.d(this.vm.f6127b.currency).name);
            this.mBinding.chips.f1621u.setOnClickListener(new w(this, 5));
        } else {
            this.mBinding.chips.f1621u.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.M) {
            this.mBinding.chips.f1616p.setVisibility(8);
        } else {
            this.mBinding.chips.f1616p.setVisibility(0);
            this.mBinding.chips.f1616p.setOnClickListener(new w(this, 6));
        }
        updateTagText();
        this.mBinding.tvRemark.setText(this.vm.f6127b.remark);
        this.mBinding.imgHistory.setOnClickListener(new w(this, 7));
        this.mBinding.chips2.f1626p.setOnClickListener(new w(this, 8));
        this.mBinding.chips2.f1625o.setOnClickListener(new w(this, 9));
        this.mBinding.chips2.f1622l.setOnClickListener(new w(this, 10));
        this.mBinding.chips2.f1628r.setOnClickListener(new w(this, 11));
        this.mBinding.chips2.f1627q.setOnClickListener(new w(this, 12));
        this.mBinding.chips2.f1629s.setOnClickListener(new w(this, 13));
        this.mBinding.tvRemark.setOnClickListener(new w(this, 14));
        this.mBinding.chips2.f1624n.setOnClickListener(new w(this, 15));
        this.mBinding.chips.f1618r.setOnClickListener(new w(this, 16));
        this.mBinding.chips.f1617q.setOnClickListener(new w(this, 17));
        this.mBinding.chips.f1619s.setOnClickListener(new w(this, 18));
        this.mBinding.layoutAccount.setOnClickListener(new w(this, 20));
        this.mBinding.layoutAccount2.setOnClickListener(new w(this, 21));
        this.mBinding.imgTransfer.setOnClickListener(new w(this, 22));
        this.mBinding.chips.f1614n.setOnClickListener(new w(this, 23));
        this.mBinding.chips.f1615o.setOnClickListener(new w(this, 24));
        this.mBinding.layoutType.setOnClickListener(new w(this, 25));
        this.mBinding.chips.f1612l.setOnClickListener(new w(this, 26));
        this.mBinding.chips.f1620t.setOnClickListener(new w(this, 27));
        this.mBinding.btnSave.setOnClickListener(new w(this, 28));
        this.mBinding.btnCancel.setOnClickListener(new w(this, 29));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startEnterAnimation$0(ValueAnimator valueAnimator) {
        this.mBgView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startExitAnimation$1(ValueAnimator valueAnimator) {
        this.mBgView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$toggleBgView$2(ValueAnimator valueAnimator) {
        this.mBgView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$toggleBgView$3(ValueAnimator valueAnimator) {
        this.mBgView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void preSave() {
        try {
            this.vm.f6127b.C(com.cxincx.jz.core.util.d.B(getAmountText()), this.vm.f6127b.currency);
            this.mBinding.tvAmount.setText(com.cxincx.jz.utils.b.a(this.vm.f6127b.h()));
        } catch (Exception unused) {
            DetailEntity detailEntity = this.vm.f6127b;
            detailEntity.C(0.0d, detailEntity.currency);
        }
        DetailEntity detailEntity2 = this.vm.f6127b;
        int i10 = detailEntity2.detailType;
        if (i10 != 0) {
            detailEntity2.preferentialAmount = 0.0d;
            detailEntity2.bx = 0;
        }
        if (DetailEntity.w(i10)) {
            this.vm.f6127b.E();
        } else {
            DetailEntity detailEntity3 = this.vm.f6127b;
            detailEntity3.isReimbursement = false;
            detailEntity3.isNotInclude = false;
            detailEntity3.members.clear();
            DetailEntity detailEntity4 = this.vm.f6127b;
            detailEntity4.memberAmount = null;
            detailEntity4.shop.setTarget(null);
        }
        DetailEntity detailEntity5 = this.vm.f6127b;
        if (detailEntity5.detailType != 3 || detailEntity5.itemType.getTarget() == null || this.vm.f6127b.itemType.getTarget().g()) {
            this.vm.f6127b.borrowDate = null;
        }
        d4.b bVar = this.vm;
        bVar.f6127b.multiAccounts = (List) bVar.f6133k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    public void save(boolean z4) {
        String str;
        if (com.cxincx.jz.core.util.d.x(300)) {
            return;
        }
        preSave();
        String strVerifyDetailEntity = DetailCreateActivityViewModel.verifyDetailEntity(this.vm.f6127b);
        if (strVerifyDetailEntity != null) {
            showError(strVerifyDetailEntity);
            return;
        }
        d3.b.a("auto_widget_save");
        b0 b0Var = z4 ? new b0(this, 0) : null;
        d4.b bVar = this.vm;
        ParserModel parserModel = bVar.f6126a;
        boolean z7 = bVar.g;
        String str2 = bVar.f6130h;
        if (o1.a.f7875i) {
            str = "保存成功";
        } else {
            AutoService.p();
            if (AutoService.f2064r) {
                str = "保存成功";
            } else {
                str = "保存成功，自动记账试用次数已用完！";
            }
        }
        if (b0Var == null) {
            Toaster.show((CharSequence) str);
        }
        com.cxincx.jz.core.util.g.a(new com.cxincx.jz.setting.auto.billparser.d(parserModel, z7, str2, b0Var));
        if (z4) {
            return;
        }
        hide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAccount1(boolean z4) {
        Context context = this.mContext;
        long jA = this.vm.a();
        d4.b bVar = this.vm;
        com.cxincx.jz.detail.selector.f fVar = new com.cxincx.jz.detail.selector.f(bVar.f6133k, bVar.f6127b.h());
        a0 a0Var = new a0(this, 5);
        d4.b bVar2 = this.vm;
        ParserModel parserModel = bVar2.f6126a;
        AccountSelectDialog.showDialog(context, z4, jA, fVar, a0Var, getAutoWidgetCallback(com.cxincx.jz.setting.auto.billparser.e.c(parserModel.entity, parserModel, bVar2.g)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAccount2(boolean z4) {
        Context context = this.mContext;
        long jA = this.vm.a();
        a0 a0Var = new a0(this, 6);
        d4.b bVar = this.vm;
        ParserModel parserModel = bVar.f6126a;
        AccountSelectDialog.showDialog(context, z4, jA, null, a0Var, getAutoWidgetCallback(com.cxincx.jz.setting.auto.billparser.e.d(parserModel.entity, parserModel, bVar.g)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showBookList() {
        BookSelectDialog.showDialog(this.mContext, true, (com.cxincx.jz.detail.selector.base.b) new a0(this, 7), getAutoWidgetCallback(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDateDialog() {
        k0.a.G(this.mContext, this.vm.f6127b.time, false, new a0(this, 1));
    }

    public void showError(int i10) {
        showError(i10, true);
    }

    public void showError(int i10, boolean z4) {
        showError(this.mContext.getString(i10), z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showError(String str) {
        showError(str, true);
    }

    public void showError(String str, boolean z4) {
        this.mBinding.tvTip.setVisibility(0);
        this.mBinding.tvTip.setText(str);
        if (z4) {
            MaterialTextView materialTextView = this.mBinding.tvTip;
            if (f1.b.s(30)) {
                materialTextView.performHapticFeedback(17, 2);
            } else {
                materialTextView.performHapticFeedback(0, 2);
            }
            if (this.mErrorAnim == null) {
                TranslateAnimation translateAnimation = new TranslateAnimation(-f1.b.i(4.0f), 0.0f, 0.0f, 0.0f);
                this.mErrorAnim = translateAnimation;
                translateAnimation.setRepeatCount(3);
                this.mErrorAnim.setDuration(50L);
                this.mErrorAnim.setRepeatMode(2);
            }
            this.mBinding.tvTip.startAnimation(this.mErrorAnim);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showHandlingFeeDialog() {
        double dB = com.cxincx.jz.core.util.d.B(getAmountText());
        if (dB <= 0.0d) {
            showError(com.cxincx.jz.R.string.detail_create_handling_tip);
            return;
        }
        Context context = this.mContext;
        ParserModel parserModel = this.vm.f6126a;
        com.cxincx.jz.core.db.a.r(context, dB, parserModel.handlingFee, parserModel.outIncludeHandlingFee, new a0(this, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showImageDialog() {
        hideKeyboard();
        k0.a.F(new MaterialAlertDialogBuilder(this.mContext).setItems(com.cxincx.jz.R.array.detail_photo_select_items, (DialogInterface.OnClickListener) new s(1, this)).create());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showInterestDialog() {
        double dB = com.cxincx.jz.core.util.d.B(getAmountText());
        if (dB <= 0.0d) {
            Toaster.show(com.cxincx.jz.R.string.detail_create_handling_tip);
        } else {
            com.bumptech.glide.d.k(this.mContext, dB, this.vm.f6126a.interest, new a0(this, 2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLinkBx() {
        hideKeyboard();
        BaseSelectDialog.showStartActivityTip(this.mContext, new b0(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLinkPre() {
        hideKeyboard();
        BaseSelectDialog.showStartActivityTip(this.mContext, new b0(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLinkRefund() {
        hideKeyboard();
        BaseSelectDialog.showStartActivityTip(this.mContext, new b0(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMemberList() {
        MemberSelectDialog.showDialog(this.mContext, this.vm.a(), com.cxincx.jz.core.util.d.B(this.mBinding.tvAmount.getText().toString()), this.vm.f6127b.members, new a0(this, 9), getAutoWidgetCallback(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPreferentialDialog() {
        com.cxincx.jz.setting.cycle.m.z(this.mContext, com.cxincx.jz.core.util.d.B(this.mBinding.tvAmount.getText().toString()), this.vm.f6127b.preferentialAmount, new a0(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRemarkList() {
        String[] strArrA;
        hideKeyboard();
        d4.b bVar = this.vm;
        if (bVar.f6131i == null) {
            ParserModel parserModel = bVar.f6126a;
            if (TextUtils.isEmpty(parserModel.shop)) {
                strArrA = null;
            } else {
                QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(AutoRemarkMapEntity.class).l();
                Property<AutoRemarkMapEntity> property = AutoRemarkMapEntity_.text;
                String str = parserModel.shop;
                QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_SENSITIVE;
                queryBuilderL.equal(property, str, stringOrder);
                Property<AutoRemarkMapEntity> property2 = AutoRemarkMapEntity_.remark;
                queryBuilderL.notEqual(property2, "", stringOrder);
                Query queryD = queryBuilderL.build();
                strArrA = (queryD).property(property2).findStrings();
                queryD.close();
            }
            bVar.f6131i = new ArrayList();
            String str2 = bVar.f6130h;
            if (!TextUtils.isEmpty(str2)) {
                bVar.f6131i.add(str2);
            }
            if (!TextUtils.isEmpty(parserModel.shop) && !TextUtils.equals(str2, parserModel.shop)) {
                bVar.f6131i.add(parserModel.shop);
            }
            if (strArrA != null && strArrA.length > 0) {
                bVar.f6131i.addAll(Arrays.asList(strArrA));
            }
            bVar.f6131i.add("无备注");
        }
        String[] strArrL = k0.a.L(bVar.f6131i);
        k0.a.F(com.cxincx.jz.widget.dialog.d.a(this.mContext).setItems((CharSequence[]) strArrL, (DialogInterface.OnClickListener) new com.cxincx.jz.setting.auto.accessibility.f(8, this, strArrL, false)).create());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showShopList() {
        ToOne<ShopEntity> toOne = this.vm.f6127b.shop;
        ShopSelectDialog.showDialog(this.mContext, this.vm.a(), (toOne == null || toOne.getTarget() == null) ? -1L : this.vm.f6127b.shop.getTarget().id, new a0(this, 8), getAutoWidgetCallback(this.vm.f6126a.shop));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTagList() {
        TagSelectDialog.showDialog(this.mContext, this.vm.a(), this.vm.f6127b.tags, new a0(this, 11), getAutoWidgetCallback(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTypeList() {
        ToOne<TypeEntity> toOne = this.vm.f6127b.type;
        long j3 = (toOne == null || toOne.getTarget() == null) ? -1L : this.vm.f6127b.type.getTarget().id;
        Context context = this.mContext;
        d4.b bVar = this.vm;
        TypeSelectDialog.showDialog(context, bVar.f6127b.detailType, bVar.a(), j3, new a0(this, 10), getAutoWidgetCallback(this.vm.f6126a.shop));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startEnterAnimation() {
        this.mBgAnimating = true;
        boolean floatingMode = AppConfigEntity.b("auto_card_style", 0) == 1 && (this.vm == null || this.vm.c <= 0);
        if (floatingMode && this.mSheetView != null && this.mBinding != null) {
            try {
                boolean useDim = AppConfigEntity.a("auto_card_dim", true);
                if (this.mBgView != null && !useDim) {
                    this.mBgView.setBackgroundColor(0);
                    this.mBgView.setAlpha(0.0f);
                }
                View outside = findViewById(a6.h.touch_outside);
                if (outside != null) {
                    outside.setOnClickListener(new com.cxincx.jz.setting.auto.w(this, 29));
                }

                int surfaceColor = 0;
                Drawable origBg = this.mSheetView.getBackground();
                if (origBg instanceof MaterialShapeDrawable) {
                    ColorStateList fill = ((MaterialShapeDrawable) origBg).getFillColor();
                    if (fill != null) {
                        surfaceColor = fill.getDefaultColor();
                    }
                } else if (origBg instanceof ColorDrawable) {
                    surfaceColor = ((ColorDrawable) origBg).getColor();
                }
                if (surfaceColor == 0) {
                    surfaceColor = com.cxincx.jz.core.util.c.d(this.mContext);
                }

                View containerView = findViewById(a6.h.container);
                View cardView = this.mBinding.layoutCard;
                if (containerView instanceof FrameLayout && cardView != null) {
                    ViewParent oldParent = cardView.getParent();
                    if (oldParent instanceof ViewGroup) {
                        ((ViewGroup) oldParent).removeView(cardView);
                    }
                    this.mSheetView.setVisibility(View.GONE);
                    FrameLayout.LayoutParams flp = new FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        Gravity.TOP | Gravity.CENTER_HORIZONTAL
                    );
                    int hMargin = f1.b.j(this.mContext, 12.0f);
                    int topMargin = u2.b.c(this.mContext) + f1.b.j(this.mContext, 8.0f);
                    flp.setMargins(hMargin, topMargin, hMargin, hMargin);
                    ((FrameLayout) containerView).addView(cardView, flp);

                    this.mBinding.tvDragTip.setVisibility(View.GONE);
                    cardView.setVisibility(View.VISIBLE);
                    if (useDim && this.mBgView != null) {
                        ValueAnimator dimAnim = ValueAnimator.ofFloat(0.0f, 1.0f);
                        dimAnim.setDuration(200L);
                        dimAnim.setInterpolator(new DecelerateInterpolator());
                        dimAnim.addUpdateListener(new t(this, 0));
                        dimAnim.start();
                    }
                    TranslateAnimation slideIn = new TranslateAnimation(
                        Animation.RELATIVE_TO_SELF, 0.0f,
                        Animation.RELATIVE_TO_SELF, 0.0f,
                        Animation.RELATIVE_TO_SELF, -1.0f,
                        Animation.RELATIVE_TO_SELF, 0.0f
                    );
                    slideIn.setDuration(220L);
                    slideIn.setInterpolator(new DecelerateInterpolator());
                    slideIn.setAnimationListener(new c0(this, 0));
                    com.cxincx.jz.ui.UiRecognitionCard.apply(this);
                    cardView.startAnimation(slideIn);
                    return;
                }
            } catch (Exception e) {
                kotlin.reflect.w.H(e);
            }
        }

        int i10 = 0;
        this.mSheetView.setVisibility(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new t(this, i10));
        valueAnimatorOfFloat.start();
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.mContext, android.R.anim.fade_in);
        animationLoadAnimation.setAnimationListener(new c0(this, i10));
        com.cxincx.jz.ui.UiRecognitionCard.apply(this);
        this.mSheetView.startAnimation(animationLoadAnimation);
    }

    public void startExitAnimation() {
        int i10 = 1;
        if (this.mBgAnimating) {
            return;
        }
        this.mBgAnimating = true;
        if (this.mBgView != null && this.mBgView.getAlpha() > 0.0f) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.mBgView.getAlpha(), 0.0f);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new t(this, i10));
            valueAnimatorOfFloat.start();
        }
        boolean floatingMode = AppConfigEntity.b("auto_card_style", 0) == 1 && (this.vm == null || this.vm.c <= 0);
        if (floatingMode && this.mBinding != null && this.mBinding.layoutCard != null) {
            TranslateAnimation slideOut = new TranslateAnimation(
                Animation.RELATIVE_TO_SELF, 0.0f,
                Animation.RELATIVE_TO_SELF, 0.0f,
                Animation.RELATIVE_TO_SELF, 0.0f,
                Animation.RELATIVE_TO_SELF, -1.0f
            );
            slideOut.setDuration(180L);
            slideOut.setInterpolator(new AccelerateDecelerateInterpolator());
            slideOut.setAnimationListener(new c0(this, i10));
            this.mBinding.layoutCard.startAnimation(slideOut);
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.mContext, android.R.anim.fade_out);
        animationLoadAnimation.setAnimationListener(new c0(this, i10));
        this.mSheetView.startAnimation(animationLoadAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleBgView(boolean z4) {
        int i10 = 2;
        if (z4) {
            if (this.mBgView.getAlpha() == 0.0f) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(150L);
                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new t(this, i10));
                valueAnimatorOfFloat.start();
                return;
            }
            return;
        }
        if (this.mBgView.getAlpha() == 1.0f) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setDuration(150L);
            valueAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat2.addUpdateListener(new t(this, 3));
            valueAnimatorOfFloat2.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleExpand(boolean z4) {
        if (z4) {
            this.mBinding.tvExpand.setVisibility(8);
            this.mBinding.layoutTitle.setVisibility(0);
            this.mBinding.tab.setVisibility(0);
            this.mBinding.tvExpand.startAnimation(AnimationUtils.loadAnimation(this.mContext, n2.a.anim_fade_out));
            this.mBinding.layoutTitle.startAnimation(AnimationUtils.loadAnimation(this.mContext, n2.a.anim_fade_in));
            this.mBinding.tab.startAnimation(AnimationUtils.loadAnimation(this.mContext, n2.a.anim_fade_in));
            return;
        }
        this.mBinding.tvExpand.setVisibility(0);
        this.mBinding.layoutTitle.setVisibility(8);
        this.mBinding.tab.setVisibility(4);
        this.mBinding.tvExpand.startAnimation(AnimationUtils.loadAnimation(this.mContext, n2.a.anim_fade_in));
        this.mBinding.layoutTitle.startAnimation(AnimationUtils.loadAnimation(this.mContext, n2.a.anim_fade_out));
        this.mBinding.tab.startAnimation(AnimationUtils.loadAnimation(this.mContext, n2.a.anim_fade_out));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAccount2Text() {
        ToOne<AccountEntity> toOne = this.vm.f6127b.account2;
        if (toOne != null && toOne.getTarget() != null) {
            AccountEntity target = this.vm.f6127b.account2.getTarget();
            this.mBinding.tvAccount2.setText(target.name);
            this.mBinding.tvAccount2.setTextColor(com.cxincx.jz.core.util.c.i(this.mContext));
            com.cxincx.jz.core.db.a.l(target, this.mBinding.imgIcon2);
            this.mBinding.imgIcon2.setVisibility(0);
            return;
        }
        MaterialTextView materialTextView = this.mBinding.tvAccount2;
        d4.b bVar = this.vm;
        ParserModel parserModel = bVar.f6126a;
        materialTextView.setText(TextUtils.isEmpty(com.cxincx.jz.setting.auto.billparser.e.d(parserModel.entity, parserModel, bVar.g)) ? com.cxincx.jz.R.string.auto_no_account : com.cxincx.jz.R.string.auto_no_match_account);
        this.mBinding.tvAccount2.setTextColor(com.cxincx.jz.core.util.c.g(this.mContext));
        this.mBinding.imgIcon2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAccountText() {
        int i10;
        this.mBinding.tvAccountBalanceTip.setVisibility(8);
        if (this.vm.f6133k.getValue() != null) {
            this.mBinding.tvAccount.setSingleLine(false);
            this.mBinding.tvAccount.setText(com.cxincx.jz.detail.selector.e.b((List) this.vm.f6133k.getValue()));
            this.mBinding.tvAccount.setTextColor(com.cxincx.jz.core.util.c.g(this.mContext));
            this.mBinding.imgIcon.setVisibility(8);
            this.mBinding.chips2.f1624n.setVisibility(8);
            return;
        }
        this.mBinding.tvAccount.setSingleLine(true);
        ToOne<AccountEntity> toOne = this.vm.f6127b.account;
        if (toOne == null || toOne.getTarget() == null) {
            d4.b bVar = this.vm;
            ParserModel parserModel = bVar.f6126a;
            if (TextUtils.isEmpty(com.cxincx.jz.setting.auto.billparser.e.c(parserModel.entity, parserModel, bVar.g))) {
                AccountEntity target = com.cxincx.jz.core.state.d.s().defaultAccount.getTarget();
                if (!DetailEntity.w(this.vm.f6127b.detailType) || target == null || target.isDelete) {
                    this.mBinding.tvAccount.setText(com.cxincx.jz.R.string.auto_no_account);
                    this.mBinding.imgIcon.setVisibility(8);
                } else {
                    this.vm.f6127b.account.setTarget(target);
                    this.mBinding.tvAccount.setText(target.name);
                    com.cxincx.jz.core.db.a.l(target, this.mBinding.imgIcon);
                    this.mBinding.imgIcon.setVisibility(0);
                }
            } else {
                this.mBinding.tvAccount.setText(com.cxincx.jz.R.string.auto_no_match_account);
                this.mBinding.imgIcon.setVisibility(8);
            }
            this.mBinding.tvAccount.setTextColor(com.cxincx.jz.core.util.c.g(this.mContext));
            this.mBinding.chips2.f1624n.setVisibility(8);
            return;
        }
        AccountEntity target2 = this.vm.f6127b.account.getTarget();
        this.mBinding.tvAccount.setText(target2.name);
        this.mBinding.tvAccount.setTextColor(com.cxincx.jz.core.util.c.i(this.mContext));
        com.cxincx.jz.core.db.a.l(target2, this.mBinding.imgIcon);
        this.mBinding.imgIcon.setVisibility(0);
        if (target2.type == 2 && this.vm.f6127b.detailType == 0) {
            this.mBinding.chips2.f1624n.setVisibility(0);
        } else {
            this.mBinding.chips2.f1624n.setVisibility(8);
        }
        if (!this.mShowBalanceTip || this.vm.f6127b.detailType == 1 || (i10 = target2.type) == 2 || i10 == 7) {
            return;
        }
        target2.f(com.cxincx.jz.core.db.h.n(DetailEntity.class), null, null, false);
        if (target2.balance < com.cxincx.jz.setting.currency.c.a(com.cxincx.jz.core.util.d.B(this.mBinding.tvAmount.getText().toString()), this.vm.f6127b.currency)) {
            this.mBinding.tvAccountBalanceTip.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAmountTextColor() {
        Context context = this.mContext;
        DetailEntity detailEntity = this.vm.f6127b;
        int iQ = DetailEntity.q(context, detailEntity.detailType, detailEntity.bx, detailEntity.isNotInclude);
        this.mBinding.tvAmount.setTextColor(iQ);
        this.mBinding.tvAmount.setHintTextColor(iQ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBorrowDateText() {
        String string;
        ItemTypeEntity target = this.vm.f6127b.itemType.getTarget();
        if (target == null || this.vm.f6127b.detailType != 3) {
            this.mBinding.chips.f1620t.setVisibility(8);
            return;
        }
        if (target.g()) {
            this.mBinding.chips.f1620t.setVisibility(8);
            return;
        }
        this.mBinding.chips.f1620t.setVisibility(0);
        Date date = this.vm.f6127b.borrowDate;
        if (date == null) {
            string = "借出".equals(target.name) ? getString(com.cxincx.jz.R.string.detail_create_borrow_date_collect) : getString(com.cxincx.jz.R.string.detail_create_borrow_date_repay);
            updateTextColor(this.mBinding.chips.f1620t, false);
        } else {
            String str = o1.h.h(date.getTime(), true, false, false) + " ";
            if ("借出".equals(target.name)) {
                StringBuilder sbV = androidx.appcompat.app.f.v(str);
                sbV.append(getString(com.cxincx.jz.R.string.detail_create_borrow_date_collect2));
                string = sbV.toString();
            } else {
                StringBuilder sbV2 = androidx.appcompat.app.f.v(str);
                sbV2.append(getString(com.cxincx.jz.R.string.detail_create_borrow_date_repay2));
                string = sbV2.toString();
            }
            updateTextColor(this.mBinding.chips.f1620t, true);
        }
        this.mBinding.chips.f1620t.setText(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBxText() {
        int i10 = this.vm.f6127b.bx;
        if (i10 == 1) {
            updateTextColor(this.mBinding.chips2.f1622l, true);
            this.mBinding.chips2.f1622l.setText(com.cxincx.jz.R.string.bx_wait);
        } else if (i10 == 2) {
            updateTextColor(this.mBinding.chips2.f1622l, true);
            this.mBinding.chips2.f1622l.setText(com.cxincx.jz.R.string.bx_finish);
        } else {
            updateTextColor(this.mBinding.chips2.f1622l, false);
            this.mBinding.chips2.f1622l.setText(com.cxincx.jz.R.string.bx_none);
        }
        updateAmountTextColor();
        updateTypeText();
    }

    public void updateCommonTypeList() {
        if (this.mShowCommonType) {
            d4.b bVar = this.vm;
            DetailCommonTypeAdapter detailCommonTypeAdapter = new DetailCommonTypeAdapter(this.mContext, com.cxincx.jz.core.db.q.l(bVar.f6127b.detailType, bVar.a()));
            this.mCommonTypeAdapter = detailCommonTypeAdapter;
            detailCommonTypeAdapter.setSelectId(this.vm.f6127b.itemType.getTarget());
            this.mCommonTypeAdapter.setOnItemClickListener(new a0(this, 0));
            this.mBinding.rvList.setAdapter(this.mCommonTypeAdapter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDetailType() {
        ToOne<TypeEntity> toOne;
        d4.b bVar = this.vm;
        bVar.f6132j = false;
        DetailEntity detailEntity = bVar.f6127b;
        detailEntity.account.setTarget(null);
        detailEntity.account2.setTarget(null);
        bVar.f6133k.setValue(null);
        detailEntity.type.setTarget(null);
        detailEntity.itemType.setTarget(null);
        detailEntity.bx = 0;
        if (k0.a.B(detailEntity.members)) {
            detailEntity.members.add(com.cxincx.jz.core.db.h.o(bVar.a()));
        }
        com.cxincx.jz.core.db.h.H(new com.cxincx.jz.setting.recycle.j(8, bVar));
        this.mBinding.chips.f1618r.setVisibility(this.vm.f6127b.detailType == 2 ? 0 : 8);
        updateHandlingFeeText();
        this.mBinding.chips.f1617q.setVisibility((this.vm.f6127b.detailType != 0 || com.cxincx.jz.core.state.d.P) ? 8 : 0);
        updatePreferentialText();
        DetailActionChip detailActionChip = this.mBinding.chips.f1619s;
        DetailEntity detailEntity2 = this.vm.f6127b;
        detailActionChip.setVisibility((detailEntity2.detailType == 3 && detailEntity2.itemType.getTarget() != null && this.vm.f6127b.itemType.getTarget().g()) ? 0 : 8);
        updateInterestText();
        updateBorrowDateText();
        if (this.vm.f6127b.detailType == 1) {
            this.mBinding.chips2.f1627q.setVisibility(0);
            this.mBinding.chips2.f1628r.setVisibility(0);
        } else {
            this.mBinding.chips2.f1627q.setVisibility(8);
            if (this.vm.f6127b.detailType == 0) {
                this.mBinding.chips2.f1628r.setVisibility(0);
            } else {
                this.mBinding.chips2.f1628r.setVisibility(8);
            }
        }
        if (this.vm.f6127b.detailType == 0) {
            this.mBinding.chips2.f1622l.setVisibility(0);
        } else {
            this.mBinding.chips2.f1622l.setVisibility(8);
        }
        this.vm.f6127b.bx = 0;
        updateBxText();
        if (DetailEntity.w(this.vm.f6127b.detailType)) {
            this.mBinding.chips2.f1629s.setVisibility(0);
            this.mBinding.tvAccountTitle.setVisibility(0);
            this.mBinding.layoutAccount2.setVisibility(8);
            int i10 = this.vm.f6127b.detailType;
            if (i10 == 0) {
                this.mBinding.tvAccountTitle.setText(com.cxincx.jz.R.string.new_detail_account_title_speeding);
                this.mBinding.chips2.f1629s.setText(com.cxincx.jz.R.string.auto_income_to_pre_speeding);
                this.mBinding.chips2.f1628r.setText(com.cxincx.jz.R.string.auto_income_to_refund_speeding);
            } else if (i10 == 1) {
                this.mBinding.tvAccountTitle.setText(com.cxincx.jz.R.string.new_detail_account_title_income);
                this.mBinding.chips2.f1629s.setText(com.cxincx.jz.R.string.auto_income_to_pre_income);
                this.mBinding.chips2.f1628r.setText(com.cxincx.jz.R.string.auto_income_to_refund_income);
            }
            this.mBinding.imgTransfer.setVisibility(8);
            this.mBinding.chips2.f1626p.setVisibility(0);
            updateIncludeText();
            if (com.cxincx.jz.core.state.d.K) {
                this.mBinding.chips.f1614n.setVisibility(8);
            } else {
                this.mBinding.chips.f1614n.setVisibility(0);
                updateMemberText();
            }
            if (com.cxincx.jz.core.state.d.L) {
                this.mBinding.chips.f1615o.setVisibility(8);
            } else {
                this.mBinding.chips.f1615o.setVisibility(0);
                updateShopText();
            }
            this.mBinding.chips2.f1625o.setVisibility(0);
            this.vm.f6127b.isPre = false;
            updatePreText();
        } else {
            this.mBinding.chips2.f1625o.setVisibility(8);
            this.mBinding.chips2.f1629s.setVisibility(8);
            this.mBinding.tvAccountTitle.setVisibility(8);
            this.mBinding.chips.f1614n.setVisibility(8);
            this.mBinding.chips.f1615o.setVisibility(8);
            this.mBinding.chips2.f1626p.setVisibility(this.mShowCommonType ? 8 : 4);
            this.mBinding.layoutAccount2.setVisibility(0);
            this.mBinding.imgTransfer.setVisibility(0);
            updateAccount2Text();
            if (this.vm.f6127b.detailType == 2) {
                this.mBinding.imgTransfer.setImageResource(com.cxincx.jz.R.drawable.ic_arrow_swap);
                this.mBinding.imgTransfer.setClickable(true);
            } else {
                this.mBinding.imgTransfer.setImageResource(com.cxincx.jz.R.drawable.ic_auto_widget_arrow);
                this.mBinding.imgTransfer.setClickable(false);
            }
        }
        updateAccountText();
        ToOne<ItemTypeEntity> toOne2 = this.vm.f6127b.itemType;
        if (toOne2 == null || toOne2.getTarget() == null || (toOne = this.vm.f6127b.type) == null || toOne.getTarget() == null) {
            this.mBinding.tvType.setText(TextUtils.isEmpty(this.vm.f6126a.shop) ? com.cxincx.jz.R.string.auto_no_type : com.cxincx.jz.R.string.auto_no_match_type);
            this.mBinding.tvType.setTextColor(com.cxincx.jz.core.util.c.g(this.mContext));
            this.mBinding.imgType.setVisibility(8);
        } else {
            com.cxincx.jz.setting.auto.billparser.e.n(this.vm.f6127b);
            updateTypeText();
        }
        updateCommonTypeList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateHandlingFeeText() {
        double d = this.vm.f6126a.handlingFee;
        if (d == 0.0d) {
            this.mBinding.chips.f1618r.setText(com.cxincx.jz.R.string.detail_create_handling_fee);
            updateTextColor(this.mBinding.chips.f1618r, false);
        } else if (d > 0.0d) {
            this.mBinding.chips.f1618r.setText(getString(com.cxincx.jz.R.string.detail_create_handling_fee2, com.cxincx.jz.utils.b.a(d)));
            updateTextColor(this.mBinding.chips.f1618r, true);
        } else {
            this.mBinding.chips.f1618r.setText(getString(com.cxincx.jz.R.string.detail_create_handling_fee3, com.cxincx.jz.utils.b.a(-d)));
            updateTextColor(this.mBinding.chips.f1618r, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateIncludeText() {
        int i10;
        DetailActionChip detailActionChip = this.mBinding.chips2.f1626p;
        DetailEntity detailEntity = this.vm.f6127b;
        boolean z4 = detailEntity.isNotInclude;
        boolean z7 = detailEntity.isReimbursement;
        if (z7 && z4) {
            i10 = com.cxincx.jz.R.string.detail_not_include_all;
        } else if (z4) {
            i10 = com.cxincx.jz.R.string.detail_not_include_speeding;
        } else {
            i10 = z7 ? com.cxincx.jz.R.string.budget_not_include : com.cxincx.jz.R.string.detail_include_all;
        }
        detailActionChip.setText(i10);
        DetailActionChip detailActionChip2 = this.mBinding.chips2.f1626p;
        DetailEntity detailEntity2 = this.vm.f6127b;
        updateTextColor(detailActionChip2, detailEntity2.isNotInclude || detailEntity2.isReimbursement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateInterestText() {
        double d = this.vm.f6126a.interest;
        if (d > 0.0d) {
            this.mBinding.chips.f1619s.setText(this.mContext.getString(com.cxincx.jz.R.string.detail_create_interest2, com.cxincx.jz.utils.b.a(d)));
            updateTextColor(this.mBinding.chips.f1619s, true);
        } else {
            this.mBinding.chips.f1619s.setText(com.cxincx.jz.R.string.detail_create_interest);
            updateTextColor(this.mBinding.chips.f1619s, false);
        }
    }

    public void updateMemberText() {
        this.mBinding.chips.f1614n.setText(MemberEntity.g(this.vm.f6127b.members));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateOnBookChanged() {
        ToOne<TypeEntity> toOne;
        d4.b bVar = this.vm;
        bVar.f6132j = false;
        DetailEntity detailEntity = bVar.f6127b;
        detailEntity.type.setTarget(null);
        detailEntity.itemType.setTarget(null);
        detailEntity.tags.clear();
        detailEntity.shop.setTarget(null);
        detailEntity.members.clear();
        detailEntity.members.add(com.cxincx.jz.core.db.h.o(bVar.a()));
        ParserModel parserModel = bVar.f6126a;
        String str = parserModel.shop;
        boolean z4 = bVar.g;
        com.cxincx.jz.setting.auto.billparser.e.o(str, detailEntity, z4);
        com.cxincx.jz.setting.auto.billparser.e.r(detailEntity, parserModel.channel, parserModel.shop);
        com.cxincx.jz.setting.auto.billparser.e.q(detailEntity, parserModel.shop);
        com.cxincx.jz.setting.auto.billparser.e.p(detailEntity, parserModel.shop);
        detailEntity.account.setTarget(null);
        detailEntity.account2.setTarget(null);
        MutableLiveData mutableLiveData = bVar.f6133k;
        mutableLiveData.setValue(null);
        com.cxincx.jz.setting.auto.billparser.e.l(parserModel, parserModel.entity, z4, mutableLiveData);
        ToOne<ItemTypeEntity> toOne2 = this.vm.f6127b.itemType;
        if (toOne2 == null || toOne2.getTarget() == null || (toOne = this.vm.f6127b.type) == null || toOne.getTarget() == null) {
            this.mBinding.tvType.setText(TextUtils.isEmpty(this.vm.f6126a.shop) ? com.cxincx.jz.R.string.auto_no_type : com.cxincx.jz.R.string.auto_no_match_type);
            this.mBinding.tvType.setTextColor(com.cxincx.jz.core.util.c.g(this.mContext));
            this.mBinding.imgType.setVisibility(8);
        } else {
            com.cxincx.jz.setting.auto.billparser.e.n(this.vm.f6127b);
            updateTypeText();
        }
        updateTagText();
        this.mBinding.tvRemark.setText(this.vm.f6127b.remark);
        updateAccountText();
        if (DetailEntity.w(this.vm.f6127b.detailType)) {
            updateShopText();
            updateMemberText();
        } else {
            updateAccount2Text();
        }
        updateCommonTypeList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePreText() {
        DetailEntity detailEntity = this.vm.f6127b;
        if (detailEntity.isPre) {
            this.mBinding.chips2.f1625o.setText(detailEntity.detailType == 0 ? com.cxincx.jz.R.string.pre_speeding : com.cxincx.jz.R.string.pre_income);
            updateTextColor(this.mBinding.chips2.f1625o, true);
        } else {
            this.mBinding.chips2.f1625o.setText(detailEntity.detailType == 0 ? com.cxincx.jz.R.string.pre_speeding_none : com.cxincx.jz.R.string.pre_income_none);
            updateTextColor(this.mBinding.chips2.f1625o, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePreferentialText() {
        double d = this.vm.f6127b.preferentialAmount;
        if (d > 0.0d) {
            this.mBinding.chips.f1617q.setText(getString(com.cxincx.jz.R.string.detail_create_preferential, com.cxincx.jz.utils.b.a(d)));
            updateTextColor(this.mBinding.chips.f1617q, true);
        } else {
            this.mBinding.chips.f1617q.setText(com.cxincx.jz.R.string.detail_create_preferential_none);
            updateTextColor(this.mBinding.chips.f1617q, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateShopText() {
        ToOne<ShopEntity> toOne = this.vm.f6127b.shop;
        if (toOne == null || toOne.getTarget() == null) {
            this.mBinding.chips.f1615o.setText(com.cxincx.jz.R.string.detail_shop_none);
            updateTextColor(this.mBinding.chips.f1615o, false);
        } else {
            this.mBinding.chips.f1615o.setText(this.vm.f6127b.shop.getTarget().name);
            updateTextColor(this.mBinding.chips.f1615o, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTagText() {
        DetailActionChip detailActionChip = this.mBinding.chips.f1616p;
        Context context = this.mContext;
        ToMany<TagEntity> toMany = this.vm.f6127b.tags;
        detailActionChip.setText(k0.a.B(toMany) ? Html.fromHtml(context.getString(com.cxincx.jz.R.string.detail_tag_none)) : Html.fromHtml(TagEntity.h(context, toMany)));
    }

    public void updateTextColor(DetailActionChip detailActionChip, boolean z4) {
        detailActionChip.updateTextColor(z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTime() {
        String strN = o1.h.n(this.vm.f6127b.time.getTime());
        StringBuilder sb = new StringBuilder();
        sb.append(o1.h.h(this.vm.f6127b.time.getTime(), true, false, false));
        this.mBinding.chips.f1612l.setText(androidx.appcompat.app.f.q(sb, " ", strN));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateType(ItemTypeEntity itemTypeEntity) {
        ToOne<AccountEntity> toOne;
        ToOne<AccountEntity> toOne2;
        ToOne<AccountEntity> toOne3;
        ToOne<AccountEntity> toOne4;
        this.vm.f6127b.itemType.setTarget(itemTypeEntity);
        this.vm.f6127b.type.setTarget(itemTypeEntity.type.getTarget());
        updateTypeText();
        DetailCommonTypeAdapter detailCommonTypeAdapter = this.mCommonTypeAdapter;
        if (detailCommonTypeAdapter != null) {
            detailCommonTypeAdapter.setSelectId(itemTypeEntity);
            this.mCommonTypeAdapter.notifyDataSetChanged();
        }
        DetailEntity detailEntity = this.vm.f6127b;
        if (detailEntity.detailType == 3) {
            if (!detailEntity.t() ? !(((toOne = this.vm.f6127b.account) == null || toOne.getTarget() == null || this.vm.f6127b.account.getTarget().type != 7) && ((toOne2 = this.vm.f6127b.account2) == null || toOne2.getTarget() == null || this.vm.f6127b.account2.getTarget().type == 7)) : !(((toOne3 = this.vm.f6127b.account) == null || toOne3.getTarget() == null || this.vm.f6127b.account.getTarget().type == 7) && ((toOne4 = this.vm.f6127b.account2) == null || toOne4.getTarget() == null || this.vm.f6127b.account2.getTarget().type != 7))) {
                AccountEntity target = this.vm.f6127b.account.getTarget();
                DetailEntity detailEntity2 = this.vm.f6127b;
                detailEntity2.account.setTarget(detailEntity2.account2.getTarget());
                this.vm.f6127b.account2.setTarget(target);
                updateAccountText();
                updateAccount2Text();
            }
            this.mBinding.chips.f1619s.setVisibility(itemTypeEntity.g() ? 0 : 8);
            updateBorrowDateText();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTypeOnRemarkChanged(String str) {
        ItemTypeEntity itemTypeEntityT;
        d4.b bVar = this.vm;
        if (bVar.f6132j) {
            itemTypeEntityT = null;
        } else {
            DetailEntity detailEntity = bVar.f6127b;
            itemTypeEntityT = com.cxincx.jz.core.db.q.t(str, detailEntity.detailType, bVar.a(), detailEntity.time);
        }
        if (itemTypeEntityT != null) {
            updateType(itemTypeEntityT);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTypeText() {
        ToOne<TypeEntity> toOne;
        ToOne<ItemTypeEntity> toOne2 = this.vm.f6127b.itemType;
        if (toOne2 == null || toOne2.getTarget() == null || (toOne = this.vm.f6127b.type) == null || toOne.getTarget() == null) {
            return;
        }
        this.mBinding.tvType.setText(this.vm.f6127b.itemType.getTarget().name);
        this.mBinding.tvType.setTextColor(com.cxincx.jz.core.util.c.i(this.mContext));
        this.mBinding.imgType.setVisibility(0);
        ItemTypeEntity target = this.vm.f6127b.itemType.getTarget();
        AppCompatImageView appCompatImageView = this.mBinding.imgType;
        DetailEntity detailEntity = this.vm.f6127b;
        l3.b.i(target, appCompatImageView, detailEntity.bx, detailEntity.isNotInclude);
        this.mBinding.imgType.startAnimation(AnimationUtils.loadAnimation(this.mContext, n2.a.anim_scale_in));
    }
    public void dismiss() {
        com.cxincx.jz.core.util.d.f8646a = System.currentTimeMillis();
        if (this.mBgView == null || this.mSheetView == null) {
            super.dismiss();
        } else {
            startExitAnimation();
        }
    }
    public void dismissImmediately() {
        super.dismiss();
    }
    public void hide() {
        dismiss();
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
        AutoWidgetLayoutBinding autoWidgetLayoutBindingInflate = AutoWidgetLayoutBinding.inflate(layoutInflater);
        this.mBinding = autoWidgetLayoutBindingInflate;
        return autoWidgetLayoutBindingInflate.getRoot();
    }
    public void initView(View view, BaseViewModel baseViewModel) {
        setOnShowListener(new d0());
        setOnDismissListener(new com.cxincx.biometricprompt.fingerprint.d(2, this));
        if (this.mShowCommonType) {
            this.mBinding.rvList.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        } else {
            this.mBinding.rvList.setVisibility(8);
        }
        this.mBinding.chips.c(true);
        this.mBinding.chips2.b(true);
        if (this.vm.c > 0) {
            initViewOnEdit();
        } else {
            initViewOnNewCreate();
            Observer<List<com.cxincx.jz.detail.selector.e>> observer = new Observer<List<com.cxincx.jz.detail.selector.e>>() { // from class: com.cxincx.jz.setting.auto.AutoWidget.8
                /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
                public void onChanged(List<com.cxincx.jz.detail.selector.e> list) {
                    if (list == null) {
                        return;
                    }
                    AutoWidget.this.updateAccountText();
                }
            };
            this.mMultiObserver = observer;
            this.vm.f6133k.observeForever(observer);
        }
        String str = this.vm.f6126a.error;
        if (str != null) {
            showError(str);
        }
        if (this.vm.f6128e != null) {
            this.mBinding.imgLogo.setOnLongClickListener(new com.cxincx.jz.setting.d(1, this));
        }
        // Card fields and expansion controls are composed by UiRecognitionCard.
        if (isFromActivity() || this.vm.c > 0) com.cxincx.jz.ui.UiRecognitionCard.apply(this);
    }

    private void setupMoreChipsToggle() {
        if (this.mBinding == null || this.mBinding.layoutMore == null || this.mBinding.chips == null) {
            return;
        }
        this.mBinding.layoutMore.setVisibility(View.GONE);
        final DetailActionChip moreChip = new DetailActionChip(this.mContext);
        moreChip.setText("更多 ▾");
        moreChip.setCheckable(false);
        moreChip.setChipStrokeWidth(0.0f);
        moreChip.setEnsureMinTouchTargetSize(false);
        moreChip.setTextSize(12.0f);
        moreChip.updateTextColor(false);
        moreChip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean expand = AutoWidget.this.mBinding.layoutMore.getVisibility() != View.VISIBLE;
                AutoWidget.this.mBinding.layoutMore.setVisibility(expand ? View.VISIBLE : View.GONE);
                moreChip.setText(expand ? "收起 ▴" : "更多 ▾");
                moreChip.updateTextColor(expand);
            }
        });
        this.mBinding.chips.addView(moreChip);
    }
    public BaseViewModel initViewModel() {
        return null;
    }
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setSoftInputAdjustNothing();
        if (this.vm.c > 0 || isFromActivity()) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(a6.h.design_bottom_sheet);
        this.mSheetView = frameLayout;
        if (frameLayout != null) {
            this.mBinding.tvDragTip.autoVisibility("auto_drag_expand_tip");
            setCanceledOnTouchOutside(false);
            getWindow().clearFlags(2);
            getWindow().setWindowAnimations(0);
            View view = new View(this.mContext);
            this.mBgView = view;
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.mBgView.setBackgroundColor(getColor(n2.c.dialog_dim));
            this.mBgView.setAlpha(0.0f);
            FrameLayout frameLayout2 = (FrameLayout) findViewById(a6.h.container);
            if (frameLayout2 != null) {
                frameLayout2.addView(this.mBgView, 0);
            }
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(this.mSheetView);
            this.mBottomSheetBehavior = bottomSheetBehaviorFrom;
            boolean z4 = true;
            bottomSheetBehaviorFrom.setFitToContents(true);
            this.mBottomSheetBehavior.setState(3);
            this.mBottomSheetBehavior.setSkipCollapsed(true);
            this.mBottomSheetBehavior.setHideable(false);
            this.mBottomSheetBehavior.setPeekHeight(f1.b.j(BaseApplication.f1092a, 44.0f));
            this.mBottomSheetBehavior.setDraggable(true);
            this.mBottomSheetBehavior.addBottomSheetCallback(new y(0, this));
            this.mBinding.tvExpand.setOnClickListener(new w(this, 19));
            View viewFindViewById = findViewById(a6.h.touch_outside);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new z(this, 0));
            }
            getOnBackPressedDispatcher().addCallback(new OnBackPressedCallback(z4) { // from class: com.cxincx.jz.setting.auto.AutoWidget.4
                public void handleOnBackPressed() {
                    AutoWidget.this.dismiss();
                }
            });
            this.mSheetView.setVisibility(4);
            this.mSheetView.post(new b0(this, 4));
        }
    }
    public void show() {
        try {
            super.show();
        } catch (Exception e2) {
            sShowing = false;
            if (com.cxincx.jz.BuildConfig.DEBUG) android.util.Log.e("RecognitionUi", "Unable to show recognition card", e2);
            d3.b.f(e2);
        }
    }
}
