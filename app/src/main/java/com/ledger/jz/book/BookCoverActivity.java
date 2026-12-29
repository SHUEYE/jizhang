package com.ledger.jz.book;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.databinding.BookCoverActivityBinding;
import com.hjq.toast.Toaster;
import com.umeng.analytics.pro.bv;
import com.yalantis.ucrop.UCrop;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BookCoverActivity extends XxActivity<BaseViewModel> {
    public BookCoverActivityBinding mBinding;
    public List<String> mList;

    public static class Adapter extends BaseObjectRecyclerViewAdapter<String, ViewHolder> {
        public Adapter(Context context, List<String> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            com.ledger.jz.utils.b.m(this.mContext, getItem(i10), viewHolder.img);
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.book_cover_list_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.img = (ImageView) view.findViewById(com.ledger.jz.R.id.img);
            com.ledger.jz.core.util.j.m((int) ((f1.b.m() - f1.b.j(BaseApplication.f1092a, 36.0f)) / 4.0f), view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void save(String str) {
        Intent intent = new Intent();
        intent.putExtra("result", str);
        setResult(-1, intent);
        finish();
    }

    public static void start(Activity activity, int i10) {
        activity.startActivityForResult(new Intent(activity, (Class<?>) BookCoverActivity.class), i10);
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public void initContentView() {
        BookCoverActivityBinding bookCoverActivityBindingInflate = BookCoverActivityBinding.inflate(getLayoutInflater());
        this.mBinding = bookCoverActivityBindingInflate;
        setContentView(bookCoverActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.l(com.ledger.jz.R.dimen.has_fab_list_bottom_margin), this.mBinding.rvList);
        u2.b.a(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.fab);
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.rvList.setLayoutManager(new GridLayoutManager(this, 2));
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 12.0f));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.setOnItemClickListener(new a2.a(9, this));
        this.mBinding.rvList.setAdapter(new Adapter(this, this.mList, 0));
        this.mBinding.fab.setOnClickListener(new a(0, this));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        ArrayList arrayList = new ArrayList(19);
        this.mList = arrayList;
        arrayList.add(null);
        this.mList.add(bv.aD);
        for (int i10 = 1; i10 <= 17; i10++) {
            if (i10 != 15) {
                this.mList.add("home" + i10);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        Uri output;
        int[] iArr;
        super.onActivityResult(i10, i11, intent);
        if (i11 != -1) {
            return;
        }
        if (i10 != 5002 || intent == null) {
            if (i10 == 69) {
                String path = null;
                if (intent != null && (output = UCrop.getOutput(intent)) != null) {
                    path = output.getPath();
                }
                com.ledger.jz.account.vm.e.g("crop success:", path);
                if (path == null) {
                    Toaster.show(com.ledger.jz.R.string.detail_photo_alarm_error);
                    return;
                }
                File file = new File(path);
                if (file.exists()) {
                    save(file.getName());
                    return;
                } else {
                    Toaster.show(com.ledger.jz.R.string.detail_photo_alarm_error);
                    return;
                }
            }
            return;
        }
        String strP;
        try {
            strP = com.ledger.jz.core.state.d.p(BaseApplication.f1092a, intent.getData());
        } catch (Throwable _t) {
            throw new RuntimeException(_t);
        }
        com.ledger.jz.account.vm.e.g("alarm success:", strP);
        if (strP == null) {
            Toaster.show(com.ledger.jz.R.string.detail_photo_alarm_error);
            return;
        }
        try {
            int i12 = com.ledger.jz.core.state.d.f9452i0;
            int i13 = com.ledger.jz.core.state.d.f9454j0;
            iArr = (i12 > 0 && i13 > 0) ? new int[]{i13, i12} : new int[]{2, 1};
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(strP, options);
            int i14 = new int[]{options.outWidth, options.outHeight}[0];
            int iMin = Math.min(f1.b.m(), 1080);
            int i15 = (i14 <= 0 || i14 >= iMin) ? iMin : i14;
            int i16 = (int) ((((float) i15) / ((float) iArr[0])) * iArr[1]);
            com.ledger.jz.widget.j.a(this, strP, t0.b.k(), i15, i16, i15, i16);
        } catch (Exception e5) {
            d3.b.f(e5);
            Toaster.show(com.ledger.jz.R.string.detail_photo_alarm_error);
        }
    }
}
