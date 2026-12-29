package com.ledger.jz.entity;

import android.content.Context;
import androidx.annotation.Keep;
import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.exception.DbException;
import io.objectbox.relation.ToOne;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class ConfigEntity {
    public static final int ACCOUNT_SORT_AMOUNT = 1;
    public static final int ACCOUNT_SORT_AMOUNT_DESC = 2;
    public static final int ACCOUNT_SORT_CUSTOM = 0;
    public static final int BALANCE_AMOUNT = 13;
    public static final int BALANCE_AVG = 19;
    public static final int BORROW_AMOUNT = 15;
    public static final int BUDGET = 9;
    public static final int BUDGET_AVG = 10;
    public static final int BUDGET_TODAY = 23;
    public static final int DAY_BALANCE = 2;
    public static final int DAY_INCOME = 1;
    public static final int DAY_SPEEDING = 0;
    public static final int INCOME_AVG = 12;
    public static final int MONTH_BALANCE = 5;
    public static final int MONTH_INCOME = 4;
    public static final int MONTH_SPEEDING = 3;
    public static final int SPEEDING_AVG = 11;
    public static final int STYLE_AUTO = 2;
    public static final int STYLE_DARK = 1;
    public static final int STYLE_LIGHT = 0;
    public static final int SUM_BALANCE = 22;
    public static final int SUM_INCOME = 21;
    public static final int SUM_SPEEDING = 20;
    public static final int TOTAL_AMOUNT = 14;
    public static final LinkedHashMap<Integer, String> TYPE;
    public static final int WEEK_BALANCE = 18;
    public static final int WEEK_INCOME = 17;
    public static final int WEEK_SPEEDING = 16;
    public static final int YEAR_BALANCE = 8;
    public static final int YEAR_INCOME = 7;
    public static final int YEAR_SPEEDING = 6;
    transient BoxStore __boxStore;
    public int accountSort;
    public int bc;
    public int bdc;
    public boolean bxNotInclude;
    public boolean bxNotShow;
    public int cc;
    public int cdc;
    public HomeOrderConfig chartOrder;
    public DetailActionConfig detailAction;
    public DetailRestartClearConfig detailRestart;
    public long firstStart;
    public String headUrl;

    @Deprecated
    public boolean hideBudget;
    public boolean hideBudgetItem;

    @Deprecated
    public boolean hideQuickEntry;
    public HomeOrderConfig homeOrder;
    public Integer homeRefresh;
    public int ic;
    public int imc;
    public int irc;
    public DataConfig mDataConfig;
    public boolean notAutoBackupManage;
    public int pc;
    public int rc;
    public boolean showPraise;
    public String smsFilter;
    public int sxc;
    public int usc;
    public int useDayCache;
    public String voiceMapData;
    public ToOne<AccountEntity> defaultAccount = new ToOne<>(this, ConfigEntity_.defaultAccount);
    public ToOne<AccountBookEntity> defaultBook = new ToOne<>(this, ConfigEntity_.defaultBook);
    public long id = 1;
    public int monthStart = 1;
    public int weekStart = 0;

    @Deprecated
    public int currency = -1;
    public int accountStyle = 0;

    @Keep
    public static class DataConfig {
        public static final int ACTION_ADD = 0;
        public static final int ACTION_BOTH = 2;
        public static final int ACTION_OPEN_APP = 1;

        /* JADX INFO: renamed from: a1, reason: collision with root package name */
        @com.google.gson.annotations.SerializedName("a1")
        public int f1789a1;

        /* JADX INFO: renamed from: a2, reason: collision with root package name */
        @com.google.gson.annotations.SerializedName("a2")
        public int f1790a2;
        public int a3;
        public int action;
        public int alpha;
        public long book;
        public boolean color;

        /* JADX INFO: renamed from: h1, reason: collision with root package name */
        @com.google.gson.annotations.SerializedName("h1")
        public int f1791h1;
        public int h2;

        /* JADX INFO: renamed from: h3, reason: collision with root package name */
        @com.google.gson.annotations.SerializedName("h3")
        public int f1792h3;
        public boolean match;
        public int style;

        public DataConfig() {
            this.f1791h1 = 5;
            this.h2 = 4;
            this.f1792h3 = 3;
            this.f1789a1 = 0;
            this.f1790a2 = 3;
            this.a3 = 5;
            this.style = 0;
            this.action = 0;
            this.color = false;
            this.alpha = 90;
            this.match = false;
            this.book = 0L;
        }

        public DataConfig(DataConfig dataConfig) {
            this.f1791h1 = dataConfig.f1791h1;
            this.h2 = dataConfig.h2;
            this.f1792h3 = dataConfig.f1792h3;
            this.f1789a1 = dataConfig.f1789a1;
            this.f1790a2 = dataConfig.f1790a2;
            this.a3 = dataConfig.a3;
            this.style = dataConfig.style;
            this.action = dataConfig.action;
            this.color = dataConfig.color;
            this.alpha = dataConfig.alpha;
            this.match = dataConfig.match;
            this.book = dataConfig.book;
        }

        public int getGreenColor() {
            int i10 = this.style;
            if (i10 == 0) {
                return com.ledger.jz.R.color.amount_green_light;
            }
            return i10 == 1 ? com.ledger.jz.R.color.amount_green_night : com.ledger.jz.R.color.amount_green;
        }

        public int getRedColor() {
            int i10 = this.style;
            if (i10 == 0) {
                return com.ledger.jz.R.color.amount_red_light;
            }
            return i10 == 1 ? com.ledger.jz.R.color.amount_red_night : com.ledger.jz.R.color.amount_red;
        }

        public int getTextColor() {
            int i10 = this.style;
            if (i10 == 0) {
                return com.ledger.jz.R.color.app_widget_text;
            }
            return i10 == 1 ? n2.c.white_90 : com.ledger.jz.R.color.app_widget_auto_text;
        }

        public int getTypeTextColor(int i10) {
            if (i10 == 0) {
                return com.ledger.jz.core.state.d.f9447e ? getRedColor() : getGreenColor();
            }
            if (i10 == 1) {
                return com.ledger.jz.core.state.d.f9447e ? getGreenColor() : getRedColor();
            }
            return getTextColor();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                DataConfig dataConfig = (DataConfig) obj;
                if (this.f1791h1 == dataConfig.f1791h1 && this.h2 == dataConfig.h2 && this.f1792h3 == dataConfig.f1792h3 && this.f1789a1 == dataConfig.f1789a1 && this.f1790a2 == dataConfig.f1790a2 && this.a3 == dataConfig.a3 && this.style == dataConfig.style && this.action == dataConfig.action && this.color == dataConfig.color && this.alpha == dataConfig.alpha && this.match == dataConfig.match && this.book == dataConfig.book) {
                    return true;
                }
            }
            return false;
        }

        public String getA1Name() {
            return ConfigEntity.TYPE.get(Integer.valueOf(this.f1789a1));
        }

        public String getA2Name() {
            return ConfigEntity.TYPE.get(Integer.valueOf(this.f1790a2));
        }

        public String getA3Name() {
            return ConfigEntity.TYPE.get(Integer.valueOf(this.a3));
        }

        public long getBook() {
            if (com.ledger.jz.core.state.d.I) {
                return 0L;
            }
            return this.book;
        }

        public AccountBookEntity getBookEntity() {
            AccountBookEntity accountBookEntity;
            long book = getBook();
            return (book > 0 && (accountBookEntity = (AccountBookEntity) com.ledger.jz.core.db.h.n(AccountBookEntity.class).d(book)) != null) ? accountBookEntity : com.ledger.jz.core.state.d.s().a();
        }

        public String getH1Name() {
            return ConfigEntity.TYPE.get(Integer.valueOf(this.f1791h1));
        }

        public String getH2Name() {
            return ConfigEntity.TYPE.get(Integer.valueOf(this.h2));
        }

        public String getH3Name() {
            return ConfigEntity.TYPE.get(Integer.valueOf(this.f1792h3));
        }

        public int getTextColor(Context context, int i10) {
            if (this.color) {
                if (i10 == 0 || i10 == 3 || i10 == 6 || i10 == 11 || i10 == 16 || i10 == 20) {
                    return context.getColor(getTypeTextColor(0));
                }
                if (i10 == 1 || i10 == 4 || i10 == 7 || i10 == 12 || i10 == 17 || i10 == 21) {
                    return context.getColor(getTypeTextColor(1));
                }
            }
            return context.getColor(getTextColor());
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f1791h1), Integer.valueOf(this.h2), Integer.valueOf(this.f1792h3), Integer.valueOf(this.f1789a1), Integer.valueOf(this.f1790a2), Integer.valueOf(this.a3), Integer.valueOf(this.style), Integer.valueOf(this.action), Boolean.valueOf(this.color), Integer.valueOf(this.alpha), Boolean.valueOf(this.match), Long.valueOf(this.book));
        }
    }

    static {
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>(24);
        TYPE = linkedHashMap;
        linkedHashMap.put(0, "今日支出");
        linkedHashMap.put(1, "今日收入");
        linkedHashMap.put(2, "今日结余");
        linkedHashMap.put(16, "本周支出");
        linkedHashMap.put(17, "本周收入");
        linkedHashMap.put(18, "本周结余");
        linkedHashMap.put(3, "本月支出");
        linkedHashMap.put(4, "本月收入");
        linkedHashMap.put(5, "本月结余");
        linkedHashMap.put(6, "本年支出");
        linkedHashMap.put(7, "本年收入");
        linkedHashMap.put(8, "本年结余");
        linkedHashMap.put(23, "今日预算");
        linkedHashMap.put(9, "剩余预算");
        linkedHashMap.put(10, "剩余日预算");
        linkedHashMap.put(11, "日均支出");
        linkedHashMap.put(12, "日均收入");
        linkedHashMap.put(19, "日均结余");
        linkedHashMap.put(13, "净资产");
        linkedHashMap.put(14, "总资产");
        linkedHashMap.put(15, "总负债");
        linkedHashMap.put(20, "总支出");
        linkedHashMap.put(21, "总收入");
        linkedHashMap.put(22, "总结余");
    }

    public ConfigEntity() {
    }

    public ConfigEntity(long j3) {
        this.firstStart = j3;
    }

    public static int j(int i10) {
        int i11 = 0;
        for (Map.Entry<Integer, String> entry : TYPE.entrySet()) {
            if (i11 == i10) {
                return entry.getKey().intValue();
            }
            i11++;
        }
        return -1;
    }

    public static String[] k() {
        LinkedHashMap<Integer, String> linkedHashMap = TYPE;
        String[] strArr = new String[linkedHashMap.size()];
        Iterator<Map.Entry<Integer, String>> it = linkedHashMap.entrySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            strArr[i10] = it.next().getValue();
            i10++;
        }
        return strArr;
    }

    public final AccountBookEntity a() {
        if (this.defaultBook.getTarget() == null) {
            this.defaultBook.setTarget((AccountBookEntity) com.ledger.jz.core.db.h.n(AccountBookEntity.class).d(1L));
            try {
                com.ledger.jz.core.db.h.n(ConfigEntity.class).j(this);
            } catch (DbException unused) {
            }
        }
        return this.defaultBook.getTarget();
    }

    public final DataConfig b() {
        AccountBookEntity accountBookEntityA = a();
        if (accountBookEntityA.dataConfig == null) {
            accountBookEntityA.dataConfig = f();
            com.ledger.jz.core.db.h.n(AccountBookEntity.class).j(accountBookEntityA);
        }
        return accountBookEntityA.dataConfig;
    }

    public final HomeOrderConfig c() {
        List<HomeOrderModel> list;
        HomeOrderConfig homeOrderConfig = this.chartOrder;
        if (homeOrderConfig != null && (list = homeOrderConfig.list) != null && list.size() == 3) {
            j7.c.a("fix chart summary order");
            this.chartOrder.list.add(new HomeOrderModel(7, 3));
            com.ledger.jz.core.db.h.n(ConfigEntity.class).j(this);
        }
        if (!HomeOrderConfig.isChartValid(this.chartOrder)) {
            this.chartOrder = HomeOrderConfig.getChartDefault();
        }
        Collections.sort(this.chartOrder.list);
        return this.chartOrder;
    }

    public final int d() {
        int i10 = this.monthStart;
        if (i10 <= 1 || i10 > 28 || !o1.a.f7875i) {
            return 1;
        }
        return this.monthStart;
    }

    public final int e() {
        int i10 = this.weekStart;
        if (i10 < 0 || i10 > 6 || !o1.a.f7875i) {
            return 0;
        }
        return this.weekStart;
    }

    public final DataConfig f() {
        if (this.mDataConfig == null) {
            DataConfig dataConfig = (DataConfig) com.ledger.jz.utils.a.b(DataConfig.class, this.voiceMapData);
            this.mDataConfig = dataConfig;
            if (dataConfig == null) {
                this.mDataConfig = new DataConfig();
            }
        }
        return this.mDataConfig;
    }

    public final DetailActionConfig.Item g(int i10) {
        DetailActionConfig detailActionConfig = this.detailAction;
        if (detailActionConfig == null || k0.a.B(detailActionConfig.list)) {
            this.detailAction = DetailActionConfig.a();
        }
        Iterator<DetailActionConfig.Group> it = this.detailAction.list.iterator();
        while (it.hasNext()) {
            for (DetailActionConfig.Item item : it.next().items) {
                if (i10 == item.type) {
                    return item;
                }
            }
        }
        throw new IllegalArgumentException(androidx.appcompat.app.f.g(i10, "getDetailActionConfig error type:"));
    }

    public final HomeOrderConfig h() {
        if (!HomeOrderConfig.isHomeValid(this.homeOrder)) {
            this.homeOrder = HomeOrderConfig.getHomeDefault();
        }
        Collections.sort(this.homeOrder.list);
        return this.homeOrder;
    }

    public final int i() {
        if (this.homeRefresh == null) {
            int iL = com.ledger.jz.core.state.d.l("home_refresh", 0);
            if (iL == 1 || iL == 2) {
                this.homeRefresh = 2;
            } else if (iL == 3 || iL == 4) {
                this.homeRefresh = 1;
            } else {
                this.homeRefresh = 0;
            }
            com.ledger.jz.core.db.h.n(ConfigEntity.class).j(this);
        }
        return this.homeRefresh.intValue();
    }

    public final void l(DataConfig dataConfig) {
        this.mDataConfig = dataConfig;
        this.voiceMapData = com.ledger.jz.utils.a.f(dataConfig);
        com.ledger.jz.core.db.h.n(ConfigEntity.class).j(this);
    }
}
