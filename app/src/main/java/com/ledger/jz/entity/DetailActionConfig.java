package com.ledger.jz.entity;

import androidx.annotation.Keep;
import com.ledger.base.activity.BaseApplication;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailActionConfig {

    @Keep
    public List<Group> list;

    @Keep
    public static class Group {
        public List<Item> items;
    }

    @Keep
    public static class Item {
        public boolean hide;
        public int order;
        public int type;

        public Item() {
        }

        public Item(int i10) {
            this.type = i10;
            this.order = i10;
        }

        public String getName() {
            return BaseApplication.f1092a.getResources().getStringArray(com.ledger.jz.R.array.detail_action_name)[this.type];
        }
    }

    public static DetailActionConfig a() {
        DetailActionConfig detailActionConfig = new DetailActionConfig();
        Group group = new Group();
        group.items = new ArrayList(8);
        for (int i10 = 0; i10 <= 7; i10++) {
            group.items.add(new Item(i10));
        }
        Group group2 = new Group();
        group2.items = new ArrayList(8);
        for (int i11 = 8; i11 <= 15; i11++) {
            group2.items.add(new Item(i11));
        }
        for (Item item : group2.items) {
            if (item.type == 11) {
                item.order = 8;
            } else {
                item.order++;
            }
        }
        ArrayList arrayList = new ArrayList(2);
        detailActionConfig.list = arrayList;
        arrayList.add(group);
        detailActionConfig.list.add(group2);
        return detailActionConfig;
    }
}
