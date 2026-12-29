package com.ledger.jz.detail.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ledger.base.adapter.GroupRecyclerAdapter;
import com.ledger.jz.base.adapter.XxGroupAdapter;
import com.ledger.jz.base.adapter.XxViewHolder;
import com.ledger.jz.databinding.DetailListGroupBinding;
import com.ledger.jz.databinding.DetailListItemBinding;
import com.ledger.jz.entity.DetailEntity;
import com.haibin.calendarview.a0;
import com.haibin.calendarview.z;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailMonthListAdapter extends XxGroupAdapter<com.ledger.jz.detail.vm.f, DetailMonthListAdapter.ParentViewHolder, DetailMonthListAdapter.ChildViewHolder> {
    public boolean mCalendar;
    public boolean mSelectMode;
    public final MutableLiveData<HashSet<DetailEntity>> mSelectSet;
    public boolean showDate;

    public class ChildViewHolder extends XxViewHolder {
        b mHelper;

        /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        public ChildViewHolder(View view) {
            super(view);
            this.mHelper = new b(((GroupRecyclerAdapter) DetailMonthListAdapter.this).mContext, DetailListItemBinding.bind(view), false);
            if (DetailMonthListAdapter.this.mSelectSet != null) {
                this.mHelper.f1299e = (HashSet) DetailMonthListAdapter.this.mSelectSet.getValue();
            }
        }
    }

    public class ParentViewHolder extends RecyclerView.ViewHolder {
        public DetailListGroupBinding mBinding;

        public ParentViewHolder(View view) {
            super(view);
            this.mBinding = DetailListGroupBinding.bind(view);
        }
    }

    public DetailMonthListAdapter(Context context, List<com.ledger.jz.detail.vm.f> list) {
        super(context, list);
        this.mSelectMode = false;
        this.mCalendar = false;
        this.mSelectSet = null;
    }

    public DetailMonthListAdapter(Context context, List<com.ledger.jz.detail.vm.f> list, MutableLiveData<HashSet<DetailEntity>> mutableLiveData) {
        super(context, list);
        this.mSelectMode = false;
        this.mCalendar = false;
        this.mSelectSet = mutableLiveData;
    }

    /* JADX DEBUG: Method merged with bridge method: getChildCount(Ljava/lang/Object;)I */
    public int getChildCount(com.ledger.jz.detail.vm.f fVar) {
        List list = fVar.f1093a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX DEBUG: Method merged with bridge method: onBindChildViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
    /* JADX DEBUG: Method merged with bridge method: onBindChildViewHolder(Lcom/ledger/jz/base/adapter/XxViewHolder;II)V */
    public void onBindChildViewHolder(ChildViewHolder childViewHolder, int i10, int i11) {
        super.onBindChildViewHolder(childViewHolder, i10, i11);
        DetailEntity detailEntity = (DetailEntity) getGroup(i10).f1093a.get(i11);
        b bVar = childViewHolder.mHelper;
        bVar.c = this.mSelectMode;
        bVar.c(detailEntity, true, false, false);
        childViewHolder.mHelper.d(detailEntity, this.showDate, true);
    }

    /* JADX DEBUG: Method merged with bridge method: onBindGroupViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public void onBindGroupViewHolder(ParentViewHolder parentViewHolder, int i10) {
        Calendar calendar;
        String string;
        String strReplace;
        char c;
        super.onBindGroupViewHolder(parentViewHolder, i10);
        com.ledger.jz.detail.vm.f group = getGroup(i10);
        if (!this.mCalendar || (calendar = group.f1594i) == null) {
            parentViewHolder.mBinding.tvDate.setText(group.c);
        } else {
            if (com.ledger.jz.core.state.d.f9446d0) {
                int i11 = calendar.get(1);
                char c10 = 2;
                int i12 = group.f1594i.get(2) + 1;
                int i13 = group.f1594i.get(5);
                StringBuilder sb = new StringBuilder();
                sb.append(group.c);
                sb.append(" ");
                String strB = z.b(i11, i12, i13);
                String strC = z.c(i12, i13);
                String[] strArr = z.f4139f;
                int length = strArr.length;
                int i14 = 0;
                while (true) {
                    strReplace = "";
                    if (i14 >= length) {
                        c = c10;
                        break;
                    }
                    c = c10;
                    String str = strArr[i14];
                    if (str.contains(strC)) {
                        strReplace = str.replace(strC, "");
                        break;
                    } else {
                        i14++;
                        c10 = c;
                    }
                }
                if (!TextUtils.isEmpty(strReplace)) {
                    strB = strReplace;
                } else if (TextUtils.isEmpty(strB)) {
                    int[] iArrY = a0.y(i11, i12, i13);
                    strB = z.d(iArrY[0], iArrY[1], iArrY[c]);
                    if (TextUtils.isEmpty(strB)) {
                        strB = z.e(iArrY[1], iArrY[c], iArrY[3]);
                    }
                }
                sb.append(strB);
                string = sb.toString();
            } else {
                string = group.c;
            }
            parentViewHolder.mBinding.tvDate.setText(string);
        }
        if (this.mCalendar) {
            parentViewHolder.mBinding.tvSpeeding.setText(com.ledger.jz.utils.b.g(group.f1592f));
            return;
        }
        if (group.d > 0.0d) {
            parentViewHolder.mBinding.tvIncome.setVisibility(0);
            parentViewHolder.mBinding.tvIncomeTitle.setVisibility(0);
            parentViewHolder.mBinding.tvIncome.setText(com.ledger.jz.utils.b.g(group.d));
            parentViewHolder.mBinding.tvIncome.setTextColor(DetailEntity.q(this.mContext, 1, 0, false));
        } else {
            parentViewHolder.mBinding.tvIncome.setVisibility(8);
            parentViewHolder.mBinding.tvIncomeTitle.setVisibility(8);
        }
        if (group.f1591e <= 0.0d) {
            parentViewHolder.mBinding.tvSpeeding.setVisibility(8);
            parentViewHolder.mBinding.tvSpeedingTitle.setVisibility(8);
        } else {
            parentViewHolder.mBinding.tvSpeeding.setVisibility(0);
            parentViewHolder.mBinding.tvSpeedingTitle.setVisibility(0);
            parentViewHolder.mBinding.tvSpeeding.setText(com.ledger.jz.utils.b.g(group.f1591e));
            parentViewHolder.mBinding.tvSpeeding.setTextColor(DetailEntity.q(this.mContext, 0, 0, false));
        }
    }

    /* JADX DEBUG: Method merged with bridge method: onCreateChildViewHolder(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public ChildViewHolder onCreateChildViewHolder(ViewGroup viewGroup) {
        return new ChildViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detail_list_item, viewGroup, false));
    }

    /* JADX DEBUG: Method merged with bridge method: onCreateGroupViewHolder(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public ParentViewHolder onCreateGroupViewHolder(ViewGroup viewGroup) {
        ParentViewHolder parentViewHolder = new ParentViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detail_list_group, viewGroup, false));
        if (this.mCalendar) {
            parentViewHolder.mBinding.imgSort.setVisibility(0);
            parentViewHolder.mBinding.tvIncome.setVisibility(8);
            parentViewHolder.mBinding.tvIncomeTitle.setVisibility(8);
            parentViewHolder.mBinding.tvSpeedingTitle.setText(com.ledger.jz.R.string.balance);
        }
        return parentViewHolder;
    }

    public void setCalendar(boolean z4) {
        this.mCalendar = z4;
    }

    public void setSelectMode(boolean z4) {
        this.mSelectMode = z4;
    }

    public void setShowDate(boolean z4) {
        this.showDate = z4;
    }
}
