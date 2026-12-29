package a2;

import android.app.Dialog;
import android.text.TextUtils;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.ledger.jz.account.vm.AccountDetailCheckViewModel;
import com.ledger.jz.book.BookCoverActivity;
import com.ledger.jz.book.BookEditActivity;
import com.ledger.jz.book.BookTemplateActivity;
import com.ledger.jz.book.vm.BookEditViewModel;
import com.ledger.jz.detail.selector.BookSelectDialog;
import com.ledger.jz.detail.selector.MemberSelectDialog;
import com.ledger.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.ledger.jz.detail.setting.DetailCommonRemarkManageActivity;
import com.ledger.jz.detail.setting.vm.DetailCommonRemarkViewModel;
import com.ledger.jz.detail.vm.DetailCurrencyViewModel;
import com.ledger.jz.detail.widget.u;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.CurrencyEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.main.budget.BudgetEditActivity;
import com.ledger.jz.main.budget.BudgetFragment;
import com.ledger.jz.main.budget.BudgetTransferActivity;
import com.ledger.jz.main.budget.vm.BudgetEditViewModel;
import com.ledger.jz.setting.cycle.m;
import com.ledger.jz.setting.member.vm.MemberManageViewModel;
import com.hjq.toast.Toaster;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements com.yanzhenjie.recyclerview.e, v2.a, com.ledger.base.adapter.e, com.ledger.jz.widget.dialog.b, com.ledger.jz.widget.c, l5.e, com.ledger.jz.widget.dialog.c, com.ledger.base.widget.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9b;

    public a(int i10) {
        this.f8a = i10;
        switch (i10) {
            case 2:
                break;
            default:
                try { this.f9b = new l5.a(26); } catch (Exception ignored) {}
                break;
        }
    }

    public /* synthetic */ a(int i10, Object obj) {
        this.f8a = i10;
        this.f9b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.main.budget.BudgetFragment.b(com.ledger.jz.main.budget.BudgetFragment):com.ledger.jz.databinding.BudgetFragmentBinding */
    public void a(boolean z4) {
        LottieAnimationView lottieAnimationView;
        BudgetFragment budgetFragment = (BudgetFragment) this.f9b;
        budgetFragment.mBinding.emptyView.setVisibility(z4 ? 0 : 8);
        if (!z4 || (lottieAnimationView = budgetFragment.mBinding.emptyView.f2425b) == null) {
            return;
        }
        lottieAnimationView.setProgress(0.0f);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.account.vm.AccountDetailViewModel.b(com.ledger.jz.account.vm.AccountDetailViewModel):com.ledger.jz.entity.AccountEntity */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.account.vm.AccountEditViewModel.a(com.ledger.jz.account.vm.AccountEditViewModel):com.ledger.jz.entity.AccountEntity */
    public boolean b(Object obj) {
        switch (this.f8a) {
            case 1:
                DetailEntity detailEntity = (DetailEntity) obj;
                long[] jArr = (long[]) this.f9b;
                boolean zB = k0.a.A(jArr, 0L) ? k0.a.B(detailEntity.tags) : false;
                if (zB || !k0.a.C(detailEntity.tags)) {
                    return zB;
                }
                Iterator<TagEntity> it = detailEntity.tags.iterator();
                while (it.hasNext()) {
                    if (k0.a.A(jArr, it.next().id)) {
                        return true;
                    }
                }
                return zB;
            case 6:
                DetailEntity detailEntity2 = (DetailEntity) obj;
                return !DetailEntity.w(detailEntity2.detailType) || ((AccountDetailCheckViewModel) ((a8.c) this.f9b).f49b).mAccountEntity.id == detailEntity2.account.getTargetId();
            case 7:
                DetailEntity detailEntity3 = (DetailEntity) obj;
                return !DetailEntity.w(detailEntity3.detailType) || ((com.ledger.jz.account.vm.g) this.f9b).f1214b.mAccountEntity.id == detailEntity3.account.getTargetId();
            case 8:
                DetailEntity detailEntity4 = (DetailEntity) obj;
                return !DetailEntity.w(detailEntity4.detailType) || ((com.ledger.jz.account.vm.i) this.f9b).f1226m.entity.id == detailEntity4.account.getTargetId();
            default:
                DetailEntity detailEntity5 = (DetailEntity) obj;
                return !DetailEntity.w(detailEntity5.detailType) || ((AccountEntity) this.f9b).id == detailEntity5.account.getTargetId();
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.widget.DetailCurrencyActivity.i(com.ledger.jz.detail.widget.DetailCurrencyActivity, com.ledger.jz.detail.vm.DetailCurrencyViewModel):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.main.budget.BudgetEditActivity.h(com.ledger.jz.main.budget.BudgetEditActivity):com.ledger.jz.databinding.BudgetCreateActivityBinding */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.main.budget.BudgetTransferActivity.h(com.ledger.jz.main.budget.BudgetTransferActivity):com.ledger.jz.databinding.BudgetTransferActivityBinding */
    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void c(String str) {
        switch (this.f8a) {
            case 16:
                com.ledger.jz.detail.widget.d dVar = (com.ledger.jz.detail.widget.d) this.f9b;
                DetailCurrencyViewModel detailCurrencyViewModel = dVar.f1644b;
                detailCurrencyViewModel.setCurrencyAmount(com.ledger.jz.core.util.d.C(str));
                dVar.c.updateView(detailCurrencyViewModel);
                break;
            case 17:
            case 21:
            case 22:
            case 23:
            default:
                ((BudgetTransferActivity) ((com.ledger.jz.book.a) this.f9b).f1245b).mBinding.tvAmount.setText(str);
                break;
            case 18:
                com.ledger.jz.detail.widget.d dVar2 = (com.ledger.jz.detail.widget.d) this.f9b;
                DetailCurrencyViewModel detailCurrencyViewModel2 = dVar2.f1644b;
                detailCurrencyViewModel2.setAmount(com.ledger.jz.core.util.d.C(str));
                dVar2.c.updateView(detailCurrencyViewModel2);
                break;
            case 19:
                com.ledger.jz.detail.widget.d dVar3 = (com.ledger.jz.detail.widget.d) this.f9b;
                DetailCurrencyViewModel detailCurrencyViewModel3 = dVar3.f1644b;
                detailCurrencyViewModel3.setAccountAmount(com.ledger.jz.core.util.d.C(str));
                dVar3.c.updateView(detailCurrencyViewModel3);
                break;
            case 20:
                com.ledger.jz.detail.widget.d dVar4 = (com.ledger.jz.detail.widget.d) this.f9b;
                DetailCurrencyViewModel detailCurrencyViewModel4 = dVar4.f1644b;
                detailCurrencyViewModel4.setAccountAmount2(com.ledger.jz.core.util.d.C(str));
                dVar4.c.updateView(detailCurrencyViewModel4);
                break;
            case 24:
                BudgetEditActivity budgetEditActivity = ((com.ledger.jz.main.budget.d) this.f9b).c;
                budgetEditActivity.mBinding.tvAmount.setText(str);
                ((BudgetEditViewModel) budgetEditActivity.getViewModel()).getEntity().amount = com.ledger.jz.core.util.d.B(str);
                budgetEditActivity.updateAmountInfo();
                break;
            case 25:
                BudgetEditActivity budgetEditActivity2 = ((com.ledger.jz.main.budget.e) this.f9b).f1976b;
                budgetEditActivity2.mBinding.tvAmountOver.setText(str);
                ((BudgetEditViewModel) budgetEditActivity2.getViewModel()).getEntity().carryOverAmount = com.ledger.jz.core.util.d.B(str);
                budgetEditActivity2.updateAmountInfo();
                break;
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.book.BookCoverActivity.h(com.ledger.jz.book.BookCoverActivity):java.util.List */
    public void e(int i10, View view) {
        BookCoverActivity bookCoverActivity = (BookCoverActivity) this.f9b;
        bookCoverActivity.save((String) bookCoverActivity.mList.get(i10));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void f(Dialog dialog, String str) {
        if (TextUtils.isEmpty(str)) {
            Toaster.show(com.ledger.jz.R.string.setting_remark_common_hint);
            return;
        }
        dialog.dismiss();
        DetailCommonRemarkManageActivity detailCommonRemarkManageActivity = (DetailCommonRemarkManageActivity) this.f9b;
        ((DetailCommonRemarkViewModel) detailCommonRemarkManageActivity.getViewModel()).addRemark(str);
        ((DetailCommonRemarkViewModel) detailCommonRemarkManageActivity.getViewModel()).loadData();
    }
    public void g(Date date) {
        switch (this.f8a) {
            case 26:
                com.ledger.jz.main.budget.d dVar = (com.ledger.jz.main.budget.d) this.f9b;
                BudgetEditViewModel budgetEditViewModel = dVar.f1974b;
                budgetEditViewModel.getEntity().startDate = m.o(date);
                dVar.c.mBinding.tvStartDate.setText(o1.h.v(budgetEditViewModel.getEntity().startDate.getTime()));
                break;
            default:
                com.ledger.jz.main.budget.d dVar2 = (com.ledger.jz.main.budget.d) this.f9b;
                BudgetEditViewModel budgetEditViewModel2 = dVar2.f1974b;
                budgetEditViewModel2.getEntity().endDate = m.n(date);
                dVar2.c.mBinding.tvEndDate.setText(o1.h.v(budgetEditViewModel2.getEntity().endDate.getTime()));
                break;
        }
    }
    public int getUInt16() {
        return 0;
    }
    public void h(long j3) {
        switch (this.f8a) {
            case 15:
                com.ledger.jz.account.p pVar = (com.ledger.jz.account.p) this.f9b;
                ((DetailEntity) pVar.f1180b).borrowDate = new Date(j3);
                ((com.ledger.jz.main.home.f) pVar.c).i(null);
                break;
            default:
                Date date = new Date(j3);
                DetailEntity detailEntity = (DetailEntity) this.f9b;
                detailEntity.time = date;
                com.ledger.jz.core.db.h.n(DetailEntity.class).j(detailEntity);
                com.ledger.jz.core.db.m.h();
                break;
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.selector.BookSelectDialog.access$200(com.ledger.jz.detail.selector.BookSelectDialog):com.ledger.jz.detail.selector.base.b */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.selector.MemberSelectDialog.d(com.ledger.jz.detail.selector.MemberSelectDialog):com.ledger.jz.detail.selector.base.a */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.widget.DetailRemarkDialog.b(com.ledger.jz.detail.widget.DetailRemarkDialog):com.ledger.jz.databinding.DetailRemarkDialogBinding */
    /* JADX DEBUG: Multi-variable search result rejected for r4v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v8, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void k(View view, int i10, Object obj, int i11) {
        switch (this.f8a) {
            case 11:
                BookTemplateActivity bookTemplateActivity = (BookTemplateActivity) this.f9b;
                bookTemplateActivity.startActivity(BookEditActivity.getIntentForCreate(bookTemplateActivity.getActivity(), bookTemplateActivity.getIntent().getStringExtra("init"), ((com.ledger.jz.book.m) obj).d));
                break;
            case 12:
                AccountBookEntity accountBookEntity = (AccountBookEntity) obj;
                BookSelectDialog bookSelectDialog = (BookSelectDialog) this.f9b;
                if (i11 != 0) {
                    bookSelectDialog.showChildItemEditActivity();
                    break;
                } else if (accountBookEntity != null) {
                    if (!accountBookEntity.disable) {
                        ((BaseManageEntitySelectDialog) bookSelectDialog).mListener.j(accountBookEntity.id, accountBookEntity);
                        bookSelectDialog.dismiss();
                    } else {
                        Toaster.show(com.ledger.jz.R.string.currency_show_other_tip2);
                    }
                    break;
                }
                break;
            case 13:
                MemberEntity memberEntity = (MemberEntity) obj;
                MemberSelectDialog memberSelectDialog = (MemberSelectDialog) this.f9b;
                if (i11 != 0) {
                    memberSelectDialog.showChildItemEditActivity();
                    break;
                } else if (memberEntity != null) {
                    if (!((MemberManageViewModel) memberSelectDialog.getViewModel()).isSingleMode()) {
                        ((MemberManageViewModel) memberSelectDialog.getViewModel()).selectForAmount(memberEntity);
                        memberSelectDialog.updateOnAmountChanged();
                    } else {
                        ((MemberManageViewModel) memberSelectDialog.getViewModel()).selectSingleForAmount(memberEntity);
                        memberSelectDialog.mCallback.d(((MemberManageViewModel) memberSelectDialog.getViewModel()).getSelectedItems());
                        memberSelectDialog.dismiss();
                    }
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null) {
                    u uVar = (u) this.f9b;
                    uVar.d.mBinding.edtRemark.setText(str);
                    uVar.d.mBinding.edtRemark.setSelection(str.length());
                }
                break;
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.book.BookEditActivity.h(com.ledger.jz.book.BookEditActivity):com.ledger.jz.databinding.BookCreateActivityBinding */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void l(int i10, Object obj) {
        switch (this.f8a) {
            case 10:
                com.ledger.jz.book.b bVar = (com.ledger.jz.book.b) ((a8.c) this.f9b).f49b;
                ((BookEditViewModel) bVar.c.getViewModel()).getEntity().currency = (int) ((CurrencyEntity) obj).id;
                bVar.c.mBinding.tvCurrency.setText(com.ledger.jz.setting.currency.c.d(bVar.f1247b.getEntity().currency).name);
                break;
            default:
                com.ledger.jz.detail.widget.d dVar = (com.ledger.jz.detail.widget.d) this.f9b;
                DetailCurrencyViewModel detailCurrencyViewModel = dVar.f1644b;
                detailCurrencyViewModel.setCurrency((int) ((CurrencyEntity) obj).id);
                dVar.c.updateView(detailCurrencyViewModel);
                break;
        }
    }
    public long skip(long j3) throws IOException {
        if (j3 < 0) {
            return 0L;
        }
        long j4 = j3;
        while (j4 > 0) {
            InputStream inputStream = (InputStream) this.f9b;
            long jSkip = inputStream.skip(j4);
            if (jSkip > 0) {
                j4 -= jSkip;
            } else {
                if (inputStream.read() == -1) {
                    break;
                }
                j4--;
            }
        }
        return j3 - j4;
    }
}
