package com.cxincx.jz.setting.auto;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.base.XxLoadingActivity;
import com.cxincx.jz.base.adapter.XxObjectAdapter;
import com.cxincx.jz.base.adapter.XxViewHolder;
import com.cxincx.jz.databinding.AutoDraftActivityBinding;
import com.cxincx.jz.databinding.AutoDraftItemBinding;
import com.cxincx.jz.detail.l0;
import com.cxincx.jz.entity.AutoDraftEntity;
import com.cxincx.jz.setting.auto.vm.AutoDraftViewModel;
import com.cxincx.jz.setting.v0;
import com.hjq.toast.Toaster;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class AutoDraftActivity extends XxLoadingActivity<AutoDraftViewModel> {
    public Adapter mAdapter;
    public AutoDraftActivityBinding mBinding;

    public static class Adapter extends XxObjectAdapter<AutoDraftEntity, ViewHolder> {
        public Adapter(Context context, List<AutoDraftEntity> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/cxincx/jz/base/adapter/XxViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            super.doBindViewHolder(viewHolder, i10, i11);
            AutoDraftEntity item = getItem(i10);
            if (item == null) {
                return;
            }
            if (item.read) {
                viewHolder.mBinding.getRoot().setAlpha(0.5f);
                viewHolder.mBinding.tvMask.setVisibility(8);
            } else {
                viewHolder.mBinding.getRoot().setAlpha(1.0f);
                viewHolder.mBinding.tvMask.setVisibility(0);
            }
            viewHolder.mBinding.tvName.setText(item.appName);
            viewHolder.mBinding.imgLogo.setImageResource(item.iconRes);
            viewHolder.mBinding.tvTime.setText(o1.h.h(item.time.getTime(), false, false, false) + " " + o1.h.n(item.time.getTime()) + " " + item.model.data.shop);
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.auto_draft_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends XxViewHolder {
        AutoDraftItemBinding mBinding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = AutoDraftItemBinding.bind(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void clickItem(int i10) {
        AutoDraftEntity item = this.mAdapter.getItem(i10);
        if (!item.read) {
            ((AutoDraftViewModel) getViewModel()).readOne();
            item.read = true;
            com.cxincx.jz.core.db.h.n(AutoDraftEntity.class).j(item);
            this.mAdapter.notifyItemChanged(i10);
            da.e.b().e(new z3.a(0));
        }
        parse(this, item, 3);
    }

    public static void parse(Context context, AutoDraftEntity autoDraftEntity, int i10) {
        com.cxincx.jz.core.util.g.a(new l0(context, autoDraftEntity, i10));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateNum() {
        if (!k0.a.C(((AutoDraftViewModel) getViewModel()).getLiveData().getValue())) {
            this.mBinding.layoutTop.setVisibility(8);
            return;
        }
        this.mBinding.layoutTop.setVisibility(0);
        this.mBinding.tvNum.setText(String.valueOf(((AutoDraftViewModel) getViewModel()).getUnreadNum()));
        this.mBinding.btnReadAll.setVisibility(((AutoDraftViewModel) getViewModel()).getUnreadNum() > 0 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateView(List<AutoDraftEntity> list) {
        updateNum();
        Adapter adapter = this.mAdapter;
        if (adapter != null) {
            adapter.updateData(list);
            return;
        }
        Adapter adapter2 = new Adapter(this, list, 0);
        this.mAdapter = adapter2;
        this.mBinding.rvList.setAdapter(adapter2);
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public void initContentView() {
        AutoDraftActivityBinding autoDraftActivityBindingInflate = AutoDraftActivityBinding.inflate(getLayoutInflater());
        this.mBinding = autoDraftActivityBindingInflate;
        setContentView(autoDraftActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.rvList);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(AutoDraftViewModel autoDraftViewModel) {
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        this.mBinding.rvList.setHasFixedSize(true);
        AutoDraftActivityBinding autoDraftActivityBinding = this.mBinding;
        autoDraftActivityBinding.rvList.setEmptyView(autoDraftActivityBinding.emptyView);
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvList.setOnItemClickListener(new m(this));
        this.mBinding.rvList.setOnItemLongClickListener(new m(this));
        this.mBinding.btnReadAll.setOnClickListener(new com.cxincx.jz.book.a(17, this));
        autoDraftViewModel.getLiveData().observe(this, new Observer<List<AutoDraftEntity>>() { // from class: com.cxincx.jz.setting.auto.AutoDraftActivity.5
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<AutoDraftEntity> list) {
                AutoDraftActivity.this.dismissContentLoading();
                AutoDraftActivity.this.updateView(list);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public AutoDraftViewModel initViewModel(Bundle bundle) {
        return (AutoDraftViewModel) new ViewModelProvider(this).get(AutoDraftViewModel.class);
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.common_action_menu_delete, menu);
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDateUpdate(z3.a aVar) {
        if (aVar.f9572a) {
            updateNum();
        } else {
            ((AutoDraftViewModel) getViewModel()).loadData();
        }
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_delete) {
            return super.onOptionsItemSelected(menuItem);
        }
        Adapter adapter = this.mAdapter;
        if (adapter == null || adapter.getItemCount() == 0) {
            Toaster.show(com.cxincx.jz.R.string.auto_draft_list_empty);
            return true;
        }
        com.cxincx.jz.widget.dialog.d.g(this, com.cxincx.jz.R.string.sms_delete_all, com.cxincx.jz.R.string.auto_draft_delete_all_msg, com.cxincx.jz.R.string.action_confirm, new v0(1));
        return true;
    }
}
