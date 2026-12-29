package com.ledger.jz.core.db;

import android.app.Application;
import android.content.Context;
import com.ledger.jz.entity.AccountBalanceEditEntity_;
import com.ledger.jz.entity.AccountBalanceNotifyEntity_;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountBookEntity_;
import com.ledger.jz.entity.AccountEntity_;
import com.ledger.jz.entity.AccountGroupEntity_;
import com.ledger.jz.entity.AppConfigEntity_;
import com.ledger.jz.entity.AutoAccountMapEntity_;
import com.ledger.jz.entity.AutoBookMapEntity_;
import com.ledger.jz.entity.AutoDraftEntity_;
import com.ledger.jz.entity.AutoMemberMapEntity_;
import com.ledger.jz.entity.AutoRemarkMapEntity_;
import com.ledger.jz.entity.AutoShopMapEntity_;
import com.ledger.jz.entity.AutoTagMapEntity_;
import com.ledger.jz.entity.AutoTypeMapEntity_;
import com.ledger.jz.entity.BudgetEntity;
import com.ledger.jz.entity.BudgetEntity_;
import com.ledger.jz.entity.BudgetGroupEntity;
import com.ledger.jz.entity.BudgetGroupEntity_;
import com.ledger.jz.entity.BudgetItemEntity;
import com.ledger.jz.entity.BudgetItemEntity_;
import com.ledger.jz.entity.ChartSummaryEntity_;
import com.ledger.jz.entity.CommonFilterEntity_;
import com.ledger.jz.entity.CommonRemarkEntity_;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.entity.ConfigEntity_;
import com.ledger.jz.entity.CreditManageFeeEntity_;
import com.ledger.jz.entity.CurrencyEntity_;
import com.ledger.jz.entity.CycleEntity_;
import com.ledger.jz.entity.DbFixEntity;
import com.ledger.jz.entity.DbFixEntity_;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.DetailLinkEntity_;
import com.ledger.jz.entity.DetailRestartConfig_;
import com.ledger.jz.entity.HookEntity_;
import com.ledger.jz.entity.ImportBillEntity_;
import com.ledger.jz.entity.ImportTypeMapEntity_;
import com.ledger.jz.entity.ItemTypeAccountMapEntity_;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.ItemTypeEntity_;
import com.ledger.jz.entity.ItemTypeMemberMapEntity_;
import com.ledger.jz.entity.ItemTypeShopMapEntity_;
import com.ledger.jz.entity.LocationEntity_;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.MemberEntity_;
import com.ledger.jz.entity.PraiseEntity_;
import com.ledger.jz.entity.SearchHistoryEntity_;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.ShopEntity_;
import com.ledger.jz.entity.ShopGroupEntity;
import com.ledger.jz.entity.ShopGroupEntity_;
import com.ledger.jz.entity.SmsEntity_;
import com.ledger.jz.entity.TagEntity_;
import com.ledger.jz.entity.TagGroupEntity;
import com.ledger.jz.entity.TagGroupEntity_;
import com.ledger.jz.entity.TemplateEntity_;
import com.ledger.jz.entity.TypeEntity;
import com.ledger.jz.entity.TypeEntity_;
import com.ledger.jz.setting.auto.AutoWidget;
import com.umeng.analytics.pro.cl;
import io.objectbox.BoxStore;
import io.objectbox.Property;
import io.objectbox.Transaction;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static BoxStore f309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static n8.d f310b;
    public static final ReentrantReadWriteLock c = new ReentrantReadWriteLock();
    public static MemberEntity d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static ConfigEntity f311e;

    public static void A(long j3, boolean z4) {
        TypeEntity typeEntity;
        long j4;
        if (z4) {
            typeEntity = v("收入");
            typeEntity.bookId = j3;
        } else {
            typeEntity = null;
        }
        if (typeEntity == null) {
            j4 = j3;
            typeEntity = new TypeEntity(j3, "收入", TypeEntity.ICON.Income, 1);
        } else {
            j4 = j3;
        }
        a(typeEntity, new ItemTypeEntity(j4, "工资薪水", 1, 10L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "兼职外快", 1), z4);
        a(typeEntity, new ItemTypeEntity(j4, "营业收入", 1), z4);
        a(typeEntity, new ItemTypeEntity(j4, "红包", 1, 2L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "利息", 1, 2L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "销售款", 1), z4);
        a(typeEntity, new ItemTypeEntity(j4, "退款返款", 1, 2L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "报销款", 1, 2L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "福利补贴", 1, 1L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "应收款", 1), z4);
        a(typeEntity, new ItemTypeEntity(j4, "生活费", 1, 1L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "奖金", 1, 1L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "基金", 1, 1L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "礼金", 1), z4);
        a(typeEntity, new ItemTypeEntity(j4, "租金", 1, 1L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "股票", 1, 1L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "保险", 1), z4);
        a(typeEntity, new ItemTypeEntity(j4, "工程款", 1), z4);
        a(typeEntity, new ItemTypeEntity(j4, "赔付款", 1), z4);
        a(typeEntity, new ItemTypeEntity(j4, "漏记款", 1, 1L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "其它", 1), z4);
        n(TypeEntity.class).j(typeEntity);
    }

    public static void B(long j3) {
        ArrayList arrayList = new ArrayList(6);
        MemberEntity memberEntity = new MemberEntity("自己", j3);
        memberEntity.isDefault = true;
        arrayList.add(memberEntity);
        arrayList.add(new MemberEntity("孩子", j3));
        arrayList.add(new MemberEntity("父母", j3));
        arrayList.add(new MemberEntity("亲戚", j3));
        arrayList.add(new MemberEntity("朋友", j3));
        arrayList.add(new MemberEntity("家庭公共", j3));
        n(MemberEntity.class).k(arrayList);
        d = memberEntity;
    }

    public static void C(long j3) {
        ShopGroupEntity shopGroupEntity = new ShopGroupEntity();
        shopGroupEntity.bookId = j3;
        shopGroupEntity.name = "默认分组";
        n(ShopGroupEntity.class).j(shopGroupEntity);
    }

    public static void D(long j3, boolean z4) {
        ArrayList arrayList = new ArrayList();
        TypeEntity typeEntityV = z4 ? v("餐饮") : null;
        if (typeEntityV == null) {
            typeEntityV = new TypeEntity();
            typeEntityV.name = "餐饮";
            typeEntityV.icon = TypeEntity.ICON.Food.toString();
        }
        TypeEntity typeEntity = typeEntityV;
        typeEntity.bookId = j3;
        a(typeEntity, new ItemTypeEntity(j3, "早餐", 0, 9999999999L), z4);
        a(typeEntity, new ItemTypeEntity(j3, "午餐", 0, 999999999L), z4);
        a(typeEntity, new ItemTypeEntity(j3, "晚餐", 0, 99999999L), z4);
        a(typeEntity, new ItemTypeEntity(j3, "夜宵", 0, 9999999L), z4);
        a(typeEntity, new ItemTypeEntity(j3, "买菜原料", 0, 2L), z4);
        a(typeEntity, new ItemTypeEntity(j3, "饮料", 0, 1L), z4);
        a(typeEntity, new ItemTypeEntity(j3, "水果", 0, 1L), z4);
        a(typeEntity, new ItemTypeEntity(j3, "下午茶", 0), z4);
        a(typeEntity, new ItemTypeEntity(j3, "零食", 0), z4);
        a(typeEntity, new ItemTypeEntity(j3, "油盐酱醋", 0), z4);
        a(typeEntity, new ItemTypeEntity(j3, "餐卡充值", 0), z4);
        a(typeEntity, new ItemTypeEntity(j3, "伙食费", 0), z4);
        a(typeEntity, new ItemTypeEntity(j3, "外卖会员", 0), z4);
        a(typeEntity, new ItemTypeEntity(j3, "小吃", 0), z4);
        a(typeEntity, new ItemTypeEntity(j3, "酒水", 0), z4);
        a(typeEntity, new ItemTypeEntity(j3, "餐饮其它", 0), z4);
        arrayList.add(typeEntity);
        TypeEntity typeEntityV2 = z4 ? v("交通") : null;
        if (typeEntityV2 == null) {
            typeEntityV2 = new TypeEntity();
            typeEntityV2.name = "交通";
            typeEntityV2.icon = TypeEntity.ICON.Car.toString();
        }
        TypeEntity typeEntity2 = typeEntityV2;
        typeEntity2.bookId = j3;
        a(typeEntity2, new ItemTypeEntity(j3, "公交", 0, 1L), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "打车", 0, 1L), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "加油", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "充电", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "停车费", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "地铁", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "火车", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "长途汽车", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "飞机", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "自行车", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "船舶", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "保养维修", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "过路过桥", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "罚款赔偿", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "车款车贷", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "车险", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "洗车", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "公交卡充值", 0), z4);
        a(typeEntity2, new ItemTypeEntity(j3, "交通其它", 0), z4);
        arrayList.add(typeEntity2);
        TypeEntity typeEntityV3 = z4 ? v("购物") : null;
        if (typeEntityV3 == null) {
            typeEntityV3 = new TypeEntity();
            typeEntityV3.name = "购物";
            typeEntityV3.icon = TypeEntity.ICON.Shopping.toString();
        }
        TypeEntity typeEntity3 = typeEntityV3;
        typeEntity3.bookId = j3;
        a(typeEntity3, new ItemTypeEntity(j3, "服饰鞋包", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "家居百货", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "电器", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "生活用品", 0, 1L), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "宝宝用品", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "化妆护肤", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "烟酒", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "电子数码", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "软件会员", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "虚拟充值", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "文具玩具", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "报刊书籍", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "珠宝首饰", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "家具家纺", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "保健用品", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "摄影文印", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "配眼镜", 0), z4);
        a(typeEntity3, new ItemTypeEntity(j3, "购物其它", 0), z4);
        arrayList.add(typeEntity3);
        TypeEntity typeEntityV4 = z4 ? v("娱乐") : null;
        if (typeEntityV4 == null) {
            typeEntityV4 = new TypeEntity();
            typeEntityV4.name = "娱乐";
            typeEntityV4.icon = TypeEntity.ICON.Play.toString();
        }
        TypeEntity typeEntity4 = typeEntityV4;
        typeEntity4.bookId = j3;
        a(typeEntity4, new ItemTypeEntity(j3, "电影", 0), z4);
        a(typeEntity4, new ItemTypeEntity(j3, "旅游度假", 0), z4);
        a(typeEntity4, new ItemTypeEntity(j3, "网游电玩", 0), z4);
        a(typeEntity4, new ItemTypeEntity(j3, "影视会员", 0), z4);
        a(typeEntity4, new ItemTypeEntity(j3, "麻将棋牌", 0), z4);
        a(typeEntity4, new ItemTypeEntity(j3, "洗浴足浴", 0), z4);
        a(typeEntity4, new ItemTypeEntity(j3, "运动健身", 0), z4);
        a(typeEntity4, new ItemTypeEntity(j3, "花鸟宠物", 0), z4);
        a(typeEntity4, new ItemTypeEntity(j3, "聚会玩乐", 0), z4);
        a(typeEntity4, new ItemTypeEntity(j3, "茶酒咖啡", 0), z4);
        a(typeEntity4, new ItemTypeEntity(j3, "KTV", 0, "卡拉OK"), z4);
        a(typeEntity4, new ItemTypeEntity(j3, "歌舞演出", 0), z4);
        a(typeEntity4, new ItemTypeEntity(j3, "亲子活动", 0), z4);
        a(typeEntity4, new ItemTypeEntity(j3, "娱乐其它", 0), z4);
        arrayList.add(typeEntity4);
        TypeEntity typeEntityV5 = z4 ? v("居家") : null;
        if (typeEntityV5 == null) {
            typeEntityV5 = new TypeEntity();
            typeEntityV5.name = "居家";
            typeEntityV5.icon = TypeEntity.ICON.Home.toString();
        }
        TypeEntity typeEntity5 = typeEntityV5;
        typeEntity5.bookId = j3;
        a(typeEntity5, new ItemTypeEntity(j3, "水电燃气", 0, 1L), z4);
        a(typeEntity5, new ItemTypeEntity(j3, "住宿房租", 0, 1L), z4);
        a(typeEntity5, new ItemTypeEntity(j3, "话费", 0, 1L), z4);
        a(typeEntity5, new ItemTypeEntity(j3, "美发美容", 0), z4);
        a(typeEntity5, new ItemTypeEntity(j3, "材料建材", 0), z4);
        a(typeEntity5, new ItemTypeEntity(j3, "房款房贷", 0), z4);
        a(typeEntity5, new ItemTypeEntity(j3, "快递邮政", 0), z4);
        a(typeEntity5, new ItemTypeEntity(j3, "电脑宽带", 0), z4);
        a(typeEntity5, new ItemTypeEntity(j3, "家政服务", 0), z4);
        a(typeEntity5, new ItemTypeEntity(j3, "物业费", 0), z4);
        a(typeEntity5, new ItemTypeEntity(j3, "婚纱摄影", 0), z4);
        a(typeEntity5, new ItemTypeEntity(j3, "运货搬家", 0), z4);
        a(typeEntity5, new ItemTypeEntity(j3, "手续费", 0), z4);
        a(typeEntity5, new ItemTypeEntity(j3, "漏记款", 0), z4);
        a(typeEntity5, new ItemTypeEntity(j3, "居家其它", 0), z4);
        arrayList.add(typeEntity5);
        TypeEntity typeEntityV6 = z4 ? v("医疗") : null;
        if (typeEntityV6 == null) {
            typeEntityV6 = new TypeEntity();
            typeEntityV6.name = "医疗";
            typeEntityV6.icon = TypeEntity.ICON.Medical.toString();
        }
        typeEntityV6.bookId = j3;
        a(typeEntityV6, new ItemTypeEntity(j3, "医疗药品", 0), z4);
        a(typeEntityV6, new ItemTypeEntity(j3, "挂号门诊", 0), z4);
        a(typeEntityV6, new ItemTypeEntity(j3, "养身保健", 0), z4);
        a(typeEntityV6, new ItemTypeEntity(j3, "疫苗费", 0), z4);
        a(typeEntityV6, new ItemTypeEntity(j3, "住院费", 0), z4);
        a(typeEntityV6, new ItemTypeEntity(j3, "体检费", 0), z4);
        a(typeEntityV6, new ItemTypeEntity(j3, "产检费", 0), z4);
        a(typeEntityV6, new ItemTypeEntity(j3, "养老院", 0), z4);
        a(typeEntityV6, new ItemTypeEntity(j3, "洗牙补牙", 0), z4);
        a(typeEntityV6, new ItemTypeEntity(j3, "医疗其它", 0), z4);
        arrayList.add(typeEntityV6);
        TypeEntity typeEntityV7 = z4 ? v("教育") : null;
        if (typeEntityV7 == null) {
            typeEntityV7 = new TypeEntity();
            typeEntityV7.name = "教育";
            typeEntityV7.icon = TypeEntity.ICON.School.toString();
        }
        typeEntityV7.bookId = j3;
        a(typeEntityV7, new ItemTypeEntity(j3, "学杂教材", 0), z4);
        a(typeEntityV7, new ItemTypeEntity(j3, "学费", 0), z4);
        a(typeEntityV7, new ItemTypeEntity(j3, "培训考试", 0), z4);
        a(typeEntityV7, new ItemTypeEntity(j3, "幼儿教育", 0), z4);
        a(typeEntityV7, new ItemTypeEntity(j3, "家教补习", 0), z4);
        a(typeEntityV7, new ItemTypeEntity(j3, "出国留学", 0), z4);
        a(typeEntityV7, new ItemTypeEntity(j3, "助学贷款", 0), z4);
        a(typeEntityV7, new ItemTypeEntity(j3, "教育其它", 0), z4);
        arrayList.add(typeEntityV7);
        TypeEntity typeEntityV8 = z4 ? v("投资") : null;
        if (typeEntityV8 == null) {
            typeEntityV8 = new TypeEntity();
            typeEntityV8.name = "投资";
            typeEntityV8.icon = TypeEntity.ICON.Investment.toString();
        }
        typeEntityV8.bookId = j3;
        a(typeEntityV8, new ItemTypeEntity(j3, "利息支出", 0), z4);
        a(typeEntityV8, new ItemTypeEntity(j3, "保险", 0), z4);
        a(typeEntityV8, new ItemTypeEntity(j3, "出资", 0), z4);
        a(typeEntityV8, new ItemTypeEntity(j3, "基金", 0), z4);
        a(typeEntityV8, new ItemTypeEntity(j3, "股票", 0), z4);
        a(typeEntityV8, new ItemTypeEntity(j3, "P2P", 0), z4);
        a(typeEntityV8, new ItemTypeEntity(j3, "数字货币", 0), z4);
        a(typeEntityV8, new ItemTypeEntity(j3, "不动产", 0), z4);
        a(typeEntityV8, new ItemTypeEntity(j3, "理财产品", 0), z4);
        a(typeEntityV8, new ItemTypeEntity(j3, "投资贷款", 0), z4);
        a(typeEntityV8, new ItemTypeEntity(j3, "银行存款", 0), z4);
        a(typeEntityV8, new ItemTypeEntity(j3, "证券期货", 0), z4);
        a(typeEntityV8, new ItemTypeEntity(j3, "外汇", 0), z4);
        a(typeEntityV8, new ItemTypeEntity(j3, "贵金属", 0), z4);
        a(typeEntityV8, new ItemTypeEntity(j3, "收藏品", 0), z4);
        a(typeEntityV8, new ItemTypeEntity(j3, "投资其它", 0), z4);
        arrayList.add(typeEntityV8);
        TypeEntity typeEntityV9 = z4 ? v("人情") : null;
        if (typeEntityV9 == null) {
            typeEntityV9 = new TypeEntity();
            typeEntityV9.name = "人情";
            typeEntityV9.icon = TypeEntity.ICON.Money.toString();
        }
        typeEntityV9.bookId = j3;
        a(typeEntityV9, new ItemTypeEntity(j3, "礼金红包", 0), z4);
        a(typeEntityV9, new ItemTypeEntity(j3, "物品", 0), z4);
        a(typeEntityV9, new ItemTypeEntity(j3, "孝敬", 0), z4);
        a(typeEntityV9, new ItemTypeEntity(j3, "请客", 0), z4);
        a(typeEntityV9, new ItemTypeEntity(j3, "给予", 0), z4);
        a(typeEntityV9, new ItemTypeEntity(j3, "代付款", 0), z4);
        a(typeEntityV9, new ItemTypeEntity(j3, "慈善捐款", 0), z4);
        a(typeEntityV9, new ItemTypeEntity(j3, "人情其它", 0), z4);
        arrayList.add(typeEntityV9);
        TypeEntity typeEntityV10 = z4 ? v("生意") : null;
        if (typeEntityV10 == null) {
            typeEntityV10 = new TypeEntity();
            typeEntityV10.name = "生意";
            typeEntityV10.icon = TypeEntity.ICON.Store.toString();
        }
        typeEntityV10.bookId = j3;
        a(typeEntityV10, new ItemTypeEntity(j3, "进货采购", 0), z4);
        a(typeEntityV10, new ItemTypeEntity(j3, "人工支出", 0), z4);
        a(typeEntityV10, new ItemTypeEntity(j3, "材料辅助", 0), z4);
        a(typeEntityV10, new ItemTypeEntity(j3, "办公费用", 0), z4);
        a(typeEntityV10, new ItemTypeEntity(j3, "交通运输", 0), z4);
        a(typeEntityV10, new ItemTypeEntity(j3, "工程付款", 0), z4);
        a(typeEntityV10, new ItemTypeEntity(j3, "运营费", 0), z4);
        a(typeEntityV10, new ItemTypeEntity(j3, "会务费", 0), z4);
        a(typeEntityV10, new ItemTypeEntity(j3, "营销广告", 0), z4);
        a(typeEntityV10, new ItemTypeEntity(j3, "店面租金", 0), z4);
        a(typeEntityV10, new ItemTypeEntity(j3, "注册登记", 0), z4);
        a(typeEntityV10, new ItemTypeEntity(j3, "生意其它", 0), z4);
        arrayList.add(typeEntityV10);
        n(TypeEntity.class).k(arrayList);
    }

    public static TypeEntity E(long j3) {
        TypeEntity typeEntity = new TypeEntity(j3, "系统", TypeEntity.ICON.Borrow, 4);
        typeEntity.items.add(new ItemTypeEntity(j3, "余额变更", 4));
        typeEntity.items.add(new ItemTypeEntity(j3, "退款", 4));
        typeEntity.items.add(new ItemTypeEntity(j3, "账单分期", 4));
        n(TypeEntity.class).j(typeEntity);
        return typeEntity;
    }

    public static void F(long j3) {
        TagGroupEntity tagGroupEntity = new TagGroupEntity();
        tagGroupEntity.bookId = j3;
        tagGroupEntity.name = "默认分组";
        n(TagGroupEntity.class).j(tagGroupEntity);
    }

    public static void G(long j3, boolean z4) {
        TypeEntity typeEntity;
        long j4;
        if (z4) {
            typeEntity = v("转账");
            typeEntity.bookId = j3;
        } else {
            typeEntity = null;
        }
        if (typeEntity == null) {
            j4 = j3;
            typeEntity = new TypeEntity(j3, "转账", TypeEntity.ICON.Transfer, 2);
        } else {
            j4 = j3;
        }
        a(typeEntity, new ItemTypeEntity(j4, "账户互转", 2, 9999999999L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "信用还款", 2, 999999999L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "理财买入", 2, 99999999L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "理财赎回", 2, 9999999L), z4);
        n(TypeEntity.class).j(typeEntity);
    }

    public static void H(Runnable runnable) {
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.readLock().lock();
        try {
            f309a.runInReadTx(runnable);
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public static void I(Runnable runnable) {
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.readLock().lock();
        try {
            f309a.runInTx(runnable);
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public static void a(TypeEntity typeEntity, ItemTypeEntity itemTypeEntity, boolean z4) {
        if (z4 && k0.a.C(typeEntity.items)) {
            for (ItemTypeEntity itemTypeEntity2 : typeEntity.items) {
                if (itemTypeEntity.name.equals(itemTypeEntity2.name)) {
                    itemTypeEntity.id = itemTypeEntity2.id;
                    itemTypeEntity.useCount = Math.max(itemTypeEntity.useCount, itemTypeEntity2.useCount);
                    itemTypeEntity.isDelete = itemTypeEntity2.isDelete;
                    break;
                }
            }
        }
        typeEntity.items.add(itemTypeEntity);
    }

    public static void b() {
        if (w.c) {
            w.K("jz close box");
        }
        try {
            f310b.a();
            w.E("cancel subscription!");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        f310b = null;
        try {
            f309a.close();
            w.E("close box!");
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        f309a = null;
        d = null;
        f311e = null;
    }

    public static void c() {
        QueryBuilder queryBuilderL = n(DetailEntity.class).l();
        Property<DetailEntity> property = DetailEntity_.accountBookId;
        queryBuilderL.equal(property, 0L);
        queryBuilderL.or();
        queryBuilderL.isNull(property);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                ((DetailEntity) it.next()).accountBook.setTargetId(1L);
            }
            n(DetailEntity.class).k(listR);
        }
        QueryBuilder queryBuilderL2 = n(TypeEntity.class).l();
        Property<TypeEntity> property2 = TypeEntity_.bookId;
        queryBuilderL2.equal(property2, 0L);
        queryBuilderL2.or();
        queryBuilderL2.isNull(property2);
        Query queryD2 = queryBuilderL2.build();
        List listR2 = queryD2.find();
        queryD2.close();
        if (k0.a.C(listR2)) {
            Iterator it2 = listR2.iterator();
            while (it2.hasNext()) {
                ((TypeEntity) it2.next()).bookId = 1L;
            }
            n(TypeEntity.class).k(listR2);
        }
        QueryBuilder queryBuilderL3 = n(ItemTypeEntity.class).l();
        Property<ItemTypeEntity> property3 = ItemTypeEntity_.bookId;
        queryBuilderL3.equal(property3, 0L);
        queryBuilderL3.or();
        queryBuilderL3.isNull(property3);
        Query queryD3 = queryBuilderL3.build();
        List listR3 = queryD3.find();
        queryD3.close();
        if (k0.a.C(listR3)) {
            Iterator it3 = listR3.iterator();
            while (it3.hasNext()) {
                ((ItemTypeEntity) it3.next()).bookId = 1L;
            }
            n(ItemTypeEntity.class).k(listR3);
        }
        QueryBuilder queryBuilderL4 = n(BudgetEntity.class).l();
        Property<BudgetEntity> property4 = BudgetEntity_.bookId;
        queryBuilderL4.equal(property4, 0L);
        queryBuilderL4.or();
        queryBuilderL4.isNull(property4);
        Query queryD4 = queryBuilderL4.build();
        List listR4 = queryD4.find();
        queryD4.close();
        if (k0.a.C(listR4)) {
            Iterator it4 = listR4.iterator();
            while (it4.hasNext()) {
                ((BudgetEntity) it4.next()).bookId = 1L;
            }
            n(BudgetEntity.class).k(listR4);
        }
    }

    public static void d() {
        ShopEntity shopEntityD;
        MemberEntity memberEntityW;
        if (com.ledger.jz.core.state.d.s().currency >= 0) {
            return;
        }
        QueryBuilder queryBuilderL = n(BudgetItemEntity.class).l();
        queryBuilderL.notEqual(BudgetItemEntity_.bookId, 1L);
        queryBuilderL.notNull(BudgetItemEntity_.shops);
        queryBuilderL.or();
        queryBuilderL.notNull(BudgetItemEntity_.members);
        Query queryD = queryBuilderL.build();
        List<BudgetItemEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            boolean z4 = false;
            for (BudgetItemEntity budgetItemEntity : listR) {
                if (k0.a.C(budgetItemEntity.members)) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<Long> it = budgetItemEntity.members.iterator();
                    while (it.hasNext()) {
                        MemberEntity memberEntity = (MemberEntity) n(MemberEntity.class).d(it.next().longValue());
                        if (memberEntity != null) {
                            long j3 = memberEntity.bookId;
                            long j4 = budgetItemEntity.bookId;
                            if (j3 != j4 && (memberEntityW = q.w(j4, memberEntity.name)) != null) {
                                arrayList.add(Long.valueOf(memberEntityW.id));
                            }
                        }
                    }
                    if (k0.a.C(arrayList)) {
                        budgetItemEntity.members = arrayList;
                        j7.c.a("fix budget member");
                        z4 = true;
                    }
                }
                if (k0.a.C(budgetItemEntity.shops)) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<Long> it2 = budgetItemEntity.shops.iterator();
                    while (it2.hasNext()) {
                        ShopEntity shopEntity = (ShopEntity) n(ShopEntity.class).d(it2.next().longValue());
                        if (shopEntity != null) {
                            long j9 = shopEntity.bookId;
                            long j10 = budgetItemEntity.bookId;
                            if (j9 != j10 && (shopEntityD = q.D(j10, shopEntity.name)) != null) {
                                arrayList2.add(Long.valueOf(shopEntityD.id));
                            }
                        }
                    }
                    if (k0.a.C(arrayList2)) {
                        budgetItemEntity.shops = arrayList2;
                        j7.c.a("fix budget shop");
                        z4 = true;
                    }
                }
            }
            if (z4) {
                n(BudgetItemEntity.class).k(listR);
                j7.c.a("fix budget");
            }
        }
    }

    public static void e() {
        if (DbFixEntity.a("fixCurrency2300")) {
            return;
        }
        QueryBuilder queryBuilderL = n(DetailEntity.class).l();
        queryBuilderL.between(DetailEntity_.currencyAmount, 0.0d, 0.001d);
        queryBuilderL.equal(DetailEntity_.currency, 0L);
        queryBuilderL.greater(DetailEntity_.amount, 0L);
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            for (DetailEntity detailEntity : listR) {
                detailEntity.currencyAmount = detailEntity.amount;
            }
            n(DetailEntity.class).k(listR);
        }
        QueryBuilder queryBuilderL2 = n(DetailEntity.class).l();
        queryBuilderL2.notEqual(DetailEntity_.currency, 0L);
        queryBuilderL2.greaterOrEqual(DetailEntity_.currencyAmount, 0.01d);
        Query queryD2 = queryBuilderL2.build();
        List<DetailEntity> listR2 = queryD2.find();
        queryD2.close();
        if (k0.a.C(listR2)) {
            for (DetailEntity detailEntity2 : listR2) {
                detailEntity2.amountDisplay = com.ledger.jz.utils.b.a(detailEntity2.h() - detailEntity2.m());
            }
            n(DetailEntity.class).k(listR2);
        }
        QueryBuilder queryBuilderL3 = n(DetailEntity.class).l();
        queryBuilderL3.greaterOrEqual(DetailEntity_.refundAmount, 0.01d);
        Query queryD3 = queryBuilderL3.build();
        List<DetailEntity> listR3 = queryD3.find();
        queryD3.close();
        if (k0.a.C(listR3)) {
            for (DetailEntity detailEntity3 : listR3) {
                detailEntity3.amountDisplay = com.ledger.jz.utils.b.a(detailEntity3.h() - detailEntity3.m());
            }
            n(DetailEntity.class).k(listR3);
        }
        DbFixEntity.b("fixCurrency2300");
    }

    public static void f() {
        QueryBuilder queryBuilderL = n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.from, 3L);
        queryBuilderL.filter(new c8.d(3));
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            for (DetailEntity detailEntity : listR) {
                TypeEntity target = detailEntity.itemType.getTarget().type.getTarget();
                detailEntity.type.setTargetId(target.id);
                detailEntity.typeName = target.name;
            }
            n(DetailEntity.class).k(listR);
        }
    }

    public static void g() {
        QueryBuilder queryBuilderL = n(DetailEntity.class).l();
        queryBuilderL.greater(DetailEntity_.shopId, 0L);
        queryBuilderL.isNull(DetailEntity_.shopName);
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            for (DetailEntity detailEntity : listR) {
                detailEntity.shopName = detailEntity.shop.getTarget() != null ? detailEntity.shop.getTarget().name : null;
            }
            n(DetailEntity.class).k(listR);
        }
    }

    public static void h() {
        QueryBuilder queryBuilderL = n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.from, 3L);
        queryBuilderL.equal(DetailEntity_.currency, 0L);
        queryBuilderL.greater(DetailEntity_.installment, 0L);
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listR = queryD.find();
        queryD.close();
        ArrayList arrayList = new ArrayList();
        for (DetailEntity detailEntity : listR) {
            double d7 = detailEntity.currencyAmount;
            double d10 = detailEntity.amount;
            if (d7 != d10) {
                detailEntity.currencyAmount = d10;
                arrayList.add(detailEntity);
            }
        }
        if (arrayList.size() > 0) {
            n(DetailEntity.class).k(arrayList);
        }
    }

    public static void i() {
        QueryBuilder queryBuilderL = n(DetailEntity.class).l();
        Property<DetailEntity> property = DetailEntity_.detailType;
        queryBuilderL.notEqual(property, 0L);
        queryBuilderL.notEqual(property, 4L);
        queryBuilderL.greater(DetailEntity_.installment, 0L);
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            for (DetailEntity detailEntity : listR) {
                detailEntity.installment = 0;
                detailEntity.cycleId = 0L;
                detailEntity.from = 0;
            }
            n(DetailEntity.class).k(listR);
        }
    }

    public static void j() {
        QueryBuilder queryBuilderL = n(DetailEntity.class).l();
        queryBuilderL.isNull(DetailEntity_.shopId);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                ((DetailEntity) it.next()).shop.setTarget(null);
            }
            n(DetailEntity.class).k(listR);
        }
    }

    public static void k() {
        QueryBuilder queryBuilderL = n(DetailEntity.class).l();
        queryBuilderL.isNull(DetailEntity_.isPre);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                ((DetailEntity) it.next()).isPre = false;
            }
            n(DetailEntity.class).k(listR);
        }
    }

    public static void l() {
        QueryBuilder queryBuilderL = n(DetailEntity.class).l();
        queryBuilderL.isNull(DetailEntity_.amountRawDisplay);
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            for (DetailEntity detailEntity : listR) {
                detailEntity.amountRawDisplay = com.ledger.jz.utils.b.a(detailEntity.h());
            }
            n(DetailEntity.class).k(listR);
        }
    }

    public static void m() {
        QueryBuilder queryBuilderL = n(DetailEntity.class).l();
        queryBuilderL.in(DetailEntity_.itemTypeName, new String[]{"早餐", "午餐", "晚餐", "夜宵"}, QueryBuilder.StringOrder.CASE_SENSITIVE);
        queryBuilderL.filter(new i1.a(2));
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            for (DetailEntity detailEntity : listR) {
                ItemTypeEntity itemTypeEntityU = q.u(detailEntity.itemType.getTarget().name, detailEntity.detailType, false, detailEntity.f().id, null);
                if (itemTypeEntityU != null) {
                    detailEntity.itemType.setTarget(itemTypeEntityU);
                    detailEntity.type.setTarget(itemTypeEntityU.type.getTarget());
                    detailEntity.typeName = itemTypeEntityU.type.getTarget().name;
                }
            }
            n(DetailEntity.class).k(listR);
        }
    }

    public static j8.a n(Class cls) {
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.readLock().lock();
        try {
            return new j8.a<>(f309a, cls);
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public static MemberEntity o(long j3) {
        if (j3 <= 0) {
            j3 = 1;
        }
        MemberEntity memberEntity = d;
        if (memberEntity == null || memberEntity.bookId != j3) {
            QueryBuilder queryBuilderL = n(MemberEntity.class).l();
            queryBuilderL.equal(MemberEntity_.isDefault, true);
            queryBuilderL.equal(MemberEntity_.bookId, j3);
            Query queryD = queryBuilderL.build();
            d = (MemberEntity) queryD.findFirst();
            queryD.close();
            if (d == null) {
                w.x("query default member entity failure, re-initMemberData");
                B(j3);
            }
        }
        return d;
    }

    public static MemberEntity p() {
        return o(com.ledger.jz.core.state.d.s().a().id);
    }

    public static long q() {
        QueryBuilder queryBuilderL = n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        Property<DetailEntity> property = DetailEntity_.isPre;
        queryBuilderL.equal(property, false);
        queryBuilderL.or();
        queryBuilderL.isNull(property);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        return jD;
    }

    public static long r(int i10) {
        QueryBuilder queryBuilderL = n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.from, i10);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        j7.c.a("getDetailCount " + jD);
        return jD;
    }

    public static String s(String str) {
        if ("自己".equals(str)) {
            return "m3";
        }
        if ("孩子".equals(str)) {
            return "m2";
        }
        if ("父母".equals(str)) {
            return "m8";
        }
        if ("亲戚".equals(str)) {
            return "m7";
        }
        if ("朋友".equals(str)) {
            return "m1";
        }
        if ("家庭公共".equals(str)) {
            return "m6";
        }
        return "m" + (new Random().nextInt(9) + 1);
    }

    public static ItemTypeEntity t(long j3, String str) {
        QueryBuilder queryBuilderL = n(ItemTypeEntity.class).l();
        queryBuilderL.equal(ItemTypeEntity_.detailType, 4L);
        queryBuilderL.equal(ItemTypeEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        if (j3 > 1) {
            queryBuilderL.equal(ItemTypeEntity_.bookId, j3);
        } else {
            Property<ItemTypeEntity> property = ItemTypeEntity_.bookId;
            androidx.appcompat.app.f.z(queryBuilderL, property, j3, property);
        }
        Query queryD = queryBuilderL.build();
        ItemTypeEntity itemTypeEntity = (ItemTypeEntity) queryD.findFirst();
        queryD.close();
        if (itemTypeEntity != null) {
            return itemTypeEntity;
        }
        w.x("query system item type entity failure, re-create ".concat(str));
        ItemTypeEntity itemTypeEntity2 = new ItemTypeEntity(j3, str, 4);
        n(ItemTypeEntity.class).j(itemTypeEntity2);
        TypeEntity typeEntityU = u(j3);
        typeEntityU.items.add(itemTypeEntity2);
        n(TypeEntity.class).j(typeEntityU);
        return itemTypeEntity2;
    }

    public static TypeEntity u(long j3) {
        QueryBuilder queryBuilderL = n(TypeEntity.class).l();
        queryBuilderL.equal(TypeEntity_.detailType, 4L);
        queryBuilderL.equal(TypeEntity_.name, "系统", QueryBuilder.StringOrder.CASE_SENSITIVE);
        if (j3 > 1) {
            queryBuilderL.equal(TypeEntity_.bookId, j3);
        } else {
            Property<TypeEntity> property = TypeEntity_.bookId;
            androidx.appcompat.app.f.z(queryBuilderL, property, j3, property);
        }
        Query queryD = queryBuilderL.build();
        TypeEntity typeEntity = (TypeEntity) queryD.findFirst();
        queryD.close();
        if (typeEntity != null) {
            return typeEntity;
        }
        w.x("query system type entity failure, re-initSystemTypeData");
        return E(j3);
    }

    public static TypeEntity v(String str) {
        QueryBuilder queryBuilderL = n(TypeEntity.class).l();
        queryBuilderL.equal(TypeEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        TypeEntity typeEntity = (TypeEntity) queryD.findFirst();
        queryD.close();
        return typeEntity;
    }

    public static boolean w() {
        return n(AccountBookEntity.class).d(1L) != null;
    }

    public static void x(Application application) {
        if (w.c) {
            w.K("jz call init box");
        }
        BoxStore boxStore = f309a;
        if (boxStore == null || boxStore.isClosed()) {
            if (w.c) {
                w.K("jz init box");
            }
            j8.f fVar = new j8.f();
            fVar.d = 58;
            fVar.f6706e = 7277479448327031393L;
            fVar.f6707f = 55;
            fVar.g = 8036425742179233962L;
            fVar.f6708h = 15;
            fVar.f6709i = 8415416939935592505L;
            j8.b bVarC = fVar.c("AccountBalanceEditEntity");
            bVarC.e(44, 7250689370724064724L);
            bVarC.f(2, 4922065308458040543L);
            j8.d dVarG = bVarC.g(6, "id", null, null);
            dVarG.c(1, 6479186489240995429L);
            dVarG.b(129);
            bVarC.g(1, "isCheck", null, null).c(2, 4922065308458040543L);
            bVarC.b();
            j8.b bVarC2 = fVar.c("AccountBalanceNotifyEntity");
            bVarC2.e(48, 2526378946808831398L);
            bVarC2.f(5, 9221130941166676942L);
            bVarC2.d();
            j8.d dVarG2 = bVarC2.g(6, "id", null, null);
            dVarG2.c(1, 3452245550416694752L);
            dVarG2.b(129);
            bVarC2.g(8, "amount", null, null).c(3, 8686264860009996526L);
            bVarC2.g(1, "isGreater", null, null).c(4, 949782134235162032L);
            bVarC2.b();
            j8.b bVarC3 = fVar.c("AccountBookEntity");
            bVarC3.e(2, 5437101805133416902L);
            bVarC3.f(14, 5112415143023310304L);
            bVarC3.d();
            j8.d dVarG3 = bVarC3.g(6, "id", null, null);
            dVarG3.c(1, 4885860762521200579L);
            dVarG3.b(129);
            bVarC3.g(9, "name", null, null).c(2, 6939847483306939855L);
            bVarC3.g(9, "icon", null, null).c(5, 6537294770626619361L);
            bVarC3.g(6, "useCount", null, null).c(3, 6819494374156617728L);
            bVarC3.g(1, "isDelete", null, null).c(4, 8326641441310298321L);
            bVarC3.g(5, "theme", null, null).c(6, 831508181282279054L);
            bVarC3.g(5, "currency", null, null).c(7, 2304506174456075898L);
            bVarC3.g(5, "monthStart", null, null).c(8, 1109161717381503573L);
            bVarC3.g(6, "order", null, null).c(9, 2951849158150050473L);
            bVarC3.g(1, "isHide", null, null).c(10, 9031939523992912006L);
            j8.d dVarG4 = bVarC3.g(9, "chartBooks", null, null);
            dVarG4.c(14, 5112415143023310304L);
            dVarG4.b(2);
            j8.d dVarG5 = bVarC3.g(9, "dataConfig", null, null);
            dVarG5.c(13, 5710308215858792594L);
            dVarG5.b(2);
            j8.d dVarG6 = bVarC3.g(11, "defSpeedingId", "ItemTypeEntity", "defSpeeding");
            dVarG6.c(11, 6716039945544126233L);
            dVarG6.a();
            dVarG6.f6701k = 1544;
            dVarG6.d(51, 4177273973032414590L);
            j8.d dVarG7 = bVarC3.g(11, "defIncomeId", "ItemTypeEntity", "defIncome");
            dVarG7.c(12, 5906633454334288575L);
            dVarG7.a();
            dVarG7.f6701k = 1544;
            dVarG7.d(52, 5477305599677760708L);
            bVarC3.b();
            j8.b bVarC4 = fVar.c("AccountEntity");
            bVarC4.e(3, 4085652420995476230L);
            bVarC4.f(34, 5955795569646790620L);
            bVarC4.d();
            j8.d dVarG8 = bVarC4.g(6, "id", null, null);
            dVarG8.c(1, 895970981820297982L);
            dVarG8.b(1);
            bVarC4.g(9, "name", null, null).c(2, 1387552738388437683L);
            bVarC4.g(5, "type", null, null).c(3, 3569600807876396850L);
            bVarC4.g(5, "iconRes", null, null).c(15, 7505943408484569458L);
            bVarC4.g(9, "icon", null, null).c(24, 3727019836424555486L);
            bVarC4.g(1, "isRecordNetAssets", null, null).c(5, 547718017294080599L);
            bVarC4.g(1, "isHide", null, null).c(6, 1197617020652633107L);
            bVarC4.g(5, "hideType", null, null).c(34, 5955795569646790620L);
            bVarC4.g(9, "remark", null, null).c(7, 8591513704035163802L);
            bVarC4.g(9, "cardNum", null, null).c(23, 6615253824171974172L);
            bVarC4.g(9, "otherInfo", null, null).c(29, 8564288238217933454L);
            bVarC4.g(8, "limit", null, null).c(8, 8709699182336759640L);
            bVarC4.g(5, "billingDate", null, null).c(9, 2782794156066966092L);
            bVarC4.g(5, "repayDate", null, null).c(10, 7685616649718237816L);
            bVarC4.g(5, "repayDayType", null, null).c(20, 8037335104581767219L);
            bVarC4.g(1, "isInclude", null, null).c(12, 3198341107253528056L);
            bVarC4.g(1, "isDelete", null, null).c(13, 4311492064356439765L);
            bVarC4.g(5, "deleteState", null, null).c(26, 4525946161896627000L);
            bVarC4.g(10, "recentUseData", null, null).c(16, 6100894153989022109L);
            bVarC4.g(6, "order", null, null).c(17, 2986974698419924379L);
            bVarC4.g(1, "canDelete", null, null).c(18, 6021614737716232093L);
            bVarC4.g(5, "notifyType", null, null).c(19, 4458165039280611744L);
            bVarC4.g(6, "bookId", null, null).c(21, 4225121441297623831L);
            bVarC4.g(6, "repayMark", null, null).c(22, 230396051064196531L);
            bVarC4.g(1, "isNotRanking", null, null).c(25, 6578245754486313631L);
            bVarC4.g(6, "shareId", null, null).c(27, 4904329672290381487L);
            bVarC4.g(5, "currency", null, null).c(31, 7111747738257046477L);
            j8.d dVarG9 = bVarC4.g(9, "books", null, null);
            dVarG9.c(30, 2413262034018800985L);
            dVarG9.b(2);
            bVarC4.g(10, "expireDate", null, null).c(32, 4312873803285968098L);
            bVarC4.g(1, "expireShowOnly", null, null).c(33, 730651162695292952L);
            bVarC4.b();
            j8.b bVarC5 = fVar.c("AccountGroupEntity");
            bVarC5.e(20, 4662747440667086981L);
            bVarC5.f(5, 8228050867392958675L);
            bVarC5.d();
            j8.d dVarG10 = bVarC5.g(6, "id", null, null);
            dVarG10.c(1, 1439503779606458773L);
            dVarG10.b(129);
            bVarC5.g(5, "order", null, null).c(2, 2020185287569324218L);
            bVarC5.g(1, "close", null, null).c(3, 7925018392868929546L);
            bVarC5.g(9, "name", null, null).c(4, 8648842968257867316L);
            bVarC5.g(9, "remark", null, null).c(5, 8228050867392958675L);
            bVarC5.b();
            j8.b bVarC6 = fVar.c("AppConfigEntity");
            bVarC6.e(51, 7454673420780010787L);
            bVarC6.f(3, 98950861527275323L);
            bVarC6.d();
            j8.d dVarG11 = bVarC6.g(6, "id", null, null);
            dVarG11.c(1, 2657133949397296945L);
            dVarG11.b(1);
            bVarC6.g(9, "key", null, null).c(2, 4143669189674093208L);
            bVarC6.g(9, "value", null, null).c(3, 98950861527275323L);
            bVarC6.b();
            j8.b bVarC7 = fVar.c("AutoAccountMapEntity");
            bVarC7.e(18, 5859043217371560917L);
            bVarC7.f(3, 8317188329900239495L);
            bVarC7.d();
            j8.d dVarG12 = bVarC7.g(6, "id", null, null);
            dVarG12.c(1, 7104154070623208044L);
            dVarG12.b(1);
            bVarC7.g(9, "text", null, null).c(2, 8957364238500464155L);
            j8.d dVarG13 = bVarC7.g(11, "accountId", "AccountEntity", "account");
            dVarG13.c(3, 8317188329900239495L);
            dVarG13.a();
            dVarG13.f6701k = 1544;
            dVarG13.d(23, 2042515332632422877L);
            bVarC7.b();
            j8.b bVarC8 = fVar.c("AutoBookMapEntity");
            bVarC8.e(35, 5033052369229466082L);
            bVarC8.f(3, 1666763131803229615L);
            bVarC8.d();
            j8.d dVarG14 = bVarC8.g(6, "id", null, null);
            dVarG14.c(1, 8324472722734338327L);
            dVarG14.b(1);
            bVarC8.g(9, "text", null, null).c(2, 3262579918718591667L);
            j8.d dVarG15 = bVarC8.g(11, "bookId", "AccountBookEntity", "book");
            dVarG15.c(3, 1666763131803229615L);
            dVarG15.a();
            dVarG15.f6701k = 1544;
            dVarG15.d(43, 2923442821207932863L);
            bVarC8.b();
            j8.b bVarC9 = fVar.c("AutoDraftEntity");
            bVarC9.e(40, 7525280691226963651L);
            bVarC9.f(7, 7046480662652889231L);
            bVarC9.d();
            j8.d dVarG16 = bVarC9.g(6, "id", null, null);
            dVarG16.c(1, 308852542110197553L);
            dVarG16.b(1);
            j8.d dVarG17 = bVarC9.g(9, "model", null, null);
            dVarG17.c(6, 8398992936478528855L);
            dVarG17.b(2);
            bVarC9.g(1, "read", null, null).c(3, 8640447410823198632L);
            bVarC9.g(9, "packageName", null, null).c(7, 7046480662652889231L);
            bVarC9.g(10, "time", null, null).c(5, 3417234290663244145L);
            bVarC9.b();
            j8.b bVarC10 = fVar.c("AutoMemberMapEntity");
            bVarC10.e(38, 3441952985251236809L);
            bVarC10.f(2, 8709628274753662080L);
            bVarC10.d();
            j8.d dVarG18 = bVarC10.g(6, "id", null, null);
            dVarG18.c(1, 270872844540611795L);
            dVarG18.b(1);
            bVarC10.g(9, "text", null, null).c(2, 8709628274753662080L);
            bVarC10.h(4795648651261373337L, 14, 7, "members", 6711906191062480628L);
            bVarC10.b();
            j8.b bVarC11 = fVar.c("AutoRemarkMapEntity");
            bVarC11.e(33, 8656872486018034370L);
            bVarC11.f(4, 8527841042652463614L);
            bVarC11.d();
            j8.d dVarG19 = bVarC11.g(6, "id", null, null);
            dVarG19.c(1, 6236341565738602941L);
            dVarG19.b(1);
            bVarC11.g(9, "text", null, null).c(2, 4324727996915734242L);
            bVarC11.g(9, "remark", null, null).c(3, 6603689391633567133L);
            bVarC11.g(6, "useTime", null, null).c(4, 8527841042652463614L);
            bVarC11.b();
            j8.b bVarC12 = fVar.c("AutoShopMapEntity");
            bVarC12.e(37, 8098370565749914510L);
            bVarC12.f(3, 6441779905616260437L);
            bVarC12.d();
            j8.d dVarG20 = bVarC12.g(6, "id", null, null);
            dVarG20.c(1, 9095434535307347169L);
            dVarG20.b(1);
            bVarC12.g(9, "text", null, null).c(2, 4909775642118897719L);
            j8.d dVarG21 = bVarC12.g(11, "shopId", "ShopEntity", "shop");
            dVarG21.c(3, 6441779905616260437L);
            dVarG21.a();
            dVarG21.f6701k = 1544;
            dVarG21.d(45, 2209548010691576216L);
            bVarC12.b();
            j8.b bVarC13 = fVar.c("AutoTagMapEntity");
            bVarC13.e(34, 8616975628045856484L);
            bVarC13.f(2, 7685097936447790276L);
            bVarC13.d();
            j8.d dVarG22 = bVarC13.g(6, "id", null, null);
            dVarG22.c(1, 5798408491531235957L);
            dVarG22.b(1);
            bVarC13.g(9, "text", null, null).c(2, 7685097936447790276L);
            bVarC13.h(6023606759971161493L, 13, 26, "tags", 4766479297615064941L);
            bVarC13.b();
            j8.b bVarC14 = fVar.c("AutoTypeMapEntity");
            bVarC14.e(19, 2210281102115019895L);
            bVarC14.f(3, 5216866484843389053L);
            bVarC14.d();
            j8.d dVarG23 = bVarC14.g(6, "id", null, null);
            dVarG23.c(1, 650499876072664090L);
            dVarG23.b(1);
            bVarC14.g(9, "text", null, null).c(2, 2077875606219412943L);
            j8.d dVarG24 = bVarC14.g(11, "itemTypeId", "ItemTypeEntity", "itemType");
            dVarG24.c(3, 5216866484843389053L);
            dVarG24.a();
            dVarG24.f6701k = 1544;
            dVarG24.d(24, 7897794154703497209L);
            bVarC14.b();
            j8.b bVarC15 = fVar.c("BudgetEntity");
            bVarC15.e(4, 8393505110148922179L);
            bVarC15.f(9, 7723232019575045289L);
            bVarC15.d();
            j8.d dVarG25 = bVarC15.g(6, "id", null, null);
            dVarG25.c(1, 1342644384289383067L);
            dVarG25.b(1);
            bVarC15.g(9, "date", null, null).c(2, 4063954704920252895L);
            bVarC15.g(8, "limit", null, null).c(3, 7790667936395979929L);
            bVarC15.g(5, "type", null, null).c(5, 6687156405063242576L);
            bVarC15.g(6, "order", null, null).c(8, 4404225635846645184L);
            bVarC15.g(6, "bookId", null, null).c(9, 7723232019575045289L);
            j8.d dVarG26 = bVarC15.g(11, "classTypeId", "TypeEntity", "classType");
            dVarG26.c(6, 2146854317860340175L);
            dVarG26.a();
            dVarG26.f6701k = 1544;
            dVarG26.d(25, 609502860697296891L);
            j8.d dVarG27 = bVarC15.g(11, "classItemTypeId", "ItemTypeEntity", "classItemType");
            dVarG27.c(7, 12592988163900951L);
            dVarG27.a();
            dVarG27.f6701k = 1544;
            dVarG27.d(26, 7085926272408351912L);
            bVarC15.b();
            j8.b bVarC16 = fVar.c("BudgetGroupEntity");
            bVarC16.e(56, 7453983345543683325L);
            bVarC16.f(5, 3469018995564844239L);
            bVarC16.d();
            j8.d dVarG28 = bVarC16.g(6, "id", null, null);
            dVarG28.c(1, 2963940382632695481L);
            dVarG28.b(1);
            bVarC16.g(9, "name", null, null).c(2, 5114790137012214023L);
            bVarC16.g(1, "isDelete", null, null).c(3, 8010838021024407559L);
            bVarC16.g(6, "bookId", null, null).c(4, 451175696372772430L);
            bVarC16.g(6, "order", null, null).c(5, 3469018995564844239L);
            bVarC16.b();
            j8.b bVarC17 = fVar.c("BudgetItemEntity");
            bVarC17.e(28, 8607731802101670681L);
            bVarC17.f(28, 2078523115696271366L);
            bVarC17.d();
            j8.d dVarG29 = bVarC17.g(6, "id", null, null);
            dVarG29.c(1, 2710593247523001140L);
            dVarG29.b(1);
            bVarC17.g(9, "name", null, null).c(2, 1172925713707426578L);
            bVarC17.g(9, "icon", null, null).c(3, 8737712901546334735L);
            bVarC17.g(8, "amount", null, null).c(4, 3102654938818830919L);
            j8.d dVarG30 = bVarC17.g(9, "itemTypes", null, null);
            dVarG30.c(13, 4755200677003851197L);
            dVarG30.b(2);
            j8.d dVarG31 = bVarC17.g(9, "accounts", null, null);
            dVarG31.c(19, 4308736203390577142L);
            dVarG31.b(2);
            j8.d dVarG32 = bVarC17.g(9, "members", null, null);
            dVarG32.c(20, 5921992709583211296L);
            dVarG32.b(2);
            j8.d dVarG33 = bVarC17.g(9, "shops", null, null);
            dVarG33.c(21, 8249567398525834430L);
            dVarG33.b(2);
            j8.d dVarG34 = bVarC17.g(9, "tags", null, null);
            dVarG34.c(25, 6322717188754233940L);
            dVarG34.b(2);
            bVarC17.g(10, "startDate", null, null).c(5, 8333294999723925559L);
            bVarC17.g(10, "endDate", null, null).c(6, 7275681554802071299L);
            bVarC17.g(1, "isRepeat", null, null).c(7, 5382671387572277719L);
            bVarC17.g(5, "type", null, null).c(26, 8780033748532267197L);
            bVarC17.g(1, "isCarryOver", null, null).c(10, 7767680484880611424L);
            bVarC17.g(6, "nextCarryOverTime", null, null).c(15, 2187235445660019863L);
            bVarC17.g(8, "carryOverAmount", null, null).c(16, 1214162620417517014L);
            bVarC17.g(6, "order", null, null).c(11, 3385081892508377254L);
            bVarC17.g(6, "bookId", null, null).c(12, 3057166157716273297L);
            bVarC17.g(5, "detailType", null, null).c(17, 7141239012996244828L);
            bVarC17.g(1, "showHome", null, null).c(18, 3916073177397117530L);
            bVarC17.g(1, "isDefault", null, null).c(22, 6292083474441911777L);
            bVarC17.g(8, "transferAmount", null, null).c(23, 8813658518765999393L);
            bVarC17.g(6, "transferValidTime", null, null).c(24, 7756861199993114604L);
            bVarC17.g(1, "isHide", null, null).c(28, 2078523115696271366L);
            j8.d dVarG35 = bVarC17.g(11, "groupId", "BudgetGroupEntity", "group");
            dVarG35.c(27, 422021252446024708L);
            dVarG35.a();
            dVarG35.f6701k = 1544;
            dVarG35.d(55, 8036425742179233962L);
            bVarC17.b();
            j8.b bVarC18 = fVar.c("ChartSummaryEntity");
            bVarC18.e(54, 4466545135195227682L);
            bVarC18.f(6, 67752967634569339L);
            bVarC18.d();
            j8.d dVarG36 = bVarC18.g(6, "id", null, null);
            dVarG36.c(1, 5907042095569100177L);
            dVarG36.b(1);
            bVarC18.g(9, "key", null, null).c(2, 5877776957283229312L);
            bVarC18.g(9, "value", null, null).c(3, 7060686392144842932L);
            bVarC18.g(6, "time", null, null).c(5, 449045791722050145L);
            bVarC18.g(6, "bookId", null, null).c(6, 67752967634569339L);
            bVarC18.b();
            j8.b bVarC19 = fVar.c("CommonFilterEntity");
            bVarC19.e(58, 7277479448327031393L);
            bVarC19.f(5, 7429133597985802465L);
            bVarC19.d();
            j8.d dVarG37 = bVarC19.g(6, "id", null, null);
            dVarG37.c(1, 3529423593548689195L);
            dVarG37.b(1);
            bVarC19.g(6, "bookId", null, null).c(2, 5756804750905605609L);
            bVarC19.g(9, "text", null, null).c(3, 4847474822268755312L);
            j8.d dVarG38 = bVarC19.g(9, "filter", null, null);
            dVarG38.c(4, 8547024583162298268L);
            dVarG38.b(2);
            bVarC19.g(6, "order", null, null).c(5, 7429133597985802465L);
            bVarC19.b();
            j8.b bVarC20 = fVar.c("CommonRemarkEntity");
            bVarC20.e(57, 6721169784058094608L);
            bVarC20.f(4, 2683091999311352009L);
            bVarC20.d();
            j8.d dVarG39 = bVarC20.g(6, "id", null, null);
            dVarG39.c(1, 2412169475162312995L);
            dVarG39.b(1);
            bVarC20.g(9, "remark", null, null).c(2, 6551918898838214349L);
            bVarC20.g(6, "order", null, null).c(3, 1957142883045594707L);
            j8.d dVarG40 = bVarC20.g(9, "books", null, null);
            dVarG40.c(4, 2683091999311352009L);
            dVarG40.b(2);
            bVarC20.b();
            j8.b bVarC21 = fVar.c("ConfigEntity");
            bVarC21.e(17, 6414028210672263069L);
            bVarC21.f(38, 8100759257205451890L);
            bVarC21.d();
            j8.d dVarG41 = bVarC21.g(6, "id", null, null);
            dVarG41.c(1, 3952237294431841391L);
            dVarG41.b(129);
            bVarC21.g(6, "firstStart", null, null).c(3, 8312934127706699244L);
            bVarC21.g(9, "voiceMapData", null, null).c(4, 6639685596209789634L);
            bVarC21.g(5, "monthStart", null, null).c(5, 1253889030112078110L);
            bVarC21.g(5, "weekStart", null, null).c(20, 5257776360982129121L);
            bVarC21.g(5, "accountSort", null, null).c(8, 8233522370524413735L);
            bVarC21.g(5, "currency", null, null).c(18, 2850468164055815548L);
            bVarC21.g(5, "ic", null, null).c(9, 5465620597677565592L);
            bVarC21.g(9, "headUrl", null, null).c(10, 8204437139124818306L);
            bVarC21.g(5, "rc", null, null).c(11, 5842628140565790667L);
            bVarC21.g(5, "pc", null, null).c(12, 817643747919630891L);
            bVarC21.g(5, "bc", null, null).c(22, 2307259529199444982L);
            bVarC21.g(5, com.umeng.ccg.a.f5477a, null, null).c(13, 712600823614757059L);
            bVarC21.g(5, "irc", null, null).c(21, 4286211073150145933L);
            bVarC21.g(5, "imc", null, null).c(23, 8605441157808082870L);
            bVarC21.g(5, "bdc", null, null).c(32, 5256554630156286384L);
            bVarC21.g(5, "sxc", null, null).c(35, 9001659478021411432L);
            bVarC21.g(5, "usc", null, null).c(37, 4511560859669575887L);
            bVarC21.g(5, "cdc", null, null).c(38, 8100759257205451890L);
            bVarC21.g(1, "hideBudget", null, null).c(14, 4855513869469516634L);
            bVarC21.g(1, "hideBudgetItem", null, null).c(17, 5677998685279862391L);
            bVarC21.g(1, "hideQuickEntry", null, null).c(16, 6406158388868537200L);
            bVarC21.g(9, "smsFilter", null, null).c(19, 1643318535969476142L);
            bVarC21.g(1, "bxNotInclude", null, null).c(25, 1364349710933089386L);
            bVarC21.g(1, "bxNotShow", null, null).c(27, 5597948964792447650L);
            bVarC21.g(1, "showPraise", null, null).c(26, 110224602365364940L);
            bVarC21.g(5, "accountStyle", null, null).c(31, 8058870492203620236L);
            bVarC21.g(1, "notAutoBackupManage", null, null).c(33, 7679481647882556705L);
            j8.d dVarG42 = bVarC21.g(5, "homeRefresh", null, null);
            dVarG42.c(34, 6756862951061132018L);
            dVarG42.b(2);
            j8.d dVarG43 = bVarC21.g(9, "detailRestart", null, null);
            dVarG43.c(28, 8146264060422842563L);
            dVarG43.b(2);
            j8.d dVarG44 = bVarC21.g(9, "homeOrder", null, null);
            dVarG44.c(29, 3848312879917231406L);
            dVarG44.b(2);
            j8.d dVarG45 = bVarC21.g(9, "chartOrder", null, null);
            dVarG45.c(30, 7163808675265414073L);
            dVarG45.b(2);
            j8.d dVarG46 = bVarC21.g(9, "detailAction", null, null);
            dVarG46.c(36, 8926185641846937002L);
            dVarG46.b(2);
            j8.d dVarG47 = bVarC21.g(11, "defaultBookId", "AccountBookEntity", "defaultBook");
            dVarG47.c(6, 505018272449677508L);
            dVarG47.a();
            dVarG47.f6701k = 1544;
            dVarG47.d(30, 9202666789209900705L);
            j8.d dVarG48 = bVarC21.g(11, "defaultAccountId", "AccountEntity", "defaultAccount");
            dVarG48.c(7, 7926157106154125065L);
            dVarG48.a();
            dVarG48.f6701k = 1544;
            dVarG48.d(31, 5968648395806391924L);
            bVarC21.b();
            j8.b bVarC22 = fVar.c("CreditManageFeeEntity");
            bVarC22.e(39, 7407108464505297824L);
            bVarC22.f(7, 1226192003408060053L);
            bVarC22.d();
            j8.d dVarG49 = bVarC22.g(6, "id", null, null);
            dVarG49.c(1, 6874635917783854572L);
            dVarG49.b(1);
            bVarC22.g(6, "accountId", null, null).c(2, 3109624278758142078L);
            bVarC22.g(5, "type", null, null).c(3, 1619776804826860607L);
            bVarC22.g(10, "startTime", null, null).c(4, 2840655159632997251L);
            bVarC22.g(8, "value", null, null).c(7, 1226192003408060053L);
            bVarC22.b();
            j8.b bVarC23 = fVar.c("CurrencyEntity");
            bVarC23.e(31, 7962257329777520772L);
            bVarC23.f(9, 7644295330280177598L);
            bVarC23.d();
            j8.d dVarG50 = bVarC23.g(6, "id", null, null);
            dVarG50.c(1, 2748202314326111204L);
            dVarG50.b(129);
            bVarC23.g(9, "name", null, null).c(2, 8882478961131553451L);
            bVarC23.g(9, cl.g, null, null).c(3, 2101318843532890081L);
            bVarC23.g(7, "rate", null, null).c(4, 3509906489880740497L);
            bVarC23.g(1, AutoWidget.INIT_AUTO, null, null).c(5, 3791891932730292163L);
            bVarC23.g(1, "custom", null, null).c(7, 8119598258809675574L);
            bVarC23.g(1, "use", null, null).c(8, 5330572094775121492L);
            bVarC23.g(6, "order", null, null).c(6, 8577138858222722736L);
            bVarC23.g(1, "isDelete", null, null).c(9, 7644295330280177598L);
            bVarC23.b();
            j8.b bVarC24 = fVar.c("CycleEntity");
            bVarC24.e(21, 4638519644343768104L);
            bVarC24.f(29, 4460785332898610104L);
            bVarC24.d();
            j8.d dVarG51 = bVarC24.g(6, "id", null, null);
            dVarG51.c(1, 5690255151419010755L);
            dVarG51.b(129);
            bVarC24.g(5, "cycleType", null, null).c(19, 8669453649677408262L);
            bVarC24.g(9, cl.f5019b, null, null).c(8, 5336120040214893722L);
            bVarC24.g(6, "startTime", null, null).c(9, 1723562981576891314L);
            bVarC24.g(6, "endTime", null, null).c(10, 5645908298090689777L);
            bVarC24.g(5, "num", null, null).c(4, 2342050179227393867L);
            bVarC24.g(5, "type", null, null).c(5, 4873330915255928584L);
            bVarC24.g(1, "isPause", null, null).c(6, 2983164506987586324L);
            bVarC24.g(6, "nextCreateTime", null, null).c(12, 4451208799453466449L);
            bVarC24.g(5, "endMode", null, null).c(13, 9020541784369932684L);
            bVarC24.g(5, "executeCount", null, null).c(15, 8993669171125709199L);
            bVarC24.g(5, "addCount", null, null).c(16, 6685467330401481569L);
            bVarC24.g(1, "error", null, null).c(18, 4489182433636596915L);
            bVarC24.g(9, "errorMsg", null, null).c(29, 4460785332898610104L);
            bVarC24.g(6, "accountId", null, null).c(23, 3850064285131413217L);
            bVarC24.g(6, "bookId", null, null).c(27, 4981161277709707007L);
            bVarC24.g(6, "order", null, null).c(28, 5528572133630906808L);
            bVarC24.g(8, "handleFee", null, null).c(20, 1867988337442779336L);
            bVarC24.g(5, "handleFeeType", null, null).c(21, 3896148521632675051L);
            bVarC24.g(5, "recentType", null, null).c(22, 6857844499180144898L);
            bVarC24.g(1, "handleFeeInLimit", null, null).c(24, 254295225337522929L);
            bVarC24.g(1, "notIncludeSum", null, null).c(25, 4447020460680894807L);
            j8.d dVarG52 = bVarC24.g(9, "customList", null, null);
            dVarG52.c(26, 4216276623456517900L);
            dVarG52.b(2);
            bVarC24.b();
            j8.b bVarC25 = fVar.c("DbFixEntity");
            bVarC25.e(50, 3563294278206991841L);
            bVarC25.f(3, 2499147264365873983L);
            bVarC25.d();
            j8.d dVarG53 = bVarC25.g(6, "id", null, null);
            dVarG53.c(1, 4598302132483796145L);
            dVarG53.b(1);
            bVarC25.g(9, "key", null, null).c(2, 6263785075607036479L);
            bVarC25.g(1, "fix", null, null).c(3, 2499147264365873983L);
            bVarC25.b();
            h4.b.c(fVar);
            j8.b bVarC26 = fVar.c("DetailLinkEntity");
            bVarC26.e(53, 8574741238249821399L);
            bVarC26.f(2, 4075187907358447792L);
            bVarC26.d();
            j8.d dVarG54 = bVarC26.g(6, "id", null, null);
            dVarG54.c(1, 1096420549860963895L);
            dVarG54.b(1);
            bVarC26.g(9, "name", null, null).c(2, 4075187907358447792L);
            bVarC26.b();
            j8.b bVarC27 = fVar.c("DetailRestartConfig");
            bVarC27.e(47, 5795633002205806992L);
            bVarC27.f(8, 6056626634388110563L);
            bVarC27.d();
            j8.d dVarG55 = bVarC27.g(6, "id", null, null);
            dVarG55.c(1, 729785128592641462L);
            dVarG55.b(129);
            bVarC27.g(1, "clearAmount", null, null).c(2, 6667961758706488624L);
            bVarC27.g(1, "clearImage", null, null).c(3, 8523712182012863571L);
            bVarC27.g(1, "clearRemark", null, null).c(4, 8595225136602548866L);
            bVarC27.g(1, "clearDate", null, null).c(5, 2412660150023867331L);
            bVarC27.g(1, "clearTag", null, null).c(6, 7958756206465834019L);
            bVarC27.g(1, "clearShop", null, null).c(7, 8757407791369594572L);
            bVarC27.g(1, "clearMember", null, null).c(8, 6056626634388110563L);
            bVarC27.b();
            j8.b bVarC28 = fVar.c("HookEntity");
            bVarC28.e(52, 8907670994621659511L);
            bVarC28.f(4, 1660427808638410203L);
            bVarC28.d();
            j8.d dVarG56 = bVarC28.g(6, "id", null, null);
            dVarG56.c(1, 5128152964828259896L);
            dVarG56.b(129);
            bVarC28.g(6, "time", null, null).c(2, 2055250908696935083L);
            bVarC28.g(9, "device", null, null).c(3, 6502125061607347782L);
            bVarC28.g(9, "uid", null, null).c(4, 1660427808638410203L);
            bVarC28.b();
            j8.b bVarC29 = fVar.c("ImportBillEntity");
            bVarC29.e(23, 1647542006074517932L);
            bVarC29.f(3, 5594351978024632387L);
            bVarC29.d();
            j8.d dVarG57 = bVarC29.g(6, "id", null, null);
            dVarG57.c(1, 7651373720828030751L);
            dVarG57.b(129);
            bVarC29.g(5, "type", null, null).c(2, 6584384241861155250L);
            bVarC29.g(9, "remark", null, null).c(3, 5594351978024632387L);
            bVarC29.b();
            h4.b.d(fVar);
            h4.b.e(fVar);
            h4.b.f(fVar);
            h4.b.g(fVar);
            h4.b.h(fVar);
            h4.b.i(fVar);
            h4.b.j(fVar);
            h4.b.k(fVar);
            h4.b.l(fVar);
            h4.b.m(fVar);
            h4.b.n(fVar);
            h4.b.o(fVar);
            h4.b.p(fVar);
            h4.b.q(fVar);
            h4.b.r(fVar);
            h4.b.s(fVar);
            io.objectbox.BoxStoreBuilder bVar = new io.objectbox.BoxStoreBuilder(fVar.a());
            bVar.entity(AccountBalanceEditEntity_.__INSTANCE);
            bVar.entity(AccountBalanceNotifyEntity_.__INSTANCE);
            bVar.entity(AccountBookEntity_.__INSTANCE);
            bVar.entity(AccountEntity_.__INSTANCE);
            bVar.entity(AccountGroupEntity_.__INSTANCE);
            bVar.entity(AppConfigEntity_.__INSTANCE);
            bVar.entity(AutoAccountMapEntity_.__INSTANCE);
            bVar.entity(AutoBookMapEntity_.__INSTANCE);
            bVar.entity(AutoDraftEntity_.__INSTANCE);
            bVar.entity(AutoMemberMapEntity_.__INSTANCE);
            bVar.entity(AutoRemarkMapEntity_.__INSTANCE);
            bVar.entity(AutoShopMapEntity_.__INSTANCE);
            bVar.entity(AutoTagMapEntity_.__INSTANCE);
            bVar.entity(AutoTypeMapEntity_.__INSTANCE);
            bVar.entity(BudgetEntity_.__INSTANCE);
            bVar.entity(BudgetGroupEntity_.__INSTANCE);
            bVar.entity(BudgetItemEntity_.__INSTANCE);
            bVar.entity(ChartSummaryEntity_.__INSTANCE);
            bVar.entity(CommonFilterEntity_.__INSTANCE);
            bVar.entity(CommonRemarkEntity_.__INSTANCE);
            bVar.entity(ConfigEntity_.__INSTANCE);
            bVar.entity(CreditManageFeeEntity_.__INSTANCE);
            bVar.entity(CurrencyEntity_.__INSTANCE);
            bVar.entity(CycleEntity_.__INSTANCE);
            bVar.entity(DbFixEntity_.__INSTANCE);
            bVar.entity(DetailEntity_.__INSTANCE);
            bVar.entity(DetailLinkEntity_.__INSTANCE);
            bVar.entity(DetailRestartConfig_.__INSTANCE);
            bVar.entity(HookEntity_.__INSTANCE);
            bVar.entity(ImportBillEntity_.__INSTANCE);
            bVar.entity(ImportTypeMapEntity_.__INSTANCE);
            bVar.entity(ItemTypeAccountMapEntity_.__INSTANCE);
            bVar.entity(ItemTypeEntity_.__INSTANCE);
            bVar.entity(ItemTypeMemberMapEntity_.__INSTANCE);
            bVar.entity(ItemTypeShopMapEntity_.__INSTANCE);
            bVar.entity(LocationEntity_.__INSTANCE);
            bVar.entity(MemberEntity_.__INSTANCE);
            bVar.entity(PraiseEntity_.__INSTANCE);
            bVar.entity(SearchHistoryEntity_.__INSTANCE);
            bVar.entity(ShopEntity_.__INSTANCE);
            bVar.entity(ShopGroupEntity_.__INSTANCE);
            bVar.entity(SmsEntity_.__INSTANCE);
            bVar.entity(TagEntity_.__INSTANCE);
            bVar.entity(TagGroupEntity_.__INSTANCE);
            bVar.entity(TemplateEntity_.__INSTANCE);
            bVar.entity(TypeEntity_.__INSTANCE);
            Context applicationContext = application.getApplicationContext();
            if (applicationContext == null) {
                throw new NullPointerException("Context may not be null");
            }
            try {
                bVar.androidContext(applicationContext);
                BoxStore boxStore2 = bVar.build();
                f309a = boxStore2;
                n8.g gVar = new n8.g(new j8.h(boxStore2), null);
                gVar.f7791e = true;
                f310b = gVar.a(new d(0));
            } catch (Exception e5) {
                throw new RuntimeException("context must be a valid Android Context", e5);
            }
        }
    }

    public static void y(long j3, boolean z4) {
        TypeEntity typeEntity;
        long j4;
        if (z4) {
            typeEntity = v("借贷");
            typeEntity.bookId = j3;
        } else {
            typeEntity = null;
        }
        if (typeEntity == null) {
            j4 = j3;
            typeEntity = new TypeEntity(j3, "借贷", TypeEntity.ICON.Borrow, 3);
        } else {
            j4 = j3;
        }
        a(typeEntity, new ItemTypeEntity(j4, "借入", 3, 9999999999L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "借出", 3, 999999999L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "还款", 3, 99999999L), z4);
        a(typeEntity, new ItemTypeEntity(j4, "收款", 3, 9999999L), z4);
        n(TypeEntity.class).j(typeEntity);
    }

    public static void z(long j3) {
        j8.a aVarN = n(BudgetGroupEntity.class);
        BudgetGroupEntity budgetGroupEntity = new BudgetGroupEntity();
        budgetGroupEntity.bookId = j3;
        budgetGroupEntity.name = "默认";
        aVarN.j(budgetGroupEntity);
        n(BudgetItemEntity.class).j(BudgetItemEntity.c(j3, true));
    }
}
