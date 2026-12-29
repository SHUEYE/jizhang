package com.ogaclejapan.smarttablayout.utils.v4;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.collection.SparseArrayCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import i7.a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentStatePagerItemAdapter extends FragmentStatePagerAdapter {
    private final SparseArrayCompat<WeakReference<Fragment>> holder;
    private final FragmentPagerItems pages;

    public FragmentStatePagerItemAdapter(FragmentManager fragmentManager, FragmentPagerItems fragmentPagerItems) {
        super(fragmentManager);
        this.pages = fragmentPagerItems;
        this.holder = new SparseArrayCompat<>(fragmentPagerItems.size());
    }
    public void destroyItem(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        this.holder.remove(i10);
        super.destroyItem(viewGroup, i10, obj);
    }
    public int getCount() {
        return this.pages.size();
    }
    public Fragment getItem(int i10) {
        a pagerItem = getPagerItem(i10);
        Context context = this.pages.getContext();
        Bundle bundle = pagerItem.d;
        bundle.putInt("FragmentPagerItem:Position", i10);
        return Fragment.instantiate(context, pagerItem.c, bundle);
    }

    public Fragment getPage(int i10) {
        WeakReference<Fragment> weakReference = this.holder.get(i10);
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
        Object objInstantiateItem = super.instantiateItem(viewGroup, i10);
        if (objInstantiateItem instanceof Fragment) {
            this.holder.put(i10, new WeakReference<>((Fragment) objInstantiateItem));
        }
        return objInstantiateItem;
    }
}
