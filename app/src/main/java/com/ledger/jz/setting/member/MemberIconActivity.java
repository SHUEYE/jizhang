package com.ledger.jz.setting.member;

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
import com.ledger.base.activity.BaseViewModel;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.databinding.DetailTypeIconActivityBinding;
import com.ledger.jz.databinding.MemberIconItemBinding;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MemberIconActivity extends XxActivity<BaseViewModel> {
    public DetailTypeIconActivityBinding mBinding;
    public List<String> mData = null;

    public static class Adapter extends BaseObjectRecyclerViewAdapter<String, ViewHolder> {
        public final String mSelect;

        public Adapter(Context context, List<String> list, String str) {
            super(context, list, 0);
            this.mSelect = str;
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            String item = getItem(i10);
            com.ledger.jz.utils.b.p(viewHolder.mBinding.imgIcon, item);
            String str = this.mSelect;
            if (str == null || !str.equals(item)) {
                viewHolder.mBinding.imgSelect.setVisibility(8);
            } else {
                viewHolder.mBinding.imgSelect.setVisibility(0);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.member_icon_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        MemberIconItemBinding mBinding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = MemberIconItemBinding.bind(view);
        }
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
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.rvList.setLayoutManager(new GridLayoutManager(this, 3));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.setOnItemClickListener(new a(this));
        this.mBinding.rvList.setAdapter(new Adapter(this, this.mData, getIntent().getStringExtra("init")));
        this.mBinding.tvPhoto.setOnClickListener(new com.ledger.jz.book.a(26, this));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        ArrayList arrayList = new ArrayList(9);
        this.mData = arrayList;
        arrayList.add("m3");
        this.mData.add("m2");
        this.mData.add("m8");
        this.mData.add("m7");
        this.mData.add("m1");
        this.mData.add("m6");
        this.mData.add("m5");
        this.mData.add("m4");
        this.mData.add("m9");
        return null;
    }
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        h1.a.v(this, i10, i11, intent, new a(this), 200, 200, Bitmap.CompressFormat.PNG, false, 1, null);
    }
}
