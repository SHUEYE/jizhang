package com.ogaclejapan.smarttablayout.utils;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.collection.SparseArrayCompat;
import androidx.viewpager.widget.PagerAdapter;
import h7.a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class ViewPagerItemAdapter extends PagerAdapter {
    private final SparseArrayCompat<WeakReference<View>> holder;
    private final LayoutInflater inflater;
    private final ViewPagerItems pages;

    public ViewPagerItemAdapter(ViewPagerItems viewPagerItems) {
        this.pages = viewPagerItems;
        this.holder = new SparseArrayCompat<>(viewPagerItems.size());
        this.inflater = LayoutInflater.from(viewPagerItems.getContext());
    }
    public void destroyItem(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        this.holder.remove(i10);
        viewGroup.removeView((View) obj);
    }
    public int getCount() {
        return this.pages.size();
    }

    public View getPage(int i10) {
        WeakReference<View> weakReference = this.holder.get(i10);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }
    public CharSequence getPageTitle(int i10) {
        return (String) getPagerItem(i10).f799b;
    }
    public float getPageWidth(int i10) {
        getPagerItem(i10).getClass();
        return 1.0f;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public a getPagerItem(int i10) {
        return (a) this.pages.get(i10);
    }
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i10) {
        View viewInflate = this.inflater.inflate(getPagerItem(i10).c, viewGroup, false);
        viewGroup.addView(viewInflate);
        this.holder.put(i10, new WeakReference<>(viewInflate));
        return viewInflate;
    }
    public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return obj == view;
    }
}
