package com.ledger.jz.detail;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.activity.BaseBottomSheetDialog;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.databinding.DetailPhotoActivityBinding;
import com.ledger.jz.databinding.DetailPhotoSortDialogBinding;
import com.ledger.jz.detail.vm.DetailPhotoModel;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.DetailEntity;
import com.github.chrisbanes.photoview.PhotoView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailPhotoActivity extends XxActivity<BaseViewModel> {
    public ImageAdapter mAdapter;
    public final com.ledger.jz.detail.vm.j mAutoDeleter = new com.ledger.jz.detail.vm.j();
    public DetailPhotoActivityBinding mBinding;
    public boolean mCanEdit;
    public DetailEntity mEntity;
    public String mInitData;
    public int mInitPosition;
    public ArrayList<String> mList;
    public boolean mOnlyShow;

    public class ImageAdapter extends PagerAdapter {
        public DetailPhotoActivity _outer() { return DetailPhotoActivity.this; }
        public ImageAdapter() {
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 com.ledger.jz.detail.DetailPhotoActivity) A[MD:(com.ledger.jz.detail.DetailPhotoActivity):void (m)] call: com.ledger.jz.detail.DetailPhotoActivity.ImageAdapter.<init>(com.ledger.jz.detail.DetailPhotoActivity):void type: THIS */
        public /* synthetic */ ImageAdapter(DetailPhotoActivity detailPhotoActivity, int i10) {
            this();
        }
        public void destroyItem(ViewGroup viewGroup, int i10, @NonNull Object obj) {
            viewGroup.removeView((View) obj);
        }
        public int getCount() {
            if (DetailPhotoActivity.this.mList != null) {
                return DetailPhotoActivity.this.mList.size();
            }
            return 0;
        }
        public int getItemPosition(@NonNull Object obj) {
            return -2;
        }
        @NonNull
        public Object instantiateItem(ViewGroup viewGroup, int i10) {
            PhotoView photoView = new PhotoView(DetailPhotoActivity.this.getActivity());
            photoView.setOnLongClickListener(new p0(this));
            photoView.setOnClickListener(new q0(this));
            com.ledger.jz.utils.b.q(DetailPhotoActivity.this.getActivity(), (String) DetailPhotoActivity.this.mList.get(i10), photoView);
            viewGroup.addView(photoView);
            return photoView;
        }
        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return view == obj;
        }
    }

    public class SortDialog extends BaseBottomSheetDialog<BaseViewModel> {
        public DetailPhotoActivity _outer() { return DetailPhotoActivity.this; }
        public DetailPhotoSortDialogBinding binding;
        public Adapter sortAdapter;

        public class Adapter extends BaseObjectRecyclerViewAdapter<String, ViewHodler> {
            public Adapter(Context context, List<String> list, int i10) {
                super(context, list, i10);
            }

            /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
            public void doBindViewHolder(@NonNull ViewHodler viewHodler, int i10, int i11) {
                com.ledger.jz.utils.b.q(DetailPhotoActivity.this.getActivity(), getItem(i10), viewHodler.imgView);
            }

            /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
            @NonNull
            public ViewHodler doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
                return new ViewHodler(new ImageView(this.mContext));
            }
        }

        public static class ViewHodler extends RecyclerView.ViewHolder {
            public final ImageView imgView;

            public ViewHodler(@NonNull View view) {
                super(view);
                ImageView imageView = (ImageView) view;
                this.imgView = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                int iJ = f1.b.j(BaseApplication.f1092a, 2.0f);
                int iM = (f1.b.m() - (iJ * 5)) / 4;
                imageView.setLayoutParams(new RecyclerView.LayoutParams(iM, iM));
                com.ledger.jz.core.util.j.k(iJ, imageView);
                com.ledger.jz.core.util.j.h(iJ, imageView);
            }
        }

        public SortDialog(Context context, Bundle bundle) {
            super(context, bundle);
        }
        public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
            DetailPhotoSortDialogBinding detailPhotoSortDialogBindingInflate = DetailPhotoSortDialogBinding.inflate(layoutInflater);
            this.binding = detailPhotoSortDialogBindingInflate;
            return detailPhotoSortDialogBindingInflate.getRoot();
        }
        public void initView(View view, BaseViewModel baseViewModel) {
            this.binding.tvTip.autoVisibility("detail_photo_activity_sort_tip");
            this.binding.rvList.setLayoutManager(new GridLayoutManager(getContext(), 4));
            this.binding.rvList.setOnItemClickListener(new r0(this));
            this.binding.rvList.setLongPressDragEnabled(true, new s0(this));
            Adapter adapter = new Adapter(getContext(), DetailPhotoActivity.this.mList, 0);
            this.sortAdapter = adapter;
            this.binding.rvList.setAdapter(adapter);
        }
        public BaseViewModel initViewModel() {
            return null;
        }
    }

    public static Intent create(Context context, ArrayList<String> arrayList, com.ledger.jz.detail.vm.j jVar) {
        Intent intent = new Intent(context, (Class<?>) DetailPhotoActivity.class);
        intent.putExtra("init", arrayList);
        intent.putExtra("init5", jVar.f1600a);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showShareDialog() {
        com.ledger.jz.widget.dialog.d.k(this, com.ledger.jz.R.array.detail_photo_share, new f0(10, this));
    }

    public static void start(Context context, DetailEntity detailEntity, int i10, boolean z4, View view) {
        DetailPhotoModel detailPhotoModel = detailEntity.photo;
        if (detailPhotoModel == null || k0.a.B(detailPhotoModel.f1543s)) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) DetailPhotoActivity.class);
        intent.putExtra("init", detailEntity.photo.f1543s);
        intent.putExtra("init2", i10);
        intent.putExtra("init3", detailEntity.id);
        intent.putExtra("init4", z4);
        context.startActivity(intent, ActivityOptions.makeScaleUpAnimation(view, 0, 0, view.getWidth(), view.getHeight()).toBundle());
    }
    public void finish() {
        super.finish();
        overridePendingTransition(0, com.ledger.jz.R.anim.photo_out);
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public void initContentView() {
        DetailPhotoActivityBinding detailPhotoActivityBindingInflate = DetailPhotoActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailPhotoActivityBindingInflate;
        setContentView(detailPhotoActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.a(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.fab);
        u2.b.a(f1.b.j(BaseApplication.f1092a, 24.0f), this.mBinding.indicator);
    }
    public void initView(BaseViewModel baseViewModel) {
        if (k0.a.B(this.mList)) {
            finish();
            return;
        }
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) this.mContentLayout.getLayoutParams();
        layoutParams.setBehavior(null);
        this.mContentLayout.setLayoutParams(layoutParams);
        ImageAdapter imageAdapter = new ImageAdapter(this, 0);
        this.mAdapter = imageAdapter;
        this.mBinding.viewpager.setAdapter(imageAdapter);
        this.mBinding.viewpager.setCurrentItem(this.mInitPosition);
        this.mBinding.fab.setOnClickListener(new n0(this));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        Intent intent = getIntent();
        this.mAutoDeleter.f1600a = intent.getParcelableArrayListExtra("init5");
        this.mList = intent.getStringArrayListExtra("init");
        this.mInitPosition = intent.getIntExtra("init2", 0);
        this.mCanEdit = intent.getBooleanExtra("init4", true);
        long longExtra = intent.getLongExtra("init3", -1L);
        if (longExtra > 0) {
            this.mEntity = (DetailEntity) com.ledger.jz.core.db.h.n(DetailEntity.class).d(longExtra);
            this.mOnlyShow = true;
        }
        ArrayList<String> arrayList = this.mList;
        if (arrayList == null) {
            return null;
        }
        this.mInitData = com.ledger.jz.utils.a.f(arrayList);
        return null;
    }
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        o0 o0Var = new o0(this);
        com.ledger.jz.detail.vm.j jVar = this.mAutoDeleter;
        boolean z4 = com.ledger.jz.core.state.d.f9442a0;
        h1.a.v(this, i10, i11, intent, o0Var, z4 ? 612 : -1, z4 ? 816 : -1, Bitmap.CompressFormat.JPEG, true, Integer.MAX_VALUE, jVar);
    }
    public boolean onBackPressedCompat() {
        ArrayList<String> arrayList = this.mList;
        if (arrayList != null && !com.ledger.jz.utils.a.f(arrayList).equals(this.mInitData)) {
            if (this.mOnlyShow) {
                DetailEntity detailEntity = this.mEntity;
                if (detailEntity != null) {
                    detailEntity.img = DetailPhotoModel.b(this.mList);
                    com.ledger.jz.core.db.h.n(DetailEntity.class).j(this.mEntity);
                    com.ledger.jz.core.db.m.h();
                    com.ledger.jz.detail.vm.j jVar = this.mAutoDeleter;
                    ArrayList arrayList2 = jVar.f1600a;
                    if (arrayList2 != null && !arrayList2.isEmpty() && AppConfigEntity.a("image_auto_delete", false)) {
                        com.ledger.jz.core.util.g.a(new com.ledger.jz.detail.vm.d(1, jVar));
                    }
                }
            } else {
                Intent intent = new Intent();
                intent.putExtra("result", this.mList);
                intent.putExtra("result2", this.mAutoDeleter.f1600a);
                setResult(-1, intent);
            }
        }
        return false;
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        if (!this.mCanEdit) {
            return true;
        }
        getMenuInflater().inflate(com.ledger.jz.R.menu.activity_menu_photo, menu);
        return true;
    }
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == com.ledger.jz.R.id.action_add) {
            if (o1.a.f7875i || !s5.a.c()) {
                o1.a.w(this, 13, new com.ledger.jz.widget.m(this, 2), null, false);
                return true;
            }
            com.ledger.jz.widget.dialog.d.k(this, com.ledger.jz.R.array.detail_photo_select_items, new com.ledger.jz.widget.l(this, 0));
            return true;
        }
        if (menuItem.getItemId() == com.ledger.jz.R.id.action_delete) {
            com.ledger.jz.widget.dialog.d.g(getActivity(), com.ledger.jz.R.string.action_delete, com.ledger.jz.R.string.detail_photo_delete, com.ledger.jz.R.string.action_confirm, new m0(this));
            return true;
        }
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_share) {
            return super.onOptionsItemSelected(menuItem);
        }
        showShareDialog();
        return true;
    }
}
