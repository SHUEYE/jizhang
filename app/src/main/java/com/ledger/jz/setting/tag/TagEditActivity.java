package com.ledger.jz.setting.tag;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.databinding.TagEditActivityBinding;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TagGroupEntity;
import com.ledger.jz.setting.base.BaseEditActivity;
import com.ledger.jz.setting.tag.vm.TagEditViewModel;
import com.hjq.toast.Toaster;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.z;
import com.ledger.jz.core.util.j;

/* JADX INFO: loaded from: classes3.dex */
public class TagEditActivity extends BaseEditActivity<TagEditViewModel> {
    public TagEditActivityBinding mBinding;

    public static class ListAdapter extends BaseObjectRecyclerViewAdapter<Integer, ListAdapter.ViewHolder> {
        public int mLastPosition;

        public static class ViewHolder extends RecyclerView.ViewHolder {
            ImageView img;
            ImageView imgUse;

            public ViewHolder(@NonNull View view) {
                super(view);
                this.imgUse = (ImageView) view.findViewById(com.ledger.jz.R.id.img_use);
                this.img = (ImageView) view.findViewById(com.ledger.jz.R.id.img_primary);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ListAdapter(Context context, List<Integer> list, int i10) {
            super(context, list, 0);
            this.mLastPosition = -1;
            if (i10 != -1) {
                i10 = i10 == 0 ? 1 : i10;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    if (list.get(i11).intValue() == i10) {
                        this.mLastPosition = i11;
                    }
                }
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            Integer item = getItem(i10);
            ImageView imageView = viewHolder.img;
            Context context = this.mContext;
            imageView.setImageDrawable(j.a(context, com.ledger.jz.R.drawable.ic_theme_circle, TagEntity.g(context, item.intValue())));
            if (i10 != this.mLastPosition) {
                viewHolder.imgUse.setVisibility(8);
            } else {
                viewHolder.imgUse.setVisibility(0);
                viewHolder.imgUse.startAnimation(AnimationUtils.loadAnimation(BaseApplication.f1092a, n2.a.anim_scale_in));
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.book_theme_list_item, viewGroup, false));
        }

        public int getLastPosition() {
            return this.mLastPosition;
        }

        public void notifyUpdate(int i10) {
            notifyItemChanged(i10);
            notifyItemChanged(this.mLastPosition);
            this.mLastPosition = i10;
        }
    }

    public static Intent getIntentForCreate(Context context, long j3, long j4, String str, int i10) {
        Intent intentA = com.ledger.jz.account.vm.e.a(context, TagEditActivity.class, "init2", j3);
        intentA.putExtra("init3", str);
        intentA.putExtra("init4", j4);
        intentA.putExtra("init5", i10);
        return intentA;
    }

    public static Intent getIntentForEdit(Context context, long j3, long j4) {
        Intent intentA = com.ledger.jz.account.vm.e.a(context, TagEditActivity.class, "init", j3);
        intentA.putExtra("init2", j4);
        return intentA;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void save(String str) {
        saveAndClose(new e(this, str, 1), !((TagEditViewModel) getViewModel()).isNewCreate());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showGroupSelectDialog() {
        List<TagGroupEntity> allGroup = ((TagEditViewModel) getViewModel()).getAllGroup();
        String[] strArr = new String[allGroup.size()];
        int size = allGroup.size();
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = allGroup.get(i10).name;
        }
        com.ledger.jz.widget.dialog.d.l(getActivity(), strArr, new com.ledger.jz.setting.auto.accessibility.f(18, this, allGroup, false));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateCustomTextColor() {
        int i10 = ((TagEditViewModel) getViewModel()).getEntity().color;
        if (i10 >= 0 && i10 <= 8) {
            this.mBinding.imgCustom.getRoot().setVisibility(8);
        } else {
            this.mBinding.imgCustom.getRoot().setVisibility(0);
            this.mBinding.imgCustom.imgPrimary.setImageDrawable(j.a(this, com.ledger.jz.R.drawable.ic_theme_circle, TagEntity.g(this, i10)));
        }
    }

    /* JADX DEBUG: Method merged with bridge method: getCreateTitle(Lcom/ledger/jz/setting/base/BaseEditViewModel;)Ljava/lang/String; */
    public String getCreateTitle(TagEditViewModel tagEditViewModel) {
        return getString(com.ledger.jz.R.string.detail_tag_add);
    }

    /* JADX DEBUG: Method merged with bridge method: getEditTitle(Lcom/ledger/jz/setting/base/BaseEditViewModel;)Ljava/lang/String; */
    public String getEditTitle(TagEditViewModel tagEditViewModel) {
        return getString(com.ledger.jz.R.string.detail_tag_edit);
    }
    public void initContentView() {
        TagEditActivityBinding tagEditActivityBindingInflate = TagEditActivityBinding.inflate(getLayoutInflater());
        this.mBinding = tagEditActivityBindingInflate;
        setContentView(tagEditActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/jz/setting/base/BaseEditViewModel;)V */
    public void initView(TagEditViewModel tagEditViewModel) {
        super.initView(tagEditViewModel);
        this.mBinding.edtName.setText(tagEditViewModel.getEntity().name);
        if (tagEditViewModel.isNewCreate()) {
            z.n(this.mBinding.edtName, this);
        }
        this.mBinding.tvType.setText(tagEditViewModel.getEntity().group.getTarget().name);
        this.mBinding.tvType.setOnClickListener(new a(this, 0));
        this.mBinding.rvList.setHasFixedSize(true);
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.mBinding.rvList.setLayoutManager(linearLayoutManager);
        TagEditActivityBinding tagEditActivityBinding = this.mBinding;
        tagEditActivityBinding.rvScrollbar.a(tagEditActivityBinding.rvList);
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(5);
        arrayList.add(6);
        arrayList.add(7);
        arrayList.add(8);
        ListAdapter listAdapter = new ListAdapter(this, arrayList, tagEditViewModel.getEntity().color);
        listAdapter.setOnItemClickListener(new b(this, listAdapter, arrayList));
        this.mBinding.rvList.setAdapter(listAdapter);
        int lastPosition = listAdapter.getLastPosition();
        if (lastPosition >= 0) {
            this.mBinding.rvList.scrollToPosition(lastPosition);
        }
        this.mBinding.imgCustom.imgUse.setVisibility(0);
        updateCustomTextColor();
        this.mBinding.layoutCustom.setOnClickListener(new d(this, listAdapter));
        this.mBinding.imgCustom.getRoot().setOnClickListener(new a(this, 1));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public TagEditViewModel initViewModel(Bundle bundle) {
        return (TagEditViewModel) new ViewModelProvider(this).get(TagEditViewModel.class);
    }

    /* JADX DEBUG: Method merged with bridge method: onClickSave(Lcom/ledger/jz/setting/base/BaseEditViewModel;)V */
    public void onClickSave(TagEditViewModel tagEditViewModel) {
        String strK = androidx.appcompat.app.f.k(this.mBinding.edtName);
        if (TextUtils.isEmpty(strK)) {
            Toaster.show(com.ledger.jz.R.string.detail_tag_add_msg);
            return;
        }
        String strVerify = tagEditViewModel.verify(strK);
        if (strVerify != null) {
            Toaster.show((CharSequence) strVerify);
        } else if (!tagEditViewModel.isNewCreate() || tagEditViewModel.canUseFree()) {
            save(strK);
        } else {
            o1.a.w(this, 14, new e(this, strK, 0), null, false);
        }
    }
}
