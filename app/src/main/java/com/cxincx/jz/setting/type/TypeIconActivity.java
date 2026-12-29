package com.cxincx.jz.setting.type;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.base.adapter.GroupRecyclerAdapter;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.DetailIconListGroupItemBinding;
import com.cxincx.jz.databinding.DetailIconListItemBinding;
import com.cxincx.jz.databinding.DetailTypeIconActivityBinding;
import com.cxincx.jz.setting.export.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class TypeIconActivity extends XxActivity<BaseViewModel> {
    public IconAdapter mAdapter;
    public DetailTypeIconActivityBinding mBinding;

    public static class GroupViewHolder extends RecyclerView.ViewHolder {
        public DetailIconListGroupItemBinding mBinding;

        public GroupViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = DetailIconListGroupItemBinding.bind(view);
        }
    }

    public static class IconAdapter extends GroupRecyclerAdapter<i, GroupViewHolder, ViewHolder> {
        public IconAdapter(Context context, List<i> list) {
            super(context, list);
        }

        /* JADX DEBUG: Method merged with bridge method: getChildCount(Ljava/lang/Object;)I */
        public int getChildCount(i iVar) {
            List list = iVar.f2380b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* JADX DEBUG: Method merged with bridge method: onBindChildViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void onBindChildViewHolder(ViewHolder viewHolder, int i10, int i11) {
            viewHolder.mBinding.imgIcon.setImageResource(((h) getGroup(i10).f2380b.get(i11)).f2378b);
        }

        /* JADX DEBUG: Method merged with bridge method: onBindGroupViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
        public void onBindGroupViewHolder(GroupViewHolder groupViewHolder, int i10) {
            groupViewHolder.mBinding.tvName.setText(getGroup(i10).f2379a);
        }

        /* JADX DEBUG: Method merged with bridge method: onCreateChildViewHolder(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        public ViewHolder onCreateChildViewHolder(ViewGroup viewGroup) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_icon_list_item, viewGroup, false));
        }

        /* JADX DEBUG: Method merged with bridge method: onCreateGroupViewHolder(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        public GroupViewHolder onCreateGroupViewHolder(ViewGroup viewGroup) {
            return new GroupViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_icon_list_group_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        DetailIconListItemBinding mBinding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = DetailIconListItemBinding.bind(view);
        }
    }

    public static List<i> getIconData() {
        ArrayList arrayList = new ArrayList();
        ArrayList<h> arrayList2 = new ArrayList();
        arrayList2.addAll(mapToList(l3.b.a("餐饮")));
        arrayList2.addAll(mapToList(l3.b.a("交通")));
        arrayList2.addAll(mapToList(l3.b.a("购物")));
        arrayList2.addAll(mapToList(l3.b.a("娱乐")));
        arrayList2.addAll(mapToList(l3.b.a("医教")));
        arrayList2.addAll(mapToList(l3.b.a("居家")));
        arrayList2.addAll(mapToList(l3.b.a("投资")));
        arrayList2.addAll(mapToList(l3.b.a("人情")));
        arrayList2.addAll(mapToList(l3.b.a("生意")));
        arrayList2.addAll(mapToList(l3.b.a("收入")));
        arrayList2.addAll(mapToList(l3.b.a("自定义")));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (h hVar : arrayList2) {
            linkedHashMap.put(Integer.valueOf(hVar.f2378b), hVar);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList3.add((h) ((Map.Entry) it.next()).getValue());
        }
        arrayList.add(new i("图标", arrayList3));
        return arrayList;
    }

    public static List<h> mapToList(LinkedHashMap<String, Integer> linkedHashMap) {
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry<String, Integer> entry : linkedHashMap.entrySet()) {
            arrayList.add(new h(entry.getKey(), entry.getValue().intValue()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void save(String str) {
        Intent intent = new Intent();
        intent.putExtra("result", str);
        setResult(-1, intent);
        finish();
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public void initContentView() {
        DetailTypeIconActivityBinding detailTypeIconActivityBindingInflate = DetailTypeIconActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailTypeIconActivityBindingInflate;
        setContentView(detailTypeIconActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.l(com.cxincx.jz.R.dimen.has_fab_list_bottom_margin), this.mBinding.rvList);
        u2.b.a(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.tvPhoto);
    }
    public void initView(BaseViewModel baseViewModel) {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 5);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.cxincx.jz.setting.type.TypeIconActivity.1
            public int getSpanSize(int i10) {
                return TypeIconActivity.this.mAdapter.getItemType(i10) == GroupRecyclerAdapter.ItemType.GROUP_TITLE ? 5 : 1;
            }
        });
        this.mBinding.rvList.setLayoutManager(gridLayoutManager);
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.setOnItemClickListener(new f(this));
        IconAdapter iconAdapter = new IconAdapter(this, getIconData());
        this.mAdapter = iconAdapter;
        this.mBinding.rvList.setAdapter(iconAdapter);
        this.mBinding.tvPhoto.setOnClickListener(new g(0, this));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        h1.a.v(this, i10, i11, intent, new p(7, this), 90, 90, Bitmap.CompressFormat.PNG, false, 1, null);
    }
}
