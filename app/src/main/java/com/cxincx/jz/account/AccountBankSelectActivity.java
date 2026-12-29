package com.cxincx.jz.account;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SearchView;
import androidx.core.view.PointerIconCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.base.adapter.XxObjectAdapter;
import com.cxincx.jz.base.adapter.XxViewHolder;
import com.cxincx.jz.databinding.AccountTypeSelectActivityBinding;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class AccountBankSelectActivity extends XxActivity<BaseViewModel> {
    public Adapter mAdapter;
    public AccountTypeSelectActivityBinding mBinding;
    public List<f> mList;
    public SearchView mSearchView;
    public int mType;

    public class Adapter extends XxObjectAdapter<f, ViewHolder> {
        public Adapter(Context context, List<f> list) {
            super(context, list, 0);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/cxincx/jz/base/adapter/XxViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            super.doBindViewHolder(viewHolder, i10, i11);
            f item = getItem(i10);
            viewHolder.tvName.setText(item.f1150a);
            viewHolder.imgIcon.setImageResource(com.cxincx.jz.core.db.a.k(AccountBankSelectActivity.this.mType, item.f1151b));
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.account_type_list_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends XxViewHolder {
        ImageView imgIcon;
        TextView tvName;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.tvName = (TextView) view.findViewById(com.cxincx.jz.R.id.tv_name);
            this.imgIcon = (ImageView) view.findViewById(com.cxincx.jz.R.id.img_icon);
        }
    }

    public static Intent create(Context context, int i10) {
        Intent intent = new Intent(context, (Class<?>) AccountBankSelectActivity.class);
        intent.putExtra("init", i10);
        return intent;
    }

    public List<f> getBankList(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new f(androidx.appcompat.app.f.C("北京银行", str), 1));
        arrayList.add(new f(androidx.appcompat.app.f.C("百信银行", str), UMErrorCode.E_UM_BE_EMPTY_URL_PATH));
        arrayList.add(new f(androidx.appcompat.app.f.C("重庆银行", str), 125));
        arrayList.add(new f(androidx.appcompat.app.f.C("长沙银行", str), 2));
        arrayList.add(new f(androidx.appcompat.app.f.C("成都银行", str), 3));
        arrayList.add(new f(androidx.appcompat.app.f.C("达州银行", str), 128));
        arrayList.add(new f(androidx.appcompat.app.f.C("工商银行", str), 4));
        arrayList.add(new f(androidx.appcompat.app.f.C("甘肃银行", str), 104));
        arrayList.add(new f(androidx.appcompat.app.f.C("光大银行", str), 5));
        arrayList.add(new f(androidx.appcompat.app.f.C("广发银行", str), 6));
        arrayList.add(new f(androidx.appcompat.app.f.C("广州银行", str), 7));
        arrayList.add(new f(androidx.appcompat.app.f.C("贵州银行", str), 116));
        arrayList.add(new f(androidx.appcompat.app.f.C("赣州银行", str), 123));
        arrayList.add(new f(androidx.appcompat.app.f.C("河北银行", str), UMErrorCode.E_UM_BE_ERROR_WORK_MODE));
        arrayList.add(new f(androidx.appcompat.app.f.C("湖北银行", str), 127));
        arrayList.add(new f(androidx.appcompat.app.f.C("哈尔滨银行", str), 105));
        arrayList.add(new f(androidx.appcompat.app.f.C("汇丰银行", str), 126));
        arrayList.add(new f(androidx.appcompat.app.f.C("华融湘江银行", str), UMErrorCode.E_UM_BE_DEFLATE_FAILED));
        arrayList.add(new f(androidx.appcompat.app.f.C("杭州银行", str), 8));
        arrayList.add(new f(androidx.appcompat.app.f.C("恒丰银行", str), 9));
        arrayList.add(new f(androidx.appcompat.app.f.C("花旗银行", str), 106));
        arrayList.add(new f(androidx.appcompat.app.f.C("徽商银行", str), 11));
        arrayList.add(new f(androidx.appcompat.app.f.C("华夏银行", str), 10));
        arrayList.add(new f(androidx.appcompat.app.f.C("建设银行", str), 12));
        arrayList.add(new f(androidx.appcompat.app.f.C("江苏银行", str), 13));
        arrayList.add(new f(androidx.appcompat.app.f.C("九江银行", str), 119));
        arrayList.add(new f(androidx.appcompat.app.f.C("交通银行", str), 14));
        arrayList.add(new f(androidx.appcompat.app.f.C("江西银行", str), 129));
        arrayList.add(new f(androidx.appcompat.app.f.C("昆仑银行", str), 133));
        arrayList.add(new f(androidx.appcompat.app.f.C("兰州银行", str), 107));
        arrayList.add(new f(androidx.appcompat.app.f.C("柳州银行", str), UMErrorCode.E_UM_BE_FILE_OVERSIZE));
        arrayList.add(new f(androidx.appcompat.app.f.C("民生银行", str), 15));
        arrayList.add(new f(androidx.appcompat.app.f.C("农村信用社", str), 102));
        arrayList.add(new f(androidx.appcompat.app.f.C("南京银行", str), 16));
        arrayList.add(new f(androidx.appcompat.app.f.C("宁波银行", str), 17));
        arrayList.add(new f(androidx.appcompat.app.f.C("农业银行", str), 18));
        arrayList.add(new f(androidx.appcompat.app.f.C("平安银行", str), 19));
        arrayList.add(new f(androidx.appcompat.app.f.C("浦发银行", str), 20));
        arrayList.add(new f(androidx.appcompat.app.f.C("青岛银行", str), AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR));
        arrayList.add(new f(androidx.appcompat.app.f.C("青海银行", str), AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY));
        arrayList.add(new f(androidx.appcompat.app.f.C("齐鲁银行", str), UMErrorCode.E_UM_BE_NOT_MAINPROCESS));
        arrayList.add(new f(androidx.appcompat.app.f.C("上海银行", str), 21));
        arrayList.add(new f(androidx.appcompat.app.f.C("盛京银行", str), 115));
        arrayList.add(new f(androidx.appcompat.app.f.C("山西银行", str), UMErrorCode.E_UM_BE_RAW_OVERSIZE));
        arrayList.add(new f(androidx.appcompat.app.f.C("苏州银行", str), 130));
        arrayList.add(new f(androidx.appcompat.app.f.C("台州银行", str), 117));
        arrayList.add(new f(androidx.appcompat.app.f.C("乌鲁木齐银行", str), 131));
        arrayList.add(new f(androidx.appcompat.app.f.C("网商银行", str), PointerIconCompat.TYPE_ALIAS));
        arrayList.add(new f(androidx.appcompat.app.f.C("微众银行", str), 103));
        arrayList.add(new f(androidx.appcompat.app.f.C("温州银行", str), 118));
        arrayList.add(new f(androidx.appcompat.app.f.C("西安银行", str), 101));
        arrayList.add(new f(androidx.appcompat.app.f.C("厦门银行", str), UMErrorCode.E_UM_BE_JSON_FAILED));
        arrayList.add(new f(androidx.appcompat.app.f.C("兴业银行", str), 22));
        arrayList.add(new f(androidx.appcompat.app.f.C("邮政储蓄", str), 23));
        arrayList.add(new f(androidx.appcompat.app.f.C("众邦银行", str), 124));
        arrayList.add(new f(androidx.appcompat.app.f.C("珠海华润银行", str), 132));
        arrayList.add(new f(androidx.appcompat.app.f.C("招商银行", str), 24));
        arrayList.add(new f(androidx.appcompat.app.f.C("浙商银行", str), 25));
        arrayList.add(new f(androidx.appcompat.app.f.C("中国银行", str), 26));
        arrayList.add(new f(androidx.appcompat.app.f.C("中信银行", str), 27));
        arrayList.add(new f(androidx.appcompat.app.f.C("中原银行", str), 100));
        arrayList.add(new f(androidx.appcompat.app.f.C("郑州银行", str), UMErrorCode.E_UM_BE_CREATE_FAILED));
        arrayList.add(new f("自定义", 28));
        return arrayList;
    }

    public static void start(Context context, int i10) {
        context.startActivity(create(context, i10));
    }
    public void initContentView() {
        AccountTypeSelectActivityBinding accountTypeSelectActivityBindingInflate = AccountTypeSelectActivityBinding.inflate(getLayoutInflater());
        this.mBinding = accountTypeSelectActivityBindingInflate;
        setContentView(accountTypeSelectActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        List bankList;
        this.mType = getIntent().getIntExtra("init", 0);
        String str = getResources().getStringArray(com.cxincx.jz.R.array.account_type_name)[this.mType];
        setActionBarTitle(getString(com.cxincx.jz.R.string.account_create_title, str));
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        int i10 = this.mType;
        if (i10 == 3) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new f("支付宝", 1000));
            arrayList.add(new f("余额宝", PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW));
            arrayList.add(new f("微信钱包", PointerIconCompat.TYPE_CONTEXT_MENU));
            arrayList.add(new f("零钱通", PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW));
            arrayList.add(new f("分付", 1037));
            arrayList.add(new f("QQ钱包", PointerIconCompat.TYPE_HAND));
            arrayList.add(new f("云闪付", 1004));
            arrayList.add(new f("数字人民币", PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW));
            arrayList.add(new f("翼支付", PointerIconCompat.TYPE_ALL_SCROLL));
            arrayList.add(new f("多多钱包", 1005));
            arrayList.add(new f("余利宝", PointerIconCompat.TYPE_NO_DROP));
            arrayList.add(new f("网商贷", 1023));
            arrayList.add(new f("支付宝小荷包", PointerIconCompat.TYPE_TEXT));
            arrayList.add(new f("饿了么", 1032));
            arrayList.add(new f("蚂蚁财富", 1036));
            arrayList.add(new f("东方财富", 1035));
            arrayList.add(new f("京东金融", 1033));
            arrayList.add(new f("京东小金库", 1034));
            arrayList.add(new f("度小满", PointerIconCompat.TYPE_VERTICAL_TEXT));
            arrayList.add(new f("百度有钱花", PointerIconCompat.TYPE_GRAB));
            arrayList.add(new f("360借条", PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW));
            arrayList.add(new f("小鹅花钱", PointerIconCompat.TYPE_GRABBING));
            arrayList.add(new f("挖财", 1030));
            arrayList.add(new f("抖音", PointerIconCompat.TYPE_CELL));
            arrayList.add(new f("快手", PointerIconCompat.TYPE_CROSSHAIR));
            arrayList.add(new f("哔哩哔哩", PointerIconCompat.TYPE_ZOOM_IN));
            arrayList.add(new f("微博", PointerIconCompat.TYPE_ZOOM_OUT));
            arrayList.add(new f("唯品会", 1022));
            arrayList.add(new f("永辉", 1024));
            arrayList.add(new f("苏宁", 1025));
            arrayList.add(new f("小米", 1029));
            arrayList.add(new f("华为", 1031));
            arrayList.add(new f("中国移动", 1026));
            arrayList.add(new f("中国联通", 1027));
            arrayList.add(new f("中国电信", 1028));
            arrayList.add(new f("自定义", PointerIconCompat.TYPE_HELP));
            bankList = arrayList;
        } else if (i10 == 1) {
            bankList = getBankList(str);
        } else {
            if (i10 != 2) {
                finish();
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new f("花呗", CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION));
            arrayList2.add(new f("京东白条", 502));
            arrayList2.add(new f("美团月付", 501));
            arrayList2.add(new f("抖音月付", 503));
            arrayList2.addAll(getBankList("信用卡"));
            bankList = arrayList2;
        }
        Adapter adapter = new Adapter(getActivity(), bankList);
        this.mAdapter = adapter;
        adapter.setOnItemClickListener(new e(this));
        this.mBinding.rvList.setAdapter(this.mAdapter);
        this.mList = new ArrayList(bankList);
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.common_action_menu_search_view, menu);
        SearchView searchView = (SearchView) menu.findItem(com.cxincx.jz.R.id.action_search).getActionView();
        this.mSearchView = searchView;
        searchView.setMaxWidth(f1.b.m());
        this.mSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.cxincx.jz.account.AccountBankSelectActivity.1
            public boolean onQueryTextChange(String str) {
                if (TextUtils.isEmpty(str)) {
                    AccountBankSelectActivity.this.mAdapter.updateData(new ArrayList(AccountBankSelectActivity.this.mList));
                    return true;
                }
                String strTrim = str.trim();
                ArrayList arrayList = new ArrayList();
                for (f fVar : AccountBankSelectActivity.this.mList) {
                    if (fVar.f1150a.contains(strTrim) || "自定义".equals(fVar.f1150a)) {
                        arrayList.add(fVar);
                    }
                }
                AccountBankSelectActivity.this.mAdapter.updateData(arrayList);
                return true;
            }
            public boolean onQueryTextSubmit(String str) {
                return false;
            }
        });
        return super.onCreateOptionsMenu(menu);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventAccountCreate(z2.e eVar) {
        finish();
    }
}
