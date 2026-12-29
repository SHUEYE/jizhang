package com.cxincx.jz.core.db;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.PointerIconCompat;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.databinding.DetailCreateHandlingFeeLayoutBinding;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.ConfigEntity;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.ShopEntity_;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.entity.TagEntity_;
import com.cxincx.jz.entity.TagGroupEntity;
import com.cxincx.jz.entity.TemplateEntity;
import com.cxincx.jz.entity.TemplateEntity_;
import com.cxincx.jz.setting.cycle.vm.CycleDetailModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.yalantis.ucrop.view.CropImageView;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToOne;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.z;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static LinkedHashMap f303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile String f304b;
    public static volatile String c;

    public static void a(Context context, double d, DetailCreateHandlingFeeLayoutBinding detailCreateHandlingFeeLayoutBinding) {
        double dI = i(d, detailCreateHandlingFeeLayoutBinding);
        String strI = com.cxincx.jz.utils.b.i(d);
        if (detailCreateHandlingFeeLayoutBinding.tab.getSelectedTabPosition() == 0) {
            String strI2 = com.cxincx.jz.utils.b.i(dI);
            detailCreateHandlingFeeLayoutBinding.rbHandlingFee1.setText(context.getString(com.cxincx.jz.R.string.detail_create_handling_fee_rb, com.cxincx.jz.utils.b.i(dI + d), strI, strI2));
            detailCreateHandlingFeeLayoutBinding.rbHandlingFee2.setText(context.getString(com.cxincx.jz.R.string.detail_create_handling_fee_rb, strI, com.cxincx.jz.utils.b.i(d - dI), strI2));
        } else {
            String strI3 = com.cxincx.jz.utils.b.i(dI);
            detailCreateHandlingFeeLayoutBinding.rbHandlingFee1.setText(context.getString(com.cxincx.jz.R.string.detail_create_handling_fee_rb2, com.cxincx.jz.utils.b.i(d - dI), strI, strI3));
            detailCreateHandlingFeeLayoutBinding.rbHandlingFee2.setText(context.getString(com.cxincx.jz.R.string.detail_create_handling_fee_rb2, strI, com.cxincx.jz.utils.b.i(d + dI), strI3));
        }
    }

    public static final void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: e6.g */
    /* JADX WARN: Multi-variable type inference failed */
    public static AnimatorSet c(e6.g gVar, float f3, float f7, float f10) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(gVar, e6.d.f6222a, e6.c.f6220b, new e6.f(f3, f7, f10));
        e6.f revealInfo = gVar.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) gVar, (int) f3, (int) f7, revealInfo.c, f10);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }

    public static boolean e(CharSequence charSequence, String str) {
        int length;
        if (charSequence == str) {
            return true;
        }
        if (str != null && (length = charSequence.length()) == str.length()) {
            if (charSequence instanceof String) {
                return charSequence.equals(str);
            }
            for (int i10 = 0; i10 < length; i10++) {
                if (charSequence.charAt(i10) == str.charAt(i10)) {
                }
            }
            return true;
        }
        return false;
    }

    public static void g(ConfigEntity configEntity) {
        if (configEntity.currency < 0) {
            w.E("fix260 none");
            return;
        }
        synchronized (a.class) {
            try {
                ConfigEntity configEntity2 = (ConfigEntity) h.n(ConfigEntity.class).d(1L);
                if (configEntity2 != null && configEntity2.currency >= 0) {
                    int i10 = configEntity.currency;
                    ArrayList<DetailEntity> arrayListG = h.n(DetailEntity.class).g();
                    if (k0.a.C(arrayListG)) {
                        for (DetailEntity detailEntity : arrayListG) {
                            detailEntity.baseCurrency = i10;
                            detailEntity.baseCurrencyAmount = detailEntity.amount;
                        }
                        h.n(DetailEntity.class).k(arrayListG);
                    }
                    ArrayList<AccountBookEntity> arrayListG2 = h.n(AccountBookEntity.class).g();
                    Iterator it = arrayListG2.iterator();
                    while (it.hasNext()) {
                        ((AccountBookEntity) it.next()).currency = configEntity.currency;
                    }
                    h.n(AccountBookEntity.class).k(arrayListG2);
                    w.E("fix260 currency");
                    HashMap map = new HashMap();
                    ArrayList<MemberEntity> arrayListG3 = h.n(MemberEntity.class).g();
                    if (k0.a.C(arrayListG3)) {
                        Iterator it2 = arrayListG3.iterator();
                        while (it2.hasNext()) {
                            ((MemberEntity) it2.next()).bookId = 1L;
                        }
                        h.n(MemberEntity.class).k(arrayListG3);
                        for (AccountBookEntity accountBookEntity : arrayListG2) {
                            if (accountBookEntity.id != 1) {
                                HashMap map2 = new HashMap();
                                for (MemberEntity memberEntity : arrayListG3) {
                                    MemberEntity memberEntityClone = memberEntity.clone();
                                    memberEntityClone.bookId = accountBookEntity.id;
                                    h.n(MemberEntity.class).j(memberEntityClone);
                                    map2.put(Long.valueOf(memberEntity.id), memberEntityClone);
                                }
                                map.put(Long.valueOf(accountBookEntity.id), map2);
                            }
                        }
                        w.E("fix260 member");
                    }
                    HashMap map3 = new HashMap();
                    QueryBuilder queryBuilderL = h.n(ShopEntity.class).l();
                    queryBuilderL.equal(ShopEntity_.bookId, 0L);
                    Query queryD = queryBuilderL.build();
                    List<ShopEntity> listR = queryD.find();
                    queryD.close();
                    if (k0.a.C(listR)) {
                        Iterator it3 = listR.iterator();
                        while (it3.hasNext()) {
                            ((ShopEntity) it3.next()).bookId = 1L;
                        }
                        h.n(ShopEntity.class).k(listR);
                        for (AccountBookEntity accountBookEntity2 : arrayListG2) {
                            if (accountBookEntity2.id != 1) {
                                HashMap map4 = new HashMap();
                                for (ShopEntity shopEntity : listR) {
                                    ShopEntity shopEntityClone = shopEntity.clone();
                                    shopEntityClone.bookId = accountBookEntity2.id;
                                    h.n(ShopEntity.class).j(shopEntityClone);
                                    map4.put(Long.valueOf(shopEntity.id), shopEntityClone);
                                }
                                map3.put(Long.valueOf(accountBookEntity2.id), map4);
                            }
                        }
                        w.E("fix260 shop");
                    }
                    for (AccountBookEntity accountBookEntity3 : arrayListG2) {
                        TagGroupEntity tagGroupEntity = new TagGroupEntity();
                        tagGroupEntity.bookId = accountBookEntity3.id;
                        tagGroupEntity.name = "默认分组";
                        h.n(TagGroupEntity.class).j(tagGroupEntity);
                        QueryBuilder queryBuilderL2 = h.n(TagEntity.class).l();
                        queryBuilderL2.equal(TagEntity_.bookId, accountBookEntity3.id);
                        Query queryD2 = queryBuilderL2.build();
                        List listR2 = queryD2.find();
                        queryD2.close();
                        if (k0.a.C(listR2)) {
                            Iterator it4 = listR2.iterator();
                            while (it4.hasNext()) {
                                ((TagEntity) it4.next()).group.setTarget(tagGroupEntity);
                            }
                            h.n(TagEntity.class).k(listR2);
                        }
                    }
                    w.E("fix260 tag");
                    h(map, map3);
                    configEntity.currency = -1;
                    h.n(ConfigEntity.class).j(configEntity);
                    w.E("fix260 finish");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void h(HashMap map, HashMap map2) {
        HashMap map3;
        ShopEntity shopEntity;
        HashMap map4;
        ShopEntity shopEntity2;
        HashMap map5;
        ShopEntity shopEntity3;
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        long j3 = 1;
        queryBuilderL.notEqual(DetailEntity_.accountBookId, 1L);
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            for (DetailEntity detailEntity : listR) {
                long targetId = detailEntity.accountBook.getTargetId();
                ArrayList arrayList = new ArrayList();
                for (MemberEntity memberEntity : detailEntity.members) {
                    HashMap map6 = (HashMap) map.get(Long.valueOf(targetId));
                    if (map6 != null) {
                        memberEntity = (MemberEntity) map6.get(Long.valueOf(memberEntity.id));
                    }
                    if (memberEntity != null) {
                        arrayList.add(memberEntity);
                    }
                }
                if (k0.a.C(arrayList)) {
                    detailEntity.members.clear();
                    detailEntity.members.addAll(arrayList);
                }
                ToOne<ShopEntity> toOne = detailEntity.shop;
                if (toOne != null && toOne.getTarget() != null && detailEntity.shop.getTarget().bookId != targetId && (map5 = (HashMap) map2.get(Long.valueOf(targetId))) != null && (shopEntity3 = (ShopEntity) map5.get(Long.valueOf(detailEntity.shop.getTarget().id))) != null) {
                    detailEntity.shop.setTarget(shopEntity3);
                }
            }
            h.n(DetailEntity.class).k(listR);
            w.E("fix260 detail");
        }
        QueryBuilder queryBuilderL2 = h.n(TemplateEntity.class).l();
        queryBuilderL2.notEqual(TemplateEntity_.bookId, 1L);
        Query queryD2 = queryBuilderL2.build();
        List<TemplateEntity> listR2 = queryD2.find();
        queryD2.close();
        if (k0.a.C(listR2)) {
            for (TemplateEntity templateEntity : listR2) {
                ArrayList arrayList2 = new ArrayList();
                for (MemberEntity memberEntity2 : templateEntity.members) {
                    HashMap map7 = (HashMap) map.get(Long.valueOf(templateEntity.bookId));
                    if (map7 != null) {
                        memberEntity2 = (MemberEntity) map7.get(Long.valueOf(memberEntity2.id));
                    }
                    if (memberEntity2 != null) {
                        arrayList2.add(memberEntity2);
                    }
                }
                if (k0.a.C(arrayList2)) {
                    templateEntity.members.clear();
                    templateEntity.members.addAll(arrayList2);
                }
                ToOne<ShopEntity> toOne2 = templateEntity.shop;
                if (toOne2 != null && toOne2.getTarget() != null) {
                    long j4 = templateEntity.shop.getTarget().bookId;
                    long j9 = templateEntity.bookId;
                    if (j4 != j9 && (map4 = (HashMap) map2.get(Long.valueOf(j9))) != null && (shopEntity2 = (ShopEntity) map4.get(Long.valueOf(templateEntity.shop.getTarget().id))) != null) {
                        templateEntity.shop.setTarget(shopEntity2);
                    }
                }
            }
            h.n(TemplateEntity.class).k(listR2);
            w.E("fix260 template");
        }
        ArrayList<CycleEntity> arrayListG = h.n(CycleEntity.class).g();
        if (k0.a.C(arrayListG)) {
            for (CycleEntity cycleEntity : arrayListG) {
                cycleEntity.j();
                DetailEntity detailEntity2 = cycleEntity.detailEntity;
                if (detailEntity2 != null) {
                    long targetId2 = detailEntity2.accountBook.getTargetId();
                    if (targetId2 != j3) {
                        ArrayList arrayList3 = new ArrayList();
                        for (MemberEntity memberEntity3 : detailEntity2.members) {
                            HashMap map8 = (HashMap) map.get(Long.valueOf(targetId2));
                            if (map8 != null) {
                                memberEntity3 = (MemberEntity) map8.get(Long.valueOf(memberEntity3.id));
                            }
                            if (memberEntity3 != null) {
                                arrayList3.add(memberEntity3);
                            }
                        }
                        if (k0.a.C(arrayList3)) {
                            detailEntity2.members.clear();
                            detailEntity2.members.addAll(arrayList3);
                        }
                        ToOne<ShopEntity> toOne3 = detailEntity2.shop;
                        if (toOne3 != null && toOne3.getTarget() != null && detailEntity2.shop.getTarget().bookId != targetId2 && (map3 = (HashMap) map2.get(Long.valueOf(targetId2))) != null && (shopEntity = (ShopEntity) map3.get(Long.valueOf(detailEntity2.shop.getTarget().id))) != null) {
                            detailEntity2.shop.setTarget(shopEntity);
                        }
                        CycleDetailModel cycleDetailModel = new CycleDetailModel();
                        CycleDetailModel cycleDetailModel2 = cycleEntity.cycleDetailModel;
                        cycleDetailModel.k(detailEntity2, cycleDetailModel2.f2207n, cycleDetailModel2.f2208o, cycleDetailModel2.f2211r);
                        cycleEntity.data = com.cxincx.jz.utils.a.f(cycleDetailModel);
                    }
                }
                h.n(CycleEntity.class).k(arrayListG);
                j7.c.a("fix260 cycle");
                j3 = 1;
            }
        }
    }

    public static double i(double d, DetailCreateHandlingFeeLayoutBinding detailCreateHandlingFeeLayoutBinding) {
        String string = detailCreateHandlingFeeLayoutBinding.edt.getText().toString();
        if (detailCreateHandlingFeeLayoutBinding.rgType.getCheckedButtonId() != com.cxincx.jz.R.id.rb_percent) {
            return com.cxincx.jz.core.util.d.B(string);
        }
        if (TextUtils.isEmpty(string)) {
            return 0.0d;
        }
        return com.cxincx.jz.core.util.d.A((com.cxincx.jz.core.util.d.C(string) / 100.0d) * d);
    }

    public static LinkedHashMap j(String str, boolean z4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if ("通用".equals(str)) {
            linkedHashMap.put("现金", Integer.valueOf(com.cxincx.jz.R.drawable.ic_account_cash));
            linkedHashMap.put("储蓄卡", Integer.valueOf(com.cxincx.jz.R.drawable.ic_account_card));
            linkedHashMap.put("信用卡", Integer.valueOf(com.cxincx.jz.R.drawable.ic_account_card2));
            linkedHashMap.put("储值卡", Integer.valueOf(com.cxincx.jz.R.drawable.ic_account_card3));
            linkedHashMap.put("网络账户", Integer.valueOf(com.cxincx.jz.R.drawable.ic_account_net));
            linkedHashMap.put("投资账户", Integer.valueOf(com.cxincx.jz.R.drawable.ic_account_card4));
            linkedHashMap.put("虚拟账户", Integer.valueOf(com.cxincx.jz.R.drawable.ic_account_cloud));
            linkedHashMap.put("债务", Integer.valueOf(com.cxincx.jz.R.drawable.ic_account_borrow));
            linkedHashMap.put("公积金", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_gjj));
            linkedHashMap.put("医保", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_ylbz));
            linkedHashMap.put("加油", Integer.valueOf(com.cxincx.jz.R.drawable.ic_account_jiayou));
            linkedHashMap.put("充电", Integer.valueOf(com.cxincx.jz.R.drawable.ic_account_chongdian));
            linkedHashMap.put("NFC", Integer.valueOf(com.cxincx.jz.R.drawable.ic_account_car));
            if (!z4) {
                linkedHashMap.put("交通联合", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_jtlh));
                linkedHashMap.put("中国石油", Integer.valueOf(com.cxincx.jz.R.drawable.bank_shiyou));
                linkedHashMap.put("中国石化", Integer.valueOf(com.cxincx.jz.R.drawable.ic_zgsh));
                return linkedHashMap;
            }
        } else {
            if ("互联网".equals(str)) {
                linkedHashMap.put("支付宝", Integer.valueOf(com.cxincx.jz.R.drawable.ic_account_alipay));
                linkedHashMap.put("余额宝", Integer.valueOf(com.cxincx.jz.R.drawable.ic_yeb));
                linkedHashMap.put("花呗", Integer.valueOf(com.cxincx.jz.R.drawable.bank_hb));
                linkedHashMap.put("借呗", Integer.valueOf(com.cxincx.jz.R.drawable.bank_jiebei));
                linkedHashMap.put("小荷包", Integer.valueOf(com.cxincx.jz.R.drawable.bank_zfbhb));
                linkedHashMap.put("余利宝", Integer.valueOf(com.cxincx.jz.R.drawable.bank_ylb));
                linkedHashMap.put("蚂蚁财富", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_mycf));
                linkedHashMap.put("网商贷", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_wsd));
                linkedHashMap.put("微信钱包", Integer.valueOf(com.cxincx.jz.R.drawable.ic_wx));
                linkedHashMap.put("零钱通", Integer.valueOf(com.cxincx.jz.R.drawable.ic_lqt));
                linkedHashMap.put("理财通", Integer.valueOf(com.cxincx.jz.R.drawable.ic_lct));
                linkedHashMap.put("微粒贷", Integer.valueOf(com.cxincx.jz.R.drawable.ic_wld));
                linkedHashMap.put("分付", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_ff));
                linkedHashMap.put("小鹅花钱", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_xshq));
                linkedHashMap.put("云闪付", Integer.valueOf(com.cxincx.jz.R.drawable.ic_ysf));
                linkedHashMap.put("京东金融", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_jdjr));
                linkedHashMap.put("京东小金库", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_jdxjk));
                linkedHashMap.put("数字人民币", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_szrmb));
                linkedHashMap.put("翼支付", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_yzf));
                linkedHashMap.put("拼多多", Integer.valueOf(com.cxincx.jz.R.drawable.ic_pdd));
                linkedHashMap.put("QQ钱包", Integer.valueOf(com.cxincx.jz.R.drawable.ic_qq));
                linkedHashMap.put("美团月付", Integer.valueOf(com.cxincx.jz.R.drawable.bank_mt));
                linkedHashMap.put("京东白条", Integer.valueOf(com.cxincx.jz.R.drawable.bank_jd));
                linkedHashMap.put("饿了么", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_elm));
                linkedHashMap.put("度小满", Integer.valueOf(com.cxincx.jz.R.drawable.bank_dxm));
                linkedHashMap.put("百度有钱花", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_baiduyqh));
                linkedHashMap.put("Dou分期", Integer.valueOf(com.cxincx.jz.R.drawable.ic_doufq));
                linkedHashMap.put("360借条", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_360));
                linkedHashMap.put("挖财", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_wacai));
                linkedHashMap.put("东方财富", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_dfcf));
                linkedHashMap.put("抖音", Integer.valueOf(com.cxincx.jz.R.drawable.bank_dy));
                linkedHashMap.put("快手", Integer.valueOf(com.cxincx.jz.R.drawable.bank_ks));
                linkedHashMap.put("哔哩哔哩", Integer.valueOf(com.cxincx.jz.R.drawable.bank_bili));
                linkedHashMap.put("微博", Integer.valueOf(com.cxincx.jz.R.drawable.bank_wb));
                linkedHashMap.put("唯品会", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_wph));
                linkedHashMap.put("永辉", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_youhui));
                linkedHashMap.put("苏宁", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_shuning));
                linkedHashMap.put("小米", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_xiaomi));
                linkedHashMap.put("华为", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_huawei));
                linkedHashMap.put("中国移动", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_yidong));
                linkedHashMap.put("中国联通", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_liantong));
                linkedHashMap.put("中国电信", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_dianxing));
                return linkedHashMap;
            }
            if ("银行".equals(str)) {
                linkedHashMap.put("包商银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_71));
                linkedHashMap.put("北京银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_35));
                linkedHashMap.put("百信银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_bxyh));
                linkedHashMap.put("重庆银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_chongqing));
                linkedHashMap.put("长沙银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_38));
                linkedHashMap.put("成都银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_42));
                linkedHashMap.put("达州银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_dazhou));
                linkedHashMap.put("工商银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_gs));
                linkedHashMap.put("甘肃银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_gansu));
                linkedHashMap.put("光大银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_gd));
                linkedHashMap.put("广发银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_8));
                linkedHashMap.put("广州银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_39));
                linkedHashMap.put("贵州银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_guizhou));
                linkedHashMap.put("赣州银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_ganzhou));
                linkedHashMap.put("河北银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_hebei));
                linkedHashMap.put("湖北银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_hubei));
                linkedHashMap.put("哈尔滨银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_haerbin));
                linkedHashMap.put("汇丰银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_huifeng));
                linkedHashMap.put("华融湘江银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_hrjx));
                linkedHashMap.put("杭州银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_19));
                linkedHashMap.put("恒丰银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_112));
                linkedHashMap.put("花旗银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_huaqi));
                linkedHashMap.put("徽商银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_44));
                linkedHashMap.put("华夏银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_17));
                linkedHashMap.put("建设银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_4));
                linkedHashMap.put("江苏银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_43));
                linkedHashMap.put("九江银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_jiujiang));
                linkedHashMap.put("交通银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_jt));
                linkedHashMap.put("江西银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_jiangxi));
                linkedHashMap.put("昆仑银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_klyh));
                linkedHashMap.put("兰州银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_lanzhou));
                linkedHashMap.put("柳州银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_lzyh));
                linkedHashMap.put("民生银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_9));
                linkedHashMap.put("农村信用社", Integer.valueOf(com.cxincx.jz.R.drawable.bank_ncxys));
                linkedHashMap.put("南京银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_62));
                linkedHashMap.put("宁波银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_18));
                linkedHashMap.put("农业银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_5));
                linkedHashMap.put("平安银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_15));
                linkedHashMap.put("浦发银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_14));
                linkedHashMap.put("青岛银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_qingdao));
                linkedHashMap.put("青海银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_qinghai));
                linkedHashMap.put("齐鲁银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_qilu));
                linkedHashMap.put("上海银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_24));
                linkedHashMap.put("盛京银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_sjyh));
                linkedHashMap.put("山西银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_sxyh));
                linkedHashMap.put("苏州银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_szyh));
                linkedHashMap.put("台州银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_taizhou));
                linkedHashMap.put("乌鲁木齐银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_wlmq));
                linkedHashMap.put("网商银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_wanshang));
                linkedHashMap.put("微众银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_weizhong));
                linkedHashMap.put("温州银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_wenzhou));
                linkedHashMap.put("西安银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_xa));
                linkedHashMap.put("厦门银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_xiamen));
                linkedHashMap.put("兴业银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_16));
                linkedHashMap.put("邮政储蓄", Integer.valueOf(com.cxincx.jz.R.drawable.bank_11));
                linkedHashMap.put("众邦银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_zbyh));
                linkedHashMap.put("珠海华润银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_zhhr));
                linkedHashMap.put("招商银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_3));
                linkedHashMap.put("浙商银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_111));
                linkedHashMap.put("中国银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_1));
                linkedHashMap.put("中信银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_12));
                linkedHashMap.put("中原银行", Integer.valueOf(com.cxincx.jz.R.drawable.bank_zy));
                linkedHashMap.put("郑州银行", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_zhengzhou));
                linkedHashMap.put("万事达卡", Integer.valueOf(com.cxincx.jz.R.drawable.bank_wsd));
                linkedHashMap.put("美国运通", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_yuntong));
                linkedHashMap.put("VISA", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_visa));
                linkedHashMap.put("JCB", Integer.valueOf(com.cxincx.jz.R.drawable.ic_bank_jcb));
            }
        }
        return linkedHashMap;
    }

    public static int k(int i10, int i11) {
        switch (i11) {
            case 0:
                if (i10 == 0) {
                    return com.cxincx.jz.R.drawable.ic_account_cash;
                }
                return i10 == 7 ? com.cxincx.jz.R.drawable.ic_account_borrow : com.cxincx.jz.R.drawable.bank_71;
            case 1:
                return com.cxincx.jz.R.drawable.bank_35;
            case 2:
                return com.cxincx.jz.R.drawable.bank_38;
            case 3:
                return com.cxincx.jz.R.drawable.bank_42;
            case 4:
                return com.cxincx.jz.R.drawable.bank_gs;
            case 5:
                return com.cxincx.jz.R.drawable.bank_gd;
            case 6:
                return com.cxincx.jz.R.drawable.bank_8;
            case 7:
                return com.cxincx.jz.R.drawable.bank_39;
            case 8:
                return com.cxincx.jz.R.drawable.bank_19;
            case 9:
                return com.cxincx.jz.R.drawable.bank_112;
            case 10:
                return com.cxincx.jz.R.drawable.bank_17;
            case 11:
                return com.cxincx.jz.R.drawable.bank_44;
            case 12:
                return com.cxincx.jz.R.drawable.bank_4;
            case 13:
                return com.cxincx.jz.R.drawable.bank_43;
            case 14:
                return com.cxincx.jz.R.drawable.bank_jt;
            case 15:
                return com.cxincx.jz.R.drawable.bank_9;
            case 16:
                return com.cxincx.jz.R.drawable.bank_62;
            case 17:
                return com.cxincx.jz.R.drawable.bank_18;
            case 18:
                return com.cxincx.jz.R.drawable.bank_5;
            case 19:
                return com.cxincx.jz.R.drawable.bank_15;
            case 20:
                return com.cxincx.jz.R.drawable.bank_14;
            case 21:
                return com.cxincx.jz.R.drawable.bank_24;
            case 22:
                return com.cxincx.jz.R.drawable.bank_16;
            case 23:
                return com.cxincx.jz.R.drawable.bank_11;
            case 24:
                return com.cxincx.jz.R.drawable.bank_3;
            case 25:
                return com.cxincx.jz.R.drawable.bank_111;
            case 26:
                return com.cxincx.jz.R.drawable.bank_1;
            case 27:
                return com.cxincx.jz.R.drawable.bank_12;
            default:
                switch (i11) {
                    case 100:
                        return com.cxincx.jz.R.drawable.bank_zy;
                    case 101:
                        return com.cxincx.jz.R.drawable.bank_xa;
                    case 102:
                        return com.cxincx.jz.R.drawable.bank_ncxys;
                    case 103:
                        return com.cxincx.jz.R.drawable.ic_bank_weizhong;
                    case 104:
                        return com.cxincx.jz.R.drawable.ic_bank_gansu;
                    case 105:
                        return com.cxincx.jz.R.drawable.ic_bank_haerbin;
                    case 106:
                        return com.cxincx.jz.R.drawable.ic_bank_huaqi;
                    case 107:
                        return com.cxincx.jz.R.drawable.ic_bank_lanzhou;
                    case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR /* 108 */:
                        return com.cxincx.jz.R.drawable.ic_bank_qingdao;
                    case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY /* 109 */:
                        return com.cxincx.jz.R.drawable.ic_bank_qinghai;
                    case UMErrorCode.E_UM_BE_JSON_FAILED /* 110 */:
                        return com.cxincx.jz.R.drawable.ic_bank_xiamen;
                    case UMErrorCode.E_UM_BE_CREATE_FAILED /* 111 */:
                        return com.cxincx.jz.R.drawable.ic_bank_zhengzhou;
                    case UMErrorCode.E_UM_BE_DEFLATE_FAILED /* 112 */:
                        return com.cxincx.jz.R.drawable.bank_hrjx;
                    case UMErrorCode.E_UM_BE_RAW_OVERSIZE /* 113 */:
                        return com.cxincx.jz.R.drawable.bank_sxyh;
                    case UMErrorCode.E_UM_BE_FILE_OVERSIZE /* 114 */:
                        return com.cxincx.jz.R.drawable.bank_lzyh;
                    case 115:
                        return com.cxincx.jz.R.drawable.bank_sjyh;
                    case 116:
                        return com.cxincx.jz.R.drawable.ic_bank_guizhou;
                    case 117:
                        return com.cxincx.jz.R.drawable.ic_bank_taizhou;
                    case 118:
                        return com.cxincx.jz.R.drawable.ic_bank_wenzhou;
                    case 119:
                        return com.cxincx.jz.R.drawable.ic_bank_jiujiang;
                    case UMErrorCode.E_UM_BE_NOT_MAINPROCESS /* 120 */:
                        return com.cxincx.jz.R.drawable.ic_bank_qilu;
                    case UMErrorCode.E_UM_BE_EMPTY_URL_PATH /* 121 */:
                        return com.cxincx.jz.R.drawable.ic_bank_bxyh;
                    case UMErrorCode.E_UM_BE_ERROR_WORK_MODE /* 122 */:
                        return com.cxincx.jz.R.drawable.ic_bank_hebei;
                    case 123:
                        return com.cxincx.jz.R.drawable.ic_bank_ganzhou;
                    case 124:
                        return com.cxincx.jz.R.drawable.ic_bank_zbyh;
                    case 125:
                        return com.cxincx.jz.R.drawable.ic_bank_chongqing;
                    case 126:
                        return com.cxincx.jz.R.drawable.ic_bank_huifeng;
                    case 127:
                        return com.cxincx.jz.R.drawable.ic_bank_hubei;
                    case 128:
                        return com.cxincx.jz.R.drawable.ic_bank_dazhou;
                    case 129:
                        return com.cxincx.jz.R.drawable.ic_bank_jiangxi;
                    case 130:
                        return com.cxincx.jz.R.drawable.ic_bank_szyh;
                    case 131:
                        return com.cxincx.jz.R.drawable.ic_bank_wlmq;
                    case 132:
                        return com.cxincx.jz.R.drawable.ic_bank_zhhr;
                    case 133:
                        return com.cxincx.jz.R.drawable.ic_bank_klyh;
                    default:
                        switch (i11) {
                            case CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION /* 500 */:
                                return com.cxincx.jz.R.drawable.bank_hb;
                            case 501 /* 501 */:
                                return com.cxincx.jz.R.drawable.bank_mt;
                            case 502 /* 502 */:
                                return com.cxincx.jz.R.drawable.bank_jd;
                            case 503 /* 503 */:
                                return com.cxincx.jz.R.drawable.ic_doufq;
                            default:
                                switch (i11) {
                                    case 1000:
                                        return com.cxincx.jz.R.drawable.ic_account_alipay;
                                    case PointerIconCompat.TYPE_CONTEXT_MENU /* 1001 */:
                                        return com.cxincx.jz.R.drawable.ic_wx;
                                    case PointerIconCompat.TYPE_HAND /* 1002 */:
                                        return com.cxincx.jz.R.drawable.ic_qq;
                                    case PointerIconCompat.TYPE_HELP /* 1003 */:
                                        return com.cxincx.jz.R.drawable.ic_account_net;
                                    case 1004:
                                        return com.cxincx.jz.R.drawable.ic_ysf;
                                    case 1005:
                                        return com.cxincx.jz.R.drawable.ic_pdd;
                                    case PointerIconCompat.TYPE_CELL /* 1006 */:
                                        return com.cxincx.jz.R.drawable.bank_dy;
                                    case PointerIconCompat.TYPE_CROSSHAIR /* 1007 */:
                                        return com.cxincx.jz.R.drawable.bank_ks;
                                    case PointerIconCompat.TYPE_TEXT /* 1008 */:
                                        return com.cxincx.jz.R.drawable.bank_zfbhb;
                                    case PointerIconCompat.TYPE_VERTICAL_TEXT /* 1009 */:
                                        return com.cxincx.jz.R.drawable.bank_dxm;
                                    case PointerIconCompat.TYPE_ALIAS /* 1010 */:
                                        return com.cxincx.jz.R.drawable.bank_wanshang;
                                    case PointerIconCompat.TYPE_COPY /* 1011 */:
                                        return com.cxincx.jz.R.drawable.bank_jiebei;
                                    case PointerIconCompat.TYPE_NO_DROP /* 1012 */:
                                        return com.cxincx.jz.R.drawable.bank_ylb;
                                    case PointerIconCompat.TYPE_ALL_SCROLL /* 1013 */:
                                        return com.cxincx.jz.R.drawable.ic_bank_yzf;
                                    case PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW /* 1014 */:
                                        return com.cxincx.jz.R.drawable.ic_bank_360;
                                    case PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW /* 1015 */:
                                        return com.cxincx.jz.R.drawable.ic_yeb;
                                    case PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW /* 1016 */:
                                        return com.cxincx.jz.R.drawable.ic_lqt;
                                    case PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW /* 1017 */:
                                        return com.cxincx.jz.R.drawable.ic_bank_szrmb;
                                    case PointerIconCompat.TYPE_ZOOM_IN /* 1018 */:
                                        return com.cxincx.jz.R.drawable.bank_bili;
                                    case PointerIconCompat.TYPE_ZOOM_OUT /* 1019 */:
                                        return com.cxincx.jz.R.drawable.bank_wb;
                                    case PointerIconCompat.TYPE_GRAB /* 1020 */:
                                        return com.cxincx.jz.R.drawable.ic_bank_baiduyqh;
                                    case PointerIconCompat.TYPE_GRABBING /* 1021 */:
                                        return com.cxincx.jz.R.drawable.ic_bank_xshq;
                                    case 1022:
                                        return com.cxincx.jz.R.drawable.ic_bank_wph;
                                    case 1023:
                                        return com.cxincx.jz.R.drawable.ic_bank_wsd;
                                    case 1024:
                                        return com.cxincx.jz.R.drawable.ic_bank_youhui;
                                    case 1025:
                                        return com.cxincx.jz.R.drawable.ic_bank_shuning;
                                    case 1026:
                                        return com.cxincx.jz.R.drawable.ic_bank_yidong;
                                    case 1027:
                                        return com.cxincx.jz.R.drawable.ic_bank_liantong;
                                    case 1028:
                                        return com.cxincx.jz.R.drawable.ic_bank_dianxing;
                                    case 1029:
                                        return com.cxincx.jz.R.drawable.ic_bank_xiaomi;
                                    case 1030:
                                        return com.cxincx.jz.R.drawable.ic_bank_wacai;
                                    case 1031:
                                        return com.cxincx.jz.R.drawable.ic_bank_huawei;
                                    case 1032:
                                        return com.cxincx.jz.R.drawable.ic_bank_elm;
                                    case 1033:
                                        return com.cxincx.jz.R.drawable.ic_bank_jdjr;
                                    case 1034:
                                        return com.cxincx.jz.R.drawable.ic_bank_jdxjk;
                                    case 1035:
                                        return com.cxincx.jz.R.drawable.ic_bank_dfcf;
                                    case 1036:
                                        return com.cxincx.jz.R.drawable.ic_bank_mycf;
                                    case 1037:
                                        return com.cxincx.jz.R.drawable.ic_bank_ff;
                                    default:
                                        if (i10 == 0) {
                                            return com.cxincx.jz.R.drawable.ic_account_cash;
                                        }
                                        if (i10 == 3) {
                                            return com.cxincx.jz.R.drawable.ic_account_net;
                                        }
                                        if (i10 == 2) {
                                            return com.cxincx.jz.R.drawable.ic_account_card2;
                                        }
                                        if (i10 == 1) {
                                            return com.cxincx.jz.R.drawable.ic_account_card;
                                        }
                                        if (i10 == 4) {
                                            return com.cxincx.jz.R.drawable.ic_account_card4;
                                        }
                                        if (i10 == 7) {
                                            return com.cxincx.jz.R.drawable.ic_account_borrow;
                                        }
                                        if (i10 == 5) {
                                            return com.cxincx.jz.R.drawable.ic_account_card3;
                                        }
                                        return i10 == 6 ? com.cxincx.jz.R.drawable.ic_account_cloud : com.cxincx.jz.R.drawable.ic_account_custom;
                                }
                        }
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0069  */
    public static void l(AccountEntity accountEntity, ImageView imageView) {
        int iK;
        String str = accountEntity.icon;
        if (str != null && (str.endsWith(".jpg") || str.endsWith(".png"))) {
            com.cxincx.jz.utils.b.o(accountEntity.icon, imageView, com.cxincx.jz.core.state.d.f9448e0);
            return;
        }
        com.bumptech.glide.Glide.with(BaseApplication.f1092a).clear(imageView);
        if (TextUtils.isEmpty(accountEntity.icon)) {
            iK = k(accountEntity.type, accountEntity.iconRes);
        } else {
            if (f303a == null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                f303a = linkedHashMap;
                linkedHashMap.putAll(j("通用", false));
                f303a.putAll(j("互联网", false));
                f303a.putAll(j("银行", false));
            }
            Integer num = (Integer) f303a.get(accountEntity.icon);
            if (num != null) {
                iK = num.intValue();
            } else {
                iK = k(accountEntity.type, accountEntity.iconRes);
            }
        }
        imageView.setImageResource(iK);
    }

    public static String p(FileInputStream fileInputStream) {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, "UTF-8"));
            while (true) {
                int i10 = bufferedReader.read(cArr);
                if (i10 == -1) {
                    b(fileInputStream);
                    return stringWriter.toString();
                }
                stringWriter.write(cArr, 0, i10);
            }
        } catch (Throwable th) {
            b(fileInputStream);
            throw new RuntimeException(th);
        }
    }

    public static void q(Set set, n8.a aVar) {
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                n8.a aVar2 = (n8.a) it.next();
                if (aVar2.equals(aVar)) {
                    set.remove(aVar2);
                } else if (aVar2 instanceof n8.e) {
                    n8.a aVarA = aVar2;
                    while (aVarA instanceof n8.e) {
                        aVarA = ((n8.e) aVarA).a();
                    }
                    if (aVarA == null || aVarA.equals(aVar)) {
                        set.remove(aVar2);
                    }
                }
            }
        }
    }

    public static void r(Context context, double d, double d7, boolean z4, com.cxincx.jz.detail.widget.k kVar) {
        String strI = com.cxincx.jz.utils.b.i(d);
        boolean[] zArr = {false};
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        DetailCreateHandlingFeeLayoutBinding detailCreateHandlingFeeLayoutBindingInflate = DetailCreateHandlingFeeLayoutBinding.inflate(LayoutInflater.from(context));
        if (z4) {
            detailCreateHandlingFeeLayoutBindingInflate.rbHandlingFee1.setChecked(true);
        } else {
            detailCreateHandlingFeeLayoutBindingInflate.rbHandlingFee2.setChecked(true);
        }
        final com.cxincx.jz.detail.widget.e tabListener = new com.cxincx.jz.detail.widget.e(context, d, detailCreateHandlingFeeLayoutBindingInflate);
        detailCreateHandlingFeeLayoutBindingInflate.tab.addOnTabSelectedListener(new com.google.android.material.tabs.TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(com.google.android.material.tabs.TabLayout.Tab tab) {
                tabListener.a(tab);
            }
            @Override
            public void onTabUnselected(com.google.android.material.tabs.TabLayout.Tab tab) {
            }
            @Override
            public void onTabReselected(com.google.android.material.tabs.TabLayout.Tab tab) {
            }
        });
        detailCreateHandlingFeeLayoutBindingInflate.edt.addTextChangedListener(new com.cxincx.jz.detail.widget.f(context, d, detailCreateHandlingFeeLayoutBindingInflate));
        detailCreateHandlingFeeLayoutBindingInflate.edtOther.addTextChangedListener(new com.cxincx.jz.detail.widget.g(d, detailCreateHandlingFeeLayoutBindingInflate, context, strI));
        detailCreateHandlingFeeLayoutBindingInflate.rgType.check(com.cxincx.jz.R.id.rb_amount);
        detailCreateHandlingFeeLayoutBindingInflate.rgType.addOnButtonCheckedListener(new com.cxincx.jz.detail.widget.h(detailCreateHandlingFeeLayoutBindingInflate, zArr));
        if (d7 != 0.0d) {
            if (d7 < 0.0d) {
                detailCreateHandlingFeeLayoutBindingInflate.edt.setText(com.cxincx.jz.utils.b.i(com.cxincx.jz.core.util.d.A(-d7)));
                TabLayout tabLayout = detailCreateHandlingFeeLayoutBindingInflate.tab;
                tabLayout.selectTab(tabLayout.getTabAt(1), true);
            } else {
                detailCreateHandlingFeeLayoutBindingInflate.edt.setText(com.cxincx.jz.utils.b.i(d7));
                TabLayout tabLayout2 = detailCreateHandlingFeeLayoutBindingInflate.tab;
                tabLayout2.selectTab(tabLayout2.getTabAt(0), true);
            }
            TextInputEditText textInputEditText = detailCreateHandlingFeeLayoutBindingInflate.edt;
            textInputEditText.setSelection(textInputEditText.getText().length());
            detailCreateHandlingFeeLayoutBindingInflate.edtOther.setText(com.cxincx.jz.utils.b.i(Math.max(d - d7, 0.0d)));
            TextInputEditText textInputEditText2 = detailCreateHandlingFeeLayoutBindingInflate.edtOther;
            textInputEditText2.setSelection(textInputEditText2.getText().length());
        } else {
            detailCreateHandlingFeeLayoutBindingInflate.edt.setText("");
            detailCreateHandlingFeeLayoutBindingInflate.edtOther.setText("");
            TabLayout tabLayout3 = detailCreateHandlingFeeLayoutBindingInflate.tab;
            tabLayout3.selectTab(tabLayout3.getTabAt(com.cxincx.jz.core.state.d.l("transfer_index", 0)), true);
        }
        if (com.cxincx.jz.core.state.d.b("handling_fee_dialog_type", false)) {
            detailCreateHandlingFeeLayoutBindingInflate.layoutOther.setVisibility(0);
            detailCreateHandlingFeeLayoutBindingInflate.layoutNormal.setVisibility(8);
            z.o(detailCreateHandlingFeeLayoutBindingInflate.edtOther, context);
        } else {
            detailCreateHandlingFeeLayoutBindingInflate.layoutOther.setVisibility(8);
            detailCreateHandlingFeeLayoutBindingInflate.layoutNormal.setVisibility(0);
            z.o(detailCreateHandlingFeeLayoutBindingInflate.edt, context);
        }
        materialAlertDialogBuilder.setView((View) detailCreateHandlingFeeLayoutBindingInflate.getRoot());
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.action_confirm, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) new com.cxincx.jz.setting.auto.accessibility.f(3, detailCreateHandlingFeeLayoutBindingInflate, context));
        materialAlertDialogBuilder.setNeutralButton(com.cxincx.jz.R.string.action_toggle, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setCancelable(true);
        AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
        if (context instanceof Activity) {
            alertDialogCreate.show();
        } else {
            k0.a.F(alertDialogCreate);
        }
        alertDialogCreate.getButton(-3).setOnClickListener(new com.cxincx.jz.detail.widget.i(alertDialogCreate, detailCreateHandlingFeeLayoutBindingInflate, context));
        alertDialogCreate.getButton(-1).setOnClickListener(new com.cxincx.jz.detail.widget.j(detailCreateHandlingFeeLayoutBindingInflate, context, kVar, d, alertDialogCreate));
    }

    public abstract Object d(Object... objArr);

    public void f(Object... objArr) {
        com.cxincx.jz.core.util.g.f8650a.execute(new o1.c(4, this, objArr));
    }

    public abstract void m(Object obj);

    public void n(int i10, int i11) {
    }

    public void o(String str) {
    }
}
