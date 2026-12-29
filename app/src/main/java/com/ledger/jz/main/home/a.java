// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.ledger.jz.main.home;

import android.content.Intent;
import android.view.View;
import com.ledger.jz.core.db.q;
import com.ledger.jz.book.BookManageActivity;
import com.ledger.jz.main.MainActivity;
import com.ledger.jz.main.budget.BudgetActivity;
import com.ledger.jz.main.praise.PraiseDialog;
import com.ledger.jz.main.praise.PraiseModel;
import com.ledger.jz.setting.auto.AutoDraftActivity;
import com.ledger.jz.setting.auto.SmsActivity;
import com.ledger.jz.setting.backup.BackupActivity;
import com.ledger.jz.setting.backup.BackupLoginActivity;
import com.ledger.jz.setting.recycle.RecycleForDetailActivity;
import com.ledger.jz.about.FreeEditionInfo;
import kotlin.text.m;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HomeFragment f1994b;

    public /* synthetic */ a(HomeFragment homeFragment, int i10) {
        this.f1993a = i10;
        this.f1994b = homeFragment;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        HomeFragment homeFragment = this.f1994b;
        switch (this.f1993a) {
            case 0:
                ((MainActivity) homeFragment.getActivity()).openDrawer();
                break;
            case 1:
                homeFragment.startActivity(new Intent(homeFragment.getActivity(), (Class<?>) AutoDraftActivity.class));
                break;
            case 2:
                homeFragment.startActivity(new Intent(homeFragment.getActivity(), (Class<?>) SmsActivity.class));
                break;
            case 3:
                int backupGuide = ((HomeViewModel) homeFragment.getViewModel()).getBackupGuide();
                if (backupGuide == 1) {
                    com.ledger.jz.widget.dialog.d.g(homeFragment.getActivity(), com.ledger.jz.R.string.menu_backup, com.ledger.jz.R.string.setting_backup_guide_msg1, com.ledger.jz.R.string.setting_backup_guide_msg1_btn, new com.ledger.jz.book.f(8, this));
                } else if (backupGuide != 3) {
                    homeFragment.startActivity(new Intent(homeFragment.getActivity(), (Class<?>) BackupActivity.class));
                } else {
                    BackupLoginActivity.startForAliyunpanToken(homeFragment.getActivity());
                }
                break;
            case 4:
                homeFragment.startActivity(new Intent(homeFragment.getActivity(), (Class<?>) RecycleForDetailActivity.class));
                break;
            case 5:
                homeFragment.clickAddButton();
                break;
            case 6:
                t3.a.i((MainActivity) homeFragment.getActivity());
                break;
            case 7:
                BudgetActivity.start(homeFragment.getContext());
                break;
            case 8:
                BudgetActivity.start(homeFragment.getContext());
                break;
            case 9:
                FreeEditionInfo.showDialog(homeFragment.getXxActivity(), 53);
                break;
            case 10:
                homeFragment.clickAddButton();
                break;
            case 11:
                PraiseDialog praiseDialog = new PraiseDialog(homeFragment.getContext(), null);
                praiseDialog.setCancelClickListener(new f(0, this));
                praiseDialog.show();
                break;
            case 12:
                d3.b.b("praise2", "value", "取消");
                PraiseModel praiseModelO = m.o();
                praiseModelO.count++;
                praiseModelO.time = System.currentTimeMillis();
                com.ledger.jz.core.state.d.A(com.ledger.jz.utils.a.f(praiseModelO), "praise_data");
                homeFragment.mBinding.layoutPraise.hide();
                break;
            case 13:
                com.ledger.jz.core.state.d.A(Boolean.FALSE, "backup_tip_ali_invalid");
                homeFragment.mBinding.layoutBackup.hide();
                break;
            case 14:
                com.ledger.jz.core.state.d.A(Boolean.FALSE, "backup_tip_need_show_web");
                homeFragment.mBinding.layoutBackup.hide();
                break;
            case 15:
                com.ledger.jz.widget.dialog.d.s(homeFragment.getActivity(), homeFragment.getString(com.ledger.jz.R.string.home_book_no_open_tip2, Long.valueOf(q.d(com.ledger.jz.core.state.d.c()))));
                break;
            default:
                homeFragment.startActivity(BookManageActivity.create(homeFragment.getActivity(), false, false));
                break;
        }
    }
}
