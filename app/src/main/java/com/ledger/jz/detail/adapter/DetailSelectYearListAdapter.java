package com.ledger.jz.detail.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.ledger.base.adapter.BaseExpandableAdapter;
import com.ledger.jz.base.adapter.XxExpandableAdapter;
import com.ledger.jz.databinding.DetailListGroupYearSelectBinding;
import com.ledger.jz.databinding.DetailListItemBinding;
import com.ledger.jz.entity.DetailEntity;
import com.yanzhenjie.recyclerview.ExpandableAdapter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailSelectYearListAdapter extends XxExpandableAdapter<com.ledger.jz.detail.vm.f, DetailEntity> {
    public com.ledger.base.adapter.e mCheckBoxClickListener;
    public com.ledger.base.adapter.e mGroupCheckBoxClickListener;
    public int mHeaderCount;
    public boolean mPreMode;
    public final HashSet<DetailEntity> mSelectMap;

    public class ChildHolder extends XxExpandableAdapter.ChildViewHolder {
        public DetailSelectYearListAdapter _outer() { return DetailSelectYearListAdapter.this; }
        DetailListItemBinding mBinding;
        b mHelper;

        public ChildHolder(View view, ExpandableAdapter<?> expandableAdapter) {
            super(view, expandableAdapter);
            this.mBinding = DetailListItemBinding.bind(view);
            b bVar = new b(((BaseExpandableAdapter) DetailSelectYearListAdapter.this).mContext, this.mBinding, false);
            this.mHelper = bVar;
            bVar.c = true;
            bVar.f1299e = DetailSelectYearListAdapter.this.mSelectMap;
            this.mHelper.d = DetailSelectYearListAdapter.this.mPreMode;
            if (DetailSelectYearListAdapter.this.mCheckBoxClickListener != null) {
                view.findViewById(com.ledger.jz.R.id.ckb).setOnClickListener(new e(this, expandableAdapter));
            }
        }

        public void setData(DetailEntity detailEntity) {
            this.mHelper.c(detailEntity, true, false, false);
            this.mHelper.d(detailEntity, true, true);
        }
    }

    public class ParentHolder extends ExpandableAdapter.ExpandableViewHolder {
        public DetailSelectYearListAdapter _outer() { return DetailSelectYearListAdapter.this; }
        DetailListGroupYearSelectBinding mBinding;

        public ParentHolder(View view, ExpandableAdapter<?> expandableAdapter) {
            super(view, expandableAdapter);
            this.mBinding = DetailListGroupYearSelectBinding.bind(view);
            if (DetailSelectYearListAdapter.this.mGroupCheckBoxClickListener != null) {
                this.mBinding.ckb.setOnClickListener(new f(this, expandableAdapter));
            }
        }

        public void setData(com.ledger.jz.detail.vm.f fVar) {
            if (fVar.g == null || fVar.f1593h == null) {
                this.mBinding.tvMonth.setText(fVar.c);
                this.mBinding.tvYear.setVisibility(8);
            } else {
                this.mBinding.tvYear.setVisibility(0);
                this.mBinding.tvYear.setText(fVar.g);
                this.mBinding.tvMonth.setText(fVar.f1593h);
            }
            this.mBinding.imgArrow.setImageResource(fVar.f1094b ? com.ledger.jz.R.drawable.ic_group_arrow_bottom : com.ledger.jz.R.drawable.ic_group_arrow_right);
            this.mBinding.tvMonthBalance.setText(com.ledger.jz.utils.b.g(fVar.f1592f));
            this.mBinding.ckb.setCheckedState(DetailSelectYearListAdapter.this.getGroupCheckState(fVar));
        }
    }

    public DetailSelectYearListAdapter(Context context, List<com.ledger.jz.detail.vm.f> list, @NonNull HashSet<DetailEntity> hashSet) {
        super(context, list);
        this.mHeaderCount = 0;
        this.mSelectMap = hashSet;
    }
    public void bindChildHolder(@NonNull ExpandableAdapter.ExpandableViewHolder viewHolder, int i10, int i11) {
        super.bindChildHolder(viewHolder, i10, i11);
        ((ChildHolder) viewHolder).setData((DetailEntity) ((com.ledger.jz.detail.vm.f) this.mGroupList.get(i10)).f1093a.get(i11));
    }
    public void bindParentHolder(@NonNull ExpandableAdapter.ExpandableViewHolder viewHolder, int i10) {
        super.bindParentHolder(viewHolder, i10);
        ((ParentHolder) viewHolder).setData((com.ledger.jz.detail.vm.f) this.mGroupList.get(i10));
    }
    public ExpandableAdapter.ExpandableViewHolder createChildHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new ChildHolder(this.mInflater.inflate(com.ledger.jz.R.layout.detail_list_item, viewGroup, false), this);
    }
    public ExpandableAdapter.ExpandableViewHolder createParentHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new ParentHolder(this.mInflater.inflate(com.ledger.jz.R.layout.detail_list_group_year_select, viewGroup, false), this);
    }

    public int getGroupCheckState(com.ledger.jz.detail.vm.f fVar) {
        boolean z4;
        boolean z7;
        HashSet<DetailEntity> hashSet = this.mSelectMap;
        if (hashSet != null && !hashSet.isEmpty()) {
            List list = fVar.f1093a;
            if (k0.a.B(list)) {
                return 0;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z4 = true;
                    break;
                }
                if (!this.mSelectMap.contains((DetailEntity) it.next())) {
                    z4 = false;
                    break;
                }
            }
            if (!z4) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z7 = false;
                        break;
                    }
                    if (this.mSelectMap.contains((DetailEntity) it2.next())) {
                        z7 = true;
                        break;
                    }
                }
            } else {
                z7 = false;
            }
            if (z4) {
                return 1;
            }
            if (z7) {
                return 2;
            }
        }
        return 0;
    }

    public void setHeaderCount(int i10) {
        this.mHeaderCount = i10;
    }

    public void setOnCheckBoxClickListener(com.ledger.base.adapter.e eVar) {
        this.mCheckBoxClickListener = eVar;
    }

    public void setOnGroupCheckBoxClickListener(com.ledger.base.adapter.e eVar) {
        this.mGroupCheckBoxClickListener = eVar;
    }

    public void setPreMode(boolean z4) {
        this.mPreMode = z4;
    }
}
