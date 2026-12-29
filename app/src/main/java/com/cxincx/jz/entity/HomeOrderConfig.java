package com.cxincx.jz.entity;

import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class HomeOrderConfig {
    public static final int BUDGET_ITEM = 2;
    public static final int CALENDAR = 8;
    public static final int CHART_BALANCE = 6;
    public static final int CHART_COUNT = 4;
    public static final int CHART_INCOME = 5;
    public static final int CHART_SPEEDING = 4;
    public static final int CHART_SUMMARY = 7;
    public static final int DETAIL_LIST = 0;
    public static final int HOME_COUNT = 4;
    public static final int MORE_FEATURE = 3;
    public List<HomeOrderModel> list;

    public static HomeOrderConfig getChartDefault() {
        HomeOrderConfig homeOrderConfig = new HomeOrderConfig();
        ArrayList arrayList = new ArrayList(4);
        homeOrderConfig.list = arrayList;
        arrayList.add(new HomeOrderModel(4, 0));
        homeOrderConfig.list.add(new HomeOrderModel(5, 1));
        homeOrderConfig.list.add(new HomeOrderModel(6, 2));
        homeOrderConfig.list.add(new HomeOrderModel(7, 3));
        return homeOrderConfig;
    }

    public static HomeOrderConfig getHomeDefault() {
        HomeOrderConfig homeOrderConfig = new HomeOrderConfig();
        ArrayList arrayList = new ArrayList(4);
        homeOrderConfig.list = arrayList;
        arrayList.add(new HomeOrderModel(8, 0));
        homeOrderConfig.list.add(new HomeOrderModel(0, 1));
        homeOrderConfig.list.add(new HomeOrderModel(2, 2));
        homeOrderConfig.list.add(new HomeOrderModel(3, 3));
        return homeOrderConfig;
    }

    public static boolean isChartValid(HomeOrderConfig homeOrderConfig) {
        List<HomeOrderModel> list;
        return (homeOrderConfig == null || (list = homeOrderConfig.list) == null || list.size() != 4) ? false : true;
    }

    public static boolean isHomeValid(HomeOrderConfig homeOrderConfig) {
        List<HomeOrderModel> list;
        if (homeOrderConfig == null || (list = homeOrderConfig.list) == null || list.size() != 4) {
            return false;
        }
        Iterator<HomeOrderModel> it = homeOrderConfig.list.iterator();
        while (it.hasNext()) {
            if (it.next().type == 8) {
                return true;
            }
        }
        return false;
    }
}
