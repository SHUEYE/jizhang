package com.ledger.jz.setting.member.vm;

import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.m;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.MemberEntity_;
import com.ledger.jz.setting.base.BaseEditViewModel;
import da.e;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import k3.f;
import x4.a;

/* JADX INFO: loaded from: classes3.dex */
public class MemberEditViewModel extends BaseEditViewModel<MemberEntity> {
    /* JADX DEBUG: Method merged with bridge method: createNewEntity(JJLjava/lang/String;)Lcom/ledger/jz/setting/base/h; */
    public MemberEntity createNewEntity(long j3, long j4, String str) {
        MemberEntity memberEntity = new MemberEntity();
        memberEntity.bookId = j3;
        memberEntity.name = str;
        memberEntity.icon = h.s(str);
        return memberEntity;
    }

    /* JADX DEBUG: Method merged with bridge method: loadEntity(J)Lcom/ledger/jz/setting/base/h; */
    public MemberEntity loadEntity(long j3) {
        return (MemberEntity) h.n(MemberEntity.class).d(j3);
    }

    public void save(String str, String str2) {
        if (this.mNewCreate) {
            this.mEntity = m.b(str, this.mBookId, str2);
        } else {
            ((MemberEntity) this.mEntity).name = str;
            h.n(MemberEntity.class).j((MemberEntity) this.mEntity);
            if (h.o(this.mBookId).id == ((MemberEntity) this.mEntity).id) {
                h.o(this.mBookId).name = str;
            }
            e.b().e(new f(1));
        }
        e eVarB = e.b();
        long j3 = ((MemberEntity) this.mEntity).id;
        a _ev = new a();
        _ev.c = this.mFrom;
        _ev.f2119b = this.mNewCreate;
        _ev.f2118a = j3;
        eVarB.e(_ev);
    }

    public String verify(String str) {
        QueryBuilder queryBuilderL = h.n(MemberEntity.class).l();
        queryBuilderL.equal(MemberEntity_.isDelete, false);
        queryBuilderL.equal(MemberEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        queryBuilderL.equal(MemberEntity_.bookId, this.mBookId);
        if (!this.mNewCreate) {
            queryBuilderL.notEqual(MemberEntity_.id, ((MemberEntity) this.mEntity).id);
        }
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        if (jD == 0) {
            return null;
        }
        return BaseApplication.f1092a.getString(com.ledger.jz.R.string.detail_member_add_error_name);
    }
}
