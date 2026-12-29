package com.ledger.jz.setting.cycle;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ledger.jz.detail.DetailListActivity;
import com.ledger.jz.detail.vm.DetailListViewModel;
import com.ledger.jz.detail.vm.DetailQueryModel;
import com.ledger.jz.entity.CycleEntity;

/* JADX INFO: loaded from: classes3.dex */
public class CycleListActivity extends DetailListActivity {
    public CycleEntity mCycleEntity;

    public static void start(Context context, long j3) {
        DetailQueryModel detailQueryModel = new DetailQueryModel();
        detailQueryModel.D = j3;
        detailQueryModel.F = true;
        detailQueryModel.f1563x = 3;
        detailQueryModel.f1544a = context.getString(com.ledger.jz.R.string.cycle_list_title);
        detailQueryModel.f1545b = com.ledger.jz.R.string.cycle_list_empty;
        detailQueryModel.c = false;
        detailQueryModel.f1547f = false;
        detailQueryModel.f1546e = false;
        detailQueryModel.d = true;
        detailQueryModel.g = false;
        Intent intent = new Intent(context, (Class<?>) CycleListActivity.class);
        intent.putExtra("init", detailQueryModel);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/ledger/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(DetailListViewModel detailListViewModel) {
        return detailListViewModel.getSearchModel().D > 0;
    }
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 0 && i11 == -1) {
            finish();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        CycleEntity cycleEntity = (CycleEntity) com.ledger.jz.core.db.h.n(CycleEntity.class).d(((DetailListViewModel) getViewModel()).getSearchModel().D);
        this.mCycleEntity = cycleEntity;
        if (cycleEntity == null || !cycleEntity.f()) {
            return;
        }
        setActionBarTitle(com.ledger.jz.R.string.cycle_list_title_installment);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        CycleEntity cycleEntity = this.mCycleEntity;
        if (cycleEntity == null || cycleEntity.f()) {
            return true;
        }
        getMenuInflater().inflate(com.ledger.jz.R.menu.common_action_menu_edit, menu);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r8v16, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r8v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_edit) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.mCycleEntity.f()) {
            startActivityForResult(InstallmentCreateActivity.create(this, ((DetailListViewModel) getViewModel()).getSearchModel().D, -1L, this.mCycleEntity.h()), 0);
            return true;
        }
        if (this.mCycleEntity.cycleType == 3) {
            startActivityForResult(FamilyCardActivity.create(this, ((DetailListViewModel) getViewModel()).getSearchModel().D), 0);
            return true;
        }
        startActivityForResult(CycleEditActivity.create(this, ((DetailListViewModel) getViewModel()).getSearchModel().D), 0);
        return true;
    }
}
