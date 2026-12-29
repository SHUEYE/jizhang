package com.cxincx.jz.setting.cycle;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.cxincx.base.activity.BaseActivityResultCallback;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.adapter.BaseExpandableAdapter;
import com.cxincx.jz.base.XxLoadingActivity;
import com.cxincx.jz.databinding.CycleActivityBinding;
import com.cxincx.jz.databinding.CycleListGroupBinding;
import com.cxincx.jz.databinding.CycleListItemBinding;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.setting.cycle.vm.CycleViewModel;
import com.cxincx.jz.setting.cycle.vm.InstallmentDetailViewModel;
import com.cxincx.jz.setting.cycle.vm.InstallmentModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.hjq.toast.Toaster;
import com.yanzhenjie.recyclerview.ExpandableAdapter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class CycleActivity extends XxLoadingActivity<CycleViewModel> {
    public CycleAdapter mAdapter;
    public CycleActivityBinding mBinding;
    public ActivityResultLauncher<Intent> mBookLauncher;

    public class CycleAdapter extends BaseExpandableAdapter<com.cxincx.jz.setting.cycle.vm.a, CycleEntity> {
        public CycleAdapter(Context context, List<com.cxincx.jz.setting.cycle.vm.a> list) {
            super(context, list);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v23, resolved type: ViewModel */
        /* JADX WARN: Code duplicated, block: B:112:0x03af  */
        /* JADX WARN: Code duplicated, block: B:113:0x03ca  */
        /* JADX WARN: Code duplicated, block: B:116:0x03db  */
        /* JADX WARN: Code duplicated, block: B:117:0x0419 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:118:0x041b  */
        /* JADX WARN: Code duplicated, block: B:119:0x0458  */
        /* JADX WARN: Code duplicated, block: B:122:0x04a2  */
        /* JADX WARN: Code duplicated, block: B:124:0x04ac  */
        /* JADX WARN: Instruction removed from duplicated block: B:112:0x03af, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        public void bindChildHolder(@NonNull ExpandableAdapter.ExpandableViewHolder viewHolder, int i10, int i11) {
            String string;
            char c;
            int i12 = 0;
            char c10 = 0;
            char c11 = 0;
            char c12 = 0;
            char c13 = 0;
            char c14 = 0;
            String strB;
            String strReplace;
            CycleEntity item = getItem(i10, i11);
            DetailEntity detailEntity = item.detailEntity;
            ViewHolder viewHolder2 = (ViewHolder) viewHolder;
            String string2 = "";
            if (detailEntity != null && detailEntity.itemType.getTarget() != null) {
                l3.b.i(detailEntity.itemType.getTarget(), viewHolder2.binding.imgIcon, detailEntity.bx, detailEntity.isNotInclude);
                if (com.cxincx.jz.setting.currency.c.i(detailEntity.currency)) {
                    strReplace = DetailEntity.p(detailEntity.currencyAmount, detailEntity.detailType);
                } else {
                    strReplace = DetailEntity.p(detailEntity.currencyAmount, detailEntity.detailType) + " " + com.cxincx.jz.setting.currency.c.d(detailEntity.currency).code;
                }
                int i13 = item.cycleType;
                if (i13 == 2 || i13 == 3) {
                    strReplace = strReplace.replace("+", "");
                }
                viewHolder2.binding.tvAmount.setText(strReplace);
                viewHolder2.binding.tvAmount.setTextColor(DetailEntity.q(this.mContext, detailEntity.detailType, detailEntity.bx, detailEntity.isNotInclude));
                viewHolder2.binding.tvName.setText(detailEntity.itemType.getTarget().name);
                String strE = detailEntity.e();
                StringBuilder sb = new StringBuilder();
                sb.append(TagEntity.j(detailEntity.tags));
                String str = detailEntity.remark;
                sb.append(str == null ? "" : str.replace("\n", " "));
                String string3 = sb.toString();
                if (!TextUtils.isEmpty(string3)) {
                    strE = androidx.appcompat.app.f.n(string3, " | ", strE);
                }
                viewHolder2.binding.tvAccount.setText(strE);
                if (detailEntity.bx == 1) {
                    viewHolder2.binding.tvBx.setVisibility(0);
                } else {
                    viewHolder2.binding.tvBx.setVisibility(8);
                }
                String string4 = item.f() ? this.mContext.getString(com.cxincx.jz.R.string.cycle_installment) : this.mContext.getString(com.cxincx.jz.R.string.cycle_normal);
                String str2 = detailEntity.f().name;
                if (!TextUtils.equals(str2, com.cxincx.jz.core.state.d.s().a().name)) {
                    string4 = androidx.appcompat.app.f.n(string4, "-", str2);
                }
                viewHolder2.binding.tvInstallment.setText(string4);
            }
            InstallmentModel installmentModel = null;
            String str = null;
            String str3 = null;
            installmentModel = null;
            if (!item.disable) {
                if (item.error) {
                    viewHolder2.binding.tvPlay.setVisibility(4);
                    viewHolder2.binding.imgState.setVisibility(8);
                    if (TextUtils.isEmpty(item.errorMsg)) {
                        viewHolder2.binding.tvDate.setText(com.cxincx.jz.R.string.cycle_error);
                    } else {
                        viewHolder2.binding.tvDate.setText(item.errorMsg);
                    }
                } else if (item.i()) {
                    viewHolder2.binding.tvPlay.setVisibility(4);
                    viewHolder2.binding.imgState.setVisibility(8);
                    viewHolder2.binding.tvDate.setText(item.f() ? com.cxincx.jz.R.string.cycle_stop_installment : com.cxincx.jz.R.string.cycle_stop);
                    c14 = 2;
                    i12 = 0;
                    c13 = 0;
                } else {
                    Context context = this.mContext;
                    int i14 = item.endMode;
                    if (i14 == 2) {
                        string = item.f() ? context.getString(com.cxincx.jz.R.string.cycle_end_count_last_installment, Integer.valueOf(Math.max(item.executeCount - item.addCount, 0))) : context.getString(com.cxincx.jz.R.string.cycle_end_count_last, Integer.valueOf(Math.max(item.executeCount - item.addCount, 0)));
                    } else {
                        string = i14 == 1 ? context.getString(com.cxincx.jz.R.string.cycle_end_date, o1.h.w(item.endTime)) : null;
                    }
                    viewHolder2.binding.tvPlay.setVisibility(0);
                    viewHolder2.binding.imgState.setVisibility(0);
                    if (item.isPause) {
                        viewHolder2.binding.tvPlay.setText(com.cxincx.jz.R.string.cycle_pause);
                        viewHolder2.binding.imgState.setImageResource(com.cxincx.jz.R.drawable.ic_cycle_play);
                        c = 0;
                    } else {
                        viewHolder2.binding.tvPlay.setText(com.cxincx.jz.R.string.cycle_play);
                        viewHolder2.binding.imgState.setImageResource(com.cxincx.jz.R.drawable.ic_cycle_pause);
                        c = 2;
                    }
                    TextView textView = viewHolder2.binding.tvDate;
                    Context context2 = this.mContext;
                    if (item.nextCreateTime < System.currentTimeMillis()) {
                        string2 = context2.getString(com.cxincx.jz.R.string.cycle_info3);
                    } else {
                        if (!item.f()) {
                            i12 = 0;
                            char c15 = c;
                            String str4 = item.cycleType == 3 ? "重置余额" : "再次记录";
                            DetailEntity detailEntity2 = item.detailEntity;
                            if (detailEntity2 != null) {
                                int i15 = detailEntity2.detailType;
                                if (i15 == 0) {
                                    str4 = "支出" + com.cxincx.jz.utils.b.f(item.detailEntity.h(), item.detailEntity.currency);
                                } else if (i15 == 1) {
                                    str4 = "收入" + com.cxincx.jz.utils.b.f(item.detailEntity.h(), item.detailEntity.currency);
                                }
                            }
                            if (item.type == 5) {
                                String string5 = context2.getString(com.cxincx.jz.R.string.cycle_end_custom, Integer.valueOf(item.num));
                                if (item.isPause) {
                                    string2 = context2.getString(com.cxincx.jz.R.string.cycle_info2_pause, string5);
                                    c11 = c15;
                                } else {
                                    c10 = 2;
                                    string2 = context2.getString(com.cxincx.jz.R.string.cycle_info2, string5, Integer.valueOf(m.j(new Date(), new Date(item.nextCreateTime)) - 1), str4);
                                    c12 = c15;
                                }
                            } else {
                                char c16 = 2;
                                String[] stringArray = context2.getResources().getStringArray(com.cxincx.jz.R.array.cycle_type);
                                if (item.isPause) {
                                    string2 = context2.getString(com.cxincx.jz.R.string.cycle_info2_pause, stringArray[item.d()]);
                                    c12 = c15;
                                    c10 = c16;
                                } else {
                                    string2 = context2.getString(com.cxincx.jz.R.string.cycle_info2, stringArray[item.d()], Integer.valueOf(m.j(new Date(), new Date(item.nextCreateTime)) - 1), str4);
                                    c12 = c15;
                                    c10 = c16;
                                }
                            }
                            textView.setText(string2);
                            c13 = c12;
                            str3 = string;
                            c14 = c10;
                        } else if (item.isPause) {
                            string2 = context2.getString(com.cxincx.jz.R.string.cycle_installment_date_info_pause);
                        } else {
                            ArrayList<InstallmentModel> arrayListGenInstallmentDetail = InstallmentDetailViewModel.genInstallmentDetail(item);
                            if (arrayListGenInstallmentDetail != null && item.addCount < arrayListGenInstallmentDetail.size()) {
                                installmentModel = arrayListGenInstallmentDetail.get(item.addCount);
                            }
                            if (installmentModel != null) {
                                DetailEntity detailEntity3 = item.detailEntity;
                                i12 = 0;
                                c11 = c;
                                string2 = context2.getString(item.h() ? com.cxincx.jz.R.string.cycle_installment_date_info2 : com.cxincx.jz.R.string.cycle_installment_date_info, Integer.valueOf(m.j(new Date(), new Date(item.nextCreateTime)) - 1), com.cxincx.jz.utils.b.f(installmentModel.l() + installmentModel.k(), detailEntity3 != null ? detailEntity3.currency : 0));
                            }
                            textView.setText(string2);
                            c13 = c12;
                            str3 = string;
                            c14 = c10;
                        }
                        c10 = 2;
                        c12 = c11;
                        textView.setText(string2);
                        c13 = c12;
                        str3 = string;
                        c14 = c10;
                    }
                    c10 = 2;
                    i12 = 0;
                    c12 = c;
                    textView.setText(string2);
                    c13 = c12;
                    str3 = string;
                    c14 = c10;
                }
                if (str3 != null) {
                    strB = item.b(this.mContext) + "，" + str3;
                } else {
                    strB = item.b(this.mContext);
                }
                viewHolder2.binding.tvInfo.setText(strB);
                if (c13 == c14) {
                    viewHolder2.binding.tvDate.setTextColor(com.cxincx.jz.core.util.c.g(this.mContext));
                    viewHolder2.binding.tvInfo.setTextColor(com.cxincx.jz.core.util.c.g(this.mContext));
                    viewHolder2.binding.tvDate.setCompoundDrawableTintList(ColorStateList.valueOf(com.cxincx.jz.core.util.c.g(this.mContext)));
                    viewHolder2.binding.tvInfo.setCompoundDrawableTintList(ColorStateList.valueOf(com.cxincx.jz.core.util.c.g(this.mContext)));
                } else if (c13 == 1) {
                    viewHolder2.binding.tvDate.setTextColor(com.cxincx.jz.core.util.c.b(this.mContext));
                    viewHolder2.binding.tvInfo.setTextColor(com.cxincx.jz.core.util.c.f(this.mContext));
                    viewHolder2.binding.tvDate.setCompoundDrawableTintList(ColorStateList.valueOf(com.cxincx.jz.core.util.c.b(this.mContext)));
                    viewHolder2.binding.tvInfo.setCompoundDrawableTintList(ColorStateList.valueOf(com.cxincx.jz.core.util.c.f(this.mContext)));
                } else {
                    viewHolder2.binding.tvDate.setTextColor(com.cxincx.jz.core.util.c.f(this.mContext));
                    viewHolder2.binding.tvInfo.setTextColor(com.cxincx.jz.core.util.c.f(this.mContext));
                    viewHolder2.binding.tvDate.setCompoundDrawableTintList(ColorStateList.valueOf(com.cxincx.jz.core.util.c.f(this.mContext)));
                    viewHolder2.binding.tvInfo.setCompoundDrawableTintList(ColorStateList.valueOf(com.cxincx.jz.core.util.c.f(this.mContext)));
                }
                if (((CycleViewModel) CycleActivity.this.getViewModel()).isSortMode()) {
                    viewHolder2.binding.imgSort.setVisibility(i12);
                } else {
                    viewHolder2.binding.imgSort.setVisibility(8);
                }
            }
            viewHolder2.binding.tvPlay.setVisibility(4);
            viewHolder2.binding.imgState.setVisibility(8);
            viewHolder2.binding.tvDate.setText(com.cxincx.jz.R.string.cycle_disable);
            c14 = 2;
            c13 = 1;
            i12 = 0;
            if (str3 != null) {
                strB = item.b(this.mContext) + "，" + str3;
            } else {
                strB = item.b(this.mContext);
            }
            viewHolder2.binding.tvInfo.setText(strB);
            if (c13 == c14) {
                viewHolder2.binding.tvDate.setTextColor(com.cxincx.jz.core.util.c.g(this.mContext));
                viewHolder2.binding.tvInfo.setTextColor(com.cxincx.jz.core.util.c.g(this.mContext));
                viewHolder2.binding.tvDate.setCompoundDrawableTintList(ColorStateList.valueOf(com.cxincx.jz.core.util.c.g(this.mContext)));
                viewHolder2.binding.tvInfo.setCompoundDrawableTintList(ColorStateList.valueOf(com.cxincx.jz.core.util.c.g(this.mContext)));
            } else if (c13 == 1) {
                viewHolder2.binding.tvDate.setTextColor(com.cxincx.jz.core.util.c.b(this.mContext));
                viewHolder2.binding.tvInfo.setTextColor(com.cxincx.jz.core.util.c.f(this.mContext));
                viewHolder2.binding.tvDate.setCompoundDrawableTintList(ColorStateList.valueOf(com.cxincx.jz.core.util.c.b(this.mContext)));
                viewHolder2.binding.tvInfo.setCompoundDrawableTintList(ColorStateList.valueOf(com.cxincx.jz.core.util.c.f(this.mContext)));
            } else {
                viewHolder2.binding.tvDate.setTextColor(com.cxincx.jz.core.util.c.f(this.mContext));
                viewHolder2.binding.tvInfo.setTextColor(com.cxincx.jz.core.util.c.f(this.mContext));
                viewHolder2.binding.tvDate.setCompoundDrawableTintList(ColorStateList.valueOf(com.cxincx.jz.core.util.c.f(this.mContext)));
                viewHolder2.binding.tvInfo.setCompoundDrawableTintList(ColorStateList.valueOf(com.cxincx.jz.core.util.c.f(this.mContext)));
            }
            if (((CycleViewModel) CycleActivity.this.getViewModel()).isSortMode()) {
                viewHolder2.binding.imgSort.setVisibility(i12);
            } else {
                viewHolder2.binding.imgSort.setVisibility(8);
            }
        }
        public void bindParentHolder(@NonNull ExpandableAdapter.ExpandableViewHolder viewHolder, int i10) {
            String str;
            GroupViewHolder groupViewHolder = (GroupViewHolder) viewHolder;
            com.cxincx.jz.setting.cycle.vm.a group = getGroup(i10);
            groupViewHolder.mBinding.tvName.setText(group.c);
            TextView textView = groupViewHolder.mBinding.tvCount;
            if (group.f1094b) {
                str = "";
            } else {
                str = "(" + childItemCount(i10) + ")";
            }
            textView.setText(str);
            groupViewHolder.mBinding.imgArrow.setImageResource(group.f1094b ? com.cxincx.jz.R.drawable.ic_group_arrow_bottom : com.cxincx.jz.R.drawable.ic_group_arrow_right);
        }
        public ExpandableAdapter.ExpandableViewHolder createChildHolder(@NonNull ViewGroup viewGroup, int i10) {
            return CycleActivity.this.new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.cycle_list_item, viewGroup, false), this);
        }
        public ExpandableAdapter.ExpandableViewHolder createParentHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new GroupViewHolder(this.mInflater.inflate(com.cxincx.jz.R.layout.cycle_list_group, viewGroup, false), this);
        }
    }

    public static class GroupViewHolder extends ExpandableAdapter.ExpandableViewHolder {
        public CycleListGroupBinding mBinding;

        public GroupViewHolder(@NonNull View view, ExpandableAdapter<?> expandableAdapter) {
            super(view, expandableAdapter);
            this.mBinding = CycleListGroupBinding.bind(view);
        }
    }

    public class ViewHolder extends ExpandableAdapter.ExpandableViewHolder {
        public CycleActivity _outer() { return CycleActivity.this; }
        CycleListItemBinding binding;

        public ViewHolder(View view, ExpandableAdapter<?> expandableAdapter) {
            super(view, expandableAdapter);
            CycleListItemBinding cycleListItemBindingBind = CycleListItemBinding.bind(view);
            this.binding = cycleListItemBindingBind;
            cycleListItemBindingBind.tvPlay.setOnClickListener(new i(this));
            this.binding.imgSort.setOnLongClickListener(new j(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog(CycleEntity cycleEntity, boolean z4) {
        boolean[] zArr = {z4};
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this);
        materialAlertDialogBuilder.setTitle(com.cxincx.jz.R.string.cycle_delete_normal);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.action_delete, (DialogInterface.OnClickListener) new com.cxincx.jz.setting.auto.accessibility.f(12, cycleEntity, zArr));
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setMultiChoiceItems((CharSequence[]) new String[]{getString(com.cxincx.jz.R.string.cycle_delete_bill2)}, zArr, (DialogInterface.OnMultiChoiceClickListener) new com.cxincx.jz.setting.base.b(zArr, 1));
        materialAlertDialogBuilder.setCancelable(true);
        materialAlertDialogBuilder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPreExecuteDialog(CycleEntity cycleEntity) {
        if (cycleEntity.isPause) {
            Toaster.show(com.cxincx.jz.R.string.cycle_pre_execute_tip);
        } else {
            com.cxincx.jz.widget.dialog.d.g(this, com.cxincx.jz.R.string.cycle_pre_execute_title, com.cxincx.jz.R.string.cycle_pre_execute, com.cxincx.jz.R.string.action_confirm, new com.cxincx.jz.setting.auto.s(10, cycleEntity));
        }
    }

    public static void start(Context context, long j3) {
        Intent intent = new Intent(context, (Class<?>) CycleActivity.class);
        intent.putExtra("init", j3);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startCreateCycle() {
        if (CycleViewModel.isNeedVip()) {
            o1.a.w(this, 8, new a(this, 0), null, true);
        } else {
            startActivity(CycleEditActivity.create(getActivity(), -1L));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void startCreateInstallment(boolean z4) {
        if (CycleViewModel.isNeedVip()) {
            o1.a.w(this, 8, () -> startActivity(InstallmentCreateActivity.create(getActivity(), -1L, ((CycleViewModel) getViewModel()).getAccountId(), z4)), null, true);
        } else {
            startActivity(InstallmentCreateActivity.create(getActivity(), -1L, ((CycleViewModel) getViewModel()).getAccountId(), z4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startFamilyCycle() {
        if (CycleViewModel.isNeedVip()) {
            o1.a.w(this, 8, new a(this, 1), null, true);
        } else {
            startActivity(FamilyCardActivity.create(getActivity(), -1L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startListActivityOrEditActivity(CycleEntity cycleEntity) {
        if (cycleEntity.f()) {
            InstallmentDetailActivity.start(getActivity(), cycleEntity.id);
            return;
        }
        if (cycleEntity.addCount > 0) {
            CycleListActivity.start(this, cycleEntity.id);
        } else if (cycleEntity.cycleType == 3) {
            startActivity(FamilyCardActivity.create(this, cycleEntity.id));
        } else {
            startActivity(CycleEditActivity.create(this, cycleEntity.id));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateListView(List<com.cxincx.jz.setting.cycle.vm.a> list) {
        CycleAdapter cycleAdapter = this.mAdapter;
        if (cycleAdapter == null) {
            CycleAdapter cycleAdapter2 = new CycleAdapter(this, list);
            this.mAdapter = cycleAdapter2;
            this.mBinding.rvList.setAdapter(cycleAdapter2);
        } else {
            cycleAdapter.updateData(list);
        }
        this.mAdapter.updateExpand();
    }
    public void initActivityResultCallback() {
        this.mBookLauncher = registerForActivityResult(new BaseActivityResultCallback() { // from class: com.cxincx.jz.setting.cycle.CycleActivity.1
            /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public void onActivityResult(int i10, Intent intent) {
                if (i10 != -1 || intent == null) {
                    return;
                }
                ((CycleViewModel) CycleActivity.this.getViewModel()).setBook(intent.getLongArrayExtra("result"));
                CycleActivity cycleActivity = CycleActivity.this;
                cycleActivity.setActionBarSubtitle(((CycleViewModel) cycleActivity.getViewModel()).getBookName());
                CycleActivity.this.showContentLoading();
                ((CycleViewModel) CycleActivity.this.getViewModel()).loadData();
            }
        });
    }
    public void initContentView() {
        CycleActivityBinding cycleActivityBindingInflate = CycleActivityBinding.inflate(getLayoutInflater());
        this.mBinding = cycleActivityBindingInflate;
        setContentView(cycleActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(CycleViewModel cycleViewModel) {
        u2.b.b(f1.b.l(com.cxincx.jz.R.dimen.has_fab_list_bottom_margin), this.mBinding.rvList);
        u2.b.a(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.fab);
        setSupportActionBar(this.mBinding.toolbar);
        if (cycleViewModel.isAccountMode()) {
            setActionBarTitle(com.cxincx.jz.R.string.cycle_add_installment_manage);
            this.mBinding.emptyView.setText(com.cxincx.jz.R.string.cycle_empty_installment);
            this.mBinding.toggle.setVisibility(8);
        } else {
            this.mBinding.toggle.setVisibility(0);
            this.mBinding.toggle.check(com.cxincx.jz.R.id.btn_all);
            this.mBinding.toggle.addOnButtonCheckedListener(new com.cxincx.jz.chart.l(6, this));
        }
        this.mBinding.fab.setOnClickListener(new c4.a(13, this, cycleViewModel));
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        CycleActivityBinding cycleActivityBinding = this.mBinding;
        cycleActivityBinding.rvList.setEmptyView(cycleActivityBinding.emptyView);
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvList.setOnItemClickListener(new c(this));
        this.mBinding.rvList.setOnItemLongClickListener(new f(this));
        this.mBinding.rvList.setOnItemMoveListener(new g(this));
        this.mBinding.rvList.setOnItemStateChangedListener(new h(this));
        cycleViewModel.getLiveData().observe(this, new Observer<List<com.cxincx.jz.setting.cycle.vm.a>>() { // from class: com.cxincx.jz.setting.cycle.CycleActivity.10
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<com.cxincx.jz.setting.cycle.vm.a> list) {
                CycleActivity.this.dismissContentLoading();
                CycleActivity.this.updateListView(list);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public CycleViewModel initViewModel(Bundle bundle) {
        return (CycleViewModel) new ViewModelProvider(this).get(CycleViewModel.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onBackPressedCompat() {
        if (this.mAdapter == null || !((CycleViewModel) getViewModel()).isSortMode()) {
            return false;
        }
        ((CycleViewModel) getViewModel()).setSortMode(false);
        this.mAdapter.notifyDataSetChanged();
        return true;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.activity_menu_cycle, menu);
        SearchView searchView = (SearchView) menu.findItem(com.cxincx.jz.R.id.action_search).getActionView();
        searchView.setMaxWidth(f1.b.m());
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.cxincx.jz.setting.cycle.CycleActivity.2
            /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public boolean onQueryTextChange(String str) {
                ((CycleViewModel) CycleActivity.this.getViewModel()).setFilterKeyword(str.toString().trim());
                return true;
            }
            public boolean onQueryTextSubmit(String str) {
                return false;
            }
        });
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventCycleUpdate(o4.a aVar) {
        if (aVar.f7900a) {
            return;
        }
        ((CycleViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailTypeRename(k3.f fVar) {
        if (fVar.f7172a == 1) {
            ((CycleViewModel) getViewModel()).loadData();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventVipChanged(o5.b bVar) {
        ((CycleViewModel) getViewModel()).loadData();
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_book) {
            return super.onOptionsItemSelected(menuItem);
        }
        o1.a.w(this, 10, new a(this, 2), null, true);
        return true;
    }
    public boolean useSystemActionBar() {
        return false;
    }
}
