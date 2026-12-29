package com.cxincx.base.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.base.activity.BaseApplication;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseObjectRecyclerViewAdapter<Type, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    public Context mContext;
    public List<Type> mData;
    public int mHeaderCount;
    public e mOnItemClickListener;
    public f mOnItemLongClickListener;

    public BaseObjectRecyclerViewAdapter(Context context, List<Type> list, int i10) {
        this.mData = new ArrayList();
        this.mContext = context;
        this.mHeaderCount = i10;
        if (list != null) {
            this.mData = list;
        }
    }

    public abstract void doBindViewHolder(@NonNull VH viewholder, int i10, int i11);

    @NonNull
    public abstract VH doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10);

    public int getColor(int i10) {
        Context context = this.mContext;
        if (context == null) {
            context = BaseApplication.f1092a;
        }
        return context.getColor(i10);
    }

    public List<Type> getData() {
        return this.mData;
    }

    public int getHeaderCount() {
        return this.mHeaderCount;
    }

    @Nullable
    public Type getItem(int i10) {
        List<Type> list = this.mData;
        if (list == null || i10 >= list.size() || i10 < 0) {
            return null;
        }
        return this.mData.get(i10);
    }
    public int getItemCount() {
        List<Type> list = this.mData;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
    public long getItemId(int i10) {
        return i10;
    }

    public String getString(int i10) {
        Context context = this.mContext;
        if (context == null) {
            context = BaseApplication.f1092a;
        }
        return context.getString(i10);
    }

    public String getString(int i10, Object... objArr) {
        Context context = this.mContext;
        if (context == null) {
            context = BaseApplication.f1092a;
        }
        return context.getString(i10, objArr);
    }

    public void notifyOnItemClick(View view, int i10, int i11) {
        e eVar = this.mOnItemClickListener;
        if (eVar != null) {
            eVar.k(view, i10, getItem(i10), i11);
        }
    }

    public boolean notifyOnItemLongClick(View view, int i10, int i11) {
        f fVar = this.mOnItemLongClickListener;
        if (fVar != null) {
            return fVar.n(i10, i11, getItem(i10));
        }
        return false;
    }
    public void onBindViewHolder(@NonNull VH viewholder, int i10) {
        doBindViewHolder(viewholder, i10, getItemViewType(i10));
    }
    @NonNull
    public VH onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        VH viewholder = doCreateViewHolder(viewGroup, i10);
        if (this.mOnItemClickListener != null) {
            viewholder.itemView.setOnClickListener(new c(this, viewholder));
        }
        if (this.mOnItemLongClickListener != null) {
            viewholder.itemView.setOnLongClickListener(new d(this, viewholder));
        }
        return viewholder;
    }

    public void setOnItemClickListener(e eVar) {
        this.mOnItemClickListener = eVar;
    }

    public void setOnItemLongClickListener(f fVar) {
        this.mOnItemLongClickListener = fVar;
    }

    public void updateData(List<Type> list) {
        List<Type> list2 = this.mData;
        if (list2 == list) {
            notifyDataSetChanged();
            return;
        }
        if (list2 != null) {
            list2.clear();
            if (list != null) {
                this.mData.addAll(list);
            }
        } else {
            this.mData = list;
        }
        notifyDataSetChanged();
    }
}
