package com.ledger.jz.chart.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.base.adapter.XxObjectAdapter;
import com.ledger.jz.base.adapter.XxViewHolder;
import com.ledger.jz.databinding.ChartListBalanceDayItemBinding;
import com.ledger.jz.databinding.ChartListItemBinding;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TypeEntity;
import f1.b;
import h3.j;
import i3.a;
import java.util.List;
import java.util.Locale;
import com.ledger.jz.core.util.c;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class ChartListAdapter extends XxObjectAdapter<a, ChartListAdapter.ViewHolder> {
    public static final int TYPE_BALANCE = 1;
    public static final int TYPE_NORMAL = 0;
    public static final int TYPE_NORMAL_MONTH = 4;
    public static final int TYPE_NORMAL_TAG = 3;
    public int isBalanceType;
    public final int mAccountIconPadding;
    public int mDetailType;
    public final List<Integer> mIncomeColor;
    public final int mPieItemMaxCount;
    public boolean mShowLineChart;
    public final List<Integer> mSpeedingColor;
    public final int mTypeIconPadding;

    public class ViewHolder extends XxViewHolder {
        ChartListBalanceDayItemBinding mBalanceDayItemBinding;
        ChartListItemBinding mItemBinding;

        public ViewHolder(View view, int i10) {
            super(view);
            if (i10 == 1) {
                ChartListBalanceDayItemBinding chartListBalanceDayItemBindingBind = ChartListBalanceDayItemBinding.bind(view);
                this.mBalanceDayItemBinding = chartListBalanceDayItemBindingBind;
                chartListBalanceDayItemBindingBind.tvSpeeding.setTextColor(DetailEntity.q(((BaseObjectRecyclerViewAdapter) ChartListAdapter.this).mContext, 0, 0, false));
                this.mBalanceDayItemBinding.tvIncome.setTextColor(DetailEntity.q(((BaseObjectRecyclerViewAdapter) ChartListAdapter.this).mContext, 1, 0, false));
                return;
            }
            ChartListItemBinding chartListItemBindingBind = ChartListItemBinding.bind(view);
            this.mItemBinding = chartListItemBindingBind;
            if (i10 == 3) {
                chartListItemBindingBind.tvCount.setVisibility(8);
            }
        }
    }

    public ChartListAdapter(Context context, int i10, List<a> list) {
        super(context, list, 1);
        this.mSpeedingColor = j.c(context, true);
        this.mIncomeColor = j.c(context, false);
        this.mAccountIconPadding = (context.getResources().getDimensionPixelSize(com.ledger.jz.R.dimen.icon_bg_size) - b.j(BaseApplication.f1092a, 24.0f)) / 2;
        this.mTypeIconPadding = context.getResources().getDimensionPixelSize(com.ledger.jz.R.dimen.icon_padding);
        this.mPieItemMaxCount = i10;
    }

    public Drawable getProgressDrawable(int i10) {
        int color;
        if (this.mShowLineChart) {
            if (this.mDetailType == 0) {
                color = d.f9447e ? getColor(com.ledger.jz.R.color.line_chart_red) : getColor(com.ledger.jz.R.color.line_chart_green);
            } else {
                color = d.f9447e ? getColor(com.ledger.jz.R.color.line_chart_green) : getColor(com.ledger.jz.R.color.line_chart_red);
            }
            return com.ledger.jz.core.util.j.a(this.mContext, com.ledger.jz.R.drawable.chart_progress, color);
        }
        int iMin = Math.min(i10, this.mPieItemMaxCount);
        if (this.mDetailType == 0) {
            Context context = this.mContext;
            int i11 = com.ledger.jz.R.drawable.chart_progress;
            List<Integer> list = this.mSpeedingColor;
            return com.ledger.jz.core.util.j.a(context, i11, list.get(iMin % list.size()).intValue());
        }
        Context context2 = this.mContext;
        int i12 = com.ledger.jz.R.drawable.chart_progress;
        List<Integer> list2 = this.mIncomeColor;
        return com.ledger.jz.core.util.j.a(context2, i12, list2.get(iMin % list2.size()).intValue());
    }

    public void loadIcon(ImageView imageView, a aVar) {
        if (this.mShowLineChart) {
            Object obj = aVar.g;
            if (obj instanceof String) {
                q1.a aVarA = q1.b.a();
                aVarA.f8636e = l3.b.d(imageView.getContext(), this.mDetailType, 0, false, 0);
                aVarA.c = ResourcesCompat.getFont(BaseApplication.f1092a, com.ledger.jz.R.font.font);
                aVarA.f8637f = b.j(BaseApplication.f1092a, 13.5f);
                q1.b bVarA = aVarA.a(0, (String) obj);
                int i10 = this.mTypeIconPadding;
                imageView.setPadding(i10, i10, i10, i10);
                imageView.setImageDrawable(bVarA);
                imageView.setBackground(com.ledger.jz.core.util.j.a(imageView.getContext(), com.ledger.jz.R.drawable.bg_circle, l3.b.c(imageView.getContext(), this.mDetailType, 0, false, 0)));
                return;
            }
        }
        Object obj2 = aVar.g;
        if (obj2 instanceof ItemTypeEntity) {
            l3.b.i((ItemTypeEntity) obj2, imageView, 0, false);
            return;
        }
        if (obj2 instanceof TypeEntity) {
            l3.b.j((TypeEntity) obj2, imageView);
            return;
        }
        if (obj2 instanceof AccountEntity) {
            int i11 = this.mAccountIconPadding;
            imageView.setPadding(i11, i11, i11, i11);
            imageView.setBackground(null);
            com.ledger.jz.core.db.a.l((AccountEntity) obj2, imageView);
            return;
        }
        if (obj2 instanceof TagEntity) {
            imageView.setPadding(0, 0, 0, 0);
            com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
            imageView.setBackgroundResource(com.ledger.jz.R.drawable.bg_circle);
            imageView.setImageDrawable(com.ledger.jz.utils.b.l(c.e(imageView.getContext()), ((TagEntity) obj2).name));
            return;
        }
        if (obj2 instanceof MemberEntity) {
            imageView.setPadding(0, 0, 0, 0);
            imageView.setBackground(null);
            com.ledger.jz.utils.b.p(imageView, ((MemberEntity) obj2).icon);
        } else if (obj2 instanceof ShopEntity) {
            imageView.setPadding(0, 0, 0, 0);
            com.ledger.jz.utils.b.s((ShopEntity) obj2, imageView);
        } else {
            imageView.setPadding(0, 0, 0, 0);
            imageView.setBackground(null);
            imageView.setImageResource(com.ledger.jz.R.drawable.ic_image_error);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
    /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/ledger/jz/base/adapter/XxViewHolder;II)V */
    public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
        String str;
        super.doBindViewHolder(viewHolder, i10, i11);
        a item = getItem(i10);
        if (item == null) {
            return;
        }
        String str2 = item.f6485a;
        if (i11 == 1) {
            viewHolder.mBalanceDayItemBinding.tvDate.setText(str2);
            viewHolder.mBalanceDayItemBinding.tvIncome.setText(com.ledger.jz.utils.b.e(item.f6482j));
            viewHolder.mBalanceDayItemBinding.tvSpeeding.setText(com.ledger.jz.utils.b.e(item.f6481i));
            viewHolder.mBalanceDayItemBinding.tvBalance.setText(com.ledger.jz.utils.b.e(item.f6483k));
            return;
        }
        loadIcon(viewHolder.mItemBinding.imgIcon, item);
        viewHolder.mItemBinding.tvName.setText(str2);
        viewHolder.mItemBinding.tvAmount.setText(com.ledger.jz.utils.b.e(item.f6486b));
        viewHolder.mItemBinding.progressBar.setProgressDrawable(getProgressDrawable(i10));
        viewHolder.mItemBinding.progressBar.setProgress(Math.max((int) Math.ceil(item.d), 2));
        if (i11 != 3 && i11 != 4) {
            viewHolder.mItemBinding.tvPercent.setText(String.format(Locale.getDefault(), "%.2f%%", Double.valueOf(item.d)));
            viewHolder.mItemBinding.tvCount.setText(getString(com.ledger.jz.R.string.chart_item_count, Integer.valueOf(item.f6478e)));
            viewHolder.mItemBinding.tvCount.setTextColor(c.f(this.mContext));
            return;
        }
        viewHolder.mItemBinding.tvPercent.setText(getString(com.ledger.jz.R.string.chart_item_count_tag, Integer.valueOf(item.f6478e)));
        if (i11 != 4 || (str = item.f6484l) == null) {
            return;
        }
        viewHolder.mItemBinding.tvCount.setText(str);
        if (item.f6484l.contains("↑")) {
            viewHolder.mItemBinding.tvCount.setTextColor(this.mContext.getColor(com.ledger.jz.R.color.amount_red));
        } else if (item.f6484l.contains("↓")) {
            viewHolder.mItemBinding.tvCount.setTextColor(this.mContext.getColor(com.ledger.jz.R.color.amount_green));
        } else {
            viewHolder.mItemBinding.tvCount.setTextColor(c.f(this.mContext));
        }
    }

    /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @NonNull
    public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 1 ? new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.chart_list_balance_day_item, viewGroup, false), i10) : new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.chart_list_item, viewGroup, false), i10);
    }
    public int getItemViewType(int i10) {
        return this.isBalanceType;
    }

    public void setBalanceType(int i10) {
        this.isBalanceType = i10;
    }

    public void setDetailType(int i10) {
        this.mDetailType = i10;
    }

    public void setShowLineChart(boolean z4) {
        this.mShowLineChart = z4;
    }
}
