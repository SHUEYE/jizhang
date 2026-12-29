package com.ledger.jz.book.vm;

import a8.e;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.ledger.jz.core.db.h;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountBookEntity_;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.TypeEntity;
import com.ledger.jz.setting.base.BaseEditViewModel;
import com.ledger.jz.setting.currency.vm.CurrencyManageViewModel;
import com.ledger.jz.widget.appwidget.AppWidget;
import e3.b;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import j7.c;
import k3.g;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class BookEditViewModel extends BaseEditViewModel<AccountBookEntity> {
    public String mCover;
    public int mCoverTextColor = 0;
    public int mTemplate;

    /* JADX DEBUG: Method merged with bridge method: createNewEntity(JJLjava/lang/String;)Lcom/ledger/jz/setting/base/h; */
    public AccountBookEntity createNewEntity(long j3, long j4, String str) {
        return new AccountBookEntity(str);
    }

    public void deleteDetail() {
        boolean[] zArr = {false};
        h.I(new e(19, this, zArr));
        da.e.b().e(new b());
        if (zArr[0]) {
            da.e.b().e(new g(2));
            AppWidget.b();
        }
    }

    public String getCover() {
        return this.mCover;
    }

    public int getCoverTextColor() {
        return this.mCoverTextColor;
    }

    public AccountBookEntity getEditEntity() {
        return (AccountBookEntity) this.mEntity;
    }

    /* JADX DEBUG: Method merged with bridge method: loadEntity(J)Lcom/ledger/jz/setting/base/h; */
    public AccountBookEntity loadEntity(long j3) {
        return (AccountBookEntity) h.n(AccountBookEntity.class).d(j3);
    }

    public void save(String str, boolean z4) {
        AccountBookEntity accountBookEntity = (AccountBookEntity) this.mEntity;
        accountBookEntity.name = str;
        accountBookEntity.useCount = this.mCoverTextColor;
        accountBookEntity.isHide = z4;
        accountBookEntity.f(this.mCover);
        h.n(AccountBookEntity.class).j((AccountBookEntity) this.mEntity);
        if (this.mNewCreate) {
            int i10 = this.mTemplate;
            long j3 = ((AccountBookEntity) this.mEntity).id;
            if (i10 == 2) {
                f1.b.n(j3);
                TypeEntity typeEntity = new TypeEntity();
                typeEntity.name = "生意";
                typeEntity.icon = TypeEntity.ICON.Store.toString();
                typeEntity.bookId = j3;
                typeEntity.items.add(new ItemTypeEntity(j3, "进货采购", 0));
                typeEntity.items.add(new ItemTypeEntity(j3, "人工支出", 0));
                typeEntity.items.add(new ItemTypeEntity(j3, "材料辅助", 0));
                typeEntity.items.add(new ItemTypeEntity(j3, "办公费用", 0));
                typeEntity.items.add(new ItemTypeEntity(j3, "交通运输", 0));
                typeEntity.items.add(new ItemTypeEntity(j3, "工程付款", 0));
                typeEntity.items.add(new ItemTypeEntity(j3, "运营费", 0));
                typeEntity.items.add(new ItemTypeEntity(j3, "会务费", 0));
                typeEntity.items.add(new ItemTypeEntity(j3, "营销广告", 0));
                typeEntity.items.add(new ItemTypeEntity(j3, "店面租金", 0));
                typeEntity.items.add(new ItemTypeEntity(j3, "注册登记", 0));
                typeEntity.items.add(new ItemTypeEntity(j3, "纳税", 0, "助学贷款"));
                typeEntity.items.add(new ItemTypeEntity(j3, "生意其它", 0));
                h.n(TypeEntity.class).j(typeEntity);
                TypeEntity typeEntity2 = new TypeEntity(j3, "收入", TypeEntity.ICON.Income, 1);
                typeEntity2.items.add(new ItemTypeEntity(j3, "营业收入", 1));
                typeEntity2.items.add(new ItemTypeEntity(j3, "销售款", 1));
                typeEntity2.items.add(new ItemTypeEntity(j3, "报销款", 1));
                typeEntity2.items.add(new ItemTypeEntity(j3, "应收款", 1));
                typeEntity2.items.add(new ItemTypeEntity(j3, "赔付款", 1));
                typeEntity2.items.add(new ItemTypeEntity(j3, "工程款", 1));
                typeEntity2.items.add(new ItemTypeEntity(j3, "漏记款", 1));
                typeEntity2.items.add(new ItemTypeEntity(j3, "退款返款", 1));
                typeEntity2.items.add(new ItemTypeEntity(j3, "其它", 1));
                h.n(TypeEntity.class).j(typeEntity2);
            } else if (i10 == 1) {
                f1.b.n(j3);
                h.n(TypeEntity.class).j(new TypeEntity(j3, "收入", TypeEntity.ICON.Income, 1));
            } else if (i10 == 3) {
                f1.b.n(j3);
                TypeEntity typeEntity3 = new TypeEntity();
                typeEntity3.name = "旅行";
                typeEntity3.icon = "旅游度假";
                typeEntity3.bookId = j3;
                typeEntity3.items.add(new ItemTypeEntity(j3, "吃喝", 0, "午餐"));
                typeEntity3.items.add(new ItemTypeEntity(j3, "旅游团费", 0, "iw7c_19"));
                typeEntity3.items.add(new ItemTypeEntity(j3, "酒店住宿", 0, "iw7c_59"));
                typeEntity3.items.add(new ItemTypeEntity(j3, "交通出行", 0, "公交"));
                typeEntity3.items.add(new ItemTypeEntity(j3, "娱乐项目", 0, "娱乐其它"));
                typeEntity3.items.add(new ItemTypeEntity(j3, "门票", 0, "麻将棋牌"));
                typeEntity3.items.add(new ItemTypeEntity(j3, "旅游购物", 0, "购物其它"));
                typeEntity3.items.add(new ItemTypeEntity(j3, "租车费", 0, "打车"));
                typeEntity3.items.add(new ItemTypeEntity(j3, "加油充电", 0, "加油"));
                typeEntity3.items.add(new ItemTypeEntity(j3, "过路费", 0, "过路过桥"));
                typeEntity3.items.add(new ItemTypeEntity(j3, "旅行其它", 0, "旅游度假"));
                h.n(TypeEntity.class).j(typeEntity3);
                TypeEntity typeEntity4 = new TypeEntity(j3, "收入", TypeEntity.ICON.Income, 1);
                typeEntity4.items.add(new ItemTypeEntity(j3, "漏记款", 1));
                typeEntity4.items.add(new ItemTypeEntity(j3, "其它", 1));
                h.n(TypeEntity.class).j(typeEntity4);
            } else if (i10 == 4) {
                f1.b.n(j3);
                TypeEntity typeEntity5 = new TypeEntity();
                typeEntity5.name = "人情";
                typeEntity5.icon = TypeEntity.ICON.Money.toString();
                typeEntity5.bookId = j3;
                typeEntity5.items.add(new ItemTypeEntity(j3, "礼金红包", 0));
                typeEntity5.items.add(new ItemTypeEntity(j3, "物品", 0));
                typeEntity5.items.add(new ItemTypeEntity(j3, "孝敬", 0));
                typeEntity5.items.add(new ItemTypeEntity(j3, "请客", 0));
                typeEntity5.items.add(new ItemTypeEntity(j3, "给予", 0));
                typeEntity5.items.add(new ItemTypeEntity(j3, "代付款", 0));
                typeEntity5.items.add(new ItemTypeEntity(j3, "慈善捐款", 0));
                typeEntity5.items.add(new ItemTypeEntity(j3, "人情其它", 0));
                h.n(TypeEntity.class).j(typeEntity5);
                TypeEntity typeEntity6 = new TypeEntity(j3, "收入", TypeEntity.ICON.Income, 1);
                typeEntity6.items.add(new ItemTypeEntity(j3, "礼金", 1));
                typeEntity6.items.add(new ItemTypeEntity(j3, "红包", 1));
                typeEntity6.items.add(new ItemTypeEntity(j3, "漏记款", 1));
                typeEntity6.items.add(new ItemTypeEntity(j3, "其它", 1));
                h.n(TypeEntity.class).j(typeEntity6);
            } else if (i10 == 5) {
                f1.b.n(j3);
                TypeEntity typeEntity7 = new TypeEntity();
                typeEntity7.name = "宝宝";
                typeEntity7.icon = TypeEntity.ICON.Baby.toString();
                typeEntity7.bookId = j3;
                typeEntity7.items.add(new ItemTypeEntity(j3, "宝宝生活", 0, "宝宝用品"));
                typeEntity7.items.add(new ItemTypeEntity(j3, "宝宝服饰", 0, "服饰鞋包"));
                typeEntity7.items.add(new ItemTypeEntity(j3, "宝宝玩具", 0, "iw7c_137"));
                typeEntity7.items.add(new ItemTypeEntity(j3, "奶粉", 0, "iw7c_14"));
                typeEntity7.items.add(new ItemTypeEntity(j3, "宝宝用品", 0, "iw7c_15"));
                typeEntity7.items.add(new ItemTypeEntity(j3, "月子用品", 0, "保健用品"));
                typeEntity7.items.add(new ItemTypeEntity(j3, "保姆费", 0, "午餐"));
                typeEntity7.items.add(new ItemTypeEntity(j3, "医疗费", 0, "住院费"));
                typeEntity7.items.add(new ItemTypeEntity(j3, "早教费", 0, "报刊书籍"));
                typeEntity7.items.add(new ItemTypeEntity(j3, "亲子娱乐", 0, "娱乐其它"));
                typeEntity7.items.add(new ItemTypeEntity(j3, "宝宝其它", 0, "宝宝用品"));
                h.n(TypeEntity.class).j(typeEntity7);
                TypeEntity typeEntity8 = new TypeEntity(j3, "收入", TypeEntity.ICON.Income, 1);
                typeEntity8.items.add(new ItemTypeEntity(j3, "礼金红包", 1, "红包"));
                typeEntity8.items.add(new ItemTypeEntity(j3, "漏记款", 1));
                typeEntity8.items.add(new ItemTypeEntity(j3, "其它", 1));
                h.n(TypeEntity.class).j(typeEntity8);
                h.n(MemberEntity.class).j(new MemberEntity("孩子", j3));
            } else if (i10 == 6) {
                f1.b.n(j3);
                TypeEntity typeEntity9 = new TypeEntity();
                typeEntity9.name = "汽车";
                typeEntity9.icon = "车款车贷";
                typeEntity9.bookId = j3;
                typeEntity9.items.add(new ItemTypeEntity(j3, "加油", 0));
                typeEntity9.items.add(new ItemTypeEntity(j3, "充电", 0));
                typeEntity9.items.add(new ItemTypeEntity(j3, "停车费", 0, "停车费"));
                typeEntity9.items.add(new ItemTypeEntity(j3, "洗车", 0));
                typeEntity9.items.add(new ItemTypeEntity(j3, "过路费", 0, "过路过桥"));
                typeEntity9.items.add(new ItemTypeEntity(j3, "保养维修", 0));
                typeEntity9.items.add(new ItemTypeEntity(j3, "配件", 0, "娱乐其它"));
                typeEntity9.items.add(new ItemTypeEntity(j3, "玻璃水", 0, "家居百货"));
                typeEntity9.items.add(new ItemTypeEntity(j3, "改装", 0, "营业收入"));
                typeEntity9.items.add(new ItemTypeEntity(j3, "车饰", 0, "漏记款"));
                typeEntity9.items.add(new ItemTypeEntity(j3, "车检", 0, "iw7c_121"));
                typeEntity9.items.add(new ItemTypeEntity(j3, "车险", 0));
                typeEntity9.items.add(new ItemTypeEntity(j3, "车款车贷", 0, "利息支出"));
                typeEntity9.items.add(new ItemTypeEntity(j3, "汽车其它", 0, "车款车贷"));
                h.n(TypeEntity.class).j(typeEntity9);
                TypeEntity typeEntity10 = new TypeEntity(j3, "收入", TypeEntity.ICON.Income, 1);
                typeEntity10.items.add(new ItemTypeEntity(j3, "退款返款", 1));
                typeEntity10.items.add(new ItemTypeEntity(j3, "漏记款", 1));
                typeEntity10.items.add(new ItemTypeEntity(j3, "其它", 1));
                h.n(TypeEntity.class).j(typeEntity10);
            } else {
                h.I(new com.ledger.jz.setting.auto.billparser.b(1, j3));
                h.F(j3);
                h.C(j3);
                h.B(j3);
                h.z(j3);
            }
        } else if (((AccountBookEntity) this.mEntity).id == d.s().a().id) {
            int i11 = d.s().a().currency;
            d.s().defaultBook.setTarget((AccountBookEntity) this.mEntity);
            int i12 = d.s().a().currency;
            if (i11 != i12) {
                c.a("update base currency");
                CurrencyManageViewModel.updateBaseCurrency(i12);
            }
        }
        da.e.b().e(new b());
    }
    public void setArguments(@NonNull Bundle bundle) {
        super.setArguments(bundle);
        if (this.mNewCreate) {
            int i10 = bundle.getInt("INIT_TEMPLATE");
            this.mTemplate = i10;
            ((AccountBookEntity) this.mEntity).name = h4.b.F(i10);
            ((AccountBookEntity) this.mEntity).icon = h4.b.z(this.mTemplate);
            if ("空白账本".equals(((AccountBookEntity) this.mEntity).name)) {
                ((AccountBookEntity) this.mEntity).name = "";
            }
        }
        AccountBookEntity entity = this.mEntity;
        if (entity != null) {
            this.mCover = ((AccountBookEntity) entity).icon;
            this.mCoverTextColor = (int) ((AccountBookEntity) entity).useCount;
        }
    }

    public void setCover(String str) {
        this.mCover = str;
    }

    public void setCoverTextColor(int i10) {
        this.mCoverTextColor = i10;
    }

    public boolean verifyName(String str) {
        QueryBuilder queryBuilderL = h.n(AccountBookEntity.class).l();
        queryBuilderL.equal(AccountBookEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        queryBuilderL.equal(AccountBookEntity_.isDelete, false);
        Query queryD = queryBuilderL.build();
        AccountBookEntity accountBookEntity = (AccountBookEntity) queryD.findFirst();
        queryD.close();
        if (accountBookEntity != null) {
            return !this.mNewCreate && ((AccountBookEntity) this.mEntity).id == accountBookEntity.id;
        }
        return true;
    }
}
