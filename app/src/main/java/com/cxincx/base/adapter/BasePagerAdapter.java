package com.cxincx.base.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BasePagerAdapter<T> extends PagerAdapter {
    public Context mContext;
    public List<T> mData;

    public BasePagerAdapter(Context context, List<T> list) {
        this.mContext = context;
        this.mData = list;
        if (list == null) {
            this.mData = new ArrayList();
        }
    }
    public int getCount() {
        List<T> list = this.mData;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public List<T> getData() {
        return this.mData;
    }

    public T getItem(int i10) {
        List<T> list = this.mData;
        if (list == null || i10 >= list.size()) {
            return null;
        }
        return this.mData.get(i10);
    }

    public String getString(int i10) {
        Context context = this.mContext;
        return context != null ? context.getString(i10) : "";
    }
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i10) {
        return super.instantiateItem(viewGroup, i10);
    }
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}
