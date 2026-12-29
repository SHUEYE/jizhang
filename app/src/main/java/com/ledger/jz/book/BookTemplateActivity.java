package com.ledger.jz.book;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.databinding.BookTemplateActivityBinding;
import com.ledger.jz.databinding.BookTemplateListItemBinding;
import com.ledger.jz.setting.HelpActivity;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class BookTemplateActivity extends XxActivity<BaseViewModel> {
    public BookTemplateActivityBinding mBinding;
    public List<m> mList;

    public static class Adapter extends BaseObjectRecyclerViewAdapter<m, ViewHolder> {
        public Adapter(Context context, List<m> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            m item = getItem(i10);
            viewHolder.mBinding.tvName.setText(item.f1262a);
            viewHolder.mBinding.tvSubName.setText(item.f1263b);
            com.ledger.jz.utils.b.m(this.mContext, item.c, viewHolder.mBinding.imgCover);
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.book_template_list_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        BookTemplateListItemBinding mBinding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = BookTemplateListItemBinding.bind(view);
        }
    }

    public static Intent getIntentForCreate(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) BookTemplateActivity.class);
        intent.putExtra("init", str);
        return intent;
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public void initContentView() {
        BookTemplateActivityBinding bookTemplateActivityBindingInflate = BookTemplateActivityBinding.inflate(getLayoutInflater());
        this.mBinding = bookTemplateActivityBindingInflate;
        setContentView(bookTemplateActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(0, this.mBinding.rvList);
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.tvTip.autoVisibility("book_template_activity_tip");
        this.mBinding.tvTip.setOnClickListener(new a(2, this));
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        Adapter adapter = new Adapter(this, this.mList, 0);
        adapter.setOnItemClickListener(new a2.a(11, this));
        this.mBinding.rvList.setAdapter(adapter);
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        this.mList = arrayList;
        arrayList.add(new m("餐饮、交通、购物、居家、医疗、教育等", 0));
        this.mList.add(new m("进货采购、人工支出、店面租金等", 2));
        this.mList.add(new m("礼金红包、物品、孝敬、请客等", 4));
        this.mList.add(new m("旅游团费、酒店住宿、吃喝、交通出行等", 3));
        this.mList.add(new m("宝宝生活、宝宝服饰、宝宝玩具等", 5));
        this.mList.add(new m("油费电费、保养维修、车款车贷等", 6));
        this.mList.add(new m("无内置收支类别", 1));
        return null;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.ledger.jz.R.menu.common_action_menu_info_circle, menu);
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventBookUpdate(e3.b bVar) {
        finish();
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_info) {
            return super.onOptionsItemSelected(menuItem);
        }
        HelpActivity.start(getActivity(), "file:///android_asset/support/common/book.html");
        return true;
    }
}
