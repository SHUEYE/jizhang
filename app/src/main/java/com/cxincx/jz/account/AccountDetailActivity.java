package com.cxincx.jz.account;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.account.vm.AccountDetailViewModel;
import com.cxincx.jz.databinding.AccountDetailActivityBinding;
import com.cxincx.jz.databinding.AccountDetailActivityHeaderBinding;
import com.cxincx.jz.detail.adapter.DetailYearListAdapter;
import com.cxincx.jz.detail.search.SearchActivity;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapLoadingActivity;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.cycle.CycleActivity;
import java.util.Calendar;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class AccountDetailActivity extends SelectDialogWrapLoadingActivity<AccountDetailViewModel> {
    public static final String TIP = "account_detail_credit_tip";
    public com.cxincx.jz.detail.base.l mBatchUiHelper;
    public AccountDetailActivityBinding mBinding;
    public AccountDetailActivityHeaderBinding mHeaderBinding;
    public final x3.d mVoiceRecordHelper = new x3.d();
    public DetailYearListAdapter mYearAdapter;

    /* JADX INFO: renamed from: com.cxincx.jz.account.AccountDetailActivity$10, reason: invalid class name */
    public class AnonymousClass10 implements Observer<List<com.cxincx.jz.detail.vm.f>> {
        public AccountDetailActivity _outer() { return AccountDetailActivity.this; }
        public AnonymousClass10() {
        }

        /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
        /* JADX DEBUG: Multi-variable search result rejected for r10v15, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r14v1, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r15v1, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r1v14, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r1v18, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r1v42, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r4v104, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r4v27, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r4v32, resolved type: ViewModel */
        /* JADX WARN: Multi-variable type inference failed */
        public void onChanged(List<com.cxincx.jz.detail.vm.f> list) {
            String string;
            int i10 = 1;
            AccountDetailActivity.this.dismissContentLoading();
            AccountEntity accountEntity = ((AccountDetailViewModel) AccountDetailActivity.this.getViewModel()).getAccountEntity();
            int i11 = 0;
            int i12 = 2;
            if (accountEntity.type == 2) {
                AccountDetailActivity.this.mHeaderBinding.tvTitle.setText(AccountDetailActivity.this.getString(com.cxincx.jz.R.string.account_detail_balance_credit, com.cxincx.jz.setting.currency.c.d(accountEntity.currency).name));
                AccountDetailActivity.this.mHeaderBinding.layoutCredit.setVisibility(0);
                AccountDetailActivity.this.mHeaderBinding.layoutNormal.setVisibility(8);
            } else {
                AccountDetailActivity.this.mHeaderBinding.tvTitle.setText(AccountDetailActivity.this.getString(com.cxincx.jz.R.string.account_detail_balance_normal, com.cxincx.jz.setting.currency.c.d(accountEntity.currency).name));
                AccountDetailActivity.this.mHeaderBinding.layoutCredit.setVisibility(8);
                AccountDetailActivity.this.mHeaderBinding.layoutNormal.setVisibility(0);
            }
            if (AccountDetailActivity.this.mYearAdapter == null) {
                AccountDetailActivity accountDetailActivity = AccountDetailActivity.this;
                accountDetailActivity.mYearAdapter = new DetailYearListAdapter(accountDetailActivity.getActivity(), list, ((AccountDetailViewModel) AccountDetailActivity.this.getViewModel()).getSelectSet());
                AccountDetailActivity.this.mYearAdapter.setAccountDetail(true, accountEntity);
                AccountDetailActivity.this.mYearAdapter.setSelectMode(((AccountDetailViewModel) AccountDetailActivity.this.getViewModel()).isBatchMode());
                AccountDetailActivity.this.mBinding.rvList.setAdapter(AccountDetailActivity.this.mYearAdapter);
                AccountDetailActivity.this.mYearAdapter.expandFirstParent();
            } else {
                AccountDetailActivity.this.mYearAdapter.getAccountEntity().currency = accountEntity.currency;
                AccountDetailActivity.this.mYearAdapter.updateData(list);
            }
            if (accountEntity.type == 0 || TextUtils.isEmpty(accountEntity.cardNum)) {
                AccountDetailActivity.this.mHeaderBinding.layoutCardNumber.setVisibility(8);
            } else {
                AccountDetailActivity.this.mHeaderBinding.layoutCardNumber.setVisibility(0);
                String str = accountEntity.cardNum;
                if (TextUtils.isEmpty(str)) {
                    string = "";
                } else {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i13 = 0; i13 < charArray.length; i13++) {
                        if (i13 != 0 && i13 % 4 == 0) {
                            sb.append(" ");
                        }
                        sb.append(charArray[i13]);
                    }
                    string = sb.toString();
                }
                AccountDetailActivity.this.mHeaderBinding.tvCard.setText(string);
            }
            String expireDay = ((AccountDetailViewModel) AccountDetailActivity.this.getViewModel()).getExpireDay(AccountDetailActivity.this.getActivity());
            if (expireDay == null) {
                AccountDetailActivity.this.mHeaderBinding.layoutExpire.setVisibility(8);
            } else {
                AccountDetailActivity.this.mHeaderBinding.layoutExpire.setVisibility(0);
                AccountDetailActivity.this.mHeaderBinding.tvExpire.setText(Html.fromHtml(expireDay));
                AccountDetailActivity.this.mHeaderBinding.layoutExpire.setOnClickListener(new n(this, i11));
            }
            AccountDetailViewModel accountDetailViewModel = (AccountDetailViewModel) AccountDetailActivity.this.getViewModel();
            double sumBalance = accountDetailViewModel.getSumBalance();
            if (((AccountDetailViewModel) AccountDetailActivity.this.getViewModel()).getAccountEntity().type == 2) {
                if (sumBalance != 0.0d) {
                    sumBalance *= -1.0d;
                }
                com.bumptech.glide.manager.t tVarG = accountEntity.g();
                AccountDetailActivity.this.mHeaderBinding.tvBillingDay.setText(o1.h.p(((Calendar) tVarG.d).getTimeInMillis()));
                AccountDetailActivity.this.mHeaderBinding.tvRepayDay.setText(o1.h.p(((Calendar) tVarG.f1029b).getTimeInMillis()));
                AccountDetailActivity.this.mHeaderBinding.tvLimitBalance.setText(com.cxincx.jz.utils.b.e(accountEntity.maxLimit - sumBalance));
                if (((AccountDetailViewModel) AccountDetailActivity.this.getViewModel()).getAccountEntity().installment > 0.0d) {
                    AccountDetailActivity.this.mHeaderBinding.tvTitle.setText(AccountDetailActivity.this.getString(com.cxincx.jz.R.string.account_detail_installment, com.cxincx.jz.setting.currency.c.d(accountEntity.currency).name, com.cxincx.jz.utils.b.e(sumBalance - ((AccountDetailViewModel) AccountDetailActivity.this.getViewModel()).getAccountEntity().installment), com.cxincx.jz.utils.b.e(((AccountDetailViewModel) AccountDetailActivity.this.getViewModel()).getAccountEntity().installment)));
                    AccountDetailActivity.this.mHeaderBinding.tvTitle.setOnClickListener(new n(this, i10));
                } else {
                    AccountDetailActivity.this.mHeaderBinding.tvTitle.setText(AccountDetailActivity.this.getString(com.cxincx.jz.R.string.account_detail_balance_credit, com.cxincx.jz.setting.currency.c.d(accountEntity.currency).name));
                    AccountDetailActivity.this.mHeaderBinding.tvTitle.setOnClickListener(null);
                }
                if (accountEntity.sumRepayCurrency > 0) {
                    AccountDetailActivity.this.mHeaderBinding.layoutRepay.setVisibility(0);
                    AccountDetailActivity.this.mHeaderBinding.tvRepayAmount.setText(com.cxincx.jz.utils.b.e(accountEntity.sumRepayCurrency));
                } else {
                    AccountDetailActivity.this.mHeaderBinding.layoutRepay.setVisibility(8);
                }
                AccountDetailActivity.this.mHeaderBinding.layoutCreditFee.setOnClickListener(new n(this, i12));
                AccountDetailActivity.this.updateCreditFee();
            } else {
                if (((AccountDetailViewModel) AccountDetailActivity.this.getViewModel()).getAccountEntity().type == 7 && com.cxincx.jz.core.util.d.z(0.0d, sumBalance)) {
                    AccountDetailActivity.this.mHeaderBinding.layoutRepay.setVisibility(0);
                    if (sumBalance > 0.0d) {
                        AccountDetailActivity.this.mHeaderBinding.tvRepayAmount.setText(com.cxincx.jz.utils.b.e(sumBalance));
                        AccountDetailActivity.this.mHeaderBinding.tvRepayTitle.setText(com.cxincx.jz.R.string.account_credit_repay_title2);
                        AccountDetailActivity.this.mHeaderBinding.btnRepay.setText(com.cxincx.jz.R.string.account_credit_repay1);
                        AccountDetailActivity.this.mHeaderBinding.btnInstallment.setText(com.cxincx.jz.R.string.account_credit_ins2);
                    } else {
                        AccountDetailActivity.this.mHeaderBinding.tvRepayAmount.setText(com.cxincx.jz.utils.b.e(-sumBalance));
                        AccountDetailActivity.this.mHeaderBinding.tvRepayTitle.setText(com.cxincx.jz.R.string.account_credit_repay_title);
                        AccountDetailActivity.this.mHeaderBinding.btnRepay.setText(com.cxincx.jz.R.string.account_credit_repay);
                        AccountDetailActivity.this.mHeaderBinding.btnInstallment.setText(com.cxincx.jz.R.string.account_credit_ins1);
                    }
                } else {
                    AccountDetailActivity.this.mHeaderBinding.layoutRepay.setVisibility(8);
                }
                AccountDetailActivity.this.mHeaderBinding.tvCreditFeeCompleted.setVisibility(8);
                AccountDetailActivity.this.mHeaderBinding.layoutCreditFee.setVisibility(8);
                AccountDetailActivity.this.mHeaderBinding.tvMonthIncome.setText(com.cxincx.jz.utils.b.e(accountDetailViewModel.getSumIncome()));
                AccountDetailActivity.this.mHeaderBinding.tvMonthSpeeding.setText(com.cxincx.jz.utils.b.e(accountDetailViewModel.getSumSpeeding()));
                if (((AccountDetailViewModel) AccountDetailActivity.this.getViewModel()).getAccountEntity().type != 7) {
                    AccountDetailActivity.this.mHeaderBinding.tvTitle.setText(AccountDetailActivity.this.getString(com.cxincx.jz.R.string.account_detail_balance_normal, com.cxincx.jz.setting.currency.c.d(accountEntity.currency).name));
                } else if (sumBalance >= 0.0d) {
                    AccountDetailActivity.this.mHeaderBinding.tvTitle.setText(AccountDetailActivity.this.getString(com.cxincx.jz.R.string.account_need_income, com.cxincx.jz.setting.currency.c.d(accountEntity.currency).name));
                } else {
                    sumBalance *= -1.0d;
                    AccountDetailActivity.this.mHeaderBinding.tvTitle.setText(AccountDetailActivity.this.getString(com.cxincx.jz.R.string.account_need_speeding, com.cxincx.jz.setting.currency.c.d(accountEntity.currency).name));
                }
            }
            AccountDetailActivity.this.updateBalance(sumBalance);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void saveBalance(String str, boolean z4) {
        if (!TextUtils.isEmpty(str)) {
            double dB = com.cxincx.jz.core.util.d.B(str);
            updateBalance(dB);
            if (((AccountDetailViewModel) getViewModel()).getAccountEntity().type == 2) {
                dB = com.cxincx.jz.core.util.d.A(dB * (-1.0d));
            }
            ((AccountDetailViewModel) getViewModel()).handleBalanceEdit(dB, z4);
        }
        ((AccountDetailViewModel) getViewModel()).saveBalanceEditCheck(z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteItemDialog(List<com.cxincx.jz.detail.vm.f> list, int i10, int i11) {
        DetailEntity detailEntity = (DetailEntity) list.get(i10).f1093a.get(i11);
        com.cxincx.jz.account.vm.b.u(this, detailEntity, true, new com.cxincx.jz.detail.widget.s() {
            public void j() { AccountDetailActivity.this.mBatchUiHelper.d(detailEntity); }
            public void onDelete() { ((AccountDetailViewModel) AccountDetailActivity.this.getViewModel()).deleteEntity(detailEntity); }
        });
    }

    public static void start(Context context, AccountEntity accountEntity) {
        Intent intent = new Intent(context, (Class<?>) AccountDetailActivity.class);
        intent.putExtra("init", accountEntity.id);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateAccountInfo() {
        AccountDetailViewModel accountDetailViewModel = (AccountDetailViewModel) getViewModel();
        setActionBarTitle(accountDetailViewModel.getAccountEntity().name);
        getSupportActionBar().setSubtitle(accountDetailViewModel.getAccountEntity().remark);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBalance(double d) {
        String strE = com.cxincx.jz.utils.b.e(d);
        if (strE.indexOf(".") != -1) {
            this.mHeaderBinding.tvMonthBalance1.setText(strE.substring(0, strE.indexOf(".")));
            this.mHeaderBinding.tvMonthBalance2.setText(strE.substring(strE.indexOf(".")));
        } else {
            this.mHeaderBinding.tvMonthBalance1.setText(strE);
            this.mHeaderBinding.tvMonthBalance2.setText("");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateCreditFee() {
        if (((AccountDetailViewModel) getViewModel()).getCreditFeeInfo() == null) {
            this.mHeaderBinding.layoutCreditFee.setVisibility(8);
            this.mHeaderBinding.tvCreditFeeCompleted.setVisibility(8);
        } else if (((AccountDetailViewModel) getViewModel()).getCreditFeeInfo().f1232a) {
            this.mHeaderBinding.layoutCreditFee.setVisibility(8);
            this.mHeaderBinding.tvCreditFeeCompleted.setVisibility(0);
        } else {
            this.mHeaderBinding.layoutCreditFee.setVisibility(0);
            this.mHeaderBinding.tvCreditFeeCompleted.setVisibility(8);
            this.mHeaderBinding.tvCreditFee.setText(((AccountDetailViewModel) getViewModel()).getCreditFeeInfo().f1233b);
            this.mHeaderBinding.layoutCreditFee.setOnClickListener(new o(this, 0));
        }
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/cxincx/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(AccountDetailViewModel accountDetailViewModel) {
        return accountDetailViewModel.getAccountEntity() != null;
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public void initContentView() {
        AccountDetailActivityBinding accountDetailActivityBindingInflate = AccountDetailActivityBinding.inflate(getLayoutInflater());
        this.mBinding = accountDetailActivityBindingInflate;
        setContentView(accountDetailActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.l(com.cxincx.jz.R.dimen.has_batch_list_bottom_margin), this.mBinding.rvList);
        u2.b.a(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.fab);
        u2.b.b(0, this.mBinding.layoutEdit.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(AccountDetailViewModel accountDetailViewModel) {
        updateAccountInfo();
        w3.a.a(this.mBinding.fab);
        this.mBinding.fab.setOnClickListener(new o(this, 1));
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        int i10 = 5;
        this.mBinding.rvList.setOnItemLongClickListener(new j7.d(i10, this, accountDetailViewModel));
        this.mBinding.rvList.setOnItemClickListener((i11, view) -> {
            if (!this.mYearAdapter.isParentItem(i11)) {
                int parentItemPosition = this.mYearAdapter.getParentItemPosition(i11);
                DetailEntity detailEntity = (DetailEntity) ((com.cxincx.jz.detail.vm.f) this.mYearAdapter.getGroupList().get(parentItemPosition)).f1093a.get(this.mYearAdapter.getChildItemPosition(i11));
                if (!accountDetailViewModel.isBatchMode()) {
                    com.cxincx.jz.detail.DetailCreateStarter.startToEdit(this.getActivity(), detailEntity);
                } else {
                    accountDetailViewModel.selectItem(detailEntity);
                    this.mYearAdapter.notifyItemChanged(i11);
                }
            } else {
                this.mYearAdapter.handleOnClickParent(i11);
            }
        });
        AccountDetailActivityHeaderBinding accountDetailActivityHeaderBindingInflate = AccountDetailActivityHeaderBinding.inflate(getLayoutInflater(), this.mBinding.rvList, false);
        this.mHeaderBinding = accountDetailActivityHeaderBindingInflate;
        this.mBinding.rvList.addHeaderView(accountDetailActivityHeaderBindingInflate.getRoot());
        this.mHeaderBinding.layoutCardNumber.setOnClickListener(new o(this, 2));
        this.mHeaderBinding.layoutAmount.setOnLongClickListener(new r(0, this));
        this.mHeaderBinding.layoutAmount.setOnClickListener(new o(this, 3));
        this.mHeaderBinding.btnRepay.setOnClickListener(new o(this, 4));
        this.mHeaderBinding.btnInstallment.setOnClickListener(new o(this, 5));
        if (accountDetailViewModel.getAccountEntity().type == 2) {
            this.mHeaderBinding.tvTips.autoVisibility(TIP);
        } else {
            this.mHeaderBinding.tvTips.setVisibility(8);
        }
        accountDetailViewModel.getDetailList().observe(this, new AnonymousClass10());
        accountDetailViewModel.getCreditFeeInfoLiveData().observe(this, new Observer<com.cxincx.jz.account.vm.l>() { // from class: com.cxincx.jz.account.AccountDetailActivity.11
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(com.cxincx.jz.account.vm.l lVar) {
                if (AccountDetailActivity.this.mHeaderBinding == null) {
                    return;
                }
                AccountDetailActivity.this.updateCreditFee();
            }
        });
        this.mVoiceRecordHelper.d(this, this.mBinding.fab);
        this.mVoiceRecordHelper.f9426a = accountDetailViewModel.getAccountEntity();
        com.cxincx.jz.detail.base.l lVar = new com.cxincx.jz.detail.base.l(this, this.mBinding.layoutEdit, accountDetailViewModel, new b(1, this));
        this.mBatchUiHelper = lVar;
        lVar.a();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public AccountDetailViewModel initViewModel(Bundle bundle) {
        AccountDetailViewModel accountDetailViewModel = (AccountDetailViewModel) new ViewModelProvider(this).get(AccountDetailViewModel.class);
        accountDetailViewModel.init(getIntent().getLongExtra("init", -1L));
        return accountDetailViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onBackPressedCompat() {
        if (!((AccountDetailViewModel) getViewModel()).isBatchMode()) {
            return false;
        }
        this.mBatchUiHelper.d(null);
        return true;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.activity_menu_account_detail, menu);
        AccountEntity accountEntity = ((AccountDetailViewModel) getViewModel()).getAccountEntity();
        boolean z4 = false;
        boolean z7 = accountEntity != null && accountEntity.type == 2;
        menu.findItem(com.cxincx.jz.R.id.action_installment).setVisible(z7);
        menu.findItem(com.cxincx.jz.R.id.action_credit_fee).setVisible(z7);
        menu.findItem(com.cxincx.jz.R.id.action_mask).setVisible(z7);
        MenuItem menuItemFindItem = menu.findItem(com.cxincx.jz.R.id.action_hide);
        if (accountEntity == null || accountEntity.hideType != 0) {
            menuItemFindItem.setVisible(false);
        } else {
            menuItemFindItem.setVisible(true);
            menuItemFindItem.setTitle(accountEntity.isHide ? com.cxincx.jz.R.string.account_hidden_cancel : com.cxincx.jz.R.string.account_hidden);
        }
        MenuItem menuItemFindItem2 = menu.findItem(com.cxincx.jz.R.id.action_balance_tip);
        if (accountEntity != null && accountEntity.type != 7) {
            z4 = true;
        }
        menuItemFindItem2.setVisible(z4);
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
        this.mVoiceRecordHelper.e();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventAccountUpdate(z2.e eVar) {
        if (eVar.f9571b) {
            invalidateOptionsMenu();
            return;
        }
        ((AccountDetailViewModel) getViewModel()).init(((AccountDetailViewModel) getViewModel()).getAccountEntity().id);
        updateAccountInfo();
        invalidateOptionsMenu();
        ((AccountDetailViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventCreditManageFeeUpdate(z2.f fVar) {
        ((AccountDetailViewModel) getViewModel()).loadCreditManageFeeDataAsync();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDeleteAccount(z2.b bVar) {
        if (bVar.f9567a.id == ((AccountDetailViewModel) getViewModel()).getAccountEntity().id) {
            finish();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailUpdate(k3.g gVar) {
        if (gVar.f7173a == 4) {
            ((AccountDetailViewModel) getViewModel()).selectNone();
            this.mBinding.layoutEdit.ckbAll.setChecked(false);
        }
        ((AccountDetailViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v13, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v16, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v19, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v22, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v24, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v27, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v30, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId != com.cxincx.jz.R.id.action_edit) {
            this.mHeaderBinding.tvTips.hide();
        }
        if (itemId == com.cxincx.jz.R.id.action_search) {
            SearchActivity.start(this, ((AccountDetailViewModel) getViewModel()).getAccountEntity().id);
            return true;
        }
        if (itemId == com.cxincx.jz.R.id.action_edit) {
            AccountEditActivity.startToEdit(this, ((AccountDetailViewModel) getViewModel()).getAccountEntity());
            return true;
        }
        if (itemId == com.cxincx.jz.R.id.action_installment) {
            CycleActivity.start(this, ((AccountDetailViewModel) getViewModel()).getAccountEntity().id);
            return true;
        }
        if (itemId == com.cxincx.jz.R.id.action_mask) {
            ((AccountDetailViewModel) getViewModel()).markRepay(this);
            return true;
        }
        if (itemId == com.cxincx.jz.R.id.action_credit_fee) {
            CreditManageFeeActivity.start(this, ((AccountDetailViewModel) getViewModel()).getAccountEntity().id);
            return true;
        }
        if (itemId == com.cxincx.jz.R.id.action_balance_tip) {
            AccountBalanceNotifyActivity.start(this, ((AccountDetailViewModel) getViewModel()).getAccountEntity().id);
            return true;
        }
        if (itemId == com.cxincx.jz.R.id.action_expire_tip) {
            AccountExpireNotifyActivity.start(this, ((AccountDetailViewModel) getViewModel()).getAccountEntity().id);
            return true;
        }
        if (itemId == com.cxincx.jz.R.id.action_reconciliation) {
            if (com.cxincx.jz.core.state.d.s().rc < s5.a.i()) {
                AccountDetailCheckActivity.start(this, ((AccountDetailViewModel) getViewModel()).getAccountEntity().id);
                return true;
            }
            o1.a.w(this, 21, new d(2, this), null, true);
            return true;
        }
        if (itemId == com.cxincx.jz.R.id.action_delete) {
            AccountEditActivity.showDeleteAccountDialog(this, ((AccountDetailViewModel) getViewModel()).getAccountEntity());
            return true;
        }
        if (itemId != com.cxincx.jz.R.id.action_hide) {
            return super.onOptionsItemSelected(menuItem);
        }
        ((AccountDetailViewModel) getViewModel()).hideAccount();
        return true;
    }
    public void onStart() {
        super.onStart();
        kotlin.reflect.w.z(this);
    }
    public void onStop() {
        super.onStop();
        this.mVoiceRecordHelper.f();
    }
}
